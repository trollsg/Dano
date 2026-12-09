package com.example.data

import com.example.model.ChapterInfo
import com.example.model.DialogueTurn
import com.example.model.GrammarNote
import com.example.model.SentenceItem
import com.example.model.VocabItem

object CurriculumBankPart1 {

    val chapters1To8: List<ChapterInfo> = listOf(
        // ==================== WORLD 1: دنیای آغاز ====================
        ChapterInfo(
            id = 1,
            worldId = 1,
            orderInWorld = 1,
            titleFa = "الفبا، حروف خاص (Æ, Ø, Å) و سلام و احوال‌پرسی",
            titleDa = "Alfabetet, Æ, Ø, Å og hilsner",
            subtitleFa = "آشنایی با حروف منحصربه‌فرد دانمارکی و نخستین سلام‌ها",
            subtitleDa = "Lær de særlige danske bogstaver og de første hilsner",
            grammarNotes = listOf(
                GrammarNote(
                    titleFa = "سه حرف خاص دانمارکی: Æ، Ø و Å",
                    titleDa = "De tre særlige bogstaver: Æ, Ø og Å",
                    bodyFa = "الفبای دانمارکی ۲۹ حرف دارد. حرف Æ صدایی شبیه «اِ» کشیده (مثل اِ در کلمه اِبر)، حرف Ø با لب‌های گرد و صدای شبیه «اُ» نرم فرانسوی، و حرف Å صدایی شبیه «آ» یا «اُ» باز دارد.",
                    bodyDa = "Det danske alfabet har 29 bogstaver. Æ, Ø og Å kommer til sidst i alfabetet og bruges i mange hverdagsord.",
                    exampleDa = "Æble • Øl • År",
                    exampleFa = "سیب • نوشیدنی جو • سال"
                ),
                GrammarNote(
                    titleFa = "سلام و خداحافظی در موقعیت‌های روزمره",
                    titleDa = "Hilsner i hverdagen",
                    bodyFa = "در دانمارک برخوردها بسیار صمیمی است. تقریباً در همه جا می‌توانید از «Hej» برای سلام و از «Farvel» یا «Vi ses» برای خداحافظی استفاده کنید.",
                    bodyDa = "I Danmark hilser man uformelt. Man siger næsten altid «Hej» og slutter med «Farvel» eller «Vi ses».",
                    exampleDa = "Hej! Hvordan går det?",
                    exampleFa = "سلام! حالت چطوره؟"
                ),
                GrammarNote(
                    titleFa = "پاسخ کوتاه و مودبانه به احوال‌پرسی",
                    titleDa = "Høflige svar",
                    bodyFa = "وقتی کسی حال شما را می‌پرسد، با «Det går godt, tak» (خوبم، ممنون) پاسخ دهید و برای پرسیدن حال او بگویید «Og dig?» (و تو چطور؟).",
                    bodyDa = "Når nogen spørger hvordan det går, kan du svare «Det går godt, tak».",
                    exampleDa = "Det går godt, tak!",
                    exampleFa = "خوب پیش می‌ره، ممنون!"
                )
            ),
            vocabulary = listOf(
                VocabItem("c1_v1", 1, "Hej", "های", "سلام", "👋"),
                VocabItem("c1_v2", 1, "Godmorgen", "گو مورن", "صبح بخیر", "🌅"),
                VocabItem("c1_v3", 1, "Goddag", "گو دَ", "روز بخیر", "☀️"),
                VocabItem("c1_v4", 1, "Godaften", "گو آفتِن", "عصر بخیر", "🌆"),
                VocabItem("c1_v5", 1, "Godnat", "گو نَت", "شب بخیر", "🌙"),
                VocabItem("c1_v6", 1, "Farvel", "فار وِل", "خداحافظ", "🙋"),
                VocabItem("c1_v7", 1, "Vi ses", "وی سِس", "می‌بینمت", "🤝"),
                VocabItem("c1_v8", 1, "Tak", "تاک", "ممنون", "🙏"),
                VocabItem("c1_v9", 1, "Ja", "یا", "بله", "✅"),
                VocabItem("c1_v10", 1, "Nej", "نای", "نه", "❌"),
                VocabItem("c1_v11", 1, "Æble", "اِبلِه", "سیب (حرف Æ)", "🍎"),
                VocabItem("c1_v12", 1, "Ø", "اوء", "جزیره (حرف Ø)", "🏝️"),
                VocabItem("c1_v13", 1, "År", "اُر", "سال (حرف Å)", "📅"),
                VocabItem("c1_v14", 1, "Velkommen", "وِل کُمِن", "خوش آمدید", "🎉")
            ),
            sentences = listOf(
                SentenceItem("c1_s1", 1, "Hej, hvordan går det?", "سلام، حالت چطوره؟", listOf("Hej,", "hvordan", "går", "det?"), listOf("سلام،", "حالت", "چطوره؟"), "går", listOf("er", "har", "ses"), "های، وُردَن گُر دِ؟"),
                SentenceItem("c1_s2", 1, "Det går godt, tak", "خوبم، ممنون", listOf("Det", "går", "godt,", "tak"), listOf("خوبم،", "ممنون"), "godt,", listOf("nej", "år", "ø"), "دِ گُر گُت، تاک"),
                SentenceItem("c1_s3", 1, "Godmorgen og velkommen", "صبح بخیر و خوش آمدید", listOf("Godmorgen", "og", "velkommen"), listOf("صبح", "بخیر", "و", "خوش", "آمدید"), "velkommen", listOf("godnat", "farvel", "nej"), "گو مورن اُ وِل کُمِن"),
                SentenceItem("c1_s4", 1, "Farvel, vi ses i morgen", "خداحافظ، فردا می‌بینمت", listOf("Farvel,", "vi", "ses", "i", "morgen"), listOf("خداحافظ،", "فردا", "می‌بینمت"), "ses", listOf("tak", "hej", "ja"), "فار وِل، وی سِس ای مُرن"),
                SentenceItem("c1_s5", 1, "Jeg har et æble", "من یک سیب دارم", listOf("Jeg", "har", "et", "æble"), listOf("من", "یک", "سیب", "دارم"), "æble", listOf("år", "godnat", "tak"), "یای هار اِت اِبلِه"),
                SentenceItem("c1_s6", 1, "Danmark har mange øer", "دانمارک جزیره‌های زیادی دارد", listOf("Danmark", "har", "mange", "øer"), listOf("دانمارک", "جزیره‌های", "زیادی", "دارد"), "øer", listOf("hej", "nej", "tak"), "دَنمارک هار مانگِه اوئِر"),
                SentenceItem("c1_s7", 1, "Godnat og sov godt", "شب بخیر و خوب بخوابی", listOf("Godnat", "og", "sov", "godt"), listOf("شب", "بخیر", "و", "خوب", "بخوابی"), "Godnat", listOf("Godmorgen", "Hej", "Tak"), "گو نَت اُ سُو گُت"),
                SentenceItem("c1_s8", 1, "Ja, tak for i dag", "بله، ممنون بابت امروز", listOf("Ja,", "tak", "for", "i", "dag"), listOf("بله،", "ممنون", "بابت", "امروز"), "tak", listOf("nej", "farvel", "år"), "یا، تاک فُر ای دَ")
            ),
            dialogue = listOf(
                DialogueTurn("Freja", "فریا", "👩🏼", "Godmorgen! Velkommen til Danmark!", "صبح بخیر! به دانمارک خوش آمدی!", "گو مورن! وِل کُمِن تِل دَنمارک!"),
                DialogueTurn("Mads", "مدس", "👨🏼", "Hej Freja! Hvordan går det?", "سلام فریا! حالت چطوره؟", "های فریا! وُردَن گُر دِ؟"),
                DialogueTurn("Freja", "فریا", "👩🏼", "Det går godt, tak! Vi ses i morgen.", "خوبم، ممنون! فردا می‌بینمت.", "دِ گُر گُت، تاک! وی سِس ای مُرن.")
            )
        ),

        ChapterInfo(
            id = 2,
            worldId = 1,
            orderInWorld = 2,
            titleFa = "معرفی خود، ملیت و اعداد پایه",
            titleDa = "Præsentation, nationalitet og tal",
            subtitleFa = "اسم، کشور، زبان و شمارش اعداد یک تا ده",
            subtitleDa = "Navn, land, sprog og grundlæggende tal",
            grammarNotes = listOf(
                GrammarNote(
                    titleFa = "فعل «er» (هستم / هستی / هست)",
                    titleDa = "Verbet «er» (at være)",
                    bodyFa = "خبر عالی! در زبان دانمارکی افعال برای ضمایر مختلف صرف نمی‌شوند. فعل «er» برای من، تو، او، ما و شما یکسان است!",
                    bodyDa = "På dansk bøjes verber ikke efter person. «Er» bruges til jeg, du, han, hun, vi og de.",
                    exampleDa = "Jeg er fra Iran. Du er fra Danmark.",
                    exampleFa = "من اهل ایران هستم. تو اهل دانمارک هستی."
                ),
                GrammarNote(
                    titleFa = "معرفی نام با «Jeg hedder»",
                    titleDa = "At sige sit navn med «Jeg hedder»",
                    bodyFa = "برای گفتن اسم خود در دانمارکی از عبارت «Jeg hedder...» (نام من ... است) استفاده می‌شود. حرف d در hedder نرم تلفظ می‌شود.",
                    bodyDa = "Brug «Jeg hedder...» når du præsenterer dig selv.",
                    exampleDa = "Hej, jeg hedder Sara.",
                    exampleFa = "سلام، اسم من سارا است."
                ),
                GrammarNote(
                    titleFa = "اعداد پایه دانمارکی",
                    titleDa = "Grundlæggende tal på dansk",
                    bodyFa = "عدد ۱ در دانمارکی بسته به جنسیت اسم «en» یا «et» است و در شمارش «et» گفته می‌شود: et, to, tre, fire, fem, seks, syv, otte, ni, ti.",
                    bodyDa = "Tallene fra et til ti: et, to, tre, fire, fem, seks, syv, otte, ni, ti.",
                    exampleDa = "Jeg taler to sprog.",
                    exampleFa = "من به دو زبان صحبت می‌کنم."
                )
            ),
            vocabulary = listOf(
                VocabItem("c2_v1", 2, "Jeg hedder", "یای هِدِر", "اسم من ... است", "🪪"),
                VocabItem("c2_v2", 2, "Jeg kommer fra", "یای کُمِر فرا", "من اهل ... هستم", "🌍"),
                VocabItem("c2_v3", 2, "Iran", "ایران", "ایران", "🇮🇷"),
                VocabItem("c2_v4", 2, "Danmark", "دَنمارک", "دانمارک", "🇩🇰"),
                VocabItem("c2_v5", 2, "Dansk", "دَنسک", "زبان دانمارکی", "🗣️"),
                VocabItem("c2_v6", 2, "Persisk", "پِرسیسک", "زبان فارسی", "📖"),
                VocabItem("c2_v7", 2, "Et", "اِت", "یک (۱)", "1️⃣"),
                VocabItem("c2_v8", 2, "To", "تو", "دو (۲)", "2️⃣"),
                VocabItem("c2_v9", 2, "Tre", "ترِ", "سه (۳)", "3️⃣"),
                VocabItem("c2_v10", 2, "Fire", "فیرِه", "چهار (۴)", "4️⃣"),
                VocabItem("c2_v11", 2, "Fem", "فِم", "پنج (۵)", "5️⃣"),
                VocabItem("c2_v12", 2, "Ti", "تی", "ده (۱۰)", "🔟"),
                VocabItem("c2_v13", 2, "Navn", "ناون", "نام", "✍️"),
                VocabItem("c2_v14", 2, "Ven", "وِن", "دوست", "🤗")
            ),
            sentences = listOf(
                SentenceItem("c2_s1", 2, "Jeg hedder Amir", "اسم من امیر است", listOf("Jeg", "hedder", "Amir"), listOf("اسم", "من", "امیر", "است"), "hedder", listOf("kommer", "taler", "bor"), "یای هِدِر امیر"),
                SentenceItem("c2_s2", 2, "Jeg kommer fra Iran", "من اهل ایران هستم", listOf("Jeg", "kommer", "fra", "Iran"), listOf("من", "اهل", "ایران", "هستم"), "kommer", listOf("hedder", "ti", "fem"), "یای کُمِر فرا ایران"),
                SentenceItem("c2_s3", 2, "Hvad hedder du?", "اسم تو چیست؟", listOf("Hvad", "hedder", "du?"), listOf("اسم", "تو", "چیست؟"), "Hvad", listOf("Hvor", "Tre", "Ven"), "وَ هِدِر دو؟"),
                SentenceItem("c2_s4", 2, "Jeg lærer dansk", "من دانمارکی یاد می‌گیرم", listOf("Jeg", "lærer", "dansk"), listOf("من", "دانمارکی", "یاد", "می‌گیرم"), "lærer", listOf("hedder", "to", "navn"), "یای لِرِر دَنسک"),
                SentenceItem("c2_s5", 2, "Jeg taler persisk og dansk", "من فارسی و دانمارکی صحبت می‌کنم", listOf("Jeg", "taler", "persisk", "og", "dansk"), listOf("من", "فارسی", "و", "دانمارکی", "صحبت", "می‌کنم"), "taler", listOf("er", "fem", "fra"), "یای تالِر پِرسیسک اُ دَنسک"),
                SentenceItem("c2_s6", 2, "Jeg bor i Danmark", "من در دانمارک زندگی می‌کنم", listOf("Jeg", "bor", "i", "Danmark"), listOf("من", "در", "دانمارک", "زندگی", "می‌کنم"), "bor", listOf("ti", "navn", "hedder"), "یای بُر ای دَنمارک"),
                SentenceItem("c2_s7", 2, "Jeg har tre venner", "من سه دوست دارم", listOf("Jeg", "har", "tre", "venner"), listOf("من", "سه", "دوست", "دارم"), "tre", listOf("fra", "dansk", "navn"), "یای هار ترِ وِنِر"),
                SentenceItem("c2_s8", 2, "Vi er fra to lande", "ما اهل دو کشور هستیم", listOf("Vi", "er", "fra", "to", "lande"), listOf("ما", "اهل", "دو", "کشور", "هستیم"), "er", listOf("navn", "fem", "hej"), "وی اِر فرا تو لَنِه")
            ),
            dialogue = listOf(
                DialogueTurn("Sofie", "سوفی", "👩🏻", "Hej! Hvad hedder du?", "سلام! اسم تو چیه؟", "های! وَ هِدِر دو؟"),
                DialogueTurn("Hugo", "هیوگو", "🦢", "Jeg hedder Hugo, og jeg taler dansk og persisk!", "اسم من هیوگو هست و دانمارکی و فارسی صحبت می‌کنم!", "یای هِدِر هیوگو، اُ یای تالِر دَنسک اُ پِرسیسک!"),
                DialogueTurn("Sofie", "سوفی", "👩🏻", "Hvor dejligt! Velkommen til vores by.", "چه عالی! به شهر ما خوش آمدی.", "وُر دایلیت! وِل کُمِن تِل وُرِس بو.")
            )
        ),

        ChapterInfo(
            id = 3,
            worldId = 1,
            orderInWorld = 3,
            titleFa = "خانواده، رنگ‌ها و عبارات مودبانه روزمره",
            titleDa = "Familie, farver og høflige udtryk",
            subtitleFa = "اعضای خانواده، رنگ‌های پرکاربرد و ادب دانمارکی",
            subtitleDa = "Familiemedlemmer, farver og god tone",
            grammarNotes = listOf(
                GrammarNote(
                    titleFa = "جنسیت اسم‌ها: en و et",
                    titleDa = "Navneord: fælleskøn (en) og intetkøn (et)",
                    bodyFa = "در دانمارکی حدود ۷۵٪ اسم‌ها با «en» (مثل en mor, en bror) و ۲۵٪ با «et» (مثل et barn, et hus) می‌آیند. بهتر است هر کلمه را با حرف تعریفش یاد بگیرید.",
                    bodyDa = "På dansk er der to køn: en-ord (en mor) og et-ord (et barn).",
                    exampleDa = "en søster • et barn",
                    exampleFa = "یک خواهر • یک کودک"
                ),
                GrammarNote(
                    titleFa = "عذرخواهی و تشکر صمیمی",
                    titleDa = "Undskyld og mange tak",
                    bodyFa = "«Undskyld» هم برای عذرخواهی و هم برای جلب توجه مودبانه (ببخشید) به کار می‌رود. «Tusind tak» یعنی هزار بار ممنون!",
                    bodyDa = "«Undskyld» bruges både til at sige undskyld og for at få opmærksomhed.",
                    exampleDa = "Tusind tak for hjælpen!",
                    exampleFa = "هزار بار ممنون بابت کمک!"
                ),
                GrammarNote(
                    titleFa = "رنگ‌ها قبل از اسم",
                    titleDa = "Farver foran navneord",
                    bodyFa = "در دانمارکی صفت رنگ قبل از اسم می‌آید و برای اسم‌های et اغلب یک t می‌گیرد (مثل et rødt hus).",
                    bodyDa = "Farven står foran navneordet: en rød bil, et rødt hus.",
                    exampleDa = "Det danske flag er rødt og hvidt.",
                    exampleFa = "پرچم دانمارک قرمز و سفید است."
                )
            ),
            vocabulary = listOf(
                VocabItem("c3_v1", 3, "Familie", "فامیلیِه", "خانواده", "👨‍👩‍👧‍👦"),
                VocabItem("c3_v2", 3, "Mor", "مُر", "مادر", "👩"),
                VocabItem("c3_v3", 3, "Far", "فار", "پدر", "👨"),
                VocabItem("c3_v4", 3, "Søster", "سُستِر", "خواهر", "👧"),
                VocabItem("c3_v5", 3, "Bror", "برُر", "برادر", "👦"),
                VocabItem("c3_v6", 3, "Barn", "بارن", "کودک", "🧒"),
                VocabItem("c3_v7", 3, "Rød", "رُذ", "قرمز", "🔴"),
                VocabItem("c3_v8", 3, "Hvid", "ویذ", "سفید", "⚪"),
                VocabItem("c3_v9", 3, "Blå", "بلُ", "آبی", "🔵"),
                VocabItem("c3_v10", 3, "Grøn", "گرُن", "سبز", "🟢"),
                VocabItem("c3_v11", 3, "Undskyld", "اُنسکول", "ببخشید / عذر می‌خواهم", "🙇"),
                VocabItem("c3_v12", 3, "Tusind tak", "توسِن تاک", "هزار بار ممنون", "💐"),
                VocabItem("c3_v13", 3, "Selv tak", "سِل تاک", "خواهش می‌کنم", "😊"),
                VocabItem("c3_v14", 3, "Værsgo", "وِرس گو", "بفرمایید", "🎁")
            ),
            sentences = listOf(
                SentenceItem("c3_s1", 3, "Min familie er stor", "خانواده من بزرگ است", listOf("Min", "familie", "er", "stor"), listOf("خانواده", "من", "بزرگ", "است"), "familie", listOf("rød", "tak", "blå"), "مین فامیلیِه اِر ستُر"),
                SentenceItem("c3_s2", 3, "Min mor og far bor her", "مادر و پدرم اینجا زندگی می‌کنند", listOf("Min", "mor", "og", "far", "bor", "her"), listOf("مادر", "و", "پدرم", "اینجا", "زندگی", "می‌کنند"), "mor", listOf("grøn", "hvid", "selv"), "مین مُر اُ فار بُر هِر"),
                SentenceItem("c3_s3", 3, "Jeg har en søster og en bror", "من یک خواهر و یک برادر دارم", listOf("Jeg", "har", "en", "søster", "og", "en", "bror"), listOf("من", "یک", "خواهر", "و", "یک", "برادر", "دارم"), "søster", listOf("blå", "undskyld", "rød"), "یای هار اِن سُستِر اُ اِن برُر"),
                SentenceItem("c3_s4", 3, "Flaget er rødt og hvidt", "پرچم قرمز و سفید است", listOf("Flaget", "er", "rødt", "og", "hvidt"), listOf("پرچم", "قرمز", "و", "سفید", "است"), "rødt", listOf("mor", "bror", "barn"), "فلَیِذ اِر رُت اُ ویت"),
                SentenceItem("c3_s5", 3, "Undskyld, kan du hjælpe mig?", "ببخشید، می‌توانی به من کمک کنی؟", listOf("Undskyld,", "kan", "du", "hjælpe", "mig?"), listOf("ببخشید،", "می‌توانی", "به", "من", "کمک", "کنی؟"), "Undskyld,", listOf("Grøn,", "Far,", "Hvid,"), "اُنسکول، کَن دو یِلبِه مای؟"),
                SentenceItem("c3_s6", 3, "Tusind tak for i dag", "هزار بار ممنون بابت امروز", listOf("Tusind", "tak", "for", "i", "dag"), listOf("هزار", "بار", "ممنون", "بابت", "امروز"), "Tusind", listOf("Blå", "Barn", "Mor"), "توسِن تاک فُر ای دَ"),
                SentenceItem("c3_s7", 3, "Himlen er blå i dag", "آسمان امروز آبی است", listOf("Himlen", "er", "blå", "i", "dag"), listOf("آسمان", "امروز", "آبی", "است"), "blå", listOf("far", "søster", "tak"), "هیملِن اِر بلُ ای دَ"),
                SentenceItem("c3_s8", 3, "Værsgo og selv tak", "بفرمایید و خواهش می‌کنم", listOf("Værsgo", "og", "selv", "tak"), listOf("بفرمایید", "و", "خواهش", "می‌کنم"), "Værsgo", listOf("Rød", "Barn", "Mor"), "وِرس گو اُ سِل تاک")
            ),
            dialogue = listOf(
                DialogueTurn("Kasper", "کاسپر", "👨🏻", "Undskyld, er det din røde taske?", "ببخشید، این کیف قرمز مال توئه؟", "اُنسکول، اِر دِ دین رُذِه تَسکِه؟"),
                DialogueTurn("Freja", "فریا", "👩🏼", "Ja! Tusind tak for hjælpen!", "بله! هزار بار ممنون بابت کمکت!", "یا! توسِن تاک فُر یِلبِن!"),
                DialogueTurn("Kasper", "کاسپر", "👨🏻", "Selv tak! Hav en god dag.", "خواهش می‌کنم! روز خوبی داشته باشی.", "سِل تاک! هاو اِن گو دَ.")
            )
        ),

        // ==================== WORLD 2: دنیای روزمره ====================
        ChapterInfo(
            id = 4,
            worldId = 2,
            orderInWorld = 1,
            titleFa = "غذا، نوشیدنی و سفارش در کافه و رستوران",
            titleDa = "Mad, drikke og bestilling på café",
            subtitleFa = "سفارش قهوه، نان، اسمو‌برود و صورتحساب در کپنهاگ",
            subtitleDa = "Bestil kaffe, smørrebrød og regningen i København",
            grammarNotes = listOf(
                GrammarNote(
                    titleFa = "سفارش مودبانه با «Jeg vil gerne have»",
                    titleDa = "Høflig bestilling med «Jeg vil gerne have»",
                    bodyFa = "بهترین و مودبانه‌ترین راه برای سفارش دادن در کافه‌ها و رستوران‌های دانمارک عبارت «Jeg vil gerne have...» (لطفاً ... می‌خواهم) است.",
                    bodyDa = "Når du bestiller mad eller kaffe, er «Jeg vil gerne have...» den mest naturlige og høflige frase.",
                    exampleDa = "Jeg vil gerne have en kop kaffe.",
                    exampleFa = "لطفاً یک فنجان قهوه می‌خواهم."
                ),
                GrammarNote(
                    titleFa = "درخواست صورتحساب",
                    titleDa = "At bede om regningen",
                    bodyFa = "برای گرفتن صورتحساب در رستوران بگویید: «Må jeg få regningen?» (ممکنه صورتحساب رو بگیرم؟).",
                    bodyDa = "Sig «Må jeg få regningen?» når du er klar til at betale.",
                    exampleDa = "Må jeg få regningen, tak?",
                    exampleFa = "لطفاً صورتحساب را بیاورید؟"
                ),
                GrammarNote(
                    titleFa = "پسوند معین (-en / -et)",
                    titleDa = "Bestemt form (-en / -et)",
                    bodyFa = "در دانمارکی برای گفتن «آنِ مشخص» (مثل قهوهٔ مشخص)، en یا et به آخر کلمه می‌چسبد: en kaffe -> kaffen، et brød -> brødet.",
                    bodyDa = "Den bestemte artikel sættes bag på ordet: en kop -> koppen, et vand -> vandet.",
                    exampleDa = "Kaffen er varm og god.",
                    exampleFa = "قهوه داغ و خوشمزه است."
                )
            ),
            vocabulary = listOf(
                VocabItem("c4_v1", 4, "Kaffe", "کافِه", "قهوه", "☕"),
                VocabItem("c4_v2", 4, "Te", "تِ", "چای", "🍵"),
                VocabItem("c4_v3", 4, "Vand", "وَن", "آب", "💧"),
                VocabItem("c4_v4", 4, "Brød", "برُذ", "نان", "🍞"),
                VocabItem("c4_v5", 4, "Smørrebrød", "سمُرِبرُذ", "ساندویچ باز سنتی دانمارکی", "🥪"),
                VocabItem("c4_v6", 4, "Ost", "اُست", "پنیر", "🧀"),
                VocabItem("c4_v7", 4, "Fisk", "فیسک", "ماهی", "🐟"),
                VocabItem("c4_v8", 4, "Kage", "کَیِه", "کیک / شیرینی", "🍰"),
                VocabItem("c4_v9", 4, "Morgenmad", "مُرن مَذ", "صبحانه", "🥐"),
                VocabItem("c4_v10", 4, "Frokost", "فرُکُست", "ناهار", "🥗"),
                VocabItem("c4_v11", 4, "Aftensmad", "آفتِنسمَذ", "شام", "🍽️"),
                VocabItem("c4_v12", 4, "Regningen", "رَینینگِن", "صورتحساب", "🧾"),
                VocabItem("c4_v13", 4, "Lækker", "لِکِر", "خوشمزه", "😋"),
                VocabItem("c4_v14", 4, "Et bord", "اِت بُر", "یک میز", "🪑")
            ),
            sentences = listOf(
                SentenceItem("c4_s1", 4, "Jeg vil gerne have en kaffe", "لطفاً یک قهوه می‌خواهم", listOf("Jeg", "vil", "gerne", "have", "en", "kaffe"), listOf("لطفاً", "یک", "قهوه", "می‌خواهم"), "gerne", listOf("ost", "fisk", "bord"), "یای وِل گِرنِه هَ اِن کافِه"),
                SentenceItem("c4_s2", 4, "Må jeg få et glas vand?", "ممکنه یک لیوان آب بگیرم؟", listOf("Må", "jeg", "få", "et", "glas", "vand?"), listOf("ممکنه", "یک", "لیوان", "آب", "بگیرم؟"), "vand?", listOf("kage?", "bord?", "ost?"), "مُ یای فُ اِت گلس وَن؟"),
                SentenceItem("c4_s3", 4, "Maden er meget lækker", "غذا خیلی خوشمزه است", listOf("Maden", "er", "meget", "lækker"), listOf("غذا", "خیلی", "خوشمزه", "است"), "lækker", listOf("te", "vand", "brød"), "مَذِن اِر مایِذ لِکِر"),
                SentenceItem("c4_s4", 4, "Vi spiser smørrebrød til frokost", "ما برای ناهار اسمو‌برود می‌خوریم", listOf("Vi", "spiser", "smørrebrød", "til", "frokost"), listOf("ما", "برای", "ناهار", "اسمو‌برود", "می‌خوریم"), "frokost", listOf("vand", "bord", "kaffe"), "وی سپیسِر سمُرِبرُذ تِل فرُکُست"),
                SentenceItem("c4_s5", 4, "Har I et bord til to?", "میز برای دو نفر دارید؟", listOf("Har", "I", "et", "bord", "til", "to?"), listOf("میز", "برای", "دو", "نفر", "دارید؟"), "bord", listOf("ost", "te", "kage"), "هار ای اِت بُر تِل تو؟"),
                SentenceItem("c4_s6", 4, "Må jeg få regningen, tak?", "لطفاً صورتحساب را بیاورید؟", listOf("Må", "jeg", "få", "regningen,", "tak?"), listOf("لطفاً", "صورتحساب", "را", "بیاورید؟"), "regningen,", listOf("kaffen,", "fisken,", "osten,"), "مُ یای فُ رَینینگِن، تاک؟"),
                SentenceItem("c4_s7", 4, "Jeg drikker te om morgenen", "من صبح‌ها چای می‌نوشم", listOf("Jeg", "drikker", "te", "om", "morgenen"), listOf("من", "صبح‌ها", "چای", "می‌نوشم"), "drikker", listOf("spiser", "bord", "lækker"), "یای دریکِر تِ اُم مُرنِن"),
                SentenceItem("c4_s8", 4, "Brødet og osten er frisk", "نان و پنیر تازه است", listOf("Brødet", "og", "osten", "er", "frisk"), listOf("نان", "و", "پنیر", "تازه", "است"), "osten", listOf("bordet", "kaffen", "regningen"), "برُذِذ اُ اُستِن اِر فریسک")
            ),
            dialogue = listOf(
                DialogueTurn("Mads", "مدس", "👨🏼", "Hej! Hvad vil du gerne bestille?", "سلام! چی مایلید سفارش بدید؟", "های! وَ وِل دو گِرنِه بِستیلِه؟"),
                DialogueTurn("Hugo", "هیوگو", "🦢", "Jeg vil gerne have en kop kaffe og et stykke kage.", "لطفاً یک فنجان قهوه و یک تکه کیک می‌خواهم.", "یای وِل گِرنِه هَ اِن کُپ کافِه اُ اِت ستوگِه کَیِه."),
                DialogueTurn("Mads", "مدس", "👨🏼", "Værsgo! Det bliver 75 kroner.", "بفرمایید! می‌شود ۷۵ کرون.", "وِرس گو! دِ بلیوِر ۷۵ کرونِر.")
            )
        ),

        ChapterInfo(
            id = 5,
            worldId = 2,
            orderInWorld = 2,
            titleFa = "خرید، قیمت‌ها، پول دانمارک (کرون) و پوشاک",
            titleDa = "Indkøb, priser, kroner og tøj",
            subtitleFa = "پرسیدن قیمت، پرداخت با کارت و خرید لباس",
            subtitleDa = "Spørg om prisen, betal med kort og køb tøj",
            grammarNotes = listOf(
                GrammarNote(
                    titleFa = "پرسیدن قیمت: Hvor meget koster det?",
                    titleDa = "At spørge om prisen",
                    bodyFa = "برای پرسیدن قیمت هر کالا بگویید «Hvor meget koster det?» (قیمتش چقدر است؟). واحد پول دانمارک «krone» (جمع: kroner) است.",
                    bodyDa = "Brug «Hvor meget koster det?» når du vil vide prisen i danske kroner.",
                    exampleDa = "Hvor meget koster denne jakke?",
                    exampleFa = "این ژاکت چقدر قیمت دارد؟"
                ),
                GrammarNote(
                    titleFa = "پرداخت در فروشگاه‌های دانمارک",
                    titleDa = "Betaling i butikker",
                    bodyFa = "در دانمارک تقریباً همه خریدها با کارت بانکی (kort) انجام می‌شود. جمله «Kan jeg betale med kort?» بسیار کاربردی است.",
                    bodyDa = "I Danmark betaler de fleste med betalingskort eller telefon.",
                    exampleDa = "Kan jeg betale med kort?",
                    exampleFa = "می‌توانم با کارت پرداخت کنم؟"
                ),
                GrammarNote(
                    titleFa = "صفت‌های مقایسه: گران و ارزان",
                    titleDa = "Dyr og billig",
                    bodyFa = "کلمه «dyr» به معنای گران و «billig» به معنای ارزان است. با «for» قبل از صفت، یعنی «بیش از حد» (for dyr = بیش از حد گران).",
                    bodyDa = "«For dyr» betyder alt for dyr, mens «billig» betyder lav pris.",
                    exampleDa = "Skoene er billige og gode.",
                    exampleFa = "کفش‌ها ارزان و خوب هستند."
                )
            ),
            vocabulary = listOf(
                VocabItem("c5_v1", 5, "Krone", "کرونِه", "کرون (واحد پول دانمارک)", "🪙"),
                VocabItem("c5_v2", 5, "Pris", "پریس", "قیمت", "🏷️"),
                VocabItem("c5_v3", 5, "Butik", "بوتیک", "فروشگاه / مغازه", "🛍️"),
                VocabItem("c5_v4", 5, "Kort", "کُرت", "کارت بانکی", "💳"),
                VocabItem("c5_v5", 5, "Kvittering", "کویتِرینگ", "رسید خرید", "🧾"),
                VocabItem("c5_v6", 5, "Jakke", "یاکِه", "ژاکت / کاپشن", "🧥"),
                VocabItem("c5_v7", 5, "Trøje", "ترُیِه", "پلیور / بلوز", "🧶"),
                VocabItem("c5_v8", 5, "Bukser", "بُکسِر", "شلوار", "👖"),
                VocabItem("c5_v9", 5, "Sko", "سکو", "کفش", "👟"),
                VocabItem("c5_v10", 5, "Halstørklæde", "هَلس‌تُرکلِذِه", "شال‌گردن", "🧣"),
                VocabItem("c5_v11", 5, "Dyr", "دور", "گران", "💎"),
                VocabItem("c5_v12", 5, "Billig", "بیلی", "ارزان", "✨"),
                VocabItem("c5_v13", 5, "Størrelse", "ستُرِلسِه", "سایز / اندازه", "📏"),
                VocabItem("c5_v14", 5, "Tilbud", "تیلبوذ", "تخفیف / پیشنهاد ویژه", "🔥")
            ),
            sentences = listOf(
                SentenceItem("c5_s1", 5, "Hvor meget koster denne jakke?", "قیمت این ژاکت چقدر است؟", listOf("Hvor", "meget", "koster", "denne", "jakke?"), listOf("قیمت", "این", "ژاکت", "چقدر", "است؟"), "koster", listOf("betaler", "sko", "kort"), "وُر مایِذ کُستِر دِنِه یاکِه؟"),
                SentenceItem("c5_s2", 5, "Kan jeg betale med kort?", "می‌توانم با کارت پرداخت کنم؟", listOf("Kan", "jeg", "betale", "med", "kort?"), listOf("می‌توانم", "با", "کارت", "پرداخت", "کنم؟"), "betale", listOf("koste", "dyr", "sko"), "کَن یای بِتالِه مِذ کُرت؟"),
                SentenceItem("c5_s3", 5, "Det koster hundrede kroner", "قیمتش صد کرون است", listOf("Det", "koster", "hundrede", "kroner"), listOf("قیمتش", "صد", "کرون", "است"), "kroner", listOf("bukser", "butik", "pris"), "دِ کُستِر هونرِذِه کرونِر"),
                SentenceItem("c5_s4", 5, "Har I en anden størrelse?", "سایز دیگری دارید؟", listOf("Har", "I", "en", "anden", "størrelse?"), listOf("سایز", "دیگری", "دارید؟"), "størrelse?", listOf("kvittering?", "krone?", "tilbud?"), "هار ای اِن اَنِن ستُرِلسِه؟"),
                SentenceItem("c5_s5", 5, "Det røde halstørklæde er flot", "شال‌گردن قرمز زیباست", listOf("Det", "røde", "halstørklæde", "er", "flot"), listOf("شال‌گردن", "قرمز", "زیباست"), "halstørklæde", listOf("kort", "pris", "tilbud"), "دِ رُذِه هَلس‌تُرکلِذِه اِر فلُت"),
                SentenceItem("c5_s6", 5, "Skoene er på tilbud i dag", "کفش‌ها امروز تخفیف دارند", listOf("Skoene", "er", "på", "tilbud", "i", "dag"), listOf("کفش‌ها", "امروز", "تخفیف", "دارند"), "tilbud", listOf("kort", "kvittering", "jakke"), "سکونِه اِر پُ تیلبوذ ای دَ"),
                SentenceItem("c5_s7", 5, "Vil du have en kvittering?", "رسید خرید می‌خواهی؟", listOf("Vil", "du", "have", "en", "kvittering?"), listOf("رسید", "خرید", "می‌خواهی؟"), "kvittering?", listOf("butik?", "dyr?", "billig?"), "وِل دو هَ اِن کویتِرینگ؟"),
                SentenceItem("c5_s8", 5, "Denne trøje er ikke dyr", "این پلیور گران نیست", listOf("Denne", "trøje", "er", "ikke", "dyr"), listOf("این", "پلیور", "گران", "نیست"), "dyr", listOf("kort", "butik", "krone"), "دِنِه ترُیِه اِر ایگِه دور")
            ),
            dialogue = listOf(
                DialogueTurn("Sofie", "سوفی", "👩🏻", "Hej! Kan jeg hjælpe dig med noget?", "سلام! می‌تونم کمکتون کنم؟", "های! کَن یای یِلبِه دای مِذ نُئِذ؟"),
                DialogueTurn("Hugo", "هیوگو", "🦢", "Hvor meget koster det røde halstørklæde?", "قیمت این شال‌گردن قرمز چنده؟", "وُر مایِذ کُستِر دِ رُذِه هَلس‌تُرکلِذِه؟"),
                DialogueTurn("Sofie", "سوفی", "👩🏻", "Det er på tilbud til 150 kroner!", "توی تخفیفه و ۱۵۰ کرون میشه!", "دِ اِر پُ تیلبوذ تِل ۱۵۰ کرونِر!")
            )
        ),

        ChapterInfo(
            id = 6,
            worldId = 2,
            orderInWorld = 3,
            titleFa = "زمان، روزهای هفته، آب‌وهوا و رفت‌وآمد شهری",
            titleDa = "Tid, ugedage, vejr og transport",
            subtitleFa = "دوچرخه‌سواری در کپنهاگ، قطار، ساعت و هوای دانمارک",
            subtitleDa = "Cykling i København, tog, klokken og dansk vejr",
            grammarNotes = listOf(
                GrammarNote(
                    titleFa = "پرسیدن ساعت: Hvad er klokken?",
                    titleDa = "Hvad er klokken?",
                    bodyFa = "برای پرسیدن ساعت از «Hvad er klokken?» استفاده می‌شود. پاسخ آن با «Klokken er...» شروع می‌شود (مثلاً Klokken er ni = ساعت ۹ است).",
                    bodyDa = "Man spørger «Hvad er klokken?» og svarer «Klokken er...».",
                    exampleDa = "Klokken er halv otte.",
                    exampleFa = "ساعت هفت و نیم است."
                ),
                GrammarNote(
                    titleFa = "قانون جایگاه دوم فعل (V2)",
                    titleDa = "V2-reglen på dansk",
                    bodyFa = "در جملات خبری دانمارکی، فعل اصلی همیشه در جایگاه دوم قرار می‌گیرد! اگر جمله با زمان شروع شود (مثل I dag)، فعل بلافاصله بعد از آن می‌آید: I dag regner det.",
                    bodyDa = "Verbet står altid på anden plads i hovedsætninger: «I dag cykler jeg».",
                    exampleDa = "I morgen tager vi toget.",
                    exampleFa = "فردا با قطار می‌رویم."
                ),
                GrammarNote(
                    titleFa = "فرهنگ دوچرخه و حمل‌ونقل",
                    titleDa = "Cykelkultur og offentlig transport",
                    bodyFa = "دوچرخه (cykel) قلب تپنده رفت‌وآمد در دانمارک است. فعل دوچرخه‌سواری کردن «at cykle» است.",
                    bodyDa = "Mange danskere cykler til arbejde eller tager metro og S-tog.",
                    exampleDa = "Jeg cykler langs kanalen.",
                    exampleFa = "کنار کانال دوچرخه‌سواری می‌کنم."
                )
            ),
            vocabulary = listOf(
                VocabItem("c6_v1", 6, "Cykel", "سوکِل", "دوچرخه", "🚲"),
                VocabItem("c6_v2", 6, "Tog", "تُگ", "قطار", "🚆"),
                VocabItem("c6_v3", 6, "Bus", "بوس", "اتوبوس", "🚌"),
                VocabItem("c6_v4", 6, "Station", "ستاشون", "ایستگاه", "🚉"),
                VocabItem("c6_v5", 6, "Billet", "بیلِت", "بلیط", "🎫"),
                VocabItem("c6_v6", 6, "Klokken", "کلُکِن", "ساعت", "🕒"),
                VocabItem("c6_v7", 6, "Mandag", "مَندَ", "دوشنبه", "📆"),
                VocabItem("c6_v8", 6, "Fredag", "فرِیدَ", "جمعه", "🎉"),
                VocabItem("c6_v9", 6, "Weekend", "ویک‌اِند", "آخر هفته", "🌅"),
                VocabItem("c6_v10", 6, "Sol", "سُل", "آفتاب / خورشید", "☀️"),
                VocabItem("c6_v11", 6, "Regn", "رَین", "باران", "🌧️"),
                VocabItem("c6_v12", 6, "Vind", "وِن", "باد", "💨"),
                VocabItem("c6_v13", 6, "Kold", "کُل", "سرد", "❄️"),
                VocabItem("c6_v14", 6, "Varm", "وارم", "گرم", "🔥")
            ),
            sentences = listOf(
                SentenceItem("c6_s1", 6, "Hvad er klokken nu?", "الان ساعت چند است؟", listOf("Hvad", "er", "klokken", "nu?"), listOf("الان", "ساعت", "چند", "است؟"), "klokken", listOf("cykel", "regn", "tog"), "وَ اِر کلُکِن نو؟"),
                SentenceItem("c6_s2", 6, "I dag skinner solen", "امروز خورشید می‌تابد", listOf("I", "dag", "skinner", "solen"), listOf("امروز", "خورشید", "می‌تابد"), "solen", listOf("billetten", "bussen", "stationen"), "ای دَ سکینِر سُلِن"),
                SentenceItem("c6_s3", 6, "Jeg cykler til stationen", "با دوچرخه به ایستگاه می‌روم", listOf("Jeg", "cykler", "til", "stationen"), listOf("با", "دوچرخه", "به", "ایستگاه", "می‌روم"), "cykler", listOf("regner", "kold", "vind"), "یای سوکلِر تِل ستاشونِن"),
                SentenceItem("c6_s4", 6, "Det regner og blæser", "باران می‌آید و باد می‌وزد", listOf("Det", "regner", "og", "blæser"), listOf("باران", "می‌آید", "و", "باد", "می‌وزد"), "regner", listOf("cykler", "tog", "sol"), "دِ رَینِر اُ بلِسِر"),
                SentenceItem("c6_s5", 6, "Hvornår kommer toget?", "قطار کی می‌رسد؟", listOf("Hvornår", "kommer", "toget?"), listOf("قطار", "کی", "می‌رسد؟"), "toget?", listOf("solen?", "vinden?", "regnen?"), "وُرنُر کُمِر تُگِذ؟"),
                SentenceItem("c6_s6", 6, "Jeg skal købe en billet", "باید یک بلیط بخرم", listOf("Jeg", "skal", "købe", "en", "billet"), listOf("باید", "یک", "بلیط", "بخرم"), "billet", listOf("regn", "mandag", "kold"), "یای سکَل کوبِه اِن بیلِت"),
                SentenceItem("c6_s7", 6, "På fredag har vi weekend", "روز جمعه آخر هفته ما شروع می‌شود", listOf("På", "fredag", "har", "vi", "weekend"), listOf("روز", "جمعه", "آخر", "هفته", "ما", "شروع", "می‌شود"), "fredag", listOf("bus", "vind", "kold"), "پُ فرِیدَ هار وی ویک‌اِند"),
                SentenceItem("c6_s8", 6, "Vejret er koldt om vinteren", "هوا در زمستان سرد است", listOf("Vejret", "er", "koldt", "om", "vinteren"), listOf("هوا", "در", "زمستان", "سرد", "است"), "koldt", listOf("billet", "station", "cykel"), "وِرِذ اِر کُلت اُم وینتِرِن")
            ),
            dialogue = listOf(
                DialogueTurn("Kasper", "کاسپر", "👨🏻", "Hvordan kommer du til byen i dag?", "امروز چطوری میری مرکز شهر؟", "وُردَن کُمِر دو تِل بوئِن ای دَ؟"),
                DialogueTurn("Freja", "فریا", "👩🏼", "Solen skinner, så jeg tager min cykel!", "آفتاب درآمده، پس با دوچرخه‌ام میرم!", "سُلِن سکینِر، سُ یای تَیِر مین سوکِل!"),
                DialogueTurn("Kasper", "کاسپر", "👨🏻", "God idé! Vi mødes ved stationen klokken fire.", "ایده خوبیه! ساعت ۴ کنار ایستگاه همو می‌بینیم.", "گو ایدِ! وی مُذِس وِذ ستاشونِن کلُکِن فیرِه.")
            )
        ),

        // ==================== WORLD 3: دنیای کار و تحصیل ====================
        ChapterInfo(
            id = 7,
            worldId = 3,
            orderInWorld = 1,
            titleFa = "مشاغل، محیط کار و مصاحبه شغلی",
            titleDa = "Job, arbejdsplads og jobsamtale",
            subtitleFa = "معرفی حرفه، همکاران، حقوق و موفقیت در مصاحبه",
            subtitleDa = "Erhverv, kolleger og en god jobsamtale",
            grammarNotes = listOf(
                GrammarNote(
                    titleFa = "بیان شغل بدون حرف تعریف",
                    titleDa = "Stillinger uden en/et",
                    bodyFa = "در دانمارکی وقتی شغل خود را می‌گویید، از «en» استفاده نمی‌کنید! مثلاً می‌گویید «Jeg er ingeniør» (من مهندس هستم) نه «en ingeniør».",
                    bodyDa = "På dansk bruger man ikke artikel foran stillinger: «Jeg er læge», «Hun er lærer».",
                    exampleDa = "Jeg arbejder som udvikler.",
                    exampleFa = "من به عنوان برنامه‌نویس کار می‌کنم."
                ),
                GrammarNote(
                    titleFa = "فرهنگ کاری دانمارک (ساختار مسطح)",
                    titleDa = "Dansk arbejdskultur",
                    bodyFa = "محیط کار در دانمارک بسیار غیررسمی و مبتنی بر اعتماد است؛ کارمندان حتی مدیر را با اسم کوچک صدا می‌زنند و توازن کار و زندگی اهمیت زیادی دارد.",
                    bodyDa = "Danske arbejdspladser har fladt hierarki, og alle er på fornavn med chefen.",
                    exampleDa = "Mine kolleger er meget hjælpsomme.",
                    exampleFa = "همکارانم خیلی اهل کمک هستند."
                ),
                GrammarNote(
                    titleFa = "بیان تجربه کاری با «erfaring»",
                    titleDa = "At fortælle om erfaring",
                    bodyFa = "در مصاحبه شغلی می‌توانید بگویید «Jeg har erfaring med...» (من در زمینه ... تجربه دارم).",
                    bodyDa = "Brug «Jeg har fem års erfaring» til jobsamtalen.",
                    exampleDa = "Jeg har god erfaring med projekter.",
                    exampleFa = "من تجربه خوبی در پروژه‌ها دارم."
                )
            ),
            vocabulary = listOf(
                VocabItem("c7_v1", 7, "Arbejde", "آربایذِه", "کار", "💼"),
                VocabItem("c7_v2", 7, "Kontor", "کُنتُر", "دفتر کار", "🏢"),
                VocabItem("c7_v3", 7, "Kollega", "کُلِگا", "همکار", "🤝"),
                VocabItem("c7_v4", 7, "Chef", "شِف", "مدیر / رئیس", "👔"),
                VocabItem("c7_v5", 7, "Ingeniør", "اینجِنیور", "مهندس", "⚙️"),
                VocabItem("c7_v6", 7, "Læge", "لِیِه", "پزشک", "🩺"),
                VocabItem("c7_v7", 7, "Lærer", "لِرِر", "معلم / مدرس", "👩‍🏫"),
                VocabItem("c7_v8", 7, "Udvikler", "اوذویکلِر", "برنامه‌نویس / توسعه‌دهنده", "💻"),
                VocabItem("c7_v9", 7, "Jobsamtale", "یُب سَمتالِه", "مصاحبه شغلی", "🎤"),
                VocabItem("c7_v10", 7, "Erfaring", "اِرفارینگ", "تجربه کاری", "📈"),
                VocabItem("c7_v11", 7, "Løn", "لُن", "حقوق / دستمزد", "💰"),
                VocabItem("c7_v12", 7, "Ansøgning", "اَنسُنینگ", "درخواست شغل", "📄"),
                VocabItem("c7_v13", 7, "Fuldtid", "فولتیذ", "تمام‌وقت", "⏰"),
                VocabItem("c7_v14", 7, "Ferie", "فِریِه", "مرخصی / تعطیلات", "🏖️")
            ),
            sentences = listOf(
                SentenceItem("c7_s1", 7, "Jeg arbejder som ingeniør", "من به عنوان مهندس کار می‌کنم", listOf("Jeg", "arbejder", "som", "ingeniør"), listOf("من", "به", "عنوان", "مهندس", "کار", "می‌کنم"), "arbejder", listOf("løn", "ferie", "kontor"), "یای آربایذِر سُم اینجِنیور"),
                SentenceItem("c7_s2", 7, "Jeg skal til jobsamtale i morgen", "فردا مصاحبه شغلی دارم", listOf("Jeg", "skal", "til", "jobsamtale", "i", "morgen"), listOf("فردا", "مصاحبه", "شغلی", "دارم"), "jobsamtale", listOf("ferie", "løn", "chef"), "یای سکَل تِل یُب سَمتالِه ای مُرن"),
                SentenceItem("c7_s3", 7, "Mine kolleger er meget venlige", "همکاران من خیلی مهربان هستند", listOf("Mine", "kolleger", "er", "meget", "venlige"), listOf("همکاران", "من", "خیلی", "مهربان", "هستند"), "kolleger", listOf("løn", "ansøgning", "fuldtid"), "مینِه کُلِگِر اِر مایِذ وِنلیِه"),
                SentenceItem("c7_s4", 7, "Jeg har sendt en ansøgning", "من یک درخواست شغل ارسال کرده‌ام", listOf("Jeg", "har", "sendt", "en", "ansøgning"), listOf("من", "یک", "درخواست", "شغل", "ارسال", "کرده‌ام"), "ansøgning", listOf("chef", "læge", "ferie"), "یای هار سِنت اِن اَنسُنینگ"),
                SentenceItem("c7_s5", 7, "Kontoret ligger tæt på havnen", "دفتر کار نزدیک بندر قرار دارد", listOf("Kontoret", "ligger", "tæt", "på", "havnen"), listOf("دفتر", "کار", "نزدیک", "بندر", "قرار", "دارد"), "Kontoret", listOf("Læreren", "Lønnen", "Ferien"), "کُنتُرِذ لیگِر تِت پُ هاونِن"),
                SentenceItem("c7_s6", 7, "Jeg har god erfaring med teknologi", "من تجربه خوبی در فناوری دارم", listOf("Jeg", "har", "god", "erfaring", "med", "teknologi"), listOf("من", "تجربه", "خوبی", "در", "فناوری", "دارم"), "erfaring", listOf("ferie", "kollega", "læge"), "یای هار گو اِرفارینگ مِذ تِکنُلوگی"),
                SentenceItem("c7_s7", 7, "Stillingen er på fuldtid", "این موقعیت شغلی تمام‌وقت است", listOf("Stillingen", "er", "på", "fuldtid"), listOf("این", "موقعیت", "شغلی", "تمام‌وقت", "است"), "fuldtid", listOf("kontor", "chef", "lærer"), "ستیلینگِن اِر پُ فولتیذ"),
                SentenceItem("c7_s8", 7, "Vi har fem ugers ferie om året", "ما سالی پنج هفته مرخصی داریم", listOf("Vi", "har", "fem", "ugers", "ferie", "om", "året"), listOf("ما", "سالی", "پنج", "هفته", "مرخصی", "داریم"), "ferie", listOf("løn", "chef", "læge"), "وی هار فِم اوگِرس فِریِه اُم اُرِذ")
            ),
            dialogue = listOf(
                DialogueTurn("Mads", "مدس", "👨🏼", "Velkommen til jobsamtalen! Fortæl lidt om din erfaring.", "به مصاحبه شغلی خوش آمدی! کمی از تجربه‌ات بگو.", "وِل کُمِن تِل یُب سَمتالِن! فُرتِل لِت اُم دین اِرفارینگ."),
                DialogueTurn("Hugo", "هیوگو", "🦢", "Jeg har arbejdet som udvikler i fire år og elsker teamwork.", "چهار سال به عنوان برنامه‌نویس کار کرده‌ام و عاشق کار تیمی هستم.", "یای هار آربایذِذ سُم اوذویکلِر ای فیرِه اُر."),
                DialogueTurn("Mads", "مدس", "👨🏼", "Det lyder rigtig spændende! Du passer godt til vores team.", "خیلی هیجان‌انگیز به نظر میاد! کاملاً به تیم ما می‌خوری.", "دِ لوذِر ریگتی سپِنِنِه!")
            )
        ),

        ChapterInfo(
            id = 8,
            worldId = 3,
            orderInWorld = 2,
            titleFa = "تحصیل، کلاس درس و مکالمات دانشگاهی",
            titleDa = "Uddannelse, undervisning og universitet",
            subtitleFa = "دانشگاه کپنهاگ، کتابخانه، امتحان و پرسیدن سوال",
            subtitleDa = "Københavns Universitet, bibliotek, eksamen og spørgsmål",
            grammarNotes = listOf(
                GrammarNote(
                    titleFa = "افعال کمکی: kan، skal، må",
                    titleDa = "Modalverber: kan, skal, må",
                    bodyFa = "فعل «kan» به معنای توانستن، «skal» به معنای باید/قرار است، و «må» به معنای اجازه داشتن است. فعل بعد از آن‌ها به صورت مصدر می‌آید.",
                    bodyDa = "Efter modalverber som kan, skal og vil står hovedverbet i infinitiv uden «at».",
                    exampleDa = "Jeg skal læse til eksamen.",
                    exampleFa = "باید برای امتحان درس بخوانم."
                ),
                GrammarNote(
                    titleFa = "پرسیدن برای فهمیدن بهتر در کلاس",
                    titleDa = "Spørgsmål i klassen",
                    bodyFa = "در کلاس یا دانشگاه هرگز از پرسیدن نترسید! بگویید «Kan du gentage det?» (می‌توانید تکرار کنید؟) یا «Hvad betyder det?» (معنی این چیست؟).",
                    bodyDa = "Brug «Hvad betyder det?» og «Kan du tale lidt langsommere?».",
                    exampleDa = "Undskyld, hvad betyder dette ord?",
                    exampleFa = "ببخشید، معنی این کلمه چیست؟"
                ),
                GrammarNote(
                    titleFa = "جمع بستن اسم‌ها",
                    titleDa = "Flertal af navneord",
                    bodyFa = "بیشتر اسم‌ها در دانمارکی با اضافه کردن -er یا -e جمع بسته می‌شوند: en bog -> bøger (کتاب‌ها)، en opgave -> opgaver (تکالیف).",
                    bodyDa = "De fleste navneord får -er eller -e i flertal: en opgave -> to opgaver.",
                    exampleDa = "Vi låner bøger på biblioteket.",
                    exampleFa = "ما از کتابخانه کتاب امانت می‌گیریم."
                )
            ),
            vocabulary = listOf(
                VocabItem("c8_v1", 8, "Universitet", "اونیوِرسیتِت", "دانشگاه", "🎓"),
                VocabItem("c8_v2", 8, "Studerende", "ستودِرنِه", "دانشجو", "🧑‍🎓"),
                VocabItem("c8_v3", 8, "Bibliotek", "بیبلیوتِک", "کتابخانه", "📚"),
                VocabItem("c8_v4", 8, "Bog", "بُگ", "کتاب", "📖"),
                VocabItem("c8_v5", 8, "Opgave", "اُپگاوِه", "تکلیف / تمرین", "📝"),
                VocabItem("c8_v6", 8, "Eksamen", "اِکسامِن", "امتحان", "📋"),
                VocabItem("c8_v7", 8, "Spørgsmål", "سپُرس‌مُل", "سوال", "❓"),
                VocabItem("c8_v8", 8, "Svar", "سوار", "پاسخ", "💡"),
                VocabItem("c8_v9", 8, "Undervisning", "اُنِرویسنینگ", "کلاس درس / آموزش", "🏫"),
                VocabItem("c8_v10", 8, "Forelæsning", "فُرِلِسنینگ", "سخنرانی درسی دانشگاه", "🎙️"),
                VocabItem("c8_v11", 8, "Karakter", "کاراکتِر", "نمره", "⭐"),
                VocabItem("c8_v12", 8, "At læse", "اَت لِسِه", "خواندن / مطالعه کردن", "👀"),
                VocabItem("c8_v13", 8, "At skrive", "اَت سکریوِه", "نوشتن", "✍️"),
                VocabItem("c8_v14", 8, "At forstå", "اَت فُرستُ", "فهمیدن", "🧠")
            ),
            sentences = listOf(
                SentenceItem("c8_s1", 8, "Jeg studerer på universitetet", "من در دانشگاه تحصیل می‌کنم", listOf("Jeg", "studerer", "på", "universitetet"), listOf("من", "در", "دانشگاه", "تحصیل", "می‌کنم"), "universitetet", listOf("svar", "karakter", "bog"), "یای ستودِرِر پُ اونیوِرسیتِتِذ"),
                SentenceItem("c8_s2", 8, "Vi læser sammen på biblioteket", "ما با هم در کتابخانه مطالعه می‌کنیم", listOf("Vi", "læser", "sammen", "på", "biblioteket"), listOf("ما", "با", "هم", "در", "کتابخانه", "مطالعه", "می‌کنیم"), "biblioteket", listOf("eksamen", "svar", "opgave"), "وی لِسِر سَمِن پُ بیبلیوتِکِذ"),
                SentenceItem("c8_s3", 8, "Jeg har et spørgsmål til læreren", "یک سوال از استاد دارم", listOf("Jeg", "har", "et", "spørgsmål", "til", "læreren"), listOf("یک", "سوال", "از", "استاد", "دارم"), "spørgsmål", listOf("bibliotek", "karakter", "bog"), "یای هار اِت سپُرس‌مُل تِل لِرِرِن"),
                SentenceItem("c8_s4", 8, "Eksamen starter klokken ni", "امتحان ساعت نه شروع می‌شود", listOf("Eksamen", "starter", "klokken", "ni"), listOf("امتحان", "ساعت", "نه", "شروع", "می‌شود"), "Eksamen", listOf("Bog", "Svar", "Karakter"), "اِکسامِن ستارتِر کلُکِن نی"),
                SentenceItem("c8_s5", 8, "Kan du forklare opgaven igen?", "می‌توانی تکلیف را دوباره توضیح دهی؟", listOf("Kan", "du", "forklare", "opgaven", "igen?"), listOf("می‌توانی", "تکلیف", "را", "دوباره", "توضیح", "دهی؟"), "opgaven", listOf("biblioteket", "karakteren", "svar"), "کَن دو فُرکلارِه اُپگاوِن ایگِن؟"),
                SentenceItem("c8_s6", 8, "Jeg forstår nu, tusind tak", "الان متوجه شدم، خیلی ممنون", listOf("Jeg", "forstår", "nu,", "tusind", "tak"), listOf("الان", "متوجه", "شدم،", "خیلی", "ممنون"), "forstår", listOf("skriver", "læser", "svar"), "یای فُرستُر نو، توسِن تاک"),
                SentenceItem("c8_s7", 8, "Hun skriver en spændende opgave", "او یک مقاله هیجان‌انگیز می‌نویسد", listOf("Hun", "skriver", "en", "spændende", "opgave"), listOf("او", "یک", "مقاله", "هیجان‌انگیز", "می‌نویسد"), "skriver", listOf("forstår", "eksamen", "svar"), "هون سکریوِر اِن سپِنِنِه اُپگاوِه"),
                SentenceItem("c8_s8", 8, "Han fik en rigtig god karakter", "او نمره خیلی خوبی گرفت", listOf("Han", "fik", "en", "rigtig", "god", "karakter"), listOf("او", "نمره", "خیلی", "خوبی", "گرفت"), "karakter", listOf("bibliotek", "spørgsmål", "forelæsning"), "هَن فیک اِن ریگتی گو کاراکتِر")
            ),
            dialogue = listOf(
                DialogueTurn("Sofie", "سوفی", "👩🏻", "Skal vi læse til eksamen på biblioteket i dag?", "امروز برای امتحان توی کتابخانه درس بخونیم؟", "سکَل وی لِسِه تِل اِکسامِن پُ بیبلیوتِکِذ ای دَ؟"),
                DialogueTurn("Kasper", "کاسپر", "👨🏻", "Ja, god idé! Jeg tager mine noter og bøger med.", "آره، ایده خوبیه! جزوه‌ها و کتاب‌هامو میارم.", "یا، گو ایدِ! یای تَیِر مینِه نُتِر اُ بُگِر مِذ."),
                DialogueTurn("Sofie", "سوفی", "👩🏻", "Perfekt! Så bliver vi helt klar til forelæsningen.", "عالیه! اینطوری برای کلاس کاملاً آماده می‌شیم.", "پِرفِکت! سُ بلیوِر وی هِلت کلار تِل فُرِلِسنینگِن.")
            )
        )
    )
}
