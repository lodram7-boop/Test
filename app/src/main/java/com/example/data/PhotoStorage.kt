package com.example.data

import android.content.Context
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.LinearGradient
import android.graphics.Paint
import android.graphics.Path
import android.graphics.Rect
import android.graphics.RectF
import android.graphics.Shader
import android.graphics.Typeface
import android.graphics.pdf.PdfDocument
import android.net.Uri
import android.util.Base64
import com.example.model.JournalStats
import com.example.model.RouteSpec
import com.example.model.RoutesCatalog
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.io.ByteArrayOutputStream
import java.io.File
import java.io.FileOutputStream
import java.io.OutputStream
import kotlin.math.max
import kotlin.math.roundToInt

class PhotoStorage(private val context: Context) {

    private val photosDir: File
        get() = File(context.filesDir, "trip_photos").apply {
            if (!exists()) mkdirs()
        }

    fun photoFileForMonth(month: Int): File = File(photosDir, "month_$month.jpg")

    fun tempPreviewFile(): File = File(context.cacheDir, "pending_trip_photo.jpg")

    suspend fun compressUriToTempFile(uri: Uri, maxDim: Int = 1200, quality: Int = 82): String? =
        withContext(Dispatchers.IO) {
            try {
                val inputStream = context.contentResolver.openInputStream(uri) ?: return@withContext null
                val rawBytes = inputStream.use { it.readBytes() }
                val opts = BitmapFactory.Options().apply { inJustDecodeBounds = true }
                BitmapFactory.decodeByteArray(rawBytes, 0, rawBytes.size, opts)

                var sample = 1
                val maxSide = max(opts.outWidth, opts.outHeight)
                while (maxSide / (sample * 2) >= maxDim) {
                    sample *= 2
                }

                val decodeOpts = BitmapFactory.Options().apply { inSampleSize = sample }
                val decoded = BitmapFactory.decodeByteArray(rawBytes, 0, rawBytes.size, decodeOpts)
                    ?: return@withContext null

                val scaled = scaleBitmapIfNeeded(decoded, maxDim)
                val outFile = File(context.cacheDir, "pending_${System.currentTimeMillis()}.jpg")
                FileOutputStream(outFile).use { fos ->
                    scaled.compress(Bitmap.CompressFormat.JPEG, quality, fos)
                }
                if (scaled !== decoded) decoded.recycle()
                scaled.recycle()
                outFile.absolutePath
            } catch (_: Exception) {
                null
            }
        }

    suspend fun saveTempOrPathForMonth(month: Int, sourcePath: String): String =
        withContext(Dispatchers.IO) {
            val target = photoFileForMonth(month)
            val src = File(sourcePath)
            if (src.absolutePath != target.absolutePath && src.exists()) {
                src.copyTo(target, overwrite = true)
            }
            target.absolutePath
        }

    suspend fun generateScenicSamplePhoto(route: RouteSpec, saveDirectly: Boolean = false): String =
        withContext(Dispatchers.IO) {
            val w = 960
            val h = 640
            val bmp = Bitmap.createBitmap(w, h, Bitmap.Config.ARGB_8888)
            val canvas = Canvas(bmp)

            val palettes = listOf(
                intArrayOf(Color.parseColor("#0F2418"), Color.parseColor("#2A5E42"), Color.parseColor("#D6C69C")),
                intArrayOf(Color.parseColor("#112138"), Color.parseColor("#2E648F"), Color.parseColor("#CBE7F8")),
                intArrayOf(Color.parseColor("#2C2211"), Color.parseColor("#6E5422"), Color.parseColor("#F5DF9F")),
                intArrayOf(Color.parseColor("#142820"), Color.parseColor("#3B7A54"), Color.parseColor("#E8DFC5"))
            )
            val pal = palettes[(route.month - 1) % palettes.size]

            val skyPaint = Paint().apply {
                shader = LinearGradient(
                    0f, 0f, 0f, h.toFloat(),
                    pal, floatArrayOf(0f, 0.56f, 1f), Shader.TileMode.CLAMP
                )
            }
            canvas.drawRect(0f, 0f, w.toFloat(), h.toFloat(), skyPaint)

            // Warm golden sun
            val sunPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
                color = Color.argb(220, 250, 204, 21)
            }
            canvas.drawCircle(w * 0.78f, h * 0.24f, 52f, sunPaint)
            val haloPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
                color = Color.argb(70, 250, 204, 21)
            }
            canvas.drawCircle(w * 0.78f, h * 0.24f, 88f, haloPaint)

            // Distant mountain range
            val farMountain = Path().apply {
                moveTo(0f, h * 0.72f)
                lineTo(w * 0.16f, h * 0.44f)
                lineTo(w * 0.34f, h * 0.58f)
                lineTo(w * 0.54f, h * 0.34f)
                lineTo(w * 0.72f, h * 0.54f)
                lineTo(w * 0.89f, h * 0.40f)
                lineTo(w.toFloat(), h * 0.58f)
                lineTo(w.toFloat(), h.toFloat())
                lineTo(0f, h.toFloat())
                close()
            }
            canvas.drawPath(farMountain, Paint(Paint.ANTI_ALIAS_FLAG).apply {
                color = Color.argb(190, 20, 42, 30)
            })

            // Foreground ridge
            val nearMountain = Path().apply {
                moveTo(0f, h * 0.82f)
                lineTo(w * 0.25f, h * 0.58f)
                lineTo(w * 0.46f, h * 0.72f)
                lineTo(w * 0.70f, h * 0.52f)
                lineTo(w.toFloat(), h * 0.76f)
                lineTo(w.toFloat(), h.toFloat())
                lineTo(0f, h.toFloat())
                close()
            }
            canvas.drawPath(nearMountain, Paint(Paint.ANTI_ALIAS_FLAG).apply {
                color = Color.argb(235, 11, 23, 16)
            })

            // Bottom gradient banner for text legibility
            val bannerPaint = Paint().apply {
                shader = LinearGradient(
                    0f, h * 0.68f, 0f, h.toFloat(),
                    Color.TRANSPARENT, Color.argb(235, 9, 19, 14), Shader.TileMode.CLAMP
                )
            }
            canvas.drawRect(0f, h * 0.68f, w.toFloat(), h.toFloat(), bannerPaint)

            val badgePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
                color = Color.parseColor("#FACC15")
                textSize = 24f
                typeface = Typeface.create(Typeface.MONOSPACE, Typeface.BOLD)
            }
            canvas.drawText(
                "${route.month.toString().padStart(2, '0')}. ${route.monthName.uppercase()} 2027 • ${route.areaName.uppercase()}",
                44f,
                h - 102f,
                badgePaint
            )

            val titlePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
                color = Color.parseColor("#FAF6EC")
                textSize = 36f
                typeface = Typeface.create(Typeface.SERIF, Typeface.BOLD)
            }
            val truncatedTitle = if (route.title.length > 42) route.title.take(41) + "…" else route.title
            canvas.drawText(truncatedTitle, 44f, h - 54f, titlePaint)

            val outFile = if (saveDirectly) {
                photoFileForMonth(route.month)
            } else {
                File(context.cacheDir, "sample_${route.month}_${System.currentTimeMillis()}.jpg")
            }
            FileOutputStream(outFile).use { fos ->
                bmp.compress(Bitmap.CompressFormat.JPEG, 86, fos)
            }
            bmp.recycle()
            outFile.absolutePath
        }

    suspend fun deletePhotoForMonth(month: Int) = withContext(Dispatchers.IO) {
        val f = photoFileForMonth(month)
        if (f.exists()) f.delete()
    }

    suspend fun clearAllPhotos() = withContext(Dispatchers.IO) {
        photosDir.listFiles()?.forEach { it.delete() }
    }

    suspend fun readPhotoAsDataUrl(path: String): String? = withContext(Dispatchers.IO) {
        try {
            val file = File(path)
            if (!file.exists()) return@withContext null
            val bytes = file.readBytes()
            "data:image/jpeg;base64," + Base64.encodeToString(bytes, Base64.NO_WRAP)
        } catch (_: Exception) {
            null
        }
    }

    suspend fun writeBase64DataUrlForMonth(month: Int, dataUrl: String): String? =
        withContext(Dispatchers.IO) {
            try {
                val base64Part = dataUrl.substringAfter("base64,", dataUrl)
                val bytes = Base64.decode(base64Part, Base64.DEFAULT)
                val target = photoFileForMonth(month)
                FileOutputStream(target).use { it.write(bytes) }
                target.absolutePath
            } catch (_: Exception) {
                null
            }
        }

    suspend fun writeDiplomaPdf(
        outputStream: OutputStream,
        stats: JournalStats,
        photoPathsByMonth: Map<Int, String>
    ): Boolean = withContext(Dispatchers.IO) {
        try {
            val doc = PdfDocument()
            // A4 at 72 DPI: 595 x 842
            val pageWidth = 595
            val pageHeight = 842
            val pageInfo = PdfDocument.PageInfo.Builder(pageWidth, pageHeight, 1).create()
            val page = doc.startPage(pageInfo)
            val canvas = page.canvas

            // Warm parchment background
            canvas.drawColor(Color.parseColor("#FFFDF5"))

            // Double golden border
            val outerBorder = Paint(Paint.ANTI_ALIAS_FLAG).apply {
                style = Paint.Style.STROKE
                color = Color.parseColor("#C9963B")
                strokeWidth = 3.5f
            }
            val innerBorder = Paint(Paint.ANTI_ALIAS_FLAG).apply {
                style = Paint.Style.STROKE
                color = Color.parseColor("#237A3B")
                strokeWidth = 1.2f
            }
            canvas.drawRoundRect(RectF(24f, 24f, pageWidth - 24f, pageHeight - 24f), 16f, 16f, outerBorder)
            canvas.drawRoundRect(RectF(34f, 34f, pageWidth - 34f, pageHeight - 34f), 12f, 12f, innerBorder)

            // Header subtitle
            val monoGold = Paint(Paint.ANTI_ALIAS_FLAG).apply {
                color = Color.parseColor("#B45309")
                textSize = 11f
                textAlign = Paint.Align.CENTER
                typeface = Typeface.create(Typeface.MONOSPACE, Typeface.BOLD)
            }
            canvas.drawText("OFICIÁLNÍ PAMĚTNÍ LIST • 2027", pageWidth / 2f, 76f, monoGold)

            // Main title
            val serifTitle = Paint(Paint.ANTI_ALIAS_FLAG).apply {
                color = Color.parseColor("#14261C")
                textSize = 30f
                textAlign = Paint.Align.CENTER
                typeface = Typeface.create(Typeface.SERIF, Typeface.BOLD)
            }
            canvas.drawText("Rok na značkách 2027", pageWidth / 2f, 114f, serifTitle)

            // Dedication
            val bodyPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
                color = Color.parseColor("#44403C")
                textSize = 12.5f
                textAlign = Paint.Align.CENTER
            }
            canvas.drawText(
                "Uděluje se dvojici Radek & Lada za celoroční putování",
                pageWidth / 2f, 142f, bodyPaint
            )
            canvas.drawText(
                "po krásách Česka a pohraničí v roce 2027.",
                pageWidth / 2f, 159f, bodyPaint
            )

            // Stats row (3 boxes)
            val boxTop = 182f
            val boxH = 62f
            val boxW = 160f
            val gap = 16f
            val startX = (pageWidth - (boxW * 3 + gap * 2)) / 2f

            val statItems = listOf(
                Triple("SPLNĚNO TRAS", "${stats.completedCount} / 12", "#FEF3C7"),
                Triple("CELKEM KM", "${stats.totalKm} km", "#DCFCE7"),
                Triple("HODNOST", stats.currentRank.title, "#FEF3C7")
            )
            statItems.forEachIndexed { idx, (label, value, fillHex) ->
                val left = startX + idx * (boxW + gap)
                val rect = RectF(left, boxTop, left + boxW, boxTop + boxH)
                canvas.drawRoundRect(rect, 10f, 10f, Paint(Paint.ANTI_ALIAS_FLAG).apply {
                    color = Color.parseColor(fillHex)
                })
                canvas.drawRoundRect(rect, 10f, 10f, Paint(Paint.ANTI_ALIAS_FLAG).apply {
                    style = Paint.Style.STROKE
                    color = Color.parseColor("#D9B25F")
                    strokeWidth = 1f
                })
                canvas.drawText(label, left + boxW / 2f, boxTop + 21f, Paint(Paint.ANTI_ALIAS_FLAG).apply {
                    color = Color.parseColor("#92400E")
                    textSize = 9f
                    textAlign = Paint.Align.CENTER
                    typeface = Typeface.DEFAULT_BOLD
                })
                canvas.drawText(value, left + boxW / 2f, boxTop + 44f, Paint(Paint.ANTI_ALIAS_FLAG).apply {
                    color = Color.parseColor("#14261C")
                    textSize = if (idx == 2) 12.5f else 17f
                    textAlign = Paint.Align.CENTER
                    typeface = Typeface.create(Typeface.SERIF, Typeface.BOLD)
                })
            }

            // Secondary metrics line
            canvas.drawText(
                "Nastoupáno ↑ ${stats.totalElevation} m   •   Celkem ${stats.totalPoints} bodů   •   Průměrné hodnocení ${stats.avgRatingText} ★",
                pageWidth / 2f,
                268f,
                Paint(Paint.ANTI_ALIAS_FLAG).apply {
                    color = Color.parseColor("#57534E")
                    textSize = 10.5f
                    textAlign = Paint.Align.CENTER
                    typeface = Typeface.MONOSPACE
                }
            )

            // 12-photo collage grid (4 cols x 3 rows)
            val cols = 4
            val cellGap = 10f
            val gridMargin = 48f
            val cellW = (pageWidth - gridMargin * 2 - cellGap * (cols - 1)) / cols
            val cellH = 126f
            val gridTop = 290f

            RoutesCatalog.routes.forEachIndexed { idx, route ->
                val row = idx / cols
                val col = idx % cols
                val x = gridMargin + col * (cellW + cellGap)
                val y = gridTop + row * (cellH + cellGap)
                val cellRect = RectF(x, y, x + cellW, y + cellH)

                canvas.drawRoundRect(cellRect, 8f, 8f, Paint(Paint.ANTI_ALIAS_FLAG).apply {
                    color = Color.parseColor("#F5F0E1")
                })

                val photoPath = photoPathsByMonth[route.month]
                val photoFile = photoPath?.let { File(it) }
                if (photoFile != null && photoFile.exists()) {
                    val bmp = BitmapFactory.decodeFile(photoFile.absolutePath)
                    if (bmp != null) {
                        val imgRect = RectF(x + 3f, y + 3f, x + cellW - 3f, y + cellH - 22f)
                        val srcRect = centerCropSrcRect(bmp.width, bmp.height, imgRect.width(), imgRect.height())
                        canvas.drawBitmap(bmp, srcRect, imgRect, Paint(Paint.FILTER_BITMAP_FLAG))
                        bmp.recycle()
                    }
                } else {
                    canvas.drawText(
                        "${route.month}.",
                        x + cellW / 2f,
                        y + cellH / 2f,
                        Paint(Paint.ANTI_ALIAS_FLAG).apply {
                            color = Color.parseColor("#A8A29E")
                            textSize = 20f
                            textAlign = Paint.Align.CENTER
                            typeface = Typeface.create(Typeface.SERIF, Typeface.BOLD)
                        }
                    )
                }

                canvas.drawText(
                    "${route.month}. ${route.monthName}",
                    x + cellW / 2f,
                    y + cellH - 7f,
                    Paint(Paint.ANTI_ALIAS_FLAG).apply {
                        color = Color.parseColor("#14261C")
                        textSize = 9.5f
                        textAlign = Paint.Align.CENTER
                        typeface = Typeface.DEFAULT_BOLD
                    }
                )

                canvas.drawRoundRect(cellRect, 8f, 8f, Paint(Paint.ANTI_ALIAS_FLAG).apply {
                    style = Paint.Style.STROKE
                    color = Color.parseColor("#D6C392")
                    strokeWidth = 1f
                })
            }

            // Footer signature
            canvas.drawText(
                "„Každý krok po značce je společná vzpomínka.“",
                pageWidth / 2f,
                748f,
                Paint(Paint.ANTI_ALIAS_FLAG).apply {
                    color = Color.parseColor("#1E6B34")
                    textSize = 13f
                    textAlign = Paint.Align.CENTER
                    typeface = Typeface.create(Typeface.SERIF, Typeface.ITALIC)
                }
            )
            canvas.drawText(
                "Vydáno na Silvestra 2027 • Radek & Lada • Rok na značkách",
                pageWidth / 2f,
                784f,
                Paint(Paint.ANTI_ALIAS_FLAG).apply {
                    color = Color.parseColor("#78716C")
                    textSize = 10f
                    textAlign = Paint.Align.CENTER
                    typeface = Typeface.MONOSPACE
                }
            )

            doc.finishPage(page)
            outputStream.use { doc.writeTo(it) }
            doc.close()
            true
        } catch (_: Exception) {
            false
        }
    }

    private fun centerCropSrcRect(srcW: Int, srcH: Int, dstW: Float, dstH: Float): Rect {
        val srcRatio = srcW.toFloat() / srcH.toFloat()
        val dstRatio = dstW / dstH
        return if (srcRatio > dstRatio) {
            val newW = (srcH * dstRatio).roundToInt()
            val left = (srcW - newW) / 2
            Rect(left, 0, left + newW, srcH)
        } else {
            val newH = (srcW / dstRatio).roundToInt()
            val top = (srcH - newH) / 2
            Rect(0, top, srcW, top + newH)
        }
    }

    private fun scaleBitmapIfNeeded(src: Bitmap, maxDim: Int): Bitmap {
        val w = src.width
        val h = src.height
        if (w <= maxDim && h <= maxDim) return src
        val ratio = if (w >= h) maxDim.toFloat() / w else maxDim.toFloat() / h
        val targetW = (w * ratio).roundToInt().coerceAtLeast(1)
        val targetH = (h * ratio).roundToInt().coerceAtLeast(1)
        return Bitmap.createScaledBitmap(src, targetW, targetH, true)
    }
}
