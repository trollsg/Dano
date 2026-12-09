package com.example.data

import com.example.model.HugoShopAccessory
import com.example.model.InteractiveStory
import com.example.model.LeagueCompetitor
import com.example.model.RoleplayChoice
import com.example.model.RoleplayScenario
import com.example.model.RoleplayTurn
import com.example.model.StoryStep
import com.example.model.StreakGoalReward

object StoriesRoleplayData {

    val streakGoals: List<StreakGoalReward> = listOf(
        StreakGoalReward(7, 50, "هفته طلایی", "Gylden uge", "🔥"),
        StreakGoalReward(14, 100, "دو هفته پیوسته", "To uger i træk", "⚡"),
        StreakGoalReward(30, 200, "استاد یک‌ماهه", "Månedens mester", "👑"),
        StreakGoalReward(100, 500, "افسانه صدروزه", "100-dages legende", "💎")
    )

    val hugoAccessories: List<HugoShopAccessory> = listOf(
        HugoShopAccessory(
            id = "viking_hat",
            titleFa = "کلاه وایکینگ",
            titleDa = "Vikingehjelm",
            descFa = "کلاه افسانه‌ای شمال برای هیوگو",
            descDa = "Nordisk hjelm til Hugo",
            priceRubies = 120,
            emoji = "🛡️"
        ),
        HugoShopAccessory(
            id = "golden_glasses",
            titleFa = "عینک طلایی",
            titleDa = "Gyldne briller",
            descFa = "عینک هوشمند و شیک برای هیوگو",
            descDa = "Stilfulde gyldne briller til Hugo",
            priceRubies = 90,
            emoji = "👓"
        ),
        HugoShopAccessory(
            id = "red_bowtie",
            titleFa = "پاپیون سلطنتی",
            titleDa = "Kongelig butterfly",
            descFa = "پاپیون قرمز مجلسی کپنهاگی",
            descDa = "Elegant rød butterfly fra København",
            priceRubies = 75,
            emoji = "🎀"
        ),
        HugoShopAccessory(
            id = "nordic_beret",
            titleFa = "کلاه برت هنرمند",
            titleDa = "Kunstnerbaret",
            descFa = "کلاه شیک کافه‌های نیهاون",
            descDa = "Smart baret fra Nyhavns caféer",
            priceRubies = 110,
            emoji = "🎨"
        ),
        HugoShopAccessory(
            id = "aurora_cape",
            titleFa = "شنل شفق قطبی",
            titleDa = "Nordlyskappe",
            descFa = "شنل درخشان برای یادگیرندگان افسانه‌ای",
            descDa = "Glødende kappe til legendariske elever",
            priceRubies = 180,
            emoji = "✨"
        )
    )

    /**
     * Rich Danish → Persian word-level glossary for inline dotted-underline word hints!
     */
    private val baseGlossary: Map<String, String> = mapOf(
        "jeg" to "من",
        "du" to "تو",
        "han" to "او (مذکر)",
        "hun" to "او (مونث)",
        "vi" to "ما",
        "i" to "شما / در",
        "de" to "آن‌ها",
        "det" to "آن / این",
        "den" to "آن",
        "er" to "هست / هستم / هستی",
        "har" to "دارد / دارم",
        "kan" to "می‌تواند / می‌توانم",
        "vil" to "می‌خواهد / می‌خواهم",
        "skal" to "باید / خواهم",
        "må" to "اجازه دارد / باید",
        "gerne" to "با کمال میل / لطفاً",
        "ikke" to "نه / نیست (منفی‌ساز)",
        "ja" to "بله",
        "nej" to "نه",
        "og" to "و",
        "eller" to "یا",
        "men" to "اما / ولی",
        "fordi" to "چون / زیرا",
        "at" to "که / به (مصدرساز)",
        "en" to "یک (مذکر/مونث)",
        "et" to "یک (خنثی)",
        "på" to "روی / در",
        "til" to "به / برای",
        "fra" to "از",
        "med" to "با",
        "for" to "برای",
        "af" to "از",
        "om" to "درباره / در",
        "ved" to "کنار / می‌داند",
        "her" to "اینجا",
        "der" to "آنجا",
        "nu" to "الان / اکنون",
        "i dag" to "امروز",
        "dag" to "روز",
        "morgen" to "صبح / فردا",
        "aften" to "عصر / شب",
        "nat" to "شب",
        "hej" to "سلام",
        "godmorgen" to "صبح بخیر",
        "godaften" to "عصر بخیر",
        "farvel" to "خداحافظ",
        "vi ses" to "می‌بینمت",
        "tak" to "ممنون",
        "mange" to "خیلی / زیاد",
        "undskyld" to "ببخشید",
        "hvad" to "چه / چی",
        "hvem" to "چه کسی",
        "hvor" to "کجا",
        "hvordan" to "چطور / چگونه",
        "hvornår" to "کی / چه زمانی",
        "hvorfor" to "چرا",
        "hedder" to "نام دارد / اسم است",
        "kommer" to "می‌آید / اهل است",
        "bor" to "زندگی می‌کند",
        "taler" to "صحبت می‌کند",
        "lærer" to "یاد می‌گیرد",
        "forstår" to "می‌فهمد",
        "spiser" to "می‌خورد",
        "drikker" to "می‌نوشد",
        "køber" to "می‌خرد",
        "arbejder" to "کار می‌کند",
        "studerer" to "تحصیل می‌کند",
        "cykler" to "دوچرخه‌سواری می‌کند",
        "går" to "می‌رود / قدم می‌زند",
        "ser" to "می‌بیند",
        "elsker" to "دوست دارد / عاشق است",
        "min" to "مال من",
        "mit" to "مال من (خنثی)",
        "mine" to "مال من (جمع)",
        "din" to "مال تو",
        "dit" to "مال تو (خنثی)",
        "vores" to "مال ما",
        "meget" to "خیلی / بسیار",
        "godt" to "خوب",
        "god" to "خوب",
        "dejligt" to "دلپذیر / عالی",
        "hyggeligt" to "دنج و صمیمی",
        "hygge" to "آرامش و صمیمیت دانمارکی",
        "kaffe" to "قهوه",
        "te" to "چای",
        "vand" to "آب",
        "brød" to "نان",
        "mad" to "غذا",
        "mælk" to "شیر",
        "regningen" to "صورتحساب",
        "københavn" to "کپنهاگ",
        "danmark" to "دانمارک",
        "dansk" to "دانمارکی",
        "persisk" to "فارسی",
        "iran" to "ایران",
        "ven" to "دوست",
        "familie" to "خانواده",
        "hus" to "خانه",
        "lejlighed" to "آپارتمان",
        "skole" to "مدرسه",
        "universitet" to "دانشگاه",
        "arbejde" to "کار",
        "cykel" to "دوچرخه",
        "tog" to "قطار",
        "bus" to "اتوبوس",
        "station" to "ایستگاه",
        "læge" to "پزشک",
        "apotek" to "داروخانه",
        "vejr" to "آب‌وهوا",
        "sol" to "خورشید / آفتاب",
        "regn" to "باران",
        "sne" to "برف",
        "koldt" to "سرد",
        "varmt" to "گرم",
        "kroner" to "کرون (واحد پول دانمارک)",
        "koster" to "قیمت دارد",
        "hjælp" to "کمک",
        "hjælpe" to "کمک کردن",
        "velkommen" to "خوش آمدی",
        "selv" to "خودت / خواهش می‌کنم",
        "lige" to "دقیقاً / مستقیم",
        "tillykke" to "تبریک",
        "lidt" to "کمی",
        "altid" to "همیشه",
        "aldrig" to "هرگز",
        "ofte" to "اغلب",
        "gerne" to "با میل / لطفاً",
        "have" to "داشتن",
        "være" to "بودن",
        "gå" to "رفتن",
        "komme" to "آمدن",
        "spise" to "خوردن",
        "drikke" to "نوشیدن",
        "sove" to "خوابیدن",
        "læse" to "خواندن",
        "skrive" to "نوشتن",
        "finde" to "پیدا کردن",
        "bruge" to "استفاده کردن",
        "tid" to "زمان / وقت",
        "klokken" to "ساعت",
        "mandag" to "دوشنبه",
        "fredag" to "جمعه",
        "weekend" to "آخر هفته",
        "navn" to "نام / اسم",
        "sprog" to "زبان",
        "by" to "شهر",
        "land" to "کشور",
        "bog" to "کتاب",
        "bord" to "میز",
        "stol" to "صندلی",
        "nøgle" to "کلید",
        "billet" to "بلیط"
    )

    private val combinedGlossary: Map<String, String> by lazy {
        val map = LinkedHashMap<String, String>(baseGlossary)
        CurriculumData.allVocabulary.forEach { v ->
            val key = v.danish.trim().lowercase()
            if (!map.containsKey(key)) {
                map[key] = v.persian
            }
            // Also index single words when vocab is "en/et <word>"
            val parts = key.split(" ")
            if (parts.size == 2 && (parts[0] == "en" || parts[0] == "et")) {
                if (!map.containsKey(parts[1])) {
                    map[parts[1]] = v.persian
                }
            }
        }
        map
    }

    fun lookupPersianMeaning(rawWord: String): String? {
        val clean = rawWord.trim()
            .trim(',', '.', '!', '?', '«', '»', '"', ':', ';', '(', ')')
            .lowercase()
        if (clean.isBlank()) return null
        combinedGlossary[clean]?.let { return it }

        // Handle Danish definite suffixes (-en, -et, -ne, -ene) & plural (-er, -e)
        val suffixes = listOf("ene", "erne", "en", "et", "er", "ne", "e", "s")
        for (suf in suffixes) {
            if (clean.length > suf.length + 2 && clean.endsWith(suf)) {
                val stem = clean.dropLast(suf.length)
                combinedGlossary[stem]?.let { meaning ->
                    return if (suf == "en" || suf == "et") "$meaning (معرفه: آن ...)" else meaning
                }
            }
        }
        return null
    }

    // ==================== 4 Interactive Short Stories ====================
    val stories: List<InteractiveStory> = listOf(
        InteractiveStory(
            id = "story_nyhavn_coffee",
            titleFa = "قهوه صبح در نیهاون",
            titleDa = "Morgenkaffe i Nyhavn",
            subtitleFa = "مکالمه گرم صبحگاهی کنار کانال رنگارنگ کپنهاگ",
            subtitleDa = "En hyggelig morgen ved kanalen i København",
            emoji = "☕",
            levelTagFa = "مقدماتی",
            levelTagDa = "Begynder",
            xpReward = 45,
            steps = listOf(
                StoryStep.Line("میا", "Mia", "👩‍🎨", "Godmorgen! Hvor er det dejligt vejr i dag!", "صبح بخیر! امروز چه هوای دلپذیری است!"),
                StoryStep.Line("آرش", "Arash", "🧑", "Godmorgen, Mia! Ja, solen skinner over Nyhavn.", "صبح بخیر میا! بله، آفتاب روی نیهاون می‌تابد."),
                StoryStep.Line("میا", "Mia", "👩‍🎨", "Vil du have en kop varm kaffe eller te?", "یک فنجان قهوه داغ می‌خواهی یا چای؟"),
                StoryStep.Question(
                    promptFa = "میا به آرش چه پیشنهادی داد؟",
                    promptDa = "Hvad tilbyder Mia til Arash?",
                    optionsFa = listOf("یک فنجان قهوه یا چای", "یک بلیط قطار", "یک دوچرخه جدید"),
                    optionsDa = listOf("En kop kaffe eller te", "En togbillet", "En ny cykel"),
                    correctIndex = 0
                ),
                StoryStep.Line("آرش", "Arash", "🧑", "Jeg vil gerne have en kop kaffe med mælk, tak!", "من لطفاً یک فنجان قهوه با شیر می‌خواهم، ممنون!"),
                StoryStep.Line("میا", "Mia", "👩‍🎨", "Og jeg tager varm te og friskt brød. Det er rigtig hygge!", "و من چای داغ و نان تازه برمی‌دارم. این واقعاً آرامش دانمارکی (هیوگه) است!"),
                StoryStep.Question(
                    promptFa = "آرش قهوه‌اش را با چه چیزی سفارش داد؟",
                    promptDa = "Hvordan vil Arash have sin kaffe?",
                    optionsFa = listOf("با آب سرد", "با شیر", "بدون فنجان"),
                    optionsDa = listOf("Med koldt vand", "Med mælk", "Uden kop"),
                    correctIndex = 1
                )
            )
        ),
        InteractiveStory(
            id = "story_hugo_bike",
            titleFa = "دوچرخه گمشده هیوگو",
            titleDa = "Hugos forsvundne cykel",
            subtitleFa = "ماجراجویی کوتاه در ایستگاه مرکزی قطار",
            subtitleDa = "Et lille eventyr ved Hovedbanegården",
            emoji = "🚲",
            levelTagFa = "مقدماتی",
            levelTagDa = "Begynder",
            xpReward = 50,
            steps = listOf(
                StoryStep.Line("هیوگو", "Hugo", "🦢", "Undskyld! Jeg kan ikke finde min røde cykel!", "ببخشید! نمی‌توانم دوچرخه قرمزم را پیدا کنم!"),
                StoryStep.Line("لوکاس", "Lukas", "👮", "Rolig, Hugo! Hvor stillede du den i morges?", "آرام باش هیوگو! امروز صبح کجا پارکش کردی؟"),
                StoryStep.Line("هیوگو", "Hugo", "🦢", "Ved stationen, lige ved siden af bageriet.", "کنار ایستگاه، دقیقاً بغل نانوایی."),
                StoryStep.Question(
                    promptFa = "دوچرخه هیوگو چه رنگی است؟",
                    promptDa = "Hvilken farve har Hugos cykel?",
                    optionsFa = listOf("آبی", "قرمز", "سبز"),
                    optionsDa = listOf("Blå", "Rød", "Grøn"),
                    correctIndex = 1
                ),
                StoryStep.Line("لوکاس", "Lukas", "👮", "Se derovre! Er det din cykel med det danske flag?", "آنجا را ببین! آیا آن دوچرخه با پرچم دانمارک مال توست؟"),
                StoryStep.Line("هیوگو", "Hugo", "🦢", "Ja! Mange tusind tak for hjælpen, Lukas!", "بله! هزار بار ممنون بابت کمکت، لوکاس!"),
                StoryStep.Question(
                    promptFa = "هیوگو دوچرخه‌اش را کجا گذاشته بود؟",
                    promptDa = "Hvor havde Hugo stillet sin cykel?",
                    optionsFa = listOf("کنار ایستگاه و نانوایی", "داخل دانشگاه", "در ساحل دریا"),
                    optionsDa = listOf("Ved stationen og bageriet", "På universitetet", "På stranden"),
                    correctIndex = 0
                )
            )
        ),
        InteractiveStory(
            id = "story_first_day_uni",
            titleFa = "اولین روز دانشگاه کپنهاگ",
            titleDa = "Første dag på universitetet",
            subtitleFa = "آشنایی با همکلاسی جدید و تمرین زبان دانمارکی",
            subtitleDa = "Mød en ny studiekammerat på campus",
            emoji = "🎓",
            levelTagFa = "متوسط",
            levelTagDa = "Mellemniveau",
            xpReward = 55,
            steps = listOf(
                StoryStep.Line("سارا", "Sara", "👩‍🎓", "Hej! Jeg hedder Sara. Er du også ny her?", "سلام! اسم من ساراست. تو هم اینجا تازه‌واردی؟"),
                StoryStep.Line("فریجا", "Freja", "🧑‍🎓", "Hej Sara! Jeg hedder Freja. Ja, jeg studerer her fra i dag.", "سلام سارا! اسم من فریاست. بله، از امروز اینجا تحصیل می‌کنم."),
                StoryStep.Line("سارا", "Sara", "👩‍🎓", "Jeg kommer fra Iran, og jeg lærer dansk hver dag.", "من اهل ایران هستم و هر روز دانمارکی یاد می‌گیرم."),
                StoryStep.Question(
                    promptFa = "سارا هر روز چه کاری انجام می‌دهد؟",
                    promptDa = "Hvad gør Sara hver dag?",
                    optionsFa = listOf("دانمارکی یاد می‌گیرد", "سفر دریایی می‌رود", "کیک می‌پزد"),
                    optionsDa = listOf("Hun lærer dansk", "Hun sejler på havet", "Hun bager kage"),
                    correctIndex = 0
                ),
                StoryStep.Line("فریجا", "Freja", "🧑‍🎓", "Du taler allerede rigtig godt dansk! Skal vi læse sammen efter timen?", "تو همین الان هم خیلی خوب دانمارکی حرف می‌زنی! بعد از کلاس با هم درس بخوانیم؟"),
                StoryStep.Line("سارا", "Sara", "👩‍🎓", "Ja, meget gerne! Det lyder fantastisk.", "بله، با کمال میل! فوق‌العاده به نظر می‌رسد."),
                StoryStep.Question(
                    promptFa = "فریا بعد از کلاس چه پیشنهادی به سارا داد؟",
                    promptDa = "Hvad foreslår Freja efter timen?",
                    optionsFa = listOf("با هم درس بخوانند", "به فرودگاه بروند", "دوچرخه بخرند"),
                    optionsDa = listOf("At læse sammen", "At tage til lufthavnen", "At købe en cykel"),
                    correctIndex = 0
                )
            )
        ),
        InteractiveStory(
            id = "story_aurora_night",
            titleFa = "شب شفق قطبی در شمال",
            titleDa = "Nordlysnat i nord",
            subtitleFa = "سفر رویایی زمستانی زیر آسمان سبز شمال",
            subtitleDa = "En magisk vinteraften under stjernerne",
            emoji = "🌌",
            levelTagFa = "پیشرفته",
            levelTagDa = "Avanceret",
            xpReward = 65,
            steps = listOf(
                StoryStep.Line("امیر", "Amir", "🧥", "Det er koldt i aften, men himlen er helt klar!", "امشب هوا سرد است، اما آسمان کاملاً صاف است!"),
                StoryStep.Line("نورا", "Nora", "🧣", "Se op, Amir! Nordlyset danser over fjorden nu!", "بالا را ببین امیر! شفق قطبی الان بالای آبدره می‌رقصد!"),
                StoryStep.Line("امیر", "Amir", "🧥", "Hvor er det smukt! Grønt og blåt lys over hele himlen.", "چقدر زیباست! نور سبز و آبی در سرتاسر آسمان."),
                StoryStep.Question(
                    promptFa = "در آسمان چه اتفاقی در حال افتادن است؟",
                    promptDa = "Hvad sker der på himlen?",
                    optionsFa = listOf("باران شدید می‌بارد", "شفق قطبی می‌درخشد", "خورشید طلوع می‌کند"),
                    optionsDa = listOf("Det regner kraftigt", "Nordlyset lyser", "Solen står op"),
                    correctIndex = 1
                ),
                StoryStep.Line("نورا", "Nora", "🧣", "Lad os drikke varm kakao, mens vi ser på stjernerne.", "بیا در حالی که ستاره‌ها را تماشا می‌کنیم شکلات داغ بنوشیم."),
                StoryStep.Line("امیر", "Amir", "🧥", "Den bedste aften nogensinde! Tak for rejsen, Nora.", "بهترین شب تمام عمرم! ممنون بابت این سفر، نورا."),
                StoryStep.Question(
                    promptFa = "نورا و امیر هنگام تماشای ستاره‌ها چه می‌نوشند؟",
                    promptDa = "Hvad drikker de under stjernerne?",
                    optionsFa = listOf("شکلات داغ (کاکائو)", "آب پرتقال یخ", "سوپ گوجه"),
                    optionsDa = listOf("Varm kakao", "Kold appelsinjuice", "Tomatsuppe"),
                    correctIndex = 0
                )
            )
        )
    )

    // ==================== 4 Real-life Conversation Roleplays ====================
    val roleplays: List<RoleplayScenario> = listOf(
        RoleplayScenario(
            id = "rp_copenhagen_cafe",
            titleFa = "سفارش قهوه در کپنهاگ",
            titleDa = "Bestil kaffe i København",
            settingFa = "کافه دنج خیابان استرویه",
            settingDa = "En hyggelig café på Strøget",
            partnerNameFa = "باریستا (امیل)",
            partnerNameDa = "Barista (Emil)",
            partnerEmoji = "☕",
            xpReward = 50,
            turns = listOf(
                RoleplayTurn(
                    partnerDanish = "Hej og velkommen! Hvad må jeg give dig i dag?",
                    partnerPersian = "سلام و خوش آمدی! امروز چی برات بیارم؟",
                    promptFa = "می‌خواهی یک فنجان قهوه با شیر سفارش دهی:",
                    promptDa = "Du vil bestille en kop kaffe med mælk:",
                    choices = listOf(
                        RoleplayChoice(
                            danish = "Jeg vil gerne have en kaffe med mælk, tak.",
                            persian = "من لطفاً یک قهوه با شیر می‌خواهم، ممنون.",
                            feedbackFa = "دقیقاً مودبانه و کاملاً دانمارکی!",
                            feedbackDa = "Helt høfligt og naturligt dansk!"
                        ),
                        RoleplayChoice(
                            danish = "Hvor ligger togstationen?",
                            persian = "ایستگاه قطار کجاست؟",
                            feedbackFa = "این جمله برای پرسیدن آدرس است نه سفارش قهوه.",
                            feedbackDa = "Det spørger om vej til stationen, ikke om kaffe."
                        ),
                        RoleplayChoice(
                            danish = "Jeg sover meget godt.",
                            persian = "من خیلی خوب می‌خوابم.",
                            feedbackFa = "این پاسخ با سوال باریستا ارتباطی ندارد.",
                            feedbackDa = "Det passer ikke til baristaens spørgsmål."
                        )
                    ),
                    correctIndex = 0
                ),
                RoleplayTurn(
                    partnerDanish = "Vil du have den her eller til at tage med?",
                    partnerPersian = "اینجا میل می‌کنی یا بیرون‌بر می‌خواهی؟",
                    promptFa = "می‌خواهی همینجا بنشینی و بنوشی:",
                    promptDa = "Du vil gerne drikke den her:",
                    choices = listOf(
                        RoleplayChoice(
                            danish = "Farvel og god nat!",
                            persian = "خداحافظ و شب بخیر!",
                            feedbackFa = "هنوز قهوه‌ات را نگرفتی!",
                            feedbackDa = "Du har ikke fået din kaffe endnu!"
                        ),
                        RoleplayChoice(
                            danish = "Her, tak! Det er meget hyggeligt her.",
                            persian = "همینجا، ممنون! اینجا خیلی دنج است.",
                            feedbackFa = "عالی! استفاده از کلمه hyggeligt حس دانمارکی واقعی دارد.",
                            feedbackDa = "Super! Ordet «hyggeligt» lyder helt ægte dansk."
                        ),
                        RoleplayChoice(
                            danish = "Det regner i morgen.",
                            persian = "فردا باران می‌بارد.",
                            feedbackFa = "این درباره آب‌وهواست.",
                            feedbackDa = "Det handler om vejret."
                        )
                    ),
                    correctIndex = 1
                ),
                RoleplayTurn(
                    partnerDanish = "Det bliver 45 kroner. Værsgo, din kaffe!",
                    partnerPersian = "۴۵ کرون می‌شود. بفرما، قهوه‌ات!",
                    promptFa = "تشکر کن و روز خوبی آرزو کن:",
                    promptDa = "Sig tak og ønsk en god dag:",
                    choices = listOf(
                        RoleplayChoice(
                            danish = "Mange tak! Hav en god dag!",
                            persian = "خیلی ممنون! روز خوبی داشته باشی!",
                            feedbackFa = "بی‌نقص! مکالمه کافه را مثل یک بومی انجام دادی.",
                            feedbackDa = "Perfekt! Du klarede cafésamtalen som en indfødt."
                        ),
                        RoleplayChoice(
                            danish = "Undskyld, jeg hedder Emil.",
                            persian = "ببخشید، اسم من امیل است.",
                            feedbackFa = "امیل اسم خود باریستاست!",
                            feedbackDa = "Emil er baristaens navn!"
                        )
                    ),
                    correctIndex = 0
                )
            )
        ),
        RoleplayScenario(
            id = "rp_new_neighbor",
            titleFa = "آشنایی با همسایه جدید",
            titleDa = "Mød din nye nabo",
            settingFa = "راهروی آپارتمان جدید در آرهوس",
            settingDa = "Opgangen i din nye lejlighed i Aarhus",
            partnerNameFa = "همسایه (سوفی)",
            partnerNameDa = "Nabo (Sofie)",
            partnerEmoji = "🏡",
            xpReward = 50,
            turns = listOf(
                RoleplayTurn(
                    partnerDanish = "Hej! Er du min nye nabo? Jeg hedder Sofie.",
                    partnerPersian = "سلام! آیا همسایه جدید منی؟ اسم من سوفی است.",
                    promptFa = "سلام کن و خودت را معرفی کن:",
                    promptDa = "Hils og præsentér dig selv:",
                    choices = listOf(
                        RoleplayChoice(
                            danish = "Hej Sofie! Ja, jeg er lige flyttet ind. Hyggeligt at møde dig!",
                            persian = "سلام سوفی! بله، تازه اسباب‌کشی کرده‌ام. از دیدنت خوشحالم!",
                            feedbackFa = "فوق‌العاده گرم و طبیعی!",
                            feedbackDa = "Varmt og helt naturligt!"
                        ),
                        RoleplayChoice(
                            danish = "Hvor meget koster brødet?",
                            persian = "نان چنده؟",
                            feedbackFa = "این سوال مخصوص نانوایی است.",
                            feedbackDa = "Det spørger man om hos bageren."
                        )
                    ),
                    correctIndex = 0
                ),
                RoleplayTurn(
                    partnerDanish = "Velkommen til huset! Sig til, hvis du har brug for hjælp.",
                    partnerPersian = "به ساختمان خوش آمدی! اگر به کمک نیاز داشتی حتماً بگو.",
                    promptFa = "از لطف همسایه‌ات تشکر کن:",
                    promptDa = "Tak din nabo for venligheden:",
                    choices = listOf(
                        RoleplayChoice(
                            danish = "Jeg forstår ikke brød.",
                            persian = "نان را نمی‌فهمم.",
                            feedbackFa = "این جمله بی‌ربط است.",
                            feedbackDa = "Den sætning passer ikke her."
                        ),
                        RoleplayChoice(
                            danish = "Tusind tak, Sofie! Det er meget sødt af dig.",
                            persian = "هزار بار ممنون سوفی! خیلی لطف داری.",
                            feedbackFa = "عالی! عبارت «Det er meget sødt af dig» در دانمارکی بسیار رایج است.",
                            feedbackDa = "Flot! «Det er meget sødt af dig» bruges hele tiden på dansk."
                        )
                    ),
                    correctIndex = 1
                )
            )
        ),
        RoleplayScenario(
            id = "rp_doctor_visit",
            titleFa = "وقت گرفتن از پزشک",
            titleDa = "Bestil tid hos lægen",
            settingFa = "کلینیک درمانی محله",
            settingDa = "Den lokale lægeklinik",
            partnerNameFa = "منشی کلینیک (مادس)",
            partnerNameDa = "Sekretær (Mads)",
            partnerEmoji = "🩺",
            xpReward = 60,
            turns = listOf(
                RoleplayTurn(
                    partnerDanish = "Goddag, lægeklinikken! Hvordan kan jeg hjælpe dig?",
                    partnerPersian = "روز بخیر، کلینیک پزشکی! چطور می‌توانم کمکتان کنم؟",
                    promptFa = "بگو می‌خواهی برای فردا وقت پزشک بگیری:",
                    promptDa = "Sig at du gerne vil bestille tid i morgen:",
                    choices = listOf(
                        RoleplayChoice(
                            danish = "Jeg vil gerne bestille en tid hos lægen i morgen.",
                            persian = "لطفاً می‌خواهم برای فردا وقت پزشک بگیرم.",
                            feedbackFa = "عالی! ساختار «bestille en tid» دقیقاً اصطلاح صحیح است.",
                            feedbackDa = "Perfekt! «Bestille en tid» er det helt rigtige udtryk."
                        ),
                        RoleplayChoice(
                            danish = "Jeg elsker solskin og is.",
                            persian = "من آفتاب و بستنی دوست دارم.",
                            feedbackFa = "این جمله ربطی به وقت گرفتن از پزشک ندارد.",
                            feedbackDa = "Det passer ikke til lægeklinikken."
                        )
                    ),
                    correctIndex = 0
                ),
                RoleplayTurn(
                    partnerDanish = "Vi har en ledig tid klokken ti i morgen. Passer det?",
                    partnerPersian = "فردا ساعت ده یک وقت خالی داریم. مناسب است؟",
                    promptFa = "تایید کن که ساعت ده عالی است:",
                    promptDa = "Bekræft at klokken ti passer fint:",
                    choices = listOf(
                        RoleplayChoice(
                            danish = "Ja, klokken ti passer perfekt. Mange tak!",
                            persian = "بله، ساعت ده کاملاً مناسب است. خیلی ممنون!",
                            feedbackFa = "آفرین! حالا وقت پزشکت با موفقیت ثبت شد.",
                            feedbackDa = "Godt gået! Din tid hos lægen er nu bestilt."
                        ),
                        RoleplayChoice(
                            danish = "Hvor bor du?",
                            persian = "کجا زندگی می‌کنی؟",
                            feedbackFa = "باید زمان قرار را تایید کنی.",
                            feedbackDa = "Du skal bekræfte tidspunktet."
                        )
                    ),
                    correctIndex = 0
                )
            )
        ),
        RoleplayScenario(
            id = "rp_train_ticket",
            titleFa = "خرید بلیط قطار در ایستگاه",
            titleDa = "Køb togbillet på stationen",
            settingFa = "ایستگاه مرکزی کپنهاگ",
            settingDa = "Københavns Hovedbanegård",
            partnerNameFa = "متصدی ایستگاه (آنا)",
            partnerNameDa = "Stationsmedarbejder (Anna)",
            partnerEmoji = "🚆",
            xpReward = 55,
            turns = listOf(
                RoleplayTurn(
                    partnerDanish = "Hej! Hvor skal du rejse hen i dag?",
                    partnerPersian = "سلام! امروز کجا می‌خواهی سفر کنی؟",
                    promptFa = "بگو یک بلیط برای اودنسه می‌خواهی:",
                    promptDa = "Sig at du vil have en billet til Odense:",
                    choices = listOf(
                        RoleplayChoice(
                            danish = "En billet til Odense, tak.",
                            persian = "لطفاً یک بلیط به مقصد اودنسه.",
                            feedbackFa = "کاملاً دقیق و کوتاه!",
                            feedbackDa = "Helt præcist og klart!"
                        ),
                        RoleplayChoice(
                            danish = "God nat, jeg spiser morgenmad.",
                            persian = "شب بخیر، صبحانه می‌خورم.",
                            feedbackFa = "جمله متناقض و نامرتبط با ایستگاه قطار است.",
                            feedbackDa = "Den sætning passer ikke på stationen."
                        )
                    ),
                    correctIndex = 0
                ),
                RoleplayTurn(
                    partnerDanish = "Toget kører fra spor 4 om fem minutter. God rejse!",
                    partnerPersian = "قطار پنج دقیقه دیگر از سکوی ۴ حرکت می‌کند. سفر خوبی داشته باشی!",
                    promptFa = "تشکر کن و خداحافظی کن:",
                    promptDa = "Sig tak og farvel:",
                    choices = listOf(
                        RoleplayChoice(
                            danish = "Mange tak! Farvel!",
                            persian = "خیلی ممنون! خداحافظ!",
                            feedbackFa = "عالی! به موقع به قطار رسیدی.",
                            feedbackDa = "Super! Du når toget til tiden."
                        ),
                        RoleplayChoice(
                            danish = "Jeg har ikke en cykel.",
                            persian = "من دوچرخه ندارم.",
                            feedbackFa = "اینجا باید تشکر کنی.",
                            feedbackDa = "Her skal du blot sige tak."
                        )
                    ),
                    correctIndex = 0
                )
            )
        )
    )

    // ==================== Smart Local Weekly League Competitors ====================
    fun buildWeeklyLeagueStandings(
        leagueTier: Int,
        userWeeklyXp: Int
    ): List<LeagueCompetitor> {
        val baseOffset = leagueTier * 140
        val bots = listOf(
            LeagueCompetitor("کیان", "Kian", "🦊", baseOffset + 320),
            LeagueCompetitor("میا", "Mia", "🦢", baseOffset + 265),
            LeagueCompetitor("پریسا", "Parisa", "🌸", baseOffset + 210),
            LeagueCompetitor("لوکاس", "Lukas", "🚲", baseOffset + 165),
            LeagueCompetitor("نیما", "Nima", "🧭", baseOffset + 125),
            LeagueCompetitor("سوفی", "Sofie", "☕", baseOffset + 90),
            LeagueCompetitor("سهیل", "Soheil", "🎯", baseOffset + 60),
            LeagueCompetitor("امیل", "Emil", "🌊", baseOffset + 35),
            LeagueCompetitor("آوا", "Ava", "⭐", baseOffset + 15)
        )
        val user = LeagueCompetitor(
            nameFa = "تو (شما)",
            nameDa = "Dig",
            avatarEmoji = "👑",
            weeklyXp = userWeeklyXp,
            isCurrentUser = true
        )
        return (bots + user).sortedByDescending { it.weeklyXp }
    }
}
