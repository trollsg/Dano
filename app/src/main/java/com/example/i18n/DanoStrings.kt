package com.example.i18n

import com.example.model.AppLanguage
import com.example.model.CurrentLevel
import com.example.model.DailyGoalOption
import com.example.model.LearningGoal

object DanoStrings {

    fun formatNumber(number: Int, lang: AppLanguage): String =
        formatDigits(number.toString(), lang)

    fun formatDigits(text: String, lang: AppLanguage): String {
        if (lang == AppLanguage.DA) return text
        val persianDigits = charArrayOf('۰', '۱', '۲', '۳', '۴', '۵', '۶', '۷', '۸', '۹')
        val sb = StringBuilder(text.length)
        for (ch in text) {
            if (ch in '0'..'9') {
                sb.append(persianDigits[ch - '0'])
            } else {
                sb.append(ch)
            }
        }
        return sb.toString()
    }

    fun pick(lang: AppLanguage, fa: String, da: String): String =
        if (lang == AppLanguage.FA) fa else da

    // Brand
    fun brandName(lang: AppLanguage) = pick(lang, "دانو", "Dano")
    fun brandTagline(lang: AppLanguage) = pick(
        lang,
        "یادگیری آسان و لذت‌بخش دانمارکی با هیوگو",
        "Lær dansk nemt og sjovt med Hugo"
    )

    // Bottom Navigation (4 clean tabs — no leaderboard!)
    fun tabHome(lang: AppLanguage) = pick(lang, "خانه", "Hjem")
    fun tabPractice(lang: AppLanguage) = pick(lang, "تمرین", "Øv")
    fun tabProfile(lang: AppLanguage) = pick(lang, "پروفایل", "Profil")
    fun tabSettings(lang: AppLanguage) = pick(lang, "تنظیمات", "Indstil.")

    // Onboarding
    fun welcomeSubtitle(lang: AppLanguage) = pick(
        lang,
        "سلام! من هیوگو هستم، همسفر تو در مسیر یادگیری زبان دانمارکی.",
        "Hej! Jeg er Hugo, din rejsemakker på dansk."
    )
    fun startJourney(lang: AppLanguage) = pick(lang, "شروع سفر یادگیری", "Start læringsrejsen")
    fun continueLabel(lang: AppLanguage) = pick(lang, "ادامه", "Fortsæt")
    fun backLabel(lang: AppLanguage) = pick(lang, "بازگشت", "Tilbage")
    fun letsGo(lang: AppLanguage) = pick(lang, "بزن بریم!", "Lad os komme i gang!")

    fun qGoalTitle(lang: AppLanguage) = pick(
        lang,
        "برای چه کاری می‌خوای دانمارکی یاد بگیری؟",
        "Hvorfor vil du gerne lære dansk?"
    )
    fun qLevelTitle(lang: AppLanguage) = pick(
        lang,
        "چقدر با زبان دانمارکی آشنایی داری؟",
        "Hvor godt kender du dansk i forvejen?"
    )
    fun qTimeTitle(lang: AppLanguage) = pick(
        lang,
        "روزانه چقدر می‌تونی درس بخونی؟",
        "Hvor meget tid kan du øve hver dag?"
    )

    fun goalLabel(goal: LearningGoal, lang: AppLanguage): String = when (goal) {
        LearningGoal.MIGRATION -> pick(lang, "مهاجرت و زندگی در دانمارک", "Flytte og bo i Danmark")
        LearningGoal.STUDY -> pick(lang, "تحصیل و دانشگاه", "Studier og universitet")
        LearningGoal.WORK -> pick(lang, "کار و درآمد", "Arbejde og karriere")
        LearningGoal.TRAVEL -> pick(lang, "سفر و تفریح", "Rejse og ferie")
        LearningGoal.CULTURE -> pick(lang, "آشنایی با فرهنگ و دوستی", "Kultur og venskab")
        LearningGoal.BRAIN -> pick(lang, "چالش ذهنی و سرگرمی", "Hjernetræning og sjov")
    }

    fun levelLabel(level: CurrentLevel, lang: AppLanguage): String = when (level) {
        CurrentLevel.ZERO -> pick(lang, "از صفر شروع می‌کنم", "Jeg starter helt fra bunden")
        CurrentLevel.SOME_WORDS -> pick(lang, "چند کلمه و عبارت بلدم", "Jeg kender nogle ord og udtryk")
        CurrentLevel.BASIC_CONVERSATION -> pick(lang, "کمی مکالمه بلدم", "Jeg kan føre korte samtaler")
    }

    fun levelDesc(level: CurrentLevel, lang: AppLanguage): String = when (level) {
        CurrentLevel.ZERO -> pick(
            lang,
            "شروع از دنیای ۱، فصل ۱ با کلمات تک‌کلمه‌ای و قدم‌به‌قدم",
            "Starter i Verden 1, Kapitel 1 med enkle enkeltord trin for trin"
        )
        CurrentLevel.SOME_WORDS -> pick(
            lang,
            "رد شدن از سلام‌های پایه و شروع مستقیم از فصل ۲ (معرفی و عبارات)",
            "Springer grundhilsner over og starter direkte i Kapitel 2"
        )
        CurrentLevel.BASIC_CONVERSATION -> pick(
            lang,
            "باز شدن خودکار دنیای ۱ و شروع مستقیم از دنیای ۲ (مکالمه روزمره)",
            "Åbner Verden 1 automatisk og starter direkte i Verden 2 (hverdagssamtale)"
        )
    }

    fun levelPlacementSummary(level: CurrentLevel, lang: AppLanguage): String = when (level) {
        CurrentLevel.ZERO -> pick(lang, "دنیای ۱ · فصل ۱ (مبتدی)", "Verden 1 · Kapitel 1 (Begynder)")
        CurrentLevel.SOME_WORDS -> pick(lang, "دنیای ۱ · فصل ۲ (آشنا)", "Verden 1 · Kapitel 2 (Let øvet)")
        CurrentLevel.BASIC_CONVERSATION -> pick(lang, "دنیای ۲ · فصل ۴ (مکالمه)", "Verden 2 · Kapitel 4 (Samtale)")
    }

    fun dailyOptionTitle(option: DailyGoalOption, lang: AppLanguage): String {
        val m = formatNumber(option.minutes, lang)
        return when (option) {
            DailyGoalOption.LIGHT -> pick(lang, "$m دقیقه در روز (سبک)", "$m min. om dagen (Let)")
            DailyGoalOption.REGULAR -> pick(lang, "$m دقیقه در روز (معمولی)", "$m min. om dagen (Normal)")
            DailyGoalOption.SERIOUS -> pick(lang, "$m دقیقه در روز (جدی)", "$m min. om dagen (Seriøs)")
            DailyGoalOption.PRO -> pick(lang, "$m دقیقه در روز (حرفه‌ای)", "$m min. om dagen (Intensiv)")
        }
    }

    fun dailyOptionSubtitle(option: DailyGoalOption, lang: AppLanguage): String {
        val lessons = formatNumber(option.suggestedLessons, lang)
        val exCount = formatNumber(option.exercisesPerLesson, lang)
        return pick(
            lang,
            "$lessons مرحله در روز · $exCount تمرین در هر مرحله",
            "$lessons trin om dagen · $exCount øvelser pr. trin"
        )
    }

    fun buildingPlanText(lang: AppLanguage) = pick(
        lang,
        "هیوگو داره مسیر واقعی تو رو شخصی‌سازی می‌کنه...",
        "Hugo tilpasser din personlige læringssti..."
    )
    fun planReadyTitle(lang: AppLanguage) = pick(
        lang,
        "مسیر اختصاصی تو آماده شد!",
        "Din personlige sti er klar!"
    )
    fun planStartPointLabel(lang: AppLanguage) = pick(lang, "نقطه شروع واقعی تو", "Dit startpunkt")
    fun planLessonsPerDay(lang: AppLanguage) = pick(lang, "هدف روزانه", "Dagligt mål")
    fun planExercisesPerLesson(lang: AppLanguage) = pick(lang, "تعداد تمرین هر مرحله", "Øvelser pr. trin")
    fun planGoalPackLabel(lang: AppLanguage) = pick(lang, "بسته واژگان اختصاصی", "Personlig ordpakke")
    fun planWorldEstimate(lang: AppLanguage) = pick(lang, "تخمین تسلط بر هر دنیا", "Estimeret tid pr. verden")
    fun planTotalEstimate(lang: AppLanguage) = pick(lang, "تخمین پایان مسیر باقی‌مانده", "Estimeret samlet tid")
    fun daysUnit(days: Int, lang: AppLanguage) = pick(
        lang,
        "${formatNumber(days, lang)} روز",
        "${formatNumber(days, lang)} dage"
    )
    fun lessonsUnit(count: Int, lang: AppLanguage) = pick(
        lang,
        "${formatNumber(count, lang)} مرحله",
        "${formatNumber(count, lang)} trin"
    )
    fun exercisesUnit(count: Int, lang: AppLanguage) = pick(
        lang,
        "${formatNumber(count, lang)} تمرین",
        "${formatNumber(count, lang)} øvelser"
    )
    fun rubiesUnit(count: Int, lang: AppLanguage) = pick(
        lang,
        "${formatNumber(count, lang)} یاقوت",
        "${formatNumber(count, lang)} rubiner"
    )

    // Home / Map & Top Bar (Zero XP, Zero Leaderboard!)
    fun selectWorld(lang: AppLanguage) = pick(lang, "انتخاب دنیا", "Vælg verden")
    fun worldLabel(id: Int, lang: AppLanguage) = pick(
        lang,
        "دنیای ${formatNumber(id, lang)}",
        "Verden ${formatNumber(id, lang)}"
    )
    fun chapterLabel(id: Int, lang: AppLanguage) = pick(
        lang,
        "فصل ${formatNumber(id, lang)}",
        "Kapitel ${formatNumber(id, lang)}"
    )
    fun stepLabel(step: Int, lang: AppLanguage) = pick(
        lang,
        "مرحله ${formatNumber(step, lang)}",
        "Trin ${formatNumber(step, lang)}"
    )
    fun personalFocusTitle(goal: LearningGoal, lang: AppLanguage) = pick(
        lang,
        "تمرین ویژه هدف تو: ${goalLabel(goal, lang)}",
        "Dit fokusmål: ${goalLabel(goal, lang)}"
    )
    fun personalFocusButton(lang: AppLanguage) = pick(lang, "شروع تمرین ویژه هدف", "Start målrettet øvelse")
    fun levelBadgeShort(level: CurrentLevel, lang: AppLanguage): String = when (level) {
        CurrentLevel.ZERO -> pick(lang, "مبتدی", "Begynder")
        CurrentLevel.SOME_WORDS -> pick(lang, "آشنا", "Let øvet")
        CurrentLevel.BASIC_CONVERSATION -> pick(lang, "مکالمه", "Samtale")
    }
    fun placedByLevelTag(lang: AppLanguage) = pick(lang, "ردشده با تعیین سطح", "Placeret via niveau")
    fun guidebookButton(lang: AppLanguage) = pick(lang, "راهنما", "Vejledning")
    fun guidebookTitle(lang: AppLanguage) = pick(lang, "نکات گرامری و کاربردی", "Grammatik og tips")
    fun closeLabel(lang: AppLanguage) = pick(lang, "بستن", "Luk")
    fun startStepLabel(lang: AppLanguage) = pick(lang, "شروع!", "Start!")
    fun reviewStepLabel(lang: AppLanguage) = pick(lang, "مرور دوباره", "Øv igen")
    fun legendaryTitle(lang: AppLanguage) = pick(lang, "سطح افسانه‌ای", "Legendarisk niveau")
    fun legendaryButton(lang: AppLanguage) = pick(lang, "چالش افسانه‌ای", "Legendarisk udfordring")
    fun legendaryCompletedBadge(lang: AppLanguage) = pick(lang, "افسانه‌ای شده", "Legendarisk fuldført")
    fun legendaryModeBadge(lang: AppLanguage) = pick(lang, "چالش افسانه‌ای", "Legendarisk udfordring")
    fun finalExamBadge(lang: AppLanguage) = pick(lang, "آزمون جامع پایان فصل", "Afsluttende kapitelprøve")
    fun goalFocusSessionBadge(goal: LearningGoal, lang: AppLanguage) = pick(
        lang,
        "تمرین اختصاصی · ${goalLabel(goal, lang)}",
        "Målrettet · ${goalLabel(goal, lang)}"
    )
    fun timedChallengeMapLabel(lang: AppLanguage) = pick(lang, "چالش سرعتی", "Hurtigudfordring")
    fun worldUnlockedTitle(lang: AppLanguage) = pick(lang, "دروازه دنیای جدید باز شد!", "Porten til en ny verden er åben!")
    fun worldUnlockedAction(lang: AppLanguage) = pick(lang, "ورود به دنیای جدید", "Træd ind i den nye verden")
    fun heartsRefillTitle(lang: AppLanguage) = pick(lang, "قلب‌های تو تمام شده!", "Du har ingen hjerter tilbage!")
    fun heartsRefillDesc(lang: AppLanguage) = pick(
        lang,
        "با یک تمرین مرور کوتاه یا از فروشگاه یاقوت، دوباره ۵ قلبت را پر کن.",
        "Fyld dine 5 hjerter op gratis med en hurtig øvelse eller i rubinbutikken."
    )
    fun startQuickRefill(lang: AppLanguage) = pick(lang, "مرور سریع (+۵ قلب)", "Hurtig øvelse (+5 hjerter)")
    fun refillHeartsHeader(lang: AppLanguage) = pick(lang, "تمرین پر کردن قلب‌ها", "Fyld hjerter op")

    // Exercise prompts & actions
    fun newWordLabel(lang: AppLanguage) = pick(lang, "واژه جدید", "Nyt ord")
    fun persianPronunciation(lang: AppLanguage) = pick(lang, "تلفظ تقریبی:", "Omtrentlig udtale:")
    fun persianMeaningLabel(lang: AppLanguage) = pick(lang, "معنی فارسی:", "Persisk betydning:")
    fun translateToDanish(lang: AppLanguage) = pick(lang, "به دانمارکی بساز:", "Byg på dansk:")
    fun translateToPersian(lang: AppLanguage) = pick(lang, "به فارسی ترجمه کن:", "Oversæt til persisk:")
    fun listeningPrompt(lang: AppLanguage) = pick(lang, "گوش بده و انتخاب کن:", "Lyt og vælg:")
    fun matchingPrompt(lang: AppLanguage) = pick(lang, "جفت‌ها را وصل کن:", "Par de matchende ord:")
    fun fillBlankPrompt(lang: AppLanguage) = pick(lang, "جای خالی را پر کن:", "Udfyld det manglende ord:")
    fun speechPrompt(lang: AppLanguage) = pick(lang, "به دانمارکی بگو:", "Sig på dansk:")
    fun checkAnswer(lang: AppLanguage) = pick(lang, "بررسی", "Tjek")
    fun gotItNext(lang: AppLanguage) = pick(lang, "بعدی", "Næste")
    fun tryAgain(lang: AppLanguage) = pick(lang, "تلاش مجدد", "Prøv igen")
    fun cantSpeakNow(lang: AppLanguage) = pick(lang, "فعلاً نمی‌تونم صحبت کنم", "Kan ikke tale nu")
    fun listeningNow(lang: AppLanguage) = pick(lang, "در حال شنیدن...", "Lytter...")
    fun micPermissionNeeded(lang: AppLanguage) = pick(
        lang,
        "اجازه میکروفون لازم است.",
        "Mikrofonadgang kræves."
    )
    fun speechUnavailable(lang: AppLanguage) = pick(
        lang,
        "تشخیص گفتار دانمارکی روی این دستگاه در دسترس نیست.",
        "Dansk talegenkendelse er ikke tilgængelig på denne enhed."
    )
    fun speechSimilarity(percent: Int, lang: AppLanguage) = pick(
        lang,
        "دقت تلفظ: ${formatNumber(percent, lang)}٪",
        "Udtalenøjagtighed: ${formatNumber(percent, lang)}%"
    )
    fun youSaid(text: String, lang: AppLanguage) = pick(
        lang,
        "شنیده شد: «$text»",
        "Hørt: «$text»"
    )
    fun explainMyAnswerButton(lang: AppLanguage) = pick(lang, "چرا اشتباه بود؟", "Hvorfor var det forkert?")
    fun explainMyAnswerTitle(lang: AppLanguage) = pick(lang, "نکته آموزشی هیوگو", "Hugos forklaring")
    fun audioNormalDesc(lang: AppLanguage) = pick(lang, "پخش عادی", "Normal hastighed")
    fun audioSlowDesc(lang: AppLanguage) = pick(lang, "پخش آهسته", "Langsom hastighed")

    fun correctBannerTitle(lang: AppLanguage, index: Int = 0): String {
        val faList = listOf("فوق‌العاده!", "دمت گرم!", "دقیقاً درسته!", "عالی زدی!", "آفرین!")
        val daList = listOf("Fantastisk!", "Godt gået!", "Helt rigtigt!", "Super flot!", "Perfekt!")
        val idx = (index.coerceAtLeast(0)) % faList.size
        return pick(lang, faList[idx], daList[idx])
    }
    fun comboStreakBanner(count: Int, lang: AppLanguage) = pick(
        lang,
        "${formatNumber(count, lang)} تا پشت سر هم! 🔥",
        "${formatNumber(count, lang)} i træk! 🔥"
    )
    fun accuracyLabel(lang: AppLanguage) = pick(lang, "دقت", "Nøjagtighed")
    fun earnedRubiesShortLabel(lang: AppLanguage) = pick(lang, "یاقوت", "Rubiner")
    fun wordsLearnedShortLabel(lang: AppLanguage) = pick(lang, "واژگان", "Ord")
    fun dailyStreakShortLabel(lang: AppLanguage) = pick(lang, "استریک", "Stime")
    fun wrongBannerTitle(lang: AppLanguage) = pick(lang, "دقیق نبود!", "Ikke helt rigtigt!")
    fun correctAnswerWas(ans: String, lang: AppLanguage) = pick(
        lang,
        "پاسخ درست: $ans",
        "Rigtigt svar: $ans"
    )
    fun lessonCompleteTitle(lang: AppLanguage) = pick(lang, "مرحله کامل شد!", "Trin gennemført!")
    fun legendaryCompleteTitle(lang: AppLanguage) = pick(lang, "سطح افسانه‌ای فتح شد!", "Legendarisk gennemført!")
    fun examPassedTitle(lang: AppLanguage) = pick(lang, "آزمون جامع فصل قبول شدی!", "Kapitelprøven bestået!")
    fun chestRubiesBonusLabel(rubies: Int, lang: AppLanguage) = pick(
        lang,
        "جایزه صندوقچه: +${formatNumber(rubies, lang)} یاقوت 💎",
        "Skattekistebonus: +${formatNumber(rubies, lang)} rubiner 💎"
    )
    fun streakCelebrationTitle(days: Int, lang: AppLanguage) = pick(
        lang,
        "${formatNumber(days, lang)} روز استریک!",
        "${formatNumber(days, lang)} dages stime!"
    )
    fun streakCelebrationSub(lang: AppLanguage) = pick(
        lang,
        "شعله یادگیری امروزت روشن شد! هر روز یک قدم نزدیک‌تر به دانمارکی روان.",
        "Dagens flamme er tændt! Hver dag bringer dig tættere på flydende dansk."
    )
    fun backToMap(lang: AppLanguage) = pick(lang, "بازگشت به نقشه", "Tilbage til kortet")
    fun exitLessonConfirm(lang: AppLanguage) = pick(
        lang,
        "می‌خوای خارج بشی؟ پیشرفت این مرحله ذخیره نمی‌شه.",
        "Vil du forlade dette trin? Fremgangen gemmes ikke."
    )
    fun stayHere(lang: AppLanguage) = pick(lang, "ادامه تمرین", "Bliv her")
    fun leaveLesson(lang: AppLanguage) = pick(lang, "خروج", "Forlad")

    // Streak Hub & Freeze
    fun streakHubTitle(lang: AppLanguage) = pick(lang, "مرکز استریک", "Stimecenter")
    fun streakDaysCounter(days: Int, lang: AppLanguage) = pick(
        lang,
        "${formatNumber(days, lang)} روز متوالی",
        "${formatNumber(days, lang)} dage i træk"
    )
    fun weeklyViewTab(lang: AppLanguage) = pick(lang, "هفتگی", "Uge")
    fun monthlyViewTab(lang: AppLanguage) = pick(lang, "ماهانه", "Måned")
    fun legendPracticed(lang: AppLanguage) = pick(lang, "تمرین‌شده", "Øvet")
    fun legendFrozen(lang: AppLanguage) = pick(lang, "محافظت‌شده", "Frosset")
    fun legendMissed(lang: AppLanguage) = pick(lang, "از دست‌رفته", "Misset")
    fun streakFreezeTitle(lang: AppLanguage) = pick(lang, "محافظ استریک", "Stimebeskyttelse")
    fun streakFreezeDesc(lang: AppLanguage) = pick(
        lang,
        "اگر یک روز تمرین نکنی، سپر یخی خودکار از شعله استریک تو محافظت می‌کند (حداکثر ۲ عدد).",
        "Hvis du springer en dag over, beskytter isskjoldet automatisk din stime (maks. 2)."
    )
    fun streakFreezeOwned(count: Int, lang: AppLanguage) = pick(
        lang,
        "موجودی: ${formatNumber(count, lang)} از ۲ سپر",
        "På lager: ${formatNumber(count, lang)} af 2"
    )
    fun streakGoalsTitle(lang: AppLanguage) = pick(lang, "اهداف و جوایز استریک", "Stimemål og belønninger")
    fun claimReward(lang: AppLanguage) = pick(lang, "دریافت جایزه", "Hent belønning")
    fun claimedLabel(lang: AppLanguage) = pick(lang, "دریافت شد", "Modtaget")

    // Ruby Shop
    fun shopTitle(lang: AppLanguage) = pick(lang, "فروشگاه یاقوت", "Rubinbutik")
    fun shopPowerupsSection(lang: AppLanguage) = pick(lang, "تقویت‌کننده‌ها", "Forstærkere")
    fun shopAccessoriesSection(lang: AppLanguage) = pick(lang, "اکسسوری‌های هیوگو", "Tilbehør til Hugo")
    fun shopBuyLabel(price: Int, lang: AppLanguage) = pick(
        lang,
        "خرید (${formatNumber(price, lang)})",
        "Køb (${formatNumber(price, lang)})"
    )
    fun shopOwnedFull(lang: AppLanguage) = pick(lang, "تکمیل", "Fuld")
    fun shopEquipLabel(lang: AppLanguage) = pick(lang, "پوشیدن", "Brug")
    fun shopEquippedLabel(lang: AppLanguage) = pick(lang, "فعال", "Aktiv")
    fun shopUnequipLabel(lang: AppLanguage) = pick(lang, "برداشتن", "Fjern")
    fun shopHeartRefillTitle(lang: AppLanguage) = pick(lang, "پر کردن کامل قلب‌ها", "Fyld alle hjerter")
    fun shopHeartRefillDesc(lang: AppLanguage) = pick(lang, "بازگرداندن فوری هر ۵ قلب", "Gendan straks alle 5 hjerter")
    fun shopTimeBoosterTitle(lang: AppLanguage) = pick(lang, "زمان اضافه (+۱۵ ثانیه)", "Ekstra tid (+15 sek.)")
    fun shopTimeBoosterDesc(lang: AppLanguage) = pick(lang, "۱۵ ثانیه زمان بیشتر در چالش‌های سرعتی", "15 sekunder ekstra i hurtigudfordringer")
    fun notEnoughRubies(lang: AppLanguage) = pick(lang, "یاقوت کافی نیست", "Ikke nok rubiner")

    // Practice Hub (5 sections + 20,000+ Full Dictionary)
    fun practiceTitle(lang: AppLanguage) = pick(lang, "مرکز تمرین", "Øvelsescenter")
    fun practiceMistakesTab(lang: AppLanguage) = pick(lang, "اشتباهات", "Fejl")
    fun practiceDictionaryTab(lang: AppLanguage) = pick(lang, "واژه‌نامه", "Ordbog")
    fun practiceAudioTab(lang: AppLanguage) = pick(lang, "شنیدار و گفتار", "Lyt & Tal")
    fun practiceStoriesTab(lang: AppLanguage) = pick(lang, "داستان‌ها", "Historier")
    fun practiceRoleplayTab(lang: AppLanguage) = pick(lang, "مکالمه", "Rollespil")
    fun quickMatchDictionaryBtn(lang: AppLanguage) = pick(lang, "تمرین تطبیق سریع واژگان", "Hurtig parringsøvelse")
    fun dictionaryAllWordsTab(count: Int, lang: AppLanguage) = pick(
        lang,
        "همه واژگان (${formatNumber(count, lang)})",
        "Alle ord (${formatNumber(count, lang)})"
    )
    fun dictionaryMyWordsTab(count: Int, lang: AppLanguage) = pick(
        lang,
        "یادگرفته‌شده (${formatNumber(count, lang)})",
        "Lærte ord (${formatNumber(count, lang)})"
    )
    fun dictionaryResultsBanner(shown: Int, total: Int, lang: AppLanguage) = pick(
        lang,
        "نمایش ${formatNumber(shown, lang)} واژه از گنجینه ${formatNumber(total, lang)} کلمه‌ای دانو",
        "Viser ${formatNumber(shown, lang)} af ${formatNumber(total, lang)} danske ord"
    )
    fun dedicatedListeningTitle(lang: AppLanguage) = pick(lang, "تمرین ویژه شنیداری", "Ren lytteøvelse")
    fun dedicatedListeningDesc(lang: AppLanguage) = pick(
        lang,
        "فقط گوش بده و کلمات و جملات دانمارکی را تشخیص بده",
        "Lyt kun og genkend danske ord og sætninger"
    )
    fun startListeningBtn(lang: AppLanguage) = pick(lang, "شروع تمرین شنیداری", "Start lytteøvelse")
    fun dedicatedSpeakingTitle(lang: AppLanguage) = pick(lang, "تمرین ویژه گفتاری", "Ren taleøvelse")
    fun storyCompletedBadge(lang: AppLanguage) = pick(lang, "خوانده شده", "Læst")
    fun roleplayCompletedBadge(lang: AppLanguage) = pick(lang, "کامل شده", "Fuldført")
    fun storyNextLine(lang: AppLanguage) = pick(lang, "خط بعدی", "Næste linje")
    fun storyFinishBtn(lang: AppLanguage) = pick(lang, "پایان داستان", "Afslut historie")
    fun roleplayFinishBtn(lang: AppLanguage) = pick(lang, "پایان مکالمه", "Afslut samtale")

    fun noMistakesTitle(lang: AppLanguage) = pick(lang, "هیچ اشتباه ثبت‌شده‌ای نداری!", "Ingen gemte fejl!")
    fun noMistakesDesc(lang: AppLanguage) = pick(
        lang,
        "کلماتی که اشتباه پاسخ دهی خودکار اینجا ذخیره می‌شوند.",
        "Ord du svarer forkert på, gemmes automatisk her."
    )
    fun startMistakeReview(lang: AppLanguage) = pick(lang, "شروع مرور اشتباهات", "Start fejlgennemgang")
    fun searchWordsHint(lang: AppLanguage) = pick(lang, "جستجو به فارسی یا دانمارکی در ۲۰٬۰۰۰+ واژه...", "Søg på dansk eller persisk i 20.000+ ord...")
    fun nextPhrase(lang: AppLanguage) = pick(lang, "بعدی", "Næste")
    fun prevPhrase(lang: AppLanguage) = pick(lang, "قبلی", "Forrige")

    // Timed Challenge
    fun timedChallengeTitle(lang: AppLanguage) = pick(lang, "چالش سرعتی ۶۰ ثانیه", "60-sekunders udfordring")
    fun timedTimeLeft(sec: Int, lang: AppLanguage) = pick(
        lang,
        "${formatNumber(sec, lang)} ثانیه",
        "${formatNumber(sec, lang)} sek."
    )
    fun timedMatchesCount(count: Int, lang: AppLanguage) = pick(
        lang,
        "${formatNumber(count, lang)} جفت درست",
        "${formatNumber(count, lang)} rigtige par"
    )
    fun timedUseBooster(count: Int, lang: AppLanguage) = pick(
        lang,
        "+۱۵ ثانیه (${formatNumber(count, lang)})",
        "+15 sek. (${formatNumber(count, lang)})"
    )
    fun timedFinishTitle(lang: AppLanguage) = pick(lang, "زمان تمام شد!", "Tiden er gået!")
    fun timedVictoryTitle(lang: AppLanguage) = pick(lang, "رکورد سرعتی عالی!", "Fantastisk fartrekord!")

    // Daily & Monthly Learning Goals (inside Profile, zero XP/leaderboard)
    fun dailyQuestsTitle(lang: AppLanguage) = pick(lang, "ماموریت‌های امروز", "Dagens missioner")
    fun monthlyChallengeTitle(lang: AppLanguage) = pick(lang, "چالش ماهانه دانو", "Månedens Dano-udfordring")
    fun monthlyChallengeProgress(done: Int, total: Int, lang: AppLanguage) = pick(
        lang,
        "${formatNumber(done, lang)} از ${formatNumber(total, lang)} ماموریت کامل‌شده",
        "${formatNumber(done, lang)} af ${formatNumber(total, lang)} missioner klaret"
    )
    fun monthlyBadgeName(lang: AppLanguage) = pick(lang, "نشان شفق ماهانه", "Månedens Nordlys-mærke")

    // Profile
    fun profileTitle(lang: AppLanguage) = pick(lang, "پروفایل من", "Min profil")
    fun dailyLessonsProgress(done: Int, target: Int, lang: AppLanguage) = pick(
        lang,
        "${formatNumber(done, lang)} از ${formatNumber(target, lang)} مرحله امروز",
        "${formatNumber(done, lang)} af ${formatNumber(target, lang)} trin i dag"
    )
    fun statStreak(lang: AppLanguage) = pick(lang, "روزهای متوالی", "Dage i træk")
    fun statLessons(lang: AppLanguage) = pick(lang, "مراحل تکمیل‌شده", "Fuldførte trin")
    fun statWords(lang: AppLanguage) = pick(lang, "واژگان یادگرفته‌شده", "Lærte ord")
    fun statLegendary(lang: AppLanguage) = pick(lang, "مراحل افسانه‌ای", "Legendariske trin")
    fun weeklyStreakTitle(lang: AppLanguage) = pick(lang, "تقویم هفتگی استریک", "Ugentlig stimekalender")
    fun myPlanTitle(lang: AppLanguage) = pick(lang, "برنامه یادگیری من", "Min læringsplan")
    fun editPlan(lang: AppLanguage) = pick(lang, "ویرایش سطح و هدف", "Rediger niveau og mål")
    fun badgesTitle(lang: AppLanguage) = pick(lang, "نشان‌ها و دستاوردها", "Mærker og præstationer")
    fun weekdayShort(dayIndexMon0: Int, lang: AppLanguage): String = when (dayIndexMon0 % 7) {
        0 -> pick(lang, "د", "Ma")
        1 -> pick(lang, "س", "Ti")
        2 -> pick(lang, "چ", "On")
        3 -> pick(lang, "پ", "To")
        4 -> pick(lang, "ج", "Fr")
        5 -> pick(lang, "ش", "Lø")
        else -> pick(lang, "ی", "Sø")
    }

    // Settings
    fun settingsTitle(lang: AppLanguage) = pick(lang, "تنظیمات", "Indstillinger")
    fun uiLanguageTitle(lang: AppLanguage) = pick(lang, "زبان رابط کاربری", "Grænsefladesprog")
    fun uiLanguageDesc(lang: AppLanguage) = pick(
        lang,
        "تغییر لحظه‌ای جهت صفحه، فونت و تمامی متون بین فارسی و دانمارکی",
        "Skift straks retning, skrifttype og tekst mellem persisk og dansk"
    )
    fun langPersianLabel() = "فارسی (راست‌به‌چپ)"
    fun langDanishLabel() = "Dansk (Venstre mod højre)"
    fun soundEffectsTitle(lang: AppLanguage) = pick(lang, "افکت‌های صوتی", "Lydeffekter")
    fun soundEffectsDesc(lang: AppLanguage) = pick(
        lang,
        "صدای دکمه‌ها، پاسخ‌ها و جشن پایان مرحله",
        "Kliklyde, svarlyde og fejring ved fuldførte trin"
    )
    fun wordTtsTitle(lang: AppLanguage) = pick(lang, "تلفظ لمسی کلمات", "Ordudtale ved tryk")
    fun wordTtsDesc(lang: AppLanguage) = pick(
        lang,
        "پخش فوری صدای دانمارکی هنگام لمس کلمات",
        "Afspil dansk lyd straks når du trykker på ord"
    )
    fun micToggleTitle(lang: AppLanguage) = pick(lang, "تمرین‌های میکروفون", "Mikrofonøvelser")
    fun micToggleDesc(lang: AppLanguage) = pick(
        lang,
        "فعال‌سازی تشخیص گفتار دانمارکی در مراحل",
        "Aktivér dansk talegenkendelse i lektioner"
    )
    fun studyPlanSectionTitle(lang: AppLanguage) = pick(lang, "سطح زبان، زمان مطالعه و هدف", "Niveau, studietid og mål")
    fun resetProgressButton(lang: AppLanguage) = pick(lang, "بازنشانی کامل پیشرفت", "Nulstil al fremgang")
    fun resetStep1Title(lang: AppLanguage) = pick(lang, "بازنشانی پیشرفت؟", "Nulstil fremgang?")
    fun resetStep1Body(lang: AppLanguage) = pick(
        lang,
        "آیا مطمئنی می‌خوای تمام مراحل، استریک و واژه‌نامه را پاک کنی؟",
        "Er du sikker på, at du vil slette alle trin, stime og ordbog?"
    )
    fun resetStep2Title(lang: AppLanguage) = pick(lang, "تایید نهایی (غیرقابل بازگشت)", "Endelig bekræftelse")
    fun resetStep2Body(lang: AppLanguage) = pick(
        lang,
        "با تایید این مرحله، اپلیکیشن به حالت روز اول برمی‌گردد.",
        "Når du bekræfter, nulstilles alt til dag ét."
    )
    fun confirmResetStep1(lang: AppLanguage) = pick(lang, "بله، ادامه بده", "Ja, fortsæt")
    fun confirmResetStep2(lang: AppLanguage) = pick(lang, "پاک کردن کامل اطلاعات", "Slet alt permanent")
    fun cancelLabel(lang: AppLanguage) = pick(lang, "انصراف", "Annuller")

    // Exact mandatory footer signature (verbatim, never translated)
    const val FOOTER_SIGNATURE_LINE_1 = "ساخته شده توسط امیرحسین با عشق 💙"
    const val FOOTER_SIGNATURE_LINE_2 = "2026©"
}
