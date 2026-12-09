package com.example.data

import com.example.model.ChapterInfo
import com.example.model.DialogueTurn
import com.example.model.GrammarNote
import com.example.model.SentenceItem
import com.example.model.VocabItem

object CurriculumBankPart2 {

    val chapters9To15: List<ChapterInfo> = listOf(
        ChapterInfo(
            id = 9,
            worldId = 3,
            orderInWorld = 3,
            titleFa = "برنامه‌ریزی، ایمیل‌ها و قرارهای ملاقات",
            titleDa = "Planlægning, e-mails og møder",
            subtitleFa = "نوشتن ایمیل حرفه‌ای، هماهنگی جلسات و تقویم کاری",
            subtitleDa = "Skriv gode e-mails, book møder og styr kalenderen",
            grammarNotes = listOf(
                GrammarNote(
                    titleFa = "شروع و پایان ایمیل‌های دانمارکی",
                    titleDa = "Start og slut i danske e-mails",
                    bodyFa = "در دانمارک ایمیل‌ها معمولاً با «Hej [نام]» یا «Kære [نام]» شروع و با «Med venlig hilsen» (با احترام) یا «Venlig hilsen» پایان می‌یابند.",
                    bodyDa = "En dansk e-mail starter typisk med «Hej» eller «Kære» og slutter med «Med venlig hilsen».",
                    exampleDa = "Med venlig hilsen, Sara",
                    exampleFa = "با احترام، سارا"
                ),
                GrammarNote(
                    titleFa = "پیشنهاد زمان قرار ملاقات",
                    titleDa = "At foreslå et tidspunkt",
                    bodyFa = "برای هماهنگ کردن جلسه بگویید «Passer det dig på tirsdag?» (آیا سه‌شنبه برایت مناسب است؟) یا «Skal vi mødes klokken ti?».",
                    bodyDa = "Brug «Passer det dig...?» når du vil finde et godt mødetidspunkt.",
                    exampleDa = "Passer det dig i morgen formiddag?",
                    exampleFa = "آیا فردا پیش‌ازظهر برایت مناسب است؟"
                ),
                GrammarNote(
                    titleFa = "ضمایر ملکی: min، din، vores",
                    titleDa = "Ejestedord: min, din, vores",
                    bodyFa = "برای کلمات en از min/din و برای کلمات et از mit/dit و برای جمع از mine/dine استفاده می‌شود: min kalender (تقویم من)، mit møde (جلسه من).",
                    bodyDa = "min kalender (en-ord), mit møde (et-ord), mine planer (flertal).",
                    exampleDa = "Jeg tjekker min kalender nu.",
                    exampleFa = "الان تقویمم را چک می‌کنم."
                )
            ),
            vocabulary = listOf(
                VocabItem("c9_v1", 9, "Møde", "مُذِه", "جلسه / ملاقات", "📅"),
                VocabItem("c9_v2", 9, "Kalender", "کالِندِر", "تقویم", "🗓️"),
                VocabItem("c9_v3", 9, "Aftale", "آوتالِه", "قرار / توافق", "🤝"),
                VocabItem("c9_v4", 9, "Besked", "بِسکِذ", "پیام", "💬"),
                VocabItem("c9_v5", 9, "E-mail", "ای‌مِیل", "ایمیل", "📧"),
                VocabItem("c9_v6", 9, "Venlig hilsen", "وِنلی هیلسِن", "با احترام", "✉️"),
                VocabItem("c9_v7", 9, "Kære", "کِرِه", "عزیز / گرامی", "💌"),
                VocabItem("c9_v8", 9, "Tidspunkt", "تیذسپونکت", "زمان دقیق", "⏱️"),
                VocabItem("c9_v9", 9, "Deadline", "دِدلاین", "مهلت تحویل", "⏳"),
                VocabItem("c9_v10", 9, "Plan", "پلَن", "برنامه", "🗺️"),
                VocabItem("c9_v11", 9, "At sende", "اَت سِنِه", "ارسال کردن", "📤"),
                VocabItem("c9_v12", 9, "At bekræfte", "اَت بِکرِفتِه", "تایید کردن", "☑️"),
                VocabItem("c9_v13", 9, "At aflyse", "اَت آولوسِه", "لغو کردن", "🚫"),
                VocabItem("c9_v14", 9, "På tid", "پُ تیذ", "به‌موقع / سر وقت", "🎯")
            ),
            sentences = listOf(
                SentenceItem("c9_s1", 9, "Vi har et møde klokken ti", "ما ساعت ده یک جلسه داریم", listOf("Vi", "har", "et", "møde", "klokken", "ti"), listOf("ما", "ساعت", "ده", "یک", "جلسه", "داریم"), "møde", listOf("besked", "kære", "plan"), "وی هار اِت مُذِه کلُکِن تی"),
                SentenceItem("c9_s2", 9, "Jeg sender dig en e-mail i dag", "امروز برایت یک ایمیل می‌فرستم", listOf("Jeg", "sender", "dig", "en", "e-mail", "i", "dag"), listOf("امروز", "برایت", "یک", "ایمیل", "می‌فرستم"), "sender", listOf("aflyser", "møde", "kære"), "یای سِنِر دای اِن ای‌مِیل ای دَ"),
                SentenceItem("c9_s3", 9, "Passer dette tidspunkt for dig?", "آیا این زمان برای تو مناسب است؟", listOf("Passer", "dette", "tidspunkt", "for", "dig?"), listOf("آیا", "این", "زمان", "برای", "تو", "مناسب", "است؟"), "tidspunkt", listOf("kalender", "besked", "hilsen"), "پَسِر دِتِه تیذسپونکت فُر دای؟"),
                SentenceItem("c9_s4", 9, "Jeg må desværre aflyse aftalen", "متاسفانه باید قرار را لغو کنم", listOf("Jeg", "må", "desværre", "aflyse", "aftalen"), listOf("متاسفانه", "باید", "قرار", "را", "لغو", "کنم"), "aflyse", listOf("sende", "bekræfte", "plan"), "یای مُ دِسوِرِه آولوسِه آوتالِن"),
                SentenceItem("c9_s5", 9, "Kan du bekræfte vores møde?", "می‌توانی جلسه ما را تایید کنی؟", listOf("Kan", "du", "bekræfte", "vores", "møde?"), listOf("می‌توانی", "جلسه", "ما", "را", "تایید", "کنی؟"), "bekræfte", listOf("aflyse", "kære", "tidspunkt"), "کَن دو بِکرِفتِه وُرِس مُذِه؟"),
                SentenceItem("c9_s6", 9, "Jeg tjekker min kalender nu", "الان تقویمم را بررسی می‌کنم", listOf("Jeg", "tjekker", "min", "kalender", "nu"), listOf("الان", "تقویمم", "را", "بررسی", "می‌کنم"), "kalender", listOf("hilsen", "besked", "aftale"), "یای چِکِر مین کالِندِر نو"),
                SentenceItem("c9_s7", 9, "Tak for din hurtige besked", "ممنون بابت پیام سریعت", listOf("Tak", "for", "din", "hurtige", "besked"), listOf("ممنون", "بابت", "پیام", "سریعت"), "besked", listOf("kalender", "møde", "plan"), "تاک فُر دین هورتیگِه بِسکِذ"),
                SentenceItem("c9_s8", 9, "Vi er altid klar på tid", "ما همیشه سر وقت آماده هستیم", listOf("Vi", "er", "altid", "klar", "på", "tid"), listOf("ما", "همیشه", "سر", "وقت", "آماده", "هستیم"), "tid", listOf("kære", "e-mail", "aftale"), "وی اِر اَلتیذ کلار پُ تیذ")
            ),
            dialogue = listOf(
                DialogueTurn("Freja", "فریا", "👩🏼", "Hej! Passer det dig at holde møde på onsdag klokken ti?", "سلام! آیا چهارشنبه ساعت ده برای جلسه مناسبه؟", "های! پَسِر دِ دای اَت هُلِه مُذِه پُ اُنسدَ کلُکِن تی؟"),
                DialogueTurn("Mads", "مدس", "👨🏼", "Jeg tjekker min kalender... Ja, det passer perfekt!", "تقویمم رو چک می‌کنم... بله، کاملاً مناسبه!", "یای چِکِر مین کالِندِر... یا، دِ پَسِر پِرفِکت!"),
                DialogueTurn("Freja", "فریا", "👩🏼", "Super! Jeg sender en bekræftelse på e-mail nu.", "عالیه! الان تاییدیه رو با ایمیل می‌فرستم.", "سوپِر! یای سِنِر اِن بِکرِفتِلسِه پُ ای‌مِیل نو.")
            )
        ),

        // ==================== WORLD 4: دنیای جامعه و زندگی ====================
        ChapterInfo(
            id = 10,
            worldId = 4,
            orderInWorld = 1,
            titleFa = "خانه، اجاره مسکن و وسایل منزل",
            titleDa = "Bolig, leje og møbler",
            subtitleFa = "پیدا کردن آپارتمان، قرارداد اجاره و اتاق‌های خانه",
            subtitleDa = "Find en lejlighed, lejekontrakt og indretning",
            grammarNotes = listOf(
                GrammarNote(
                    titleFa = "اجاره مسکن در دانمارک",
                    titleDa = "At leje en bolig i Danmark",
                    bodyFa = "هنگام اجاره خانه در دانمارک با دو واژه مهم روبه‌رو می‌شوید: «husleje» (اجاره ماهانه) و «depositum» (ودیعه). قرارداد اجاره «lejekontrakt» نام دارد.",
                    bodyDa = "Når du lejer en lejlighed, skal du kende ordene husleje, depositum og lejekontrakt.",
                    exampleDa = "Huslejen inkluderer varme og vand.",
                    exampleFa = "اجاره شامل گرمایش و آب است."
                ),
                GrammarNote(
                    titleFa = "حروف اضافه مکان: i، på، ved",
                    titleDa = "Forholdsord for sted: i, på, ved",
                    bodyFa = "برای داخل فضاهای بسته از «i» (i køkkenet = در آشپزخانه)، برای سطوح از «på» (på bordet = روی میز) و برای کنار چیزی از «ved» استفاده می‌شود.",
                    bodyDa = "Brug «i» om rum (i stuen), «på» om flader (på gulvet) og «ved» om nærhed.",
                    exampleDa = "Lampen står på bordet i stuen.",
                    exampleFa = "چراغ روی میز در اتاق نشیمن است."
                ),
                GrammarNote(
                    titleFa = "«Der er» (وجود دارد)",
                    titleDa = "«Der er» til beskrivelser",
                    bodyFa = "برای توصیف امکانات خانه از «Der er...» (وجود دارد) استفاده کنید: Der er en stor altan (یک بالکن بزرگ دارد).",
                    bodyDa = "Brug «Der er» når du beskriver boligen: «Der er to værelser».",
                    exampleDa = "Der er et lyst køkken i lejligheden.",
                    exampleFa = "در آپارتمان یک آشپزخانه نورگیر وجود دارد."
                )
            ),
            vocabulary = listOf(
                VocabItem("c10_v1", 10, "Lejlighed", "لایلهیذ", "آپارتمان", "🏢"),
                VocabItem("c10_v2", 10, "Hus", "هوس", "خانه ویلایی", "🏡"),
                VocabItem("c10_v3", 10, "Værelse", "وِرِلسِه", "اتاق", "🚪"),
                VocabItem("c10_v4", 10, "Køkken", "کوکِن", "آشپزخانه", "🍳"),
                VocabItem("c10_v5", 10, "Stue", "ستوئِه", "اتاق نشیمن", "🛋️"),
                VocabItem("c10_v6", 10, "Badeværelse", "بَذِهوِرِلسِه", "حمام و دستشویی", "🚿"),
                VocabItem("c10_v7", 10, "Husleje", "هوس‌لایِه", "اجاره ماهانه", "💵"),
                VocabItem("c10_v8", 10, "Lejekontrakt", "لایِه‌کُنتراکت", "قرارداد اجاره", "📑"),
                VocabItem("c10_v9", 10, "Nøgle", "نُیلِه", "کلید", "🔑"),
                VocabItem("c10_v10", 10, "Altan", "اَلتان", "بالکن", "🪴"),
                VocabItem("c10_v11", 10, "Seng", "سِنگ", "تخت‌خواب", "🛏️"),
                VocabItem("c10_v12", 10, "Lampe", "لَمپِه", "چراغ / آباژور", "💡"),
                VocabItem("c10_v13", 10, "Nabo", "نابو", "همسایه", "👋"),
                VocabItem("c10_v14", 10, "Varme", "وارمِه", "گرمایش / شوفاژ", "🌡️")
            ),
            sentences = listOf(
                SentenceItem("c10_s1", 10, "Jeg leder efter en lejlighed", "من دنبال یک آپارتمان می‌گردم", listOf("Jeg", "leder", "efter", "en", "lejlighed"), listOf("من", "دنبال", "یک", "آپارتمان", "می‌گردم"), "lejlighed", listOf("nøgle", "seng", "nabo"), "یای لِذِر اِفتِر اِن لایلهیذ"),
                SentenceItem("c10_s2", 10, "Hvor høj er huslejen?", "اجاره ماهانه چقدر است؟", listOf("Hvor", "høj", "er", "huslejen?"), listOf("اجاره", "ماهانه", "چقدر", "است؟"), "huslejen?", listOf("lampen?", "sengen?", "naboen?"), "وُر هُی اِر هوس‌لایِن؟"),
                SentenceItem("c10_s3", 10, "Lejligheden har to værelser", "این آپارتمان دو اتاق دارد", listOf("Lejligheden", "har", "to", "værelser"), listOf("این", "آپارتمان", "دو", "اتاق", "دارد"), "værelser", listOf("nøgler", "naboer", "varme"), "لایلهیذِن هار تو وِرِلسِر"),
                SentenceItem("c10_s4", 10, "Køkkenet er lyst og moderne", "آشپزخانه نورگیر و مدرن است", listOf("Køkkenet", "er", "lyst", "og", "moderne"), listOf("آشپزخانه", "نورگیر", "و", "مدرن", "است"), "Køkkenet", listOf("Nøglen", "Huslejen", "Naboen"), "کوکِنِذ اِر لوست اُ مُدِرنِه"),
                SentenceItem("c10_s5", 10, "Her er nøglen til din nye bolig", "بفرمایید این کلید خانه جدیدت است", listOf("Her", "er", "nøglen", "til", "din", "nye", "bolig"), listOf("بفرمایید", "این", "کلید", "خانه", "جدیدت", "است"), "nøglen", listOf("sengen", "stuen", "varmen"), "هِر اِر نُیلِن تِل دین نوئِه بولی"),
                SentenceItem("c10_s6", 10, "Vi har en hyggelig altan", "ما یک بالکن دنج داریم", listOf("Vi", "har", "en", "hyggelig", "altan"), listOf("ما", "یک", "بالکن", "دنج", "داریم"), "altan", listOf("lejekontrakt", "husleje", "varme"), "وی هار اِن هوگِلی اَلتان"),
                SentenceItem("c10_s7", 10, "Vores naboer er meget rolige", "همسایه‌های ما خیلی آرام هستند", listOf("Vores", "naboer", "er", "meget", "rolige"), listOf("همسایه‌های", "ما", "خیلی", "آرام", "هستند"), "naboer", listOf("lamper", "nøgler", "senge"), "وُرِس نابوئِر اِر مایِذ رولیِه"),
                SentenceItem("c10_s8", 10, "Jeg læser lejekontrakten grundigt", "من قرارداد اجاره را با دقت می‌خوانم", listOf("Jeg", "læser", "lejekontrakten", "grundigt"), listOf("من", "قرارداد", "اجاره", "را", "با", "دقت", "می‌خوانم"), "lejekontrakten", listOf("altanen", "sengen", "lampen"), "یای لِسِر لایِه‌کُنتراکتِن گروندیت")
            ),
            dialogue = listOf(
                DialogueTurn("Kasper", "کاسپر", "👨🏻", "Velkommen til fremvisningen! Her er stuen og altanen.", "به بازدید خانه خوش آمدی! اینجا اتاق نشیمن و بالکنه.", "وِل کُمِن! هِر اِر ستوئِن اُ اَلتانِن."),
                DialogueTurn("Hugo", "هیوگو", "🦢", "Hvor er her lyst! Er varme inkluderet i huslejen?", "چقدر اینجا نورگیره! آیا گرمایش جزو اجاره هست؟", "وُر اِر هِر لوست! اِر وارمِه اینکلودِرِذ ای هوس‌لایِن؟"),
                DialogueTurn("Kasper", "کاسپر", "👨🏻", "Ja, både vand og varme er med i lejekontrakten.", "بله، هم آب و هم گرمایش در قرارداد هست.", "یا، بُذِه وَن اُ وارمِه اِر مِذ ای لایِه‌کُنتراکتِن.")
            )
        ),

        ChapterInfo(
            id = 11,
            worldId = 4,
            orderInWorld = 2,
            titleFa = "سلامت، پزشک، داروخانه و اورژانس",
            titleDa = "Sundhed, læge, apotek og nødsituation",
            subtitleFa = "بیان علائم، وقت پزشک خانواده و خرید دارو",
            subtitleDa = "Beskriv symptomer, bestil tid hos lægen og besøg apoteket",
            grammarNotes = listOf(
                GrammarNote(
                    titleFa = "بیان درد با «Jeg har ondt i...»",
                    titleDa = "At sige hvor det gør ondt",
                    bodyFa = "برای گفتن اینکه کجای بدنتان درد می‌کند، از ساختار «Jeg har ondt i...» استفاده کنید: Jeg har ondt i hovedet (سردرد دارم)، Jeg har ondt i halsen (گلودرد دارم).",
                    bodyDa = "Sig «Jeg har ondt i...» efterfulgt af kropsdelen i bestemt form: hovedet, maven, halsen.",
                    exampleDa = "Jeg har ondt i hovedet og feber.",
                    exampleFa = "سردرد و تب دارم."
                ),
                GrammarNote(
                    titleFa = "سیستم سلامت دانمارک و کارت زرد",
                    titleDa = "Det gule sundhedskort",
                    bodyFa = "در دانمارک هر شهروند یک کارت سلامت زرد (sundhedskort) و یک پزشک خانواده (egen læge) دارد. شماره اورژانس ۱۱۲ است.",
                    bodyDa = "Med det gule sundhedskort kan du gå gratis til din egen læge. Ring 112 ved akut nødsituation.",
                    exampleDa = "Jeg vil gerne bestille en tid hos lægen.",
                    exampleFa = "می‌خواهم وقت پزشک بگیرم."
                ),
                GrammarNote(
                    titleFa = "درخواست کمک فوری",
                    titleDa = "Akut hjælp",
                    bodyFa = "در شرایط اضطراری جملات کوتاه و واضح بهترین‌اند: «Hjælp!» (کمک!)، «Ring efter en ambulance!» (به آمبولانس زنگ بزنید!).",
                    bodyDa = "I en nødsituation sig tydeligt: «Jeg har brug for hjælp!».",
                    exampleDa = "Hvor ligger det nærmeste apotek?",
                    exampleFa = "نزدیک‌ترین داروخانه کجاست؟"
                )
            ),
            vocabulary = listOf(
                VocabItem("c11_v1", 11, "Sundhedskort", "سونهِذسکُرت", "کارت سلامت زرد", "💛"),
                VocabItem("c11_v2", 11, "Apotek", "آپوتِک", "داروخانه", "💊"),
                VocabItem("c11_v3", 11, "Hospital", "هُسپیتال", "بیمارستان", "🏥"),
                VocabItem("c11_v4", 11, "Medicin", "مِدیسین", "دارو", "🧴"),
                VocabItem("c11_v5", 11, "Recept", "رِسِپت", "نسخه پزشک", "📋"),
                VocabItem("c11_v6", 11, "Feber", "فِبِر", "تب", "🤒"),
                VocabItem("c11_v7", 11, "Hovedpine", "هوئِذپینِه", "سردرد", "🤕"),
                VocabItem("c11_v8", 11, "Forkølelse", "فُرکولِلسِه", "سرماخوردگی", "🤧"),
                VocabItem("c11_v9", 11, "Hals", "هَلس", "گلو", "🧣"),
                VocabItem("c11_v10", 11, "Mave", "ماوِه", "معده / شکم", "🩺"),
                VocabItem("c11_v11", 11, "Tandlæge", "تَنلِیِه", "دندانپزشک", "🦷"),
                VocabItem("c11_v12", 11, "Ambulance", "آمبولانسِه", "آمبولانس", "🚑"),
                VocabItem("c11_v13", 11, "Hjælp", "یِلب", "کمک", "🆘"),
                VocabItem("c11_v14", 11, "God bedring", "گو بِذرینگ", "انشاءالله زود خوب بشی", "💚")
            ),
            sentences = listOf(
                SentenceItem("c11_s1", 11, "Jeg har ondt i halsen", "گلودرد دارم", listOf("Jeg", "har", "ondt", "i", "halsen"), listOf("گلودرد", "دارم"), "halsen", listOf("apoteket", "recepten", "hospitalet"), "یای هار اُنت ای هَلسِن"),
                SentenceItem("c11_s2", 11, "Jeg vil bestille tid hos lægen", "می‌خواهم وقت پزشک بگیرم", listOf("Jeg", "vil", "bestille", "tid", "hos", "lægen"), listOf("می‌خواهم", "وقت", "پزشک", "بگیرم"), "lægen", listOf("feberen", "medicinen", "maven"), "یای وِل بِستیلِه تیذ هُس لِیِن"),
                SentenceItem("c11_s3", 11, "Hvor ligger det nærmeste apotek?", "نزدیک‌ترین داروخانه کجاست؟", listOf("Hvor", "ligger", "det", "nærmeste", "apotek?"), listOf("نزدیک‌ترین", "داروخانه", "کجاست؟"), "apotek?", listOf("feber?", "hovedpine?", "recept?"), "وُر لیگِر دِ نِرمِستِه آپوتِک؟"),
                SentenceItem("c11_s4", 11, "Her er mit gule sundhedskort", "این کارت سلامت زرد من است", listOf("Her", "er", "mit", "gule", "sundhedskort"), listOf("این", "کارت", "سلامت", "زرد", "من", "است"), "sundhedskort", listOf("feber", "hals", "mave"), "هِر اِر میت گولِه سونهِذسکُرت"),
                SentenceItem("c11_s5", 11, "Jeg har en recept på medicin", "یک نسخه برای دارو دارم", listOf("Jeg", "har", "en", "recept", "på", "medicin"), listOf("یک", "نسخه", "برای", "دارو", "دارم"), "medicin", listOf("hospital", "tandlæge", "ambulance"), "یای هار اِن رِسِپت پُ مِدیسین"),
                SentenceItem("c11_s6", 11, "Han har høj feber i dag", "او امروز تب بالایی دارد", listOf("Han", "har", "høj", "feber", "i", "dag"), listOf("او", "امروز", "تب", "بالایی", "دارد"), "feber", listOf("apotek", "recept", "hjælp"), "هَن هار هُی فِبِر ای دَ"),
                SentenceItem("c11_s7", 11, "Ring efter en ambulance med det samme", "فوراً به آمبولانس زنگ بزن", listOf("Ring", "efter", "en", "ambulance", "med", "det", "samme"), listOf("فوراً", "به", "آمبولانس", "زنگ", "بزن"), "ambulance", listOf("hovedpine", "mave", "recept"), "رینگ اِفتِر اِن آمبولانسِه مِذ دِ سَمِه"),
                SentenceItem("c11_s8", 11, "Tak for hjælpen og god bedring", "ممنون بابت کمک و آرزوی سلامتی", listOf("Tak", "for", "hjælpen", "og", "god", "bedring"), listOf("ممنون", "بابت", "کمک", "و", "آرزوی", "سلامتی"), "bedring", listOf("feber", "hals", "recept"), "تاک فُر یِلبِن اُ گو بِذرینگ")
            ),
            dialogue = listOf(
                DialogueTurn("Sofie", "سوفی", "👩🏻", "Goddag! Hvordan kan jeg hjælpe dig på apoteket?", "روز بخیر! در داروخانه چطور می‌تونم کمکتون کنم؟", "گو دَ! وُردَن کَن یای یِلبِه دای پُ آپوتِکِذ؟"),
                DialogueTurn("Mads", "مدس", "👨🏼", "Jeg har en forkølelse og ondt i halsen. Har I noget medicin?", "سرما خوردم و گلوم درد می‌کنه. دارویی دارید؟", "یای هار اِن فُرکولِلسِه اُ اُنت ای هَلسِن."),
                DialogueTurn("Sofie", "سوفی", "👩🏻", "Ja, prøv denne varme te og halstabletter. God bedring!", "بله، این دمنوش گرم و قرص مکیدنی را امتحان کن. زود خوب بشی!", "یا، پرُو دِنِه وارمِه تِ. گو بِذرینگ!")
            )
        ),

        ChapterInfo(
            id = 12,
            worldId = 4,
            orderInWorld = 3,
            titleFa = "امور اداری، بانک، قوانین و زندگی در جامعه دانمارک",
            titleDa = "Bank, kommune, regler og samfund",
            subtitleFa = "شماره CPR، خدمات شهری، افتتاح حساب و مالیات",
            subtitleDa = "CPR-nummer, borgerservice, bankkonto og skat",
            grammarNotes = listOf(
                GrammarNote(
                    titleFa = "مفاهیم کلیدی اداری در دانمارک",
                    titleDa = "Vigtige ord i det danske samfund",
                    bodyFa = "برای زندگی رسمی در دانمارک به شماره شناسایی شخصی (CPR-nummer)، ثبت آدرس در شهرداری (kommune / borgerservice) و حساب بانکی (bankkonto / NemKonto) نیاز دارید.",
                    bodyDa = "CPR-nummer, MitID, borgerservice og bankkonto er nøglen til hverdagen i Danmark.",
                    exampleDa = "Jeg skal til borgerservice på kommunen.",
                    exampleFa = "باید به بخش خدمات شهروندی شهرداری بروم."
                ),
                GrammarNote(
                    titleFa = "بیان نیاز با «Jeg har brug for...»",
                    titleDa = "At udtrykke behov med «Jeg har brug for»",
                    bodyFa = "این ساختار بسیار کاربردی معادل «من به ... نیاز دارم» است و هم در بانک و هم در ادارات به کار می‌رود.",
                    bodyDa = "Brug «Jeg har brug for...» når du skal forklare hvad du mangler.",
                    exampleDa = "Jeg har brug for en ny bankkonto.",
                    exampleFa = "من به یک حساب بانکی جدید نیاز دارم."
                ),
                GrammarNote(
                    titleFa = "اعتماد اجتماعی (Tillid)",
                    titleDa = "Tillid i Danmark",
                    bodyFa = "جامعه دانمارک بر پایه اعتماد (tillid)، شفافیت و رعایت قوانین ساده شهری بنا شده است؛ خدمات اداری تقریباً همگی دیجیتال هستند.",
                    bodyDa = "Det danske samfund bygger på høj tillid, digitale løsninger og fælles regler.",
                    exampleDa = "Tillid er meget vigtig i Danmark.",
                    exampleFa = "اعتماد در دانمارک بسیار مهم است."
                )
            ),
            vocabulary = listOf(
                VocabItem("c12_v1", 12, "Kommune", "کُمونِه", "شهرداری", "🏛️"),
                VocabItem("c12_v2", 12, "Borgerservice", "بُرگِرسِرویس", "خدمات شهروندی", "🪪"),
                VocabItem("c12_v3", 12, "Bankkonto", "بَنک‌کُنتو", "حساب بانکی", "🏦"),
                VocabItem("c12_v4", 12, "Pas", "پَس", "گذرنامه / پاسپورت", "🛂"),
                VocabItem("c12_v5", 12, "Adresse", "آدرِسِه", "نشانی / آدرس", "📍"),
                VocabItem("c12_v6", 12, "Skat", "سکَت", "مالیات", "📊"),
                VocabItem("c12_v7", 12, "Lov", "لُو", "قانون", "⚖️"),
                VocabItem("c12_v8", 12, "Regel", "رِیِل", "قانون / مقررات", "📜"),
                VocabItem("c12_v9", 12, "Underskrift", "اُنِرسکریفت", "امضا", "✒️"),
                VocabItem("c12_v10", 12, "Dokument", "دوکومِنت", "مدرک / سند", "📁"),
                VocabItem("c12_v11", 12, "Forsikring", "فُرسیکرینگ", "بیمه", "🛡️"),
                VocabItem("c12_v12", 12, "Tillid", "تیلیذ", "اعتماد", "🤝"),
                VocabItem("c12_v13", 12, "Samfund", "سَمفون", "جامعه", "🌐"),
                VocabItem("c12_v14", 12, "Opholdstilladelse", "اُپ‌هُلستیلاذِلسِه", "مجوز اقامت", "🎫")
            ),
            sentences = listOf(
                SentenceItem("c12_s1", 12, "Jeg vil gerne åbne en bankkonto", "می‌خواهم یک حساب بانکی باز کنم", listOf("Jeg", "vil", "gerne", "åbne", "en", "bankkonto"), listOf("می‌خواهم", "یک", "حساب", "بانکی", "باز", "کنم"), "bankkonto", listOf("adresse", "skat", "lov"), "یای وِل گِرنِه اُبنِه اِن بَنک‌کُنتو"),
                SentenceItem("c12_s2", 12, "Husk dit pas og dine dokumenter", "گذرنامه و مدارکت را فراموش نکن", listOf("Husk", "dit", "pas", "og", "dine", "dokumenter"), listOf("گذرنامه", "و", "مدارکت", "را", "فراموش", "نکن"), "dokumenter", listOf("kommuner", "skatter", "regler"), "هوسک دیت پَس اُ دینِه دوکومِنتِر"),
                SentenceItem("c12_s3", 12, "Jeg skal registrere min nye adresse", "باید آدرس جدیدم را ثبت کنم", listOf("Jeg", "skal", "registrere", "min", "nye", "adresse"), listOf("باید", "آدرس", "جدیدم", "را", "ثبت", "کنم"), "adresse", listOf("forsikring", "tillid", "skat"), "یای سکَل رِگیسترِرِه مین نوئِه آدرِسِه"),
                SentenceItem("c12_s4", 12, "Borgerservice hjælper alle borgere", "خدمات شهروندی به همه شهروندان کمک می‌کند", listOf("Borgerservice", "hjælper", "alle", "borgere"), listOf("خدمات", "شهروندی", "به", "همه", "شهروندان", "کمک", "می‌کند"), "Borgerservice", listOf("Underskrift", "Forsikring", "Pas"), "بُرگِرسِرویس یِلبِر اَلِه بُرگِرِه"),
                SentenceItem("c12_s5", 12, "Alle betaler skat til samfundet", "همه برای جامعه مالیات می‌پردازند", listOf("Alle", "betaler", "skat", "til", "samfundet"), listOf("همه", "برای", "جامعه", "مالیات", "می‌پردازند"), "skat", listOf("pas", "adresse", "underskrift"), "اَلِه بِتالِر سکَت تِل سَمفونِذ"),
                SentenceItem("c12_s6", 12, "Vi har brug for din underskrift", "ما به امضای تو نیاز داریم", listOf("Vi", "har", "brug", "for", "din", "underskrift"), listOf("ما", "به", "امضای", "تو", "نیاز", "داریم"), "underskrift", listOf("kommune", "bankkonto", "lov"), "وی هار بروگ فُر دین اُنِرسکریفت"),
                SentenceItem("c12_s7", 12, "En god forsikring giver tryghed", "یک بیمه خوب آرامش خیال می‌دهد", listOf("En", "god", "forsikring", "giver", "tryghed"), listOf("یک", "بیمه", "خوب", "آرامش", "خیال", "می‌دهد"), "forsikring", listOf("adresse", "pas", "skat"), "اِن گو فُرسیکرینگ گیوِر تروگهیذ"),
                SentenceItem("c12_s8", 12, "Tillid er grundlaget i Danmark", "اعتماد پایه و اساس دانمارک است", listOf("Tillid", "er", "grundlaget", "i", "Danmark"), listOf("اعتماد", "پایه", "و", "اساس", "دانمارک", "است"), "Tillid", listOf("Pas", "Skat", "Dokument"), "تیلیذ اِر گرونلَیِذ ای دَنمارک")
            ),
            dialogue = listOf(
                DialogueTurn("Mads", "مدس", "👨🏼", "Velkommen til borgerservice! Har du dit pas med?", "به خدمات شهروندی خوش آمدی! گذرنامه‌ات همراهت هست؟", "وِل کُمِن تِل بُرگِرسِرویس! هار دو دیت پَس مِذ؟"),
                DialogueTurn("Hugo", "هیوگو", "🦢", "Ja, her er mit pas og min lejekontrakt til min nye adresse.", "بله، این گذرنامه و قرارداد اجاره برای ثبت آدرس جدیدم است.", "یا، هِر اِر میت پَس اُ مین لایِه‌کُنتراکت."),
                DialogueTurn("Mads", "مدس", "👨🏼", "Alt ser fint ud! Dit sundhedskort kommer med posten.", "همه‌چیز عالیه! کارت سلامتت با پست میاد.", "اَلت سِر فینت اوذ!")
            )
        ),

        // ==================== WORLD 5: دنیای تسلط ====================
        ChapterInfo(
            id = 13,
            worldId = 5,
            orderInWorld = 1,
            titleFa = "احساسات، عقاید، بحث و گفت‌وگو",
            titleDa = "Følelser, meninger og diskussion",
            subtitleFa = "بیان نظر شخصی، موافقت، مخالفت و همدلی",
            subtitleDa = "Udtryk holdninger, enighed, uenighed og empati",
            grammarNotes = listOf(
                GrammarNote(
                    titleFa = "تفاوت «Jeg synes» و «Jeg tror»",
                    titleDa = "Forskel på «synes» og «tror»",
                    bodyFa = "برای بیان نظر و سلیقه شخصی از «Jeg synes...» (به نظرم...) و برای حدس زدن درباره یک واقعیت از «Jeg tror...» (فکر می‌کنم/حدس می‌زنم...) استفاده کنید.",
                    bodyDa = "«Jeg synes» bruges om personlige meninger, mens «Jeg tror» bruges om antagelser.",
                    exampleDa = "Jeg synes, at bogen er fantastisk.",
                    exampleFa = "به نظرم این کتاب فوق‌العاده است."
                ),
                GrammarNote(
                    titleFa = "موافقت و مخالفت مودبانه",
                    titleDa = "At være enig eller uenig",
                    bodyFa = "برای موافقت بگویید «Jeg er enig med dig» (با تو موافقم) و برای مخالفت محترمانه بگویید «Jeg forstår dig, men jeg ser det anderledes».",
                    bodyDa = "Sig «Jeg er enig» når du deler holdningen, og «Jeg er ikke helt enig» ved uenighed.",
                    exampleDa = "Jeg er helt enig i din pointe.",
                    exampleFa = "کاملاً با نکته تو موافقم."
                ),
                GrammarNote(
                    titleFa = "جملات پیرو با «fordi» و «selvom»",
                    titleDa = "Ledsætninger med «fordi» og «selvom»",
                    bodyFa = "با «fordi» (زیرا) دلیل بیاورید و با «selvom» (اگرچه) تضاد نشان دهید. در جمله پیرو، قید «ikke» قبل از فعل می‌آید!",
                    bodyDa = "I ledsætninger efter «fordi» og «at» står «ikke» før verbet.",
                    exampleDa = "Jeg er glad, fordi vi taler sammen.",
                    exampleFa = "خوشحالم، چون با هم گفت‌وگو می‌کنیم."
                )
            ),
            vocabulary = listOf(
                VocabItem("c13_v1", 13, "Glad", "گلَذ", "خوشحال", "😄"),
                VocabItem("c13_v2", 13, "Ked af det", "کِذ اَ دِ", "ناراحت", "😔"),
                VocabItem("c13_v3", 13, "Stolt", "ستُلت", "مفتخر / سربلند", "🦁"),
                VocabItem("c13_v4", 13, "Spændt", "سپِنت", "هیجان‌زده / مشتاق", "🤩"),
                VocabItem("c13_v5", 13, "Træt", "ترِت", "خسته", "😴"),
                VocabItem("c13_v6", 13, "Rolig", "رولی", "آرام", "😌"),
                VocabItem("c13_v7", 13, "Mening", "مِنینگ", "نظر / عقیده", "💭"),
                VocabItem("c13_v8", 13, "Enig", "اِنی", "موافق", "👍"),
                VocabItem("c13_v9", 13, "Uenig", "او‌اِنی", "مخالف", "🤔"),
                VocabItem("c13_v10", 13, "Synes", "سونِس", "به نظر رسیدن / عقیده داشتن", "🗣️"),
                VocabItem("c13_v11", 13, "Fordi", "فُردی", "زیرا / چون", "🔗"),
                VocabItem("c13_v12", 13, "Vigtig", "ویگتی", "مهم", "⭐"),
                VocabItem("c13_v13", 13, "Drøm", "درُم", "رویا / آرزو", "✨"),
                VocabItem("c13_v14", 13, "Håb", "هُب", "امید", "🕊️")
            ),
            sentences = listOf(
                SentenceItem("c13_s1", 13, "Jeg er meget stolt af dig", "من خیلی به تو افتخار می‌کنم", listOf("Jeg", "er", "meget", "stolt", "af", "dig"), listOf("من", "خیلی", "به", "تو", "افتخار", "می‌کنم"), "stolt", listOf("træt", "mening", "håb"), "یای اِر مایِذ ستُلت اَ دای"),
                SentenceItem("c13_s2", 13, "Jeg synes det er en vigtig idé", "به نظرم این ایده مهمی است", listOf("Jeg", "synes", "det", "er", "en", "vigtig", "idé"), listOf("به", "نظرم", "این", "ایده", "مهمی", "است"), "synes", listOf("træt", "drøm", "rolig"), "یای سونِس دِ اِر اِن ویگتی ایدِ"),
                SentenceItem("c13_s3", 13, "Jeg er helt enig med dig", "کاملاً با تو موافقم", listOf("Jeg", "er", "helt", "enig", "med", "dig"), listOf("کاملاً", "با", "تو", "موافقم"), "enig", listOf("træt", "drøm", "fordi"), "یای اِر هِلت اِنی مِذ دای"),
                SentenceItem("c13_s4", 13, "Jeg er glad fordi jeg lærer hurtigt", "خوشحالم چون سریع یاد می‌گیرم", listOf("Jeg", "er", "glad", "fordi", "jeg", "lærer", "hurtigt"), listOf("خوشحالم", "چون", "سریع", "یاد", "می‌گیرم"), "fordi", listOf("mening", "stolt", "håb"), "یای اِر گلَذ فُردی یای لِرِر هورتیت"),
                SentenceItem("c13_s5", 13, "Hvad er din ærlige mening?", "نظر صادقانه تو چیست؟", listOf("Hvad", "er", "din", "ærlige", "mening?"), listOf("نظر", "صادقانه", "تو", "چیست؟"), "mening?", listOf("rolig?", "glad?", "spændt?"), "وَ اِر دین اِرلیِه مِنینگ؟"),
                SentenceItem("c13_s6", 13, "Vi er uenige men respekterer hinanden", "مخالفیم اما به هم احترام می‌گذاریم", listOf("Vi", "er", "uenige", "men", "respekterer", "hinanden"), listOf("مخالفیم", "اما", "به", "هم", "احترام", "می‌گذاریم"), "uenige", listOf("trætte", "glade", "rolige"), "وی اِر او‌اِنیِه مِن رِسپِکتِرِر هینَنِن"),
                SentenceItem("c13_s7", 13, "Jeg er spændt på fremtiden", "برای آینده هیجان‌زده هستم", listOf("Jeg", "er", "spændt", "på", "fremtiden"), listOf("برای", "آینده", "هیجان‌زده", "هستم"), "spændt", listOf("mening", "drøm", "fordi"), "یای اِر سپِنت پُ فرِمتیذِن"),
                SentenceItem("c13_s8", 13, "Følg altid din største drøm", "همیشه بزرگ‌ترین رویایت را دنبال کن", listOf("Følg", "altid", "din", "største", "drøm"), listOf("همیشه", "بزرگ‌ترین", "رویایت", "را", "دنبال", "کن"), "drøm", listOf("træt", "uenig", "fordi"), "فُلگ اَلتیذ دین ستُرستِه درُم")
            ),
            dialogue = listOf(
                DialogueTurn("Freja", "فریا", "👩🏼", "Hvad synes du om at lære et nyt sprog?", "نظرت درباره یادگیری یک زبان جدید چیه؟", "وَ سونِس دو اُم اَت لِرِه اِت نوت سپرُگ؟"),
                DialogueTurn("Hugo", "هیوگو", "🦢", "Jeg synes, det er en vidunderlig drøm, fordi det åbner nye verdener!", "به نظرم رویای فوق‌العاده‌ایه، چون دنیاهای جدیدی رو باز می‌کنه!", "یای سونِس دِ اِر اِن ویذونِرلی درُم!"),
                DialogueTurn("Freja", "فریا", "👩🏼", "Jeg er helt enig! Og du klarer det så godt.", "کاملاً موافقم! و تو فوق‌العاده داری انجامش میدی.", "یای اِر هِلت اِنی!")
            )
        ),

        ChapterInfo(
            id = 14,
            worldId = 5,
            orderInWorld = 2,
            titleFa = "فرهنگ دانمارکی (هیوگه / Hygge)، سفر و سرگرمی",
            titleDa = "Dansk kultur (Hygge), rejser og fritid",
            subtitleFa = "راز خوشبختی دانمارکی، طبیعت، ساحل و هنر زندگی",
            subtitleDa = "Hygge, natur, kyst, musik og fritidsliv",
            grammarNotes = listOf(
                GrammarNote(
                    titleFa = "هیوگه (Hygge) چیست؟",
                    titleDa = "Hvad betyder «Hygge»?",
                    bodyFa = "«Hygge» معروف‌ترین واژه فرهنگی دانمارک است؛ به معنای حس صمیمیت، گرما، آرامش، نور شمع، نوشیدنی داغ و بودن در کنار عزیزان. صفت آن «hyggelig» (دنج و دلنشین) است.",
                    bodyDa = "Hygge handler om nærvær, varme, stearinlys og godt selskab. Det bruges både som navneord, udsagnsord (at hygge sig) og tillægsord (hyggelig).",
                    exampleDa = "Vi hygger os med stearinlys og te.",
                    exampleFa = "با نور شمع و چای لحظه‌ای دنج و صمیمی داریم."
                ),
                GrammarNote(
                    titleFa = "افعال انعکاسی: at hygge sig / at glæde sig",
                    titleDa = "Refleksive verber",
                    bodyFa = "بعضی افعال دانمارکی با ضمیر انعکاسی می‌آیند: «Jeg hygger mig» (دارد بهم خوش می‌گذرد)، «Jeg glæder mig til...» (بی‌صبرانه منتظر ... هستم).",
                    bodyDa = "Jeg glæder mig til ferien. Vi hygger os sammen.",
                    exampleDa = "Jeg glæder mig til rejsen!",
                    exampleFa = "بی‌صبرانه منتظر سفر هستم!"
                ),
                GrammarNote(
                    titleFa = "طبیعت و ساحل در دانمارک",
                    titleDa = "Natur og kyst i Danmark",
                    bodyFa = "هیچ نقطه‌ای در دانمارک بیش از ۵۲ کیلومتر با دریا فاصله ندارد! پیاده‌روی در جنگل (skov) و ساحل (strand) بخش جدایی‌ناپذیر زندگی روزمره است.",
                    bodyDa = "Danskere elsker gåture ved stranden og i skoven hele året rundt.",
                    exampleDa = "Nordlyset danser over kysten.",
                    exampleFa = "شفق قطبی بر فراز ساحل می‌رقصد."
                )
            ),
            vocabulary = listOf(
                VocabItem("c14_v1", 14, "Hygge", "هوگِه", "هیوگه (حس دنج و صمیمیت)", "🕯️"),
                VocabItem("c14_v2", 14, "Hyggelig", "هوگِلی", "دنج / دلنشین", "✨"),
                VocabItem("c14_v3", 14, "Stearinlys", "ستِئارین‌لوس", "شمع", "🕯️"),
                VocabItem("c14_v4", 14, "Strand", "سترَن", "ساحل", "🏖️"),
                VocabItem("c14_v5", 14, "Skov", "سکُو", "جنگل", "🌲"),
                VocabItem("c14_v6", 14, "Hav", "هاو", "دریا", "🌊"),
                VocabItem("c14_v7", 14, "Nordlys", "نُرلوس", "شفق قطبی", "🌌"),
                VocabItem("c14_v8", 14, "Rejse", "رَیسِه", "سفر", "✈️"),
                VocabItem("c14_v9", 14, "Koncert", "کُنسِرت", "کنسرت", "🎵"),
                VocabItem("c14_v10", 14, "Museum", "موسِئوم", "موزه", "🖼️"),
                VocabItem("c14_v11", 14, "Kunst", "کونست", "هنر", "🎨"),
                VocabItem("c14_v12", 14, "Fritid", "فریتیذ", "اوقات فراغت", "⛺"),
                VocabItem("c14_v13", 14, "Eventyr", "اِوِنتور", "ماجراجویی / داستان پریان", "🏰"),
                VocabItem("c14_v14", 14, "Tradition", "ترادیشون", "سنت / آیین", "🎄")
            ),
            sentences = listOf(
                SentenceItem("c14_s1", 14, "Her er så hyggeligt i aften", "امشب اینجا چقدر دنج و دلنشین است", listOf("Her", "er", "så", "hyggeligt", "i", "aften"), listOf("امشب", "اینجا", "چقدر", "دنج", "و", "دلنشین", "است"), "hyggeligt", listOf("hav", "museum", "rejse"), "هِر اِر سُ هوگِلیت ای آفتِن"),
                SentenceItem("c14_s2", 14, "Vi tænder stearinlys til hygge", "برای هیوگه شمع روشن می‌کنیم", listOf("Vi", "tænder", "stearinlys", "til", "hygge"), listOf("برای", "هیوگه", "شمع", "روشن", "می‌کنیم"), "stearinlys", listOf("skov", "strand", "koncert"), "وی تِنِر ستِئارین‌لوس تِل هوگِه"),
                SentenceItem("c14_s3", 14, "Jeg elsker at gå langs stranden", "عاشق قدم زدن کنار ساحل هستم", listOf("Jeg", "elsker", "at", "gå", "langs", "stranden"), listOf("عاشق", "قدم", "زدن", "کنار", "ساحل", "هستم"), "stranden", listOf("kunsten", "hyggen", "fritiden"), "یای اِلسکِر اَت گُ لَنگس سترَنِن"),
                SentenceItem("c14_s4", 14, "Nordlyset lyser over det kolde hav", "شفق قطبی بر فراز دریای سرد می‌درخشد", listOf("Nordlyset", "lyser", "over", "det", "kolde", "hav"), listOf("شفق", "قطبی", "بر", "فراز", "دریای", "سرد", "می‌درخشد"), "Nordlyset", listOf("Museet", "Eventyret", "Stearinlyset"), "نُرلوسِذ لوسِر اُوِر دِ کُلِه هاو"),
                SentenceItem("c14_s5", 14, "Vi besøger et spændende museum", "از یک موزه جذاب بازدید می‌کنیم", listOf("Vi", "besøger", "et", "spændende", "museum"), listOf("از", "یک", "موزه", "جذاب", "بازدید", "می‌کنیم"), "museum", listOf("hav", "nordlys", "stearinlys"), "وی بِسُیِر اِت سپِنِنِه موسِئوم"),
                SentenceItem("c14_s6", 14, "Jeg glæder mig til vores rejse", "بی‌صبرانه منتظر سفرمان هستم", listOf("Jeg", "glæder", "mig", "til", "vores", "rejse"), listOf("بی‌صبرانه", "منتظر", "سفرمان", "هستم"), "rejse", listOf("skov", "kunst", "stearinlys"), "یای گلِذِر مای تِل وُرِس رَیسِه"),
                SentenceItem("c14_s7", 14, "Danmark er kendt for eventyr", "دانمارک به داستان‌های پریان مشهور است", listOf("Danmark", "er", "kendt", "for", "eventyr"), listOf("دانمارک", "به", "داستان‌های", "پریان", "مشهور", "است"), "eventyr", listOf("stearinlys", "fritid", "skov"), "دَنمارک اِر کِنت فُر اِوِنتور"),
                SentenceItem("c14_s8", 14, "I min fritid hører jeg musik", "در اوقات فراغتم موسیقی گوش می‌دهم", listOf("I", "min", "fritid", "hører", "jeg", "musik"), listOf("در", "اوقات", "فراغتم", "موسیقی", "گوش", "می‌دهم"), "fritid", listOf("strand", "hav", "tradition"), "ای مین فریتیذ هُرِر یای موسیک")
            ),
            dialogue = listOf(
                DialogueTurn("Sofie", "سوفی", "👩🏻", "Se op på himlen! Nordlyset danser over stranden!", "به آسمان نگاه کن! شفق قطبی بالای ساحل می‌رقصه!", "سِ اُپ پُ هیملِن! نُرلوسِذ دَنسِر اُوِر سترَنِن!"),
                DialogueTurn("Hugo", "هیوگو", "🦢", "Hvor er det smukt! Det er ægte dansk hygge.", "چقدر زیباست! این هیوگه واقعی دانمارکیه.", "وُر اِر دِ سموکت! دِ اِر اِگتِه دَنسک هوگِه."),
                DialogueTurn("Sofie", "سوفی", "👩🏻", "Skal vi drikke varm kakao og nyde aftenen?", "کاکائو داغ بخوریم و از امشب لذت ببریم؟", "سکَل وی دریکِه وارم کاکائو اُ نوذِه آفتِنِن؟")
            )
        ),

        ChapterInfo(
            id = 15,
            worldId = 5,
            orderInWorld = 3,
            titleFa = "اصطلاحات پیشرفته، مکالمات آزاد و آزمون جامع تسلط",
            titleDa = "Avancerede udtryk, fri samtale og mesterprøve",
            subtitleFa = "ضرب‌المثل‌های بومی دانمارکی و جشن تسلط کامل",
            subtitleDa = "Danske talemåder, flydende dialog og den store mesterprøve",
            grammarNotes = listOf(
                GrammarNote(
                    titleFa = "اصطلاحات بومی که شما را شبیه دانمارکی‌ها می‌کند",
                    titleDa = "Ægte danske talemåder",
                    bodyFa = "«Klart som blæk» (واضح و روشن)، «Ingen ko på isen» (هیچ خطری در کار نیست/نگران نباش)، و «At have is i maven» (خونسرد بودن) از زیباترین اصطلاحات دانمارکی هستند.",
                    bodyDa = "«Ingen ko på isen» betyder, at der ikke er grund til bekymring. «Is i maven» betyder at bevare roen.",
                    exampleDa = "Bare rolig, der er ingen ko på isen!",
                    exampleFa = "خیالت راحت، هیچ مشکلی نیست!"
                ),
                GrammarNote(
                    titleFa = "زمان آینده و آرزوها",
                    titleDa = "Fremtid og mål",
                    bodyFa = "برای بیان برنامه‌های آینده از «Jeg skal...» یا «Jeg vil...» و برای بیان آرزو از «Jeg håber, at...» استفاده کنید.",
                    bodyDa = "Brug «Jeg glæder mig til at...» og «Jeg håber, at...» i flydende samtaler.",
                    exampleDa = "Jeg taler nu dansk med selvtillid!",
                    exampleFa = "حالا با اعتمادبه‌نفس دانمارکی صحبت می‌کنم!"
                ),
                GrammarNote(
                    titleFa = "آمادگی برای آزمون جامع تسلط",
                    titleDa = "Klar til den store mesterprøve",
                    bodyFa = "تبریک! به آخرین فصل از ۵ دنیای دانو رسیدی. با گذراندن مرحله ۱۵، تاج استاد دانمارکی را به دست می‌آوری.",
                    bodyDa = "Tillykke! Du står nu ved det sidste kapitel. Gennemfør trin 15 og bliv danskmester!",
                    exampleDa = "Øvelse gør mester!",
                    exampleFa = "کار نیکو کردن از پر کردن است (تمرین استاد می‌سازد)!"
                )
            ),
            vocabulary = listOf(
                VocabItem("c15_v1", 15, "Selvtillid", "سِلو‌تیلیذ", "اعتمادبه‌نفس", "🦁"),
                VocabItem("c15_v2", 15, "Flydende", "فلوذِنِه", "روان / سلیس", "🌊"),
                VocabItem("c15_v3", 15, "Udfordring", "اوذ‌فُردرینگ", "چالش", "⛰️"),
                VocabItem("c15_v4", 15, "Succes", "سوکسِس", "موفقیت", "🏆"),
                VocabItem("c15_v5", 15, "Mester", "مِستِر", "استاد / قهرمان", "👑"),
                VocabItem("c15_v6", 15, "Mulighed", "مولیهیذ", "فرصت / امکان", "🚪"),
                VocabItem("c15_v7", 15, "Fremtid", "فرِمتیذ", "آینده", "🚀"),
                VocabItem("c15_v8", 15, "Venskab", "وِنسکَب", "دوستی", "🤝"),
                VocabItem("c15_v9", 15, "Erfaren", "اِرفارِن", "باتجربه", "🧭"),
                VocabItem("c15_v10", 15, "Tålmodighed", "تُلموذیهیذ", "صبر و شکیبایی", "🕰️"),
                VocabItem("c15_v11", 15, "Bare rolig", "بارِه رولی", "خیالت راحت / نگران نباش", "😌"),
                VocabItem("c15_v12", 15, "Held og lykke", "هِل اُ لوکِه", "موفق باشی / با آرزوی شانس", "🍀"),
                VocabItem("c15_v13", 15, "Tillykke", "تیلوکِه", "تبریک", "🎊"),
                VocabItem("c15_v14", 15, "Øvelse gør mester", "اُفِلسِه گُر مِستِر", "تمرین استاد می‌سازد", "🌟")
            ),
            sentences = listOf(
                SentenceItem("c15_s1", 15, "Øvelse gør mester hver eneste dag", "تمرین هر روز انسان را استاد می‌کند", listOf("Øvelse", "gør", "mester", "hver", "eneste", "dag"), listOf("تمرین", "هر", "روز", "انسان", "را", "استاد", "می‌کند"), "mester", listOf("fremtid", "venskab", "udfordring"), "اُفِلسِه گُر مِستِر وِر اِنِستِه دَ"),
                SentenceItem("c15_s2", 15, "Jeg taler nu dansk med selvtillid", "من حالا با اعتمادبه‌نفس دانمارکی صحبت می‌کنم", listOf("Jeg", "taler", "nu", "dansk", "med", "selvtillid"), listOf("من", "حالا", "با", "اعتمادبه‌نفس", "دانمارکی", "صحبت", "می‌کنم"), "selvtillid", listOf("tålmodighed", "succes", "mulighed"), "یای تالِر نو دَنسک مِذ سِلو‌تیلیذ"),
                SentenceItem("c15_s3", 15, "Bare rolig, der er ingen ko på isen", "خیالت راحت، هیچ خطری در کار نیست", listOf("Bare", "rolig,", "der", "er", "ingen", "ko", "på", "isen"), listOf("خیالت", "راحت،", "هیچ", "خطری", "در", "کار", "نیست"), "rolig,", listOf("mester,", "fremtid,", "succes,"), "بارِه رولی، دِر اِر اینگِن کو پُ ایسِن"),
                SentenceItem("c15_s4", 15, "Hver udfordring skaber en ny mulighed", "هر چالشی یک فرصت جدید می‌سازد", listOf("Hver", "udfordring", "skaber", "en", "ny", "mulighed"), listOf("هر", "چالشی", "یک", "فرصت", "جدید", "می‌سازد"), "mulighed", listOf("tillykke", "flydende", "erfaren"), "وِر اوذ‌فُردرینگ سکابِر اِن نو مولیهیذ"),
                SentenceItem("c15_s5", 15, "Tillykke med din store succes", "تبریک بابت موفقیت بزرگت", listOf("Tillykke", "med", "din", "store", "succes"), listOf("تبریک", "بابت", "موفقیت", "بزرگت"), "succes", listOf("udfordring", "rolig", "fremtid"), "تیلوکِه مِذ دین ستُرِه سوکسِس"),
                SentenceItem("c15_s6", 15, "Held og lykke med din fremtid", "با آرزوی موفقیت برای آینده‌ات", listOf("Held", "og", "lykke", "med", "din", "fremtid"), listOf("با", "آرزوی", "موفقیت", "برای", "آینده‌ات"), "fremtid", listOf("mester", "venskab", "flydende"), "هِل اُ لوکِه مِذ دین فرِمتیذ"),
                SentenceItem("c15_s7", 15, "Med tålmodighed bliver du flydende", "با صبر و شکیبایی روان صحبت خواهی کرد", listOf("Med", "tålmodighed", "bliver", "du", "flydende"), listOf("با", "صبر", "و", "شکیبایی", "روان", "صحبت", "خواهی", "کرد"), "flydende", listOf("rolig", "tillykke", "succes"), "مِذ تُلموذیهیذ بلیوِر دو فلوذِنِه"),
                SentenceItem("c15_s8", 15, "Vores venskab varer hele livet", "دوستی ما تمام عمر ادامه دارد", listOf("Vores", "venskab", "varer", "hele", "livet"), listOf("دوستی", "ما", "تمام", "عمر", "ادامه", "دارد"), "venskab", listOf("udfordring", "selvtillid", "tålmodighed"), "وُرِس وِنسکَب وارِر هِلِه لیوِذ")
            ),
            dialogue = listOf(
                DialogueTurn("Hugo", "هیوگو", "🦢", "Tillykke! Du har gennemført hele rejsen gennem alle fem verdener!", "تبریک! تو تمام سفر ۵ دنیا را با موفقیت پشت سر گذاشتی!", "تیلوکِه! دو هار گِنِم‌فُرت هِلِه رَیسِن!"),
                DialogueTurn("Freja", "فریا", "👩🏼", "Du taler nu dansk med selvtillid og ægte hygge!", "حالا با اعتمادبه‌نفس و حس واقعی هیوگه دانمارکی صحبت می‌کنی!", "دو تالِر نو دَنسک مِذ سِلو‌تیلیذ!"),
                DialogueTurn("Hugo", "هیوگو", "🦢", "Held og lykke med din fremtid — øvelse gør mester!", "موفق باشی در آینده‌ات — تمرین استاد می‌سازد!", "هِل اُ لوکِه مِذ دین فرِمتیذ!")
            )
        )
    )
}
