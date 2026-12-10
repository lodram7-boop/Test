package com.example.model

object RoutesCatalog {
    val routes: List<RouteSpec> = listOf(
        // 1. LEDEN
        RouteSpec(
            month = 1,
            monthName = "Leden",
            title = "Zimní hřeben Broumovských stěn",
            region = "Broumovsko • Královéhradecký kraj",
            areaName = "Broumovsko",
            acceptedGuesses = listOf("broumovsko", "broumovske steny", "broumovsko broumovske steny"),
            difficulty = 2,
            ktcColor = KtcColor.RED,
            distanceKm = 11.4,
            elevationM = 340,
            durationText = "3 h 45 min",
            gearHint = "Termoska s horkým čajem, návleky a nesmeky pro případ namrzlých skalních schodů.",
            description = "Novoroční vstup do roku 2027 mezi pískovcovými věžemi a tichými vyhlídkami. Broumovské stěny v lednu bývají ojíněné, klidné a za jasného dne nabídnou výhled až na zasněžené Krkonoše.",
            startInfo = "Parkoviště u chaty Hvězda nebo autobus Hlavňov – rozcestí.",
            foodTip = "Chata Hvězda přímo na hřebeni – poctivá kulajda a horký mošt u krbu.",
            mapyUrl = "https://mapy.cz/turisticka?x=16.2665&y=50.5698&z=13",
            mapyEmbedUrl = "https://www.openstreetmap.org/export/embed.html?bbox=16.225%2C50.545%2C16.310%2C50.590&layer=mapnik",
            offlineSeed = OfflineSeed(
                normalizedPoints = listOf(
                    0.08f to 0.84f, 0.24f to 0.62f, 0.39f to 0.55f,
                    0.55f to 0.44f, 0.68f to 0.35f, 0.82f to 0.28f, 0.92f to 0.22f
                ),
                profileMeters = listOf(470, 585, 671, 645, 704, 620, 520)
            ),
            pois = listOf(
                RoutePoi("0,0 km", "Kaple a chata Hvězda", "Barokní kaple Panny Marie Sněžné a první pohled do Broumovské kotliny.", PoiType.START,
                    "Kapli Panny Marie Sněžné navrhl v roce 1733 slavný barokní architekt Kilián Ignác Dientzenhofer na půdorysu pěticípé hvězdy — původně měla sloužit i jako maják pro poutníky z celého kraje."),
                RoutePoi("2,6 km", "Skalní divadlo & Kovářova rokle", "Dramatický pohled do sevřené pískovcové rokle.", PoiType.PRIRODA,
                    "Kovářova rokle je hluboká až 60 metrů a její dno zůstává chladné i v parném létě — v zimě se tu proto drží unikátní ledové krápníky dlouho do jara."),
                RoutePoi("5,4 km", "Supí hnízdo (702 m)", "Ikonická skalní vyhlídka s výhledem na Krkonoše.", PoiType.VYHLIDKA,
                    "Na věž Supího hnízda vytesali místní kameníci 56 schodů už v 19. století pro první lázeňské hosty z nedalekých polských lázní Kudowa-Zdrój."),
                RoutePoi("8,3 km", "Kamenná brána", "Mohutný přírodní skalní oblouk zaklíněný mezi skalami.", PoiType.PAMATKA,
                    "Obří pískovcový blok tvořící strop Kamenné brány váží odhadem přes 30 tun a drží na svém místě jen díky dokonalému tření o boční stěny."),
                RoutePoi("11,4 km", "Návrat k chatě Hvězda", "Zasloužené zahřátí a první společný zápis do kroniky.", PoiType.CIL,
                    "Dřevěná turistická chata Hvězda byla postavena ve švýcarském alpském stylu v letech 1854–1856 ze smrkového dřeva bez jediného železného hřebíku v hlavní vazbě.")
            ),
            quiz = listOf(
                QuizQuestion(
                    question = "Jaký půdorys (tvar) má barokní kaple Panny Marie Sněžné na Hvězdě?",
                    placeholder = "Napište tvar (např. kruh, kříž, hvězda)...",
                    accepted = listOf("hvezda", "peticipa hvezda", "hvezdice", "pentagram", "tvar hvezdy"),
                    hint = "Podívejte se na střechu kaple hned na startu trasy."
                ),
                QuizQuestion(
                    question = "Jaká nadmořská výška je uvedena na turistickém rozcestníku na Supím hnízdě?",
                    placeholder = "Napište číslo v metrech...",
                    accepted = listOf("702", "702 m", "702m", "702 m n m"),
                    hint = "Najdete ji na kovové směrovce přímo na vyhlídce."
                )
            )
        ),

        // 2. ÚNOR
        RouteSpec(
            month = 2,
            monthName = "Únor",
            title = "Severní Jizerky: Z Hejnic na Ořešník a Krásnou Máří",
            region = "Jizerské hory • Liberecký kraj",
            areaName = "Jizerské hory",
            acceptedGuesses = listOf("jizerske hory", "jizerky"),
            difficulty = 3,
            ktcColor = KtcColor.RED,
            distanceKm = 15.8,
            elevationM = 643,
            durationText = "5 h 15 min",
            gearHint = "Nesmeky na zledovatělé schody na Ořešník, teplé rukavice, čepice a termoska s horkým čajem.",
            description = "Poctivý zimní okruh severním svahem Jizerských hor z Hejnic přes ikonickou skalní vyhlídku Ořešník, Krásnou Máří a Sedlo Holubníku až k Ptačím kupám a zpět kolem Černého potoka.",
            startInfo = "Parkoviště u koupaliště v Hejnicích (373 m n. m.) nebo vlakem do stanice Hejnice.",
            foodTip = "Restaurace Dělnický dům nebo cukrárna v Hejnicích po návratu z hřebene.",
            mapyUrl = "https://mapy.com/s/neceduvepo",
            mapyEmbedUrl = "https://www.openstreetmap.org/export/embed.html?bbox=15.175%2C50.841%2C15.225%2C50.878&layer=mapnik",
            offlineSeed = OfflineSeed(
                normalizedPoints = listOf(
                    0.11f to 0.08f, 0.12f to 0.33f, 0.17f to 0.49f, 0.27f to 0.54f,
                    0.31f to 0.68f, 0.30f to 0.82f, 0.39f to 0.86f, 0.67f to 0.94f,
                    0.92f to 0.92f, 0.86f to 0.71f, 0.91f to 0.62f, 0.77f to 0.51f,
                    0.85f to 0.44f, 0.70f to 0.34f, 0.53f to 0.17f, 0.11f to 0.08f
                ),
                profileMeters = listOf(373, 520, 795, 905, 940, 815, 593, 373)
            ),
            defaultVariantKey = "hike",
            variants = listOf(
                RouteVariant(
                    key = "hike",
                    label = "Pěší zimní výprava",
                    distanceKm = 15.8,
                    elevationM = 643,
                    durationText = "5 h 15 min",
                    description = "Poctivý zimní okruh severním svahem Jizerských hor z Hejnic přes ikonickou skalní vyhlídku Ořešník, Krásnou Máří a Sedlo Holubníku až k Ptačím kupám a zpět kolem Černého potoka.",
                    startInfo = "Parkoviště u koupaliště v Hejnicích (373 m n. m.) nebo vlakem do stanice Hejnice.",
                    foodTip = "Restaurace Dělnický dům nebo cukrárna v Hejnicích po návratu z hřebene.",
                    gearHint = "Nesmeky na zledovatělé schody na Ořešník, teplé rukavice, čepice a termoska s horkým čajem.",
                    mapyUrl = "https://mapy.com/s/neceduvepo",
                    pois = listOf(
                        RoutePoi("0,0 km", "Hejnice (Parkoviště koupaliště, 373 m)", "Start zimního výstupu z podhůří severních Jizerek.", PoiType.START,
                            "Poutní bazilika v Hejnicích vznikla podle pověsti poté, co se tu v 13. století chudému síťaři zázračně uzdravila nemocná žena a dítě pod starou lípou."),
                        RoutePoi("3,4 km", "Vyhlídka Ořešník (800 m)", "Ikonická žulová věž s křížem a výhledem hluboko do údolí Smědé.", PoiType.VYHLIDKA,
                            "První dřevěný kříž vztyčili na špičce Ořešníku františkánští mniši z hejnického kláštera už v roce 1813 — schody do žuly vytesali až členové horského spolku o 85 let později."),
                        RoutePoi("6,2 km", "Krásná Máří (905 m)", "Skalní vyhlídka nad divokým údolím Velkého Štolpichu.", PoiType.VYHLIDKA,
                            "Skála dostala jméno podle obrazu Panny Marie (Schöne Marie), který tu na strom pověsil lesník jako poděkování za záchranu života při zimní vánici."),
                        RoutePoi("8,0 km", "Sedlo Holubníku (940 m)", "Nejvyšší bod dnešní zimní trasy na hřebeni Jizerek.", PoiType.PRIRODA,
                            "Jizerské hory tvoří jeden z největších žulových masivů ve střední Evropě — hornina je stará přes 320 milionů let a vznikla hluboko pod zemským povrchem."),
                        RoutePoi("10,6 km", "Ptačí kupy (1013 m – odbočka)", "Žulové skalní útvary v zimní námraze.", PoiType.PAMATKA,
                            "Ptačí kupy jsou jednou z mála tisícovek severního hřebene Jizerek a díky mrazovému zvětrávání tu žula vytváří charakteristické skalní mísy zvané obří hrnce."),
                        RoutePoi("15,8 km", "Návrat do Hejnic", "Sestup kolem Černého potoka zpět k parkovišti.", PoiType.CIL,
                            "Černý potok má svou tmavou barvu díky rašeliništím na hřebenech Jizerských hor, odkud sbírá huminové kyseliny.")
                    )
                ),
                RouteVariant(
                    key = "skis",
                    label = "Běžkařská trasa",
                    distanceKm = 16.0,
                    elevationM = 380,
                    durationText = "2 h 30 min – 3 h 30 min na běžkách",
                    description = "Běžkařská varianta po upravovaných stopách Jizerské magistrály (přesnou trasu doplníme podle sněhových podmínek!). Absolvováním odemknete odznak Koukalová by koukala.",
                    startInfo = "Nástupní místo na Jizerskou magistrálu (např. Smědava / Bedřichov / Jizerka – upřesníme).",
                    foodTip = "Horská chata na trase magistrály (Smědava / Jizerka / Šámalova chata).",
                    gearHint = "Běžky, hůlky, vosky podle aktuálního sněhu, náhradní teplé rukavice a termoska.",
                    mapyUrl = "https://mapy.cz/zimni?x=15.2750&y=50.8350&z=13",
                    offlineSeed = OfflineSeed(
                        normalizedPoints = listOf(
                            0.08f to 0.74f, 0.28f to 0.45f, 0.52f to 0.36f, 0.74f to 0.46f, 0.92f to 0.64f
                        ),
                        profileMeters = listOf(840, 910, 965, 990, 940, 880, 840)
                    ),
                    pois = listOf(
                        RoutePoi("0,0 km", "Start ve stopě Jizerské magistrály", "Upřesníme podle vybrané běžkařské trasy.", PoiType.START,
                            "Jizerská magistrála vznikla jako vzpomínka na Expedici Peru 1970 — každý rok se tu jezdí slavná Jizerská 50."),
                        RoutePoi("8,0 km", "Hřebenový okruh Jizerkami", "Jízda upravenou stopou v severní části Jizerských hor.", PoiType.PRIRODA,
                            "V zimě tu pravidelně leží o 1 až 2 metry více sněhu než dole v Liberci, protože severní svahy zachytávají vlhké větry."),
                        RoutePoi("16,0 km", "Cíl běžkařské trasy", "Splněním na běžkách získáte odznak Koukalová by koukala!", PoiType.CIL,
                            "Běh na lyžích spálí až 700 kcal za hodinu, takže horský borůvkový knedlík v cíli je zcela bez výčitek!")
                    )
                )
            ),
            pois = listOf(
                RoutePoi("0,0 km", "Hejnice (Parkoviště koupaliště, 373 m)", "Start zimního výstupu z podhůří severních Jizerek.", PoiType.START,
                    "Poutní bazilika v Hejnicích vznikla podle pověsti poté, co se tu v 13. století chudému síťaři zázračně uzdravila nemocná žena a dítě pod starou lípou."),
                RoutePoi("3,4 km", "Vyhlídka Ořešník (800 m)", "Ikonická žulová věž s křížem a výhledem hluboko do údolí Smědé.", PoiType.VYHLIDKA,
                    "První dřevěný kříž vztyčili na špičce Ořešníku františkánští mniši z hejnického kláštera už v roce 1813 — schody do žuly vytesali až členové horského spolku o 85 let později."),
                RoutePoi("6,2 km", "Krásná Máří (905 m)", "Skalní vyhlídka nad divokým údolím Velkého Štolpichu.", PoiType.VYHLIDKA,
                    "Skála dostala jméno podle obrazu Panny Marie (Schöne Marie), který tu na strom pověsil lesník jako poděkování za záchranu života při zimní vánici."),
                RoutePoi("8,0 km", "Sedlo Holubníku (940 m)", "Nejvyšší bod dnešní zimní trasy na hřebeni Jizerek.", PoiType.PRIRODA,
                    "Jizerské hory tvoří jeden z největších žulových masivů ve střední Evropě — hornina je stará přes 320 milionů let a vznikla hluboko pod zemským povrchem."),
                RoutePoi("10,6 km", "Ptačí kupy (1013 m – odbočka)", "Žulové skalní útvary v zimní námraze.", PoiType.PAMATKA,
                    "Ptačí kupy jsou jednou z mála tisícovek severního hřebene Jizerek a díky mrazovému zvětrávání tu žula vytváří charakteristické skalní mísy zvané obří hrnce."),
                RoutePoi("15,8 km", "Návrat do Hejnic", "Sestup kolem Černého potoka zpět k parkovišti.", PoiType.CIL,
                    "Černý potok má svou tmavou barvu díky rašeliništím na hřebenech Jizerských hor, odkud sbírá huminové kyseliny.")
            ),
            quiz = listOf(
                QuizQuestion(
                    question = "Co přesně stojí na nejvyšší žulové věži vyhlídky Ořešník (800 m)?",
                    placeholder = "Napište dominantu na vrcholu skály...",
                    accepted = listOf("kriz", "dreveny kriz", "krizek", "velky kriz"),
                    hint = "Už zdola z údolí Hejnic je tento symbol na skále dobře vidět."
                ),
                QuizQuestion(
                    question = "Jak se jmenuje poutní chrám (bazilika) dole v Hejnicích, kolem kterého trasa vede?",
                    placeholder = "Bazilika Navštívení...",
                    accepted = listOf("panny marie", "navstiveni panny marie", "bazilika navstiveni panny marie"),
                    hint = "Dominanta města Hejnice hned u řeky Smědé."
                )
            )
        ),

        // 3. BŘEZEN
        RouteSpec(
            month = 3,
            monthName = "Březen",
            title = "Jarní hřebenovka Pálavy",
            region = "Pálava • Jižní Morava",
            areaName = "Pálava",
            acceptedGuesses = listOf("palava", "pavlovske vrchy"),
            difficulty = 2,
            ktcColor = KtcColor.RED,
            distanceKm = 12.8,
            elevationM = 410,
            durationText = "3 h 50 min",
            gearHint = "Větrovka na hřeben a foťák – na svazích už začínají kvést první kosatce a koniklece.",
            description = "Přechod bílých vápencových skal nad Novými Mlýny z Dolních Věstonic přes Děvičky, Děvín a Sirotčí hrádek až nad střechy Mikulova.",
            startInfo = "Autobus Dolní Věstonice (návrat busem z Mikulova).",
            foodTip = "Café Fara v Klentnici – legendární káva a domácí koláče přesně v půlce.",
            mapyUrl = "https://mapy.cz/turisticka?x=16.6458&y=48.8695&z=13",
            mapyEmbedUrl = "https://www.openstreetmap.org/export/embed.html?bbox=16.600%2C48.805%2C16.690%2C48.895&layer=mapnik",
            offlineSeed = OfflineSeed(
                normalizedPoints = listOf(
                    0.10f to 0.22f, 0.30f to 0.44f, 0.48f to 0.56f, 0.65f to 0.66f, 0.76f to 0.74f, 0.91f to 0.85f
                ),
                profileMeters = listOf(185, 428, 550, 440, 460, 320, 245)
            ),
            pois = listOf(
                RoutePoi("0,0 km", "Dolní Věstonice", "Start mezi vinicemi pod severním svahem Pálavy.", PoiType.START,
                    "Věstonická venuše stará 29 000 let je nejstarší známou keramickou soškou na světě — rentgen v ní odhalil otisk prstu pravěkého dítěte."),
                RoutePoi("2,9 km", "Zřícenina Děvičky", "Gotická strážní pevnost s výhledem na hladinu Nových Mlýnů.", PoiType.PAMATKA,
                    "Hrad Děvičky nebyl nikdy dobyt přímým útokem — vypálili ho až Švédové na konci třicetileté války v roce 1645, když už byl téměř bez posádky."),
                RoutePoi("5,2 km", "Děvín (550 m)", "Nejvyšší vrchol Pavlovských vrchů nad Soutěskou.", PoiType.VYHLIDKA,
                    "Bílé vápence Děvína vznikly na dně druhohorního moře před 150 miliony let — dodnes se v nich dají najít zkamenělí amoniti a mořští ježci."),
                RoutePoi("8,6 km", "Sirotčí hrádek & Klentnice", "Romantická zřícenina na dvou skalách a pauza na kávu.", PoiType.OBCERSTVENI,
                    "Hrádek založil ve 13. století rod Wehingenů (německy Waisenstein = Sirotčí kámen) a obě skalní věže kdysi spojoval dřevěný padací most."),
                RoutePoi("12,8 km", "Svatý kopeček nad Mikulovem", "Výhled na mikulovský zámek a vinohrady.", PoiType.CIL,
                    "Svatý kopeček je jednou z nejstarších poutních křížových cest v českých zemích — kardinál František z Ditrichštejna ji nechal vybudovat už v roce 1622.")
            ),
            quiz = listOf(
                QuizQuestion(
                    question = "Jak se jmenují tři výrazné vápencové skalní věže pod hradem Děvičky?",
                    placeholder = "Tři...",
                    accepted = listOf("tri panny", "3 panny", "panny"),
                    hint = "Podle pověsti jde o zkamenělé dcery hradního pána."
                ),
                QuizQuestion(
                    question = "Na kolika vápencových skalních bradlech stojí zřícenina Sirotčího hrádku?",
                    placeholder = "Napište číslo...",
                    accepted = listOf("2", "dva", "dvou", "na dvou"),
                    hint = "Mezi oběma skalami bývala dříve lávka."
                )
            )
        ),

        // 4. DUBEN
        RouteSpec(
            month = 4,
            monthName = "Duben",
            title = "Polské pohraničí: Vyberte si svůj unikátní cíl",
            region = "Dolní Slezsko & Kladsko • Polsko (za hranicemi Broumovska)",
            areaName = "Polské pohraničí",
            acceptedGuesses = listOf("polsko", "kladsko", "sovi hory", "zloty stok", "rudawy janowickie", "srebrna gora", "polske pohranici"),
            isChoiceDestination = true,
            defaultVariantKey = "osowka",
            difficulty = 2,
            ktcColor = KtcColor.BLUE,
            distanceKm = 10.0,
            elevationM = 320,
            durationText = "Celodenní výprava podle výběru",
            gearHint = "Občanský průkaz nebo pas, polské zloté (nebo kartu), baterku do podzemí a pevnou obuv.",
            description = "Tentokrát nemusíte jít předem danou trasu — vyberte si ze 4 unikátních míst hned za hranicemi v Polsku podle toho, kde jste ještě nebyli! U každého cíle najdete popis i přesný bod na mapě.",
            startInfo = "Doprava autem nebo vlakem přes pohraničí Broumovska / Náchodska (cílový bod na mapě dle výběru).",
            foodTip = "Tradiční polský żurek, pierogi nebo pstruh v některé z místních horských hospůdek.",
            mapyUrl = "https://mapy.cz/turisticka?x=16.4239&y=50.6695&z=14",
            mapyEmbedUrl = "https://www.openstreetmap.org/export/embed.html?bbox=16.405%2C50.658%2C16.442%2C50.680&layer=mapnik",
            offlineSeed = OfflineSeed(
                normalizedPoints = listOf(
                    0.12f to 0.80f, 0.36f to 0.36f, 0.62f to 0.58f, 0.88f to 0.25f
                ),
                profileMeters = listOf(480, 560, 620, 590, 510)
            ),
            variants = listOf(
                RouteVariant(
                    key = "osowka",
                    label = "1. Osówka & Książ",
                    title = "Podzemní město Osówka & Zámek Książ (Soví hory)",
                    region = "Soví hory (Góry Sowie) • Polsko",
                    distanceKm = 10.0,
                    elevationM = 320,
                    durationText = "3–4 h prohlídka + procházka",
                    description = "Tajný nacistický podzemní komplex Projekt Riese vyražený hluboko v žulovém masivu Sovích hor — obří podzemní sály, zatopené štoly, kterými se pluje na loďkách, i tajemné betonové stavby v lese („Kasyno“, „Siłownia“). Jen kousek odtud navíc stojí pohádkový zámek Książ na skalním ostrohu nad kaňonem řeky Pełcznice.",
                    startInfo = "Bod na mapě: Podziemne Miasto Osówka (Sierpnica / Głuszyca) – parkoviště přímo u vstupu do podzemí.",
                    foodTip = "Stylová restaurace přímo u vstupu do komplexu Osówka nebo kavárna na zámku Książ.",
                    gearHint = "Teplá mikina do podzemí (stálá teplota kolem 6–8 °C), pevná obuv a průkaz totožnosti.",
                    mapyUrl = "https://mapy.cz/turisticka?x=16.4239&y=50.6695&z=15",
                    mapyEmbedUrl = "https://www.openstreetmap.org/export/embed.html?bbox=16.405%2C50.658%2C16.442%2C50.680&layer=mapnik",
                    pois = listOf(
                        RoutePoi("Bod 1", "Podzemní město Osówka (Projekt Riese)", "Prohlídka podzemních chodeb a zatopených štol v nitru Sovích hor.", PoiType.PAMATKA,
                            "Osówka je nejrozsáhlejším zpřístupněným komplexem tajného projektu Riese — její skutečný účel nebyl nikdy stoprocentně odtajněn."),
                        RoutePoi("Bod 2", "Povrchové objekty Siłownia a Kasyno", "Tajemné nedokončené železobetonové stavby ukryté v bukovém lese.", PoiType.PRIRODA,
                            "Betonový monolit „Siłownia“ má stropy silné přes 2 metry a dodnes z něj trčí trubky připravené pro neznámou technologii."),
                        RoutePoi("Bod 3", "Zámek Książ (volitelný přejezd)", "Třetí největší zámek v Polsku tyčící se nad divokým kaňonem.", PoiType.VYHLIDKA,
                            "Přímo pod zámkem Książ vyrazili vězni za 2. světové války další dva kilometry chodeb, které dnes využívají geofyzici.")
                    )
                ),
                RouteVariant(
                    key = "zlotystok",
                    label = "2. Złoty Stok",
                    title = "Zlatý důl v Złotym Stoku & Středověký skanzen",
                    region = "Rychlebské hory • Polsko (u Javorníku)",
                    distanceKm = 9.5,
                    elevationM = 290,
                    durationText = "3–4 h prohlídka + vyhlídka",
                    description = "Nejstarší zlatý důl v Polsku hned za hranicemi od Javorníku. Čeká vás jízda podzemním důlním vláčkem, jediný podzemní vodopád v Polsku (8 m vysoký, nasvícený hluboko pod zemí), plavba lodičkou zatopenou štolou a venkovní středověká hornická osada s obřím šlapacím kolem a katovnou.",
                    startInfo = "Bod na mapě: Kopalnia Złota w Złotym Stoku (ul. Złota 7) – velké parkoviště u areálu.",
                    foodTip = "Restaurace Kuźnia přímo u zlatého dolu nebo pstruží farma v okolí.",
                    gearHint = "Teplejší vrstva do podzemních štol (cca 7 °C) a pohodlné boty.",
                    mapyUrl = "https://mapy.cz/turisticka?x=16.8758&y=50.4368&z=15",
                    mapyEmbedUrl = "https://www.openstreetmap.org/export/embed.html?bbox=16.858%2C50.425%2C16.892%2C50.448&layer=mapnik",
                    pois = listOf(
                        RoutePoi("Bod 1", "Kopalnia Złota (Zlatý důl)", "Podzemní štoly, důlní vláček a 8metrový podzemní vodopád.", PoiType.PAMATKA,
                            "Za 1 000 let těžby se v Złotym Stoku vytěžilo přibližně 16 tun čistého zlata — podle legendy se část pokladu stále skrývá v zasypané Černé štole."),
                        RoutePoi("Bod 2", "Středověká hornická osada", "Interaktivní skanzen středověké techniky, šlapací jeřáb a ražba mince.", PoiType.VYHLIDKA,
                            "Všechny stroje v osadě jsou postavené v měřítku 1:1 podle dobových nákresů z 16. století a jsou plně funkční."),
                        RoutePoi("Bod 3", "Rozhledna Jawornik Wielki", "Krátký výšlap na hřeben Rychlebských hor s výhledem do Kladska.", PoiType.PRIRODA,
                            "Přímo přes hřeben Rychlebských hor vede česko-polská státní hranice — z věže dohlédnete až na Jeseníky.")
                    )
                ),
                RouteVariant(
                    key = "jeziorka",
                    label = "3. Barevná jezírka",
                    title = "Barevná jezírka (Kolorowe Jeziorka) v Rudawach Janowických",
                    region = "Rudawy Janowickie • Polsko",
                    distanceKm = 11.0,
                    elevationM = 380,
                    durationText = "3 h 30 min okruh kolem jezírek",
                    description = "Čtyři jezírka v bývalých německých pyritových dolech na úpatí Wielke Kopy — každé má úplně jinou, až neskutečnou barvu podle minerálů v podloží (Žluté, Purpurové, Azurové a Zelené). V dubnu po jarním tání jsou nejplnější a nejkrásněji vybarvená!",
                    startInfo = "Bod na mapě: Kolorowe Jeziorka – Wieściszowice (parkoviště u vstupu k Purpurovému jezírku).",
                    foodTip = "Občerstvení u parkoviště ve Wieściszowicích nebo horská chata Szwajcarka pod Sokolími skalami.",
                    gearHint = "Foťák s polarizačním filtrem nebo dobrým foťákem v mobilu a turistické boty.",
                    mapyUrl = "https://mapy.cz/turisticka?x=15.9735&y=50.8245&z=15",
                    mapyEmbedUrl = "https://www.openstreetmap.org/export/embed.html?bbox=15.955%2C50.812%2C15.992%2C50.836&layer=mapnik",
                    pois = listOf(
                        RoutePoi("Bod 1", "Purpurové jezírko (Purpurowe Jeziorko)", "Dramatická rudohnědá hladina obklopená skalními stěnami bývalého lomu.", PoiType.PRIRODA,
                            "Voda v Purpurovém jezírku je slabým roztokem kyseliny sírové a sloučenin železa — proto v ní nežijí žádné ryby ani vodní rostliny."),
                        RoutePoi("Bod 2", "Azurové jezírko (Błękitne Jeziorko)", "Sytě tyrkysová voda zbarvená sloučeninami mědi.", PoiType.VYHLIDKA,
                            "Azurové jezírko leží o 75 výškových metrů výše než Purpurové a jeho barva se mění podle úhlu slunečních paprsků."),
                        RoutePoi("Bod 3", "Zelené jezírko & Wielka Kopa", "Nejvyšší jezírko pod vrcholem s výhledem na Krkonoše.", PoiType.PAMATKA,
                            "Těžba pyritu pro výrobu kyseliny sírové tu skončila až po první světové válce a příroda si lomy proměnila v jeden ze sedmi divů Polska.")
                    )
                ),
                RouteVariant(
                    key = "srebrnagora",
                    label = "4. Srebrna Góra",
                    title = "Podzemní horská pevnost Srebrna Góra",
                    region = "Soví / Bardské hory • Polsko",
                    distanceKm = 10.5,
                    elevationM = 340,
                    durationText = "3–4 h prohlídka + hřeben",
                    description = "Největší horská pevnost v Evropě postavená přímo na hřebenech hor z cihel a kamene, obehnaná hlubokými příkopy, kasematami a bastiony. Čeká vás prohlídka podzemních chodeb s průvodcem v historické pruské uniformě, výstřely z děl i procházka po viaduktech bývalé ozubnicové železnice.",
                    startInfo = "Bod na mapě: Twierdza Srebrna Góra (ul. Kręta 4) – parkoviště v sedle pod pevností.",
                    foodTip = "Horská hospůdka v městečku Srebrna Góra nebo občerstvení přímo na nádvoří pevnosti.",
                    gearHint = "Větrovka na hradby (parádní kruhový rozhled na Krkonoše i Kralický Sněžník) a teplejší vrstva do kasemat.",
                    mapyUrl = "https://mapy.cz/turisticka?x=16.6435&y=50.5752&z=15",
                    mapyEmbedUrl = "https://www.openstreetmap.org/export/embed.html?bbox=16.625%2C50.564%2C16.662%2C50.586&layer=mapnik",
                    pois = listOf(
                        RoutePoi("Bod 1", "Donjon – hlavní pevnost Srebrna Góra", "Monumentální cihlová pevnost s kasematami a dělostřeleckými baštami.", PoiType.PAMATKA,
                            "Pevnost nechal postavit pruský král Fridrich II. Veliký jako obranu proti Rakousku — její stěny jsou místy silné až 12 metrů a nikdy nebyla dobyta."),
                        RoutePoi("Bod 2", "Vyhlídková koruna hradeb", "Výhled na Soví hory, Kladskou kotlinu i Kralický Sněžník.", PoiType.VYHLIDKA,
                            "Pevnost byla soběstačná pro 3 750 vojáků na několik měsíců obležení — pod zemí měla vlastní pekárny, pivovar i 84 metrů hlubokou studnu."),
                        RoutePoi("Bod 3", "Viadukty ozubnicové železnice", "Vysoké cihlové železniční mosty v lesích pod pevností.", PoiType.PRIRODA,
                            "Zdejší Sovíhorská dráha byla jedinou ozubnicovou železnicí v celém Prusku — vlaky tu musely překonávat stoupání až 60 promile.")
                    )
                )
            ),
            pois = listOf(
                RoutePoi("Bod 1", "Podzemní město Osówka", "Tajný podzemní komplex Projekt Riese v Sovích horách.", PoiType.PAMATKA,
                    "Osówka je nejrozsáhlejším zpřístupněným komplexem tajného projektu Riese — její skutečný účel nebyl nikdy stoprocentně odtajněn."),
                RoutePoi("Bod 2", "Zlatý důl Złoty Stok", "Podzemní vláček, vodopád a hornický skanzen.", PoiType.PAMATKA,
                    "Za 1 000 let těžby se v Złotym Stoku vytěžilo přibližně 16 tun čistého zlata."),
                RoutePoi("Bod 3", "Barevná jezírka (Kolorowe Jeziorka)", "Čtyři pestrobarevná jezírka v Rudawach Janowických.", PoiType.PRIRODA,
                    "Barvu jednotlivých jezírek způsobují různé minerály v bývalých pyritových dolech."),
                RoutePoi("Bod 4", "Horská pevnost Srebrna Góra", "Největší horská pevnost v Evropě.", PoiType.VYHLIDKA,
                    "Stěny hlavní pevnosti Donjon dosahují tloušťky až 12 metrů.")
            ),
            quiz = listOf(
                QuizQuestion(
                    question = "Který ze 4 polských cílů jste nakonec navštívili (Osówka / Złoty Stok / Jezírka / Srebrna Góra)?",
                    placeholder = "Napište název místa...",
                    accepted = listOf("osowka", "zloty stok", "jezirka", "kolorowe jeziorka", "barevna jezirka", "srebrna gora", "ksiaz"),
                    hint = "Stačí název místa, které jste si vybrali."
                ),
                QuizQuestion(
                    question = "Jaká je v Polsku měna, kterou jste platili nebo viděli na cedulích?",
                    placeholder = "Napište název měny...",
                    accepted = listOf("zloty", "zlote", "pln", "polsky zloty", "zlotych"),
                    hint = "Zkratka PLN."
                )
            )
        ),

        // 5. KVĚTEN
        RouteSpec(
            month = 5,
            monthName = "Květen",
            title = "Jizerkami na kole: Okruh kolem Černé Nisy a Kristiánova",
            region = "Jizerské hory • Liberecký kraj",
            areaName = "Jizerské hory",
            acceptedGuesses = listOf("jizerske hory", "jizerky"),
            difficulty = 3,
            ktcColor = KtcColor.BLUE,
            distanceKm = 31.6,
            elevationM = 643,
            durationText = "2 h 45 min – 3 h 30 min na kole",
            gearHint = "Horské nebo trekové kolo, helma, větrovka na sjezdy a náhradní duše – na hřebenech Jizerek bývá i v květnu svěže.",
            description = "Jarní cyklistický okruh srdcem Jizerských hor z Hrabětic přes Josefův Důl a Bedřichov až k malebné přehradě Černá Nisa a historické sklářské osadě Kristiánov.",
            startInfo = "Parkoviště Hrabětice – Kaplička (nebo příjezd na kole z Jablonce nad Nisou / Bedřichova).",
            foodTip = "Šámalova chata na Nové Louce nebo hospůdka v Bedřichově / Hraběticích.",
            mapyUrl = "https://mapy.com/s/fobebepoko",
            mapyEmbedUrl = "https://www.openstreetmap.org/export/embed.html?bbox=15.069%2C50.769%2C15.217%2C50.828&layer=mapnik",
            offlineSeed = OfflineSeed(
                normalizedPoints = listOf(
                    0.94f to 0.92f, 0.85f to 0.88f, 0.81f to 0.73f, 0.83f to 0.57f,
                    0.76f to 0.42f, 0.62f to 0.21f, 0.45f to 0.08f, 0.31f to 0.14f,
                    0.15f to 0.32f, 0.06f to 0.48f, 0.11f to 0.58f, 0.20f to 0.90f,
                    0.32f to 0.74f, 0.48f to 0.62f, 0.63f to 0.59f, 0.82f to 0.67f,
                    0.94f to 0.92f
                ),
                profileMeters = listOf(746, 815, 760, 799, 675, 420, 535, 690, 855, 746)
            ),
            pois = listOf(
                RoutePoi("0,0 km", "Hrabětice (Kaplička)", "Start cyklo okruhu v nadmořské výšce 746 m.", PoiType.START,
                    "Hrabětice založil v roce 1702 hrabě Jan Václav z Gallasu jako dřevařskou osadu pro zásobování okolních skláren dřevem."),
                RoutePoi("4,8 km", "Josefův Důl & Bedřichov", "Přejezd přes známá jizerskohorská střediska směrem na západ.", PoiType.PRIRODA,
                    "Josefův Důl byl v 19. století centrem výroby bižuterie a mačkaných skleněných perel, které se vyvážely do celého světa."),
                RoutePoi("13,2 km", "Přehrada Černá Nisa & Rudolfov", "Nejvyšší přehrada v Česku ukrytá uprostřed hlubokých smrkových lesů.", PoiType.VYHLIDKA,
                    "Hráz přehrady Černá Nisa leží v nadmořské výšce 777 m, což z ní dělá nejvýše položenou přehradní nádrž v České republice."),
                RoutePoi("22,5 km", "Kristiánov (Liščí bouda)", "Památník sklářství na horské louce s muzeem v Liščí boudě.", PoiType.PAMATKA,
                    "V 18. století tu stála slavná lesní sklářská huť, škola i panský dům — dnes z celé osady zbyla jen bývalá hospoda Liščí bouda a malý lesní hřbitov."),
                RoutePoi("31,6 km", "Návrat do Hrabětic", "Závěrečný výjezd zpět do cíle květnového cyklo okruhu.", PoiType.CIL,
                    "Na Nové Louce po cestě stojí Šámalova chata — původně sklářský zámeček, který si v roce 1929 oblíbil kancléř prezidenta Masaryka Přemysl Šámal.")
            ),
            quiz = listOf(
                QuizQuestion(
                    question = "Jak se jmenuje roubená chalupa v Kristiánově, ve které sídlí sklářské muzeum?",
                    placeholder = "Název boudy...",
                    accepted = listOf("lisci bouda", "lisci", "v lisci boude"),
                    hint = "Stojí uprostřed horské louky v Kristiánově."
                ),
                QuizQuestion(
                    question = "Jak se jmenuje nejvyšší přehrada v Česku, kolem které trasa vede?",
                    placeholder = "Název přehrady...",
                    accepted = listOf("cerna nisa", "prehrada cerna nisa", "bedrichov"),
                    hint = "Leží v nadmořské výšce 777 m."
                )
            )
        ),

        // 6. ČERVEN
        RouteSpec(
            month = 6,
            monthName = "Červen",
            title = "Vodácká plavba po Labi: Ze Dvora Králové do Kuksu",
            region = "Podkrkonoší • Královéhradecký kraj",
            areaName = "Podkrkonoší",
            acceptedGuesses = listOf("podkrkonosi", "dvur kralove", "kuks", "labe", "kralovedvorsko"),
            difficulty = 2,
            ktcColor = KtcColor.BLUE,
            distanceKm = 10.6,
            elevationM = 25,
            durationText = "2 h 40 min na vodě",
            gearHint = "Plavky, boty do vody, vodotěsný vak (barely), opalovací krém, pokrývka hlavy a náhradní suché tričko.",
            description = "Letní vodácká výprava po klidném toku Labe ze Dvora Králové nad Labem přes Žireč a Stanovice až k baroknímu hospitalu Kuks (a Brodku). Čeká vás pohodové pádlování malebným údolím podkrkonošské řeky.",
            startInfo = "Start: Dvůr Králové nad Labem (nástup na Labe u jezu / loděnice). Cíl: Kuks / Brod (návrat vlakem do Dvora Králové).",
            foodTip = "Občerstvení v Kuksu pod hospitalem nebo stylová hospůdka přímo u řeky v cíli.",
            mapyUrl = "https://mapy.com/s/pelejanuce",
            mapyEmbedUrl = "https://www.openstreetmap.org/export/embed.html?bbox=15.805%2C50.385%2C15.915%2C50.435&layer=mapnik",
            offlineSeed = OfflineSeed(
                normalizedPoints = listOf(
                    0.10f to 0.28f, 0.28f to 0.40f, 0.42f to 0.56f, 0.64f to 0.65f, 0.78f to 0.76f, 0.90f to 0.85f
                ),
                profileMeters = listOf(288, 282, 276, 271, 267, 264, 261)
            ),
            pois = listOf(
                RoutePoi("0,0 km", "Dvůr Králové nad Labem", "Nalodění na Labe a začátek červnové vodácké výpravy.", PoiType.START,
                    "Právě ve Dvoře Králové nad Labem „objevil“ v roce 1817 Václav Hanka v kostelní věži slavný Rukopis královédvorský."),
                RoutePoi("3,4 km", "Žireč & Žirečský Mlýn", "Plavba kolem barokního areálu v Žirči a klidnými říčními meandry.", PoiType.PRIRODA,
                    "V barokním areálu v Žirči sídlili jezuité a dnes tu najdete unikátní bylinkovou zahradu i muzeum historických jízdních kol."),
                RoutePoi("6,2 km", "Stanovice", "Poklidný úsek řeky Labe mezi loukami a stromy.", PoiType.PRIRODA,
                    "Tento úsek Labe pod přehradou Les Království má díky regulaci stálý průtok i v suchém létě a čistou podhorskou vodu."),
                RoutePoi("8,3 km", "Hospital Kuks", "Pohled z hladiny Labe na monumentální barokní hospital a Braunovy sochy.", PoiType.PAMATKA,
                    "Na protějším břehu než hospital stály dříve velkolepé lázně hraběte Šporka — při lázeňských slavnostech tu prý místo vody teklo z kašen víno."),
                RoutePoi("10,6 km", "Cíl plavby (Kuks / Brod)", "Vylodění, osušení a oslava splněného vodáckého měsíce.", PoiType.CIL,
                    "Schodiště v Kuksu kdysi sloužilo jako kaskáda, po které stékala léčivá pramenitá voda přímo do údolí Labe.")
            ),
            quiz = listOf(
                QuizQuestion(
                    question = "Kdo je autorem slavných barokních soch Ctností a Neřestí v Kuksu?",
                    placeholder = "Příjmení sochaře...",
                    accepted = listOf("braun", "matyas bernard braun", "m b braun"),
                    hint = "Jeho jméno nese i známý přírodní betlém v okolí."
                ),
                QuizQuestion(
                    question = "Na kterém břehu Labe (levém nebo pravém po proudu) stojí hospital Kuks?",
                    placeholder = "Levém / pravém...",
                    accepted = listOf("levem", "na levem", "levy"),
                    hint = "Vzpomeňte si při pohledu z lodě po proudu řeky."
                )
            )
        ),

        // 7. ČERVENEC
        RouteSpec(
            month = 7,
            monthName = "Červenec",
            title = "Tour de Moravský kras",
            region = "Moravský kras • Jihomoravský kraj",
            areaName = "Moravský kras",
            acceptedGuesses = listOf("moravsky kras"),
            difficulty = 4,
            ktcColor = KtcColor.RED,
            distanceKm = 37.5,
            elevationM = 1003,
            durationText = "10 h 30 min (nebo 2 dny s přespáním)",
            overnightOption = true,
            gearHint = "Alespoň 2,5 litru vody, čelovka, powerbanka a volitelně spacák + karimatka.",
            description = "Velký přechod srdcem Moravského krasu z Bukoviny přes Ochozskou jeskyni a údolí Říčky, Býčí skálu a Josefovské údolí, Nový hrad u Adamova, Punkevní žleby a Macochu až do Sloupu.",
            startInfo = "Start: Bukovina (autobus z Brna / Jedovnic). Cíl: Sloup (autobus do Blanska nebo Boskovic).",
            foodTip = "Občerstvení v Josefovském údolí (Huť Františka), Chata Macocha nebo restaurace ve Sloupu.",
            mapyUrl = "https://mapy.com/s/kogukokamu",
            mapyEmbedUrl = "https://www.openstreetmap.org/export/embed.html?bbox=16.6651%2C49.2883%2C16.7509%2C49.4147&layer=mapnik",
            offlineSeed = OfflineSeed(
                normalizedPoints = listOf(
                    0.85f to 0.92f, 0.79f to 0.94f, 0.69f to 0.95f, 0.52f to 0.94f,
                    0.37f to 0.90f, 0.25f to 0.84f, 0.32f to 0.75f, 0.52f to 0.61f,
                    0.72f to 0.59f, 0.90f to 0.46f, 0.75f to 0.38f, 0.59f to 0.43f,
                    0.73f to 0.35f, 0.80f to 0.19f, 0.79f to 0.08f
                ),
                profileMeters = listOf(411, 491, 312, 466, 402, 488, 474)
            ),
            defaultVariantKey = "hike",
            variants = listOf(
                RouteVariant(
                    key = "hike",
                    label = "Pěší trasa (37,5 km)",
                    distanceKm = 37.5,
                    elevationM = 1003,
                    durationText = "10 h 30 min (nebo 2 dny s přespáním)",
                    description = "Velký pěší přechod srdcem Moravského krasu z Bukoviny přes Ochozskou jeskyni a údolí Říčky, Býčí skálu a Josefovské údolí, Nový hrad u Adamova, Punkevní žleby a Macochu až do Sloupu.",
                    startInfo = "Start: Bukovina (autobus z Brna / Jedovnic). Cíl: Sloup (autobus do Blanska nebo Boskovic).",
                    foodTip = "Občerstvení v Josefovském údolí (Huť Františka), Chata Macocha nebo restaurace ve Sloupu.",
                    gearHint = "Alespoň 2,5 litru vody, čelovka, powerbanka a volitelně spacák + karimatka.",
                    mapyUrl = "https://mapy.com/s/kogukokamu",
                    pois = listOf(
                        RoutePoi("0,0 km", "Bukovina (nad Mariánským údolím)", "Start dálkové trasy na náhorní plošině krasu.", PoiType.START,
                            "Celý Moravský kras tvoří pruh devonských vápenců široký jen 3 až 5 kilometrů, ve kterém je registrováno přes 1 100 jeskyní."),
                        RoutePoi("6,1 km", "Ochozská jeskyně & údolí Říčky", "Sestup k ponornému potoku Říčka a krasovým vyvěračkám.", PoiType.PRIRODA,
                            "Potok Říčka se v krasu opakovaně propadá pod zem a znovu vyvěrá — za velkých dešťů dokáže zaplavit i spodní patra Ochozské jeskyně."),
                        RoutePoi("12,0 km", "Býčí skála & Kostelík (Josefov)", "Slavná jeskynní svatyně a technická památka Huť Františka.", PoiType.PAMATKA,
                            "V Býčí skále objevil Jindřich Wankel v roce 1872 slavný halštatský pohřeb velmože se 40 obětovanými lidmi a bronzovou soškou býčka."),
                        RoutePoi("18,0 km", "Nový hrad u Adamova", "Výstup na lesní hrad nad údolím Svitavy.", PoiType.PAMATKA,
                            "Nový hrad leží v meandru řeky Svitavy na úzkém ostrohu a zachoval si i mohutné předsunuté opevnění proti dělostřelbě z 15. století."),
                        RoutePoi("24,0 km", "Propast Macocha & Pustý žleb", "Průchod hlubokým kaňonem kolem vývěru Punkvy a vyhlídek.", PoiType.VYHLIDKA,
                            "Macocha je hluboká 138,5 metru a vznikla zřícením stropu obří podzemní jeskyně — dnem dodnes protéká ponorná říčka Punkva."),
                        RoutePoi("37,5 km", "Sloup (Sloupsko-šošůvské jeskyně)", "Cíl u ikonické skalní stěny Hřebenáč.", PoiType.CIL,
                            "Skalní věž Hřebenáč před vchodem do jeskyní dostala jméno podle svého tvaru připomínajícího kohoutí hřeben.")
                    )
                ),
                RouteVariant(
                    key = "bike",
                    label = "Cyklo trasa (41,7 km)",
                    distanceKm = 41.7,
                    elevationM = 823,
                    durationText = "3 h 30 min – 5 h 00 min na kole",
                    description = "Cyklistická varianta z Mariánského údolí / Bukoviny přes krasové lesní cesty a údolí až do Sloupu (41,7 km, ↑ 823 m).",
                    startInfo = "Start: oblast Mariánského údolí / Bukovina. Cíl: Sloup v Moravském krasu.",
                    foodTip = "Občerstvení v Josefovském údolí, okolí Jedovnic / Rudice nebo ve Sloupu.",
                    gearHint = "Horské nebo gravel kolo v dobrém stavu, helma, náhradní duše, pumpička a dostatek tekutin.",
                    mapyUrl = "https://mapy.com/s/hafuzuzoku",
                    offlineSeed = OfflineSeed(
                        normalizedPoints = listOf(
                            0.85f to 0.92f, 0.77f to 0.91f, 0.59f to 0.87f, 0.42f to 0.79f,
                            0.27f to 0.85f, 0.08f to 0.87f, 0.06f to 0.76f, 0.13f to 0.70f,
                            0.31f to 0.75f, 0.12f to 0.52f, 0.38f to 0.45f, 0.66f to 0.41f,
                            0.83f to 0.35f, 0.94f to 0.25f, 0.79f to 0.08f
                        ),
                        profileMeters = listOf(411, 342, 251, 433, 314, 422, 474)
                    ),
                    pois = listOf(
                        RoutePoi("0,0 km", "Start (oblast Bukoviny / Mariánského údolí)", "Zahájení cyklo okruhu Moravským krasem.", PoiType.START,
                            "Celý Moravský kras tvoří pruh devonských vápenců široký jen 3 až 5 kilometrů."),
                        RoutePoi("10,4 km", "Lesní úseky a údolí krasu", "Sjezd a přejezd mezi krasovými hřebeny.", PoiType.PRIRODA,
                            "V krasových žlebech se drží chladný vzduch (teplotní inverze), takže tu rostou horské rostliny vedle teplomilných druhů na stráních."),
                        RoutePoi("20,8 km", "Střední část trasy krasem", "Plynulé cyklotrasy a lesní cesty.", PoiType.VYHLIDKA,
                            "V okolí Rudice a Jedovnic se už od pravěku těžila kvalitní železná ruda."),
                        RoutePoi("31,2 km", "Přiblížení k horní části krasu", "Závěrečná stoupání směrem na sever krasu.", PoiType.PAMATKA,
                            "Sloupsko-šošůvské jeskyně jsou nejdelším zpřístupněným jeskynním systémem v České republice."),
                        RoutePoi("41,7 km", "Sloup", "Cíl cyklo trasy v Moravském krasu.", PoiType.CIL,
                            "Skalní věž Hřebenáč před vchodem do jeskyní dostala jméno podle svého tvaru připomínajícího kohoutí hřeben.")
                    )
                )
            ),
            pois = listOf(
                RoutePoi("0,0 km", "Bukovina (nad Mariánským údolím)", "Start dálkové trasy na náhorní plošině krasu.", PoiType.START,
                    "Celý Moravský kras tvoří pruh devonských vápenců široký jen 3 až 5 kilometrů, ve kterém je registrováno přes 1 100 jeskyní."),
                RoutePoi("6,1 km", "Ochozská jeskyně & údolí Říčky", "Sestup k ponornému potoku Říčka a krasovým vyvěračkám.", PoiType.PRIRODA,
                    "Potok Říčka se v krasu opakovaně propadá pod zem a znovu vyvěrá — za velkých dešťů dokáže zaplavit i spodní patra Ochozské jeskyně."),
                RoutePoi("12,0 km", "Býčí skála & Kostelík (Josefov)", "Slavná jeskynní svatyně a technická památka Huť Františka.", PoiType.PAMATKA,
                    "V Býčí skále objevil Jindřich Wankel v roce 1872 slavný halštatský pohřeb velmože se 40 obětovanými lidmi a bronzovou soškou býčka."),
                RoutePoi("18,0 km", "Nový hrad u Adamova", "Výstup na lesní hrad nad údolím Svitavy.", PoiType.PAMATKA,
                    "Nový hrad leží v meandru řeky Svitavy na úzkém ostrohu a zachoval si i mohutné předsunuté opevnění proti dělostřelbě z 15. století."),
                RoutePoi("24,0 km", "Propast Macocha & Pustý žleb", "Průchod hlubokým kaňonem kolem vývěru Punkvy a vyhlídek.", PoiType.VYHLIDKA,
                    "Macocha je hluboká 138,5 metru a vznikla zřícením stropu obří podzemní jeskyně — dnem dodnes protéká ponorná říčka Punkva."),
                RoutePoi("37,5 km", "Sloup (Sloupsko-šošůvské jeskyně)", "Cíl u ikonické skalní stěny Hřebenáč.", PoiType.CIL,
                    "Skalní věž Hřebenáč před vchodem do jeskyní dostala jméno podle svého tvaru připomínajícího kohoutí hřeben.")
            ),
            quiz = listOf(
                QuizQuestion(
                    question = "Jak se jmenuje ikonická osamocená skalní věž přímo u vstupu do Sloupsko-šošůvských jeskyní?",
                    placeholder = "Název skály...",
                    accepted = listOf("hrebenac", "skala hrebenac"),
                    hint = "Tyčí se hned vedle vchodu do jeskyní ve Sloupu."
                ),
                QuizQuestion(
                    question = "Jak se jmenuje historická vysoká pec v Josefovském údolí?",
                    placeholder = "Huť...",
                    accepted = listOf("hut frantiska", "frantiska", "stara hut"),
                    hint = "Technická památka přímo u cesty Josefovským údolím."
                )
            )
        ),

        // 8. SRPEN
        RouteSpec(
            month = 8,
            monthName = "Srpen",
            title = "Beskydy z ptačí perspektivy: Tandem paragliding",
            region = "Beskydy • Moravskoslezský kraj",
            areaName = "Beskydy",
            acceptedGuesses = listOf("beskydy", "moravskoslezske beskydy", "beskydy moravskoslezske beskydy"),
            specialSurprise = "paragliding",
            difficulty = 5,
            ktcColor = KtcColor.RED,
            distanceKm = 16.5,
            elevationM = 760,
            durationText = "5 h 30 min + let na padáku",
            gearHint = "Pevná obuv s kotníkem, větrovka, brýle a dobrá nálada — čeká vás tandemový let na padáku!",
            description = "Speciální srpnové překvapení! Společně vyrazíte do Beskyd a kromě horské trasy vás čeká nezapomenutelný tandemový let na padáku.",
            startInfo = "Startoviště v Beskydech (dle aktuálního větru a domluvy s tandem pilotem).",
            foodTip = "Horská chata v Beskydech – oslavný oběd po přistání.",
            mapyUrl = "https://mapy.cz/turisticka?x=18.3500&y=49.5500&z=12",
            mapyEmbedUrl = "https://www.openstreetmap.org/export/embed.html?bbox=18.250%2C49.490%2C18.450%2C49.610&layer=mapnik",
            offlineSeed = OfflineSeed(
                normalizedPoints = listOf(
                    0.08f to 0.83f, 0.26f to 0.58f, 0.42f to 0.30f, 0.58f to 0.25f, 0.78f to 0.50f, 0.92f to 0.75f
                ),
                profileMeters = listOf(520, 740, 960, 1080, 940, 720, 540)
            ),
            pois = listOf(
                RoutePoi("0,0 km", "Nástupní bod v Beskydech", "Zahájení srpnové speciální výpravy.", PoiType.START,
                    "Moravskoslezské Beskydy jsou kolébkou českého paraglidingu — první lety na padákových kluzácích se tu uskutečnily už koncem 80. let."),
                RoutePoi("5,2 km", "Hřebenová vyhlídka", "Výhledy na beskydská údolí před letem.", PoiType.VYHLIDKA,
                    "Když se v létě ohřejí jižní svahy Beskyd, vznikají tu silné stoupavé termické proudy, na kterých krouží dravci i paraglidisté."),
                RoutePoi("9,8 km", "Let na padáku na tandemu", "Společný zážitek z oblohy nad Beskydami!", PoiType.VYHLIDKA,
                    "Tandemový padák má plochu kolem 40 m² a dokáže klouzat vzduchem rychlostí kolem 35–40 km/h v naprostém tichu bez motoru."),
                RoutePoi("16,5 km", "Slavnostní cíl v údolí", "Oslava srpnového překvapení.", PoiType.CIL,
                    "Beskydy jsou nejrozsáhlejší chráněnou krajinnou oblastí v České republice (1 160 km²) a dodnes tu volně žijí rys, vlk i medvěd.")
            ),
            quiz = listOf(
                QuizQuestion(
                    question = "Jakou barvu měl vrchlík vašeho tandemového padáku (stačí hlavní barva)?",
                    placeholder = "Napište barvu padáku...",
                    accepted = listOf("modra", "cervena", "zluta", "zelena", "oranzova", "bila", "cerna", "duha", "duhovy"),
                    hint = "Koukněte na vaše fotky z letu!"
                ),
                QuizQuestion(
                    question = "Jaký pocit jste měli těsně po rozběhu ze svahu do vzduchu?",
                    placeholder = "Krátce jedním slovem...",
                    accepted = listOf("euforie", "super", "parada", "uzasny", "bozi", "adrenalin", "nadhera", "skvely", "radost", "svoboda"),
                    hint = "Tady neexistuje špatná odpověď — napište váš dojem!"
                )
            )
        ),

        // 9. ZÁŘÍ
        RouteSpec(
            month = 9,
            monthName = "Září",
            title = "Cyklo výlet podél Tiché Orlice: Z Chocně do Ústí nad Orlicí",
            region = "Orlické podhůří • Pardubický kraj",
            areaName = "Orlické podhůří",
            acceptedGuesses = listOf("orlicke podhuri", "ticha orlice", "chocen", "usti nad orlici", "brandys nad orlici", "podorlicko"),
            difficulty = 2,
            ktcColor = KtcColor.BLUE,
            distanceKm = 28.8,
            elevationM = 295,
            durationText = "2 h 05 min – 2 h 45 min na kole",
            gearHint = "Kolo (trekové, horské nebo gravel), helma, náhradní duše, láhev s pitím a lehká větrovka.",
            description = "Babí léto v sedle kola z Chocně malebným údolím Tiché Orlice přes Brandýs nad Orlicí, dále přes Orlické Podhůří a Řetůvku až do Ústí nad Orlicí.",
            startInfo = "Start: Choceň (vlakové nádraží / centrum). Cíl: Ústí nad Orlicí (pohodlný návrat vlakem zpět do Chocně).",
            foodTip = "Občerstvení u řeky v Brandýse nad Orlicí nebo kavárna a restaurace v Ústí nad Orlicí.",
            mapyUrl = "https://mapy.com/s/ponozakege",
            mapyEmbedUrl = "https://www.openstreetmap.org/export/embed.html?bbox=16.215%2C49.945%2C16.405%2C50.015&layer=mapnik",
            offlineSeed = OfflineSeed(
                normalizedPoints = listOf(
                    0.08f to 0.28f, 0.27f to 0.26f, 0.43f to 0.35f, 0.60f to 0.78f, 0.76f to 0.70f, 0.90f to 0.54f
                ),
                profileMeters = listOf(290, 305, 325, 435, 480, 390, 340)
            ),
            pois = listOf(
                RoutePoi("0,0 km", "Choceň", "Start zářijové cyklojízdy podél Tiché Orlice.", PoiType.START,
                    "Údolím Tiché Orlice vede jedna z nejstarších a nejkrásnějších železničních tratí u nás — první vlak z Olomouce do Prahy tudy projel už v roce 1845."),
                RoutePoi("6,8 km", "Brandýs nad Orlicí", "Romantické údolí sevřené lesnatými stráněmi a labyrint J. A. Komenského.", PoiType.PAMATKA,
                    "V Brandýse nad Orlicí se skrýval Jan Amos Komenský před pronásledováním a právě tady v roce 1623 napsal svůj slavný Labyrint světa a ráj srdce."),
                RoutePoi("14,2 km", "Orlické Podhůří", "Výjezd z říčního údolí na vyhlídkové cesty nad řekou.", PoiType.VYHLIDKA,
                    "Obec Orlické Podhůří vznikla sloučením několika malých osad na hřebenech nad Tichou Orlicí a za jasného počasí odtud vidíte Orlické hory i Králický Sněžník."),
                RoutePoi("21,5 km", "Řetůvka & Řetová", "Pohodový přejezd zvlněnou krajinou Podorlicka.", PoiType.PRIRODA,
                    "V Řetové fungovaly už v 19. století vyhlášené přírodní lázně Mandl, kam jezdili na vodoléčbu i hosté z Prahy a Vídně."),
                RoutePoi("28,8 km", "Ústí nad Orlicí", "Cíl cyklistické trasy u soutoku Tiché Orlice a Třebovky.", PoiType.CIL,
                    "Nádražní budova v Ústí nad Orlicí stojí na ostrohu přímo mezi dvěma tratěmi a je jednou z nejcennějších technických památek české železnice.")
            ),
            quiz = listOf(
                QuizQuestion(
                    question = "Který slavný český myslitel a učitel národů pobýval v Brandýse nad Orlicí (má tu přírodní labyrint)?",
                    placeholder = "Příjmení myslitele...",
                    accepted = listOf("komensky", "jan amos komensky", "j a komensky"),
                    hint = "V Brandýse sepsal své slavné dílo Labyrint světa a ráj srdce."
                ),
                QuizQuestion(
                    question = "Jak se jmenuje řeka, která se v Ústí nad Orlicí vlévá do Tiché Orlice?",
                    placeholder = "Název říčky...",
                    accepted = listOf("trebovka"),
                    hint = "Teče od České Třebové."
                )
            )
        ),

        // 10. ŘÍJEN
        RouteSpec(
            month = 10,
            monthName = "Říjen",
            title = "Podzimní Beskydy: Pustevny a Radhošť",
            region = "Moravskoslezské Beskydy • Zlínský kraj",
            areaName = "Beskydy",
            acceptedGuesses = listOf("beskydy", "moravskoslezske beskydy", "pustevny", "radhost"),
            difficulty = 3,
            ktcColor = KtcColor.BLUE,
            distanceKm = 14.8,
            elevationM = 520,
            durationText = "4 h 30 min",
            gearHint = "Teplá mikina a termoska – říjnový vítr na hřebeni Radhoště umí pořádně provětrat.",
            description = "Zlaté bukové lesy, Jurkovičovy lidové stavby, žulová socha boha Radegasta a daleké výhledy na Malou Fatru s pravou valašskou atmosférou.",
            startInfo = "Trojanovice – Ráztoka (výšlap poctivě pěšky po modré, bez lanovky!).",
            foodTip = "Chata Libušín na Pustevnách – valašská kyselica a čerstvý hruškový frgál.",
            mapyUrl = "https://mapy.cz/turisticka?x=18.2340&y=49.4910&z=13",
            mapyEmbedUrl = "https://www.openstreetmap.org/export/embed.html?bbox=18.180%2C49.468%2C18.295%2C49.515&layer=mapnik",
            offlineSeed = OfflineSeed(
                normalizedPoints = listOf(
                    0.08f to 0.81f, 0.30f to 0.41f, 0.51f to 0.37f, 0.74f to 0.28f, 0.92f to 0.77f
                ),
                profileMeters = listOf(620, 1018, 1105, 1129, 980, 740, 620)
            ),
            pois = listOf(
                RoutePoi("0,0 km", "Trojanovice – Ráztoka", "Poctivý ranní výstup bukovým lesem na hřeben.", PoiType.START,
                    "Lanovka z Ráztoky na Pustevny byla otevřena v roce 1940 jako vůbec první sedačková lanovka v Evropě — vy ale jdete poctivě po svých!"),
                RoutePoi("4,3 km", "Pustevny (Libušín & Maměnka)", "Slavné barevné stavby architekta Dušana Jurkoviče.", PoiType.PAMATKA,
                    "Název Pustevny pochází od poustevníků, kteří v těchto horských lesích skutečně žili až do roku 1784."),
                RoutePoi("6,2 km", "Socha Radegasta", "Pohanský bůh slunce, hojnosti a pohostinnosti.", PoiType.PAMATKA,
                    "Originál sochy z umělého kamene z roku 1931 je dnes v radnici ve Frenštátě — na hřebeni stojí od roku 1998 jeho odolná žulová kopie."),
                RoutePoi("8,7 km", "Vrchol Radhošť (1129 m)", "Dřevěná kaple sv. Cyrila a Metoděje a výhled na Tatry.", PoiType.VYHLIDKA,
                    "Kaple na Radhošti je nejvýše položenou církevní stavbou v České republice a její dřevěný šindel chrání stavbu proti horským vichřicím."),
                RoutePoi("14,8 km", "Sestup přes Černou horu", "Klidný návrat podzimními lesy zpět do Ráztoky.", PoiType.CIL,
                    "Pod hřebenem Radhoště se nachází rozsáhlý systém pseudokrasových puklinových jeskyní — nejznámější z nich je Cyrilka.")
            ),
            quiz = listOf(
                QuizQuestion(
                    question = "Co přesně drží pohanský bůh Radegast v pravé ruce?",
                    placeholder = "Napište předmět...",
                    accepted = listOf("roh", "roh hojnosti"),
                    hint = "Symbol úrody a pohostinnosti."
                ),
                QuizQuestion(
                    question = "Jak se jmenují dvě slavné dřevěné chaty Dušana Jurkoviče na Pustevnách?",
                    placeholder = "Libušín a...",
                    accepted = listOf("libusin a mamenka", "mamenka", "libusin"),
                    hint = "Jedna nese jméno české kněžny, druhá je zdrobnělina slova máma."
                )
            )
        ),

        // 11. LISTOPAD
        RouteSpec(
            month = 11,
            monthName = "Listopad",
            title = "Podzimní okruh Českým rájem: Drábské světničky & Příhrazy",
            region = "Český ráj • Středočeský / Liberecký kraj",
            areaName = "Český ráj",
            acceptedGuesses = listOf("cesky raj", "drabske svetnicky", "prihrazy", "prihrazske skaly", "muzsky"),
            difficulty = 2,
            ktcColor = KtcColor.RED,
            distanceKm = 14.8,
            elevationM = 390,
            durationText = "5 h 15 min",
            gearHint = "Pevné nepromokavé boty na pískovcové schody, teplá bunda a termoska s horkým čajem.",
            description = "Listopadový okruh skalním městem Příhrazských skal z Olšiny přes Studený průchod, Drábské světničky, Klamornu, vyhlídky nad Branžeží a Skuhra kolem vrchu Mužský zpět.",
            startInfo = "Start i cíl: Olšina / Dneboh (parkoviště pod Drábsými světničkami).",
            foodTip = "Restaurace Na Krásné vyhlídce přímo na hřebeni nad Mužským nebo hospůdka v Příhrazech.",
            mapyUrl = "https://mapy.com/s/kavojozazu",
            mapyEmbedUrl = "https://www.openstreetmap.org/export/embed.html?bbox=15.015%2C50.495%2C15.085%2C50.540&layer=mapnik",
            offlineSeed = OfflineSeed(
                normalizedPoints = listOf(
                    0.23f to 0.19f, 0.24f to 0.42f, 0.30f to 0.72f, 0.45f to 0.79f,
                    0.77f to 0.64f, 0.64f to 0.37f, 0.42f to 0.35f, 0.23f to 0.19f
                ),
                profileMeters = listOf(255, 375, 395, 352, 389, 415, 255)
            ),
            pois = listOf(
                RoutePoi("0,0 km", "Olšina (pod Drábsými světničkami)", "Start okruhu na úpatí Příhrazských skal.", PoiType.START,
                    "Celé Příhrazské skály tvoří kvádrové pískovce usazené před 90 miliony let na dně křídového moře."),
                RoutePoi("1,8 km", "Drábské světničky & Studený průchod", "Skalní pevnost vytesaná v pískovcových blocích s výhledem na Pojizeří.", PoiType.PAMATKA,
                    "Skalní hrad tvoří 7 pískovcových bloků propojených můstky a obsahuje 18 do skály vytesaných světniček — v jedné z nich je dodnes vytesaný kamenný oltář."),
                RoutePoi("6,4 km", "Smrkovec & vyhlídky nad Branžeží", "Jižní okraj skalního masivu s výhledy na Český ráj.", PoiType.VYHLIDKA,
                    "Na nedalekém ostrohu Hrada se nacházelo jedno z největších pravěkých hradišť v Čechách už v mladší době kamenné."),
                RoutePoi("10,2 km", "Skuhra & Příhrazské skály", "Průchod tichými listopadovými roklemi a kolem skalních věží.", PoiType.PRIRODA,
                    "V skalních roklích Příhraz se v minulosti skrývali i členové Jednoty bratrské během pobělohorské protireformace."),
                RoutePoi("14,8 km", "Krásná vyhlídka & návrat do Olšiny", "Panoramatický závěr kolem vrchu Mužský (463 m) zpět na start.", PoiType.CIL,
                    "Vrch Mužský je sopečný čedičový suk, který prorazil pískovcovou tabuli — díky tvrdému čediči odolal erozi a zůstal jako dominanta kraje.")
            ),
            quiz = listOf(
                QuizQuestion(
                    question = "Jak se jmenuje úzká skalní soutěska, kterou se prochází u Drábských světniček?",
                    placeholder = "Název průchodu...",
                    accepted = listOf("studeny pruchod"),
                    hint = "I v létě je v ní příjemný chládek."
                ),
                QuizQuestion(
                    question = "Jak se jmenuje nejvyšší čedičový vrch nad Příhrazskými skalami (463 m)?",
                    placeholder = "Název vrchu...",
                    accepted = listOf("muzsky", "vrch muzsky"),
                    hint = "Stojí na něm kamenný památník z bitvy roku 1866."
                )
            )
        ),

        // 12. PROSINEC
        RouteSpec(
            month = 12,
            monthName = "Prosinec",
            title = "Adventní rozhledy Bílých Karpat",
            region = "Bílé Karpaty • Zlínský / Jihomoravský kraj",
            areaName = "Bílé Karpaty",
            acceptedGuesses = listOf("bile karpaty"),
            difficulty = 2,
            ktcColor = KtcColor.GREEN,
            distanceKm = 11.6,
            elevationM = 320,
            durationText = "3 h 35 min",
            gearHint = "Termoska se svařákem nebo punčem, krabička cukroví a teplé rukavice na oslavu 12. výletu!",
            description = "Slavnostní zakončení vašeho roku na značkách. Putování po zasněžených bělokarpatských loukách k vrcholu Velké Javořiny s výhledem na Moravu i Slovensko.",
            startInfo = "Obec Vápenky nebo Kamenná bouda (případně autobus z Velké nad Veličkou).",
            foodTip = "Holubyho chata přímo pod vrcholem Velké Javořiny – poctivá kapustnica a čaj.",
            mapyUrl = "https://mapy.cz/turisticka?x=17.6758&y=48.8576&z=13",
            mapyEmbedUrl = "https://www.openstreetmap.org/export/embed.html?bbox=17.630%2C48.835%2C17.720%2C48.885&layer=mapnik",
            offlineSeed = OfflineSeed(
                normalizedPoints = listOf(
                    0.09f to 0.78f, 0.28f to 0.56f, 0.49f to 0.27f, 0.75f to 0.49f, 0.92f to 0.74f
                ),
                profileMeters = listOf(540, 710, 915, 970, 920, 740, 540)
            ),
            pois = listOf(
                RoutePoi("0,0 km", "Vápenky", "Klidná kopaničářská osada pod hřebenem Bílých Karpat.", PoiType.START,
                    "Osada Vápenky získala jméno podle vápenných pecí, ve kterých se tu v minulosti pálilo vápno z místních bělokarpatských hornin."),
                RoutePoi("3,6 km", "Kamenná bouda", "Lesní rozcestí a vstup do starého karpatského pralesa.", PoiType.PRIRODA,
                    "Národní přírodní rezervace Javořina chrání původní karpatský bukový prales, kde některé stromy dosahují stáří přes 250 let."),
                RoutePoi("6,1 km", "Velká Javořina (970 m)", "Nejvyšší vrchol Bílých Karpat na hranici Česka a Slovenska.", PoiType.VYHLIDKA,
                    "Od roku 1845 se na vrcholu Velké Javořiny každoročně konají Slavnosti bratrství Čechů a Slováků — tradici založili štúrovci."),
                RoutePoi("6,8 km", "Holubyho chata", "Slavnostní adventní přípitek a oběd na hřebeni.", PoiType.OBCERSTVENI,
                    "Chata byla postavena v roce 1924 a nese jméno slovenského botanika, etnografa a kněze Jozefa Ľudovíta Holubyho, který zdejší květenu zkoumal."),
                RoutePoi("11,6 km", "Návrat do Vápenek – Finále 2027!", "Dokončení 12. trasy a čekání na silvestrovský diplom.", PoiType.CIL,
                    "Bělokarpatské orchidejové louky drží světový rekord v druhové pestrosti — na jediném metru čtverečním tu roste až 70 druhů rostlin!")
            ),
            quiz = listOf(
                QuizQuestion(
                    question = "Jak se jmenuje slavný památník bratrství na vrcholu Velké Javořiny (Tady bratři...)?",
                    placeholder = "Doplňte název...",
                    accepted = listOf("tady bratri vzdy se potkavaji", "bratri", "pamatnik cesko slovenske vzajemnosti"),
                    hint = "Stojí přímo na česko-slovenské hranici u vysílače."
                ),
                QuizQuestion(
                    question = "Jak se jmenuje horská chata stojící těsně pod vrcholem na slovenské straně?",
                    placeholder = "Název chaty...",
                    accepted = listOf("holubyho chata", "holubyho"),
                    hint = "Nese jméno botanika a spisovatele Jozefa Ľudovíta Holubyho."
                )
            )
        )
    )

    fun byMonth(month: Int): RouteSpec? = routes.firstOrNull { it.month == month }

    fun activeView(base: RouteSpec, selectedVariantKey: String?): ActiveRouteView {
        if (base.variants.isEmpty()) {
            return ActiveRouteView(
                base = base,
                activeVariantKey = null,
                title = base.title,
                region = base.region,
                distanceKm = base.distanceKm,
                elevationM = base.elevationM,
                durationText = base.durationText,
                gearHint = base.gearHint,
                description = base.description,
                startInfo = base.startInfo,
                foodTip = base.foodTip,
                mapyUrl = base.mapyUrl,
                mapyEmbedUrl = base.mapyEmbedUrl,
                offlineSeed = base.offlineSeed,
                pois = base.pois
            )
        }
        val chosenKey = selectedVariantKey ?: base.defaultVariantKey ?: base.variants.first().key
        val variant = base.variants.firstOrNull { it.key == chosenKey } ?: base.variants.first()
        return ActiveRouteView(
            base = base,
            activeVariantKey = variant.key,
            title = variant.title ?: base.title,
            region = variant.region ?: base.region,
            distanceKm = variant.distanceKm,
            elevationM = variant.elevationM,
            durationText = variant.durationText,
            gearHint = variant.gearHint,
            description = variant.description,
            startInfo = variant.startInfo,
            foodTip = variant.foodTip,
            mapyUrl = variant.mapyUrl,
            mapyEmbedUrl = variant.mapyEmbedUrl ?: base.mapyEmbedUrl,
            offlineSeed = variant.offlineSeed ?: base.offlineSeed,
            pois = variant.pois
        )
    }
}
