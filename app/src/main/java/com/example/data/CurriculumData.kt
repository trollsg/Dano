package com.example.data

import com.example.model.BadgeInfo
import com.example.model.ChapterInfo
import com.example.model.LessonNode
import com.example.model.LessonType
import com.example.model.UserProgress
import com.example.model.VocabItem
import com.example.model.WorldAccessory
import com.example.model.WorldInfo

object CurriculumData {

    val worlds: List<WorldInfo> = listOf(
        WorldInfo(
            id = 1,
            titleFa = "دنیای آغاز",
            titleDa = "Begyndelsens Verden",
            themeDescFa = "روستای دنج دانمارکی، خانه‌های قرمز و جنگل شبانه",
            themeDescDa = "Hyggelig dansk landsby, røde huse og natteskov",
            accessory = WorldAccessory.VILLAGE_SCARF,
            chapterIds = listOf(1, 2, 3)
        ),
        WorldInfo(
            id = 2,
            titleFa = "دنیای روزمره",
            titleDa = "Hverdagens Verden",
            themeDescFa = "کانال نیهاون کپنهاگ، دوچرخه و کافه‌های شبانه",
            themeDescDa = "Nyhavn i København, cykler og hyggelige caféer",
            accessory = WorldAccessory.COPENHAGEN_BIKE,
            chapterIds = listOf(4, 5, 6)
        ),
        WorldInfo(
            id = 3,
            titleFa = "دنیای کار و تحصیل",
            titleDa = "Arbejde og Studier",
            themeDescFa = "دانشگاه کپنهاگ، کتابخانه مدرن و بندر",
            themeDescDa = "Københavns Universitet, moderne bibliotek og havn",
            accessory = WorldAccessory.UNIVERSITY_BOOKS,
            chapterIds = listOf(7, 8, 9)
        ),
        WorldInfo(
            id = 4,
            titleFa = "دنیای جامعه و زندگی",
            titleDa = "Samfund og Liv",
            themeDescFa = "قلعه‌های دانمارک، مترو و ساختمان‌های شهری",
            themeDescDa = "Danske slotte, metro og byliv",
            accessory = WorldAccessory.CASTLE_KEY,
            chapterIds = listOf(10, 11, 12)
        ),
        WorldInfo(
            id = 5,
            titleFa = "دنیای تسلط",
            titleDa = "Mesternes Verden",
            themeDescFa = "شفق قطبی درخشان بر فراز سواحل دانمارک",
            themeDescDa = "Strålende nordlys over de danske kyster",
            accessory = WorldAccessory.AURORA_CROWN,
            chapterIds = listOf(13, 14, 15)
        )
    )

    val chapters: List<ChapterInfo> =
        CurriculumBankPart1.chapters1To8 + CurriculumBankPart2.chapters9To15

    val chaptersById: Map<Int, ChapterInfo> = chapters.associateBy { it.id }
    val worldsById: Map<Int, WorldInfo> = worlds.associateBy { it.id }

    val allVocabulary: List<VocabItem> = chapters.flatMap { it.vocabulary }
    val vocabById: Map<String, VocabItem> = allVocabulary.associateBy { it.id }

    // Exactly 5 Worlds * 3 Chapters * 15 Lessons = 225 Lessons
    val allLessons: List<LessonNode> = buildList {
        var lessonId = 1
        for (chapter in chapters) {
            for (step in 1..15) {
                val type = when (step) {
                    in 1..4 -> LessonType.VOCABULARY
                    5 -> LessonType.PRONUNCIATION_CHEST
                    in 6..9 -> LessonType.GRAMMAR_BUILDER
                    10 -> LessonType.DIALOGUE_CHEST
                    in 11..14 -> LessonType.MIXED_PRACTICE
                    else -> LessonType.CHAPTER_FINAL_EXAM
                }
                val (titleFa, titleDa) = when (step) {
                    1 -> "واژگان پایه ۱" to "Grundord 1"
                    2 -> "واژگان پایه ۲" to "Grundord 2"
                    3 -> "واژگان کاربردی ۱" to "Nyttige ord 1"
                    4 -> "واژگان کاربردی ۲" to "Nyttige ord 2"
                    5 -> "تلفظ ویژه و صندوقچه" to "Udtale og skattekiste"
                    6 -> "جمله‌سازی ۱" to "Sætningsbygning 1"
                    7 -> "گرامر کاربردی ۱" to "Praktisk grammatik 1"
                    8 -> "جمله‌سازی ۲" to "Sætningsbygning 2"
                    9 -> "گرامر کاربردی ۲" to "Praktisk grammatik 2"
                    10 -> "مکالمه تعاملی و صندوقچه" to "Samtale og skattekiste"
                    11 -> "ترکیب مهارت‌ها ۱" to "Blandet træning 1"
                    12 -> "تقویت شنیداری و گفتار" to "Lyt og tal"
                    13 -> "ترکیب مهارت‌ها ۲" to "Blandet træning 2"
                    14 -> "آمادگی پیش از آزمون" to "Klar til prøve"
                    else -> "آزمون جامع پایان فصل" to "Afsluttende kapitelprøve"
                }
                val xp = when (type) {
                    LessonType.CHAPTER_FINAL_EXAM -> 50
                    LessonType.PRONUNCIATION_CHEST, LessonType.DIALOGUE_CHEST -> 35
                    else -> 20
                }
                add(
                    LessonNode(
                        id = lessonId,
                        worldId = chapter.worldId,
                        chapterId = chapter.id,
                        stepInChapter = step,
                        type = type,
                        titleFa = titleFa,
                        titleDa = titleDa,
                        xpReward = xp
                    )
                )
                lessonId++
            }
        }
    }

    val lessonsById: Map<Int, LessonNode> = allLessons.associateBy { it.id }

    fun lessonsForChapter(chapterId: Int): List<LessonNode> =
        allLessons.filter { it.chapterId == chapterId }

    fun chaptersForWorld(worldId: Int): List<ChapterInfo> =
        chapters.filter { it.worldId == worldId }

    fun highestUnlockedLessonId(progress: UserProgress): Int {
        val maxCompleted = progress.completedLessonIds.maxOrNull() ?: 0
        return (maxCompleted + 1).coerceAtMost(allLessons.size)
    }

    fun isWorldUnlocked(worldId: Int, progress: UserProgress): Boolean {
        if (worldId == 1) return true
        val prevWorldLastLessonId = (worldId - 1) * 45
        return progress.completedLessonIds.contains(prevWorldLastLessonId)
    }

    fun computeBadges(progress: UserProgress): List<BadgeInfo> {
        val completedCount = progress.completedLessonIds.size
        return listOf(
            BadgeInfo(
                id = "first_step",
                titleFa = "اولین گام",
                titleDa = "Første skridt",
                descFa = "تکمیل اولین مرحله در مسیر دانو",
                descDa = "Gennemfør dit første trin i Dano",
                emoji = "🌱",
                isUnlocked = completedCount >= 1
            ),
            BadgeInfo(
                id = "streak_7",
                titleFa = "۷ روز استریک",
                titleDa = "7 dage i træk",
                descFa = "۷ روز متوالی تمرین دانمارکی بدون وقفه",
                descDa = "Øv dansk 7 dage i træk uden pause",
                emoji = "🔥",
                isUnlocked = progress.streakDays >= 7
            ),
            BadgeInfo(
                id = "speech_master",
                titleFa = "استاد تلفظ",
                titleDa = "Udtalemester",
                descFa = "۵ تمرین تلفظ موفق با هیوگو",
                descDa = "Bestå 5 udtaleøvelser med Hugo",
                emoji = "🎙️",
                isUnlocked = progress.pronunciationPassedCount >= 5
            ),
            BadgeInfo(
                id = "chapter_1_champ",
                titleFa = "قهرمان الفبا",
                titleDa = "Alfabetets helt",
                descFa = "قبولی در آزمون جامع فصل اول",
                descDa = "Bestå den afsluttende prøve i kapitel 1",
                emoji = "🏅",
                isUnlocked = progress.completedLessonIds.contains(15)
            ),
            BadgeInfo(
                id = "world_1_conqueror",
                titleFa = "فاتح دنیای اول",
                titleDa = "Erobrer af Verden 1",
                descFa = "تکمیل تمام ۴۵ مرحله دنیای آغاز",
                descDa = "Fuldfør alle 45 trin i Begyndelsens Verden",
                emoji = "🏰",
                isUnlocked = progress.completedLessonIds.contains(45)
            ),
            BadgeInfo(
                id = "word_collector",
                titleFa = "گنجینه واژگان",
                titleDa = "Ordsamler",
                descFa = "یادگیری دست‌کم ۳۰ واژه دانمارکی",
                descDa = "Lær mindst 30 danske ord",
                emoji = "📚",
                isUnlocked = progress.learnedWordIds.size >= 30
            ),
            BadgeInfo(
                id = "xp_500",
                titleFa = "ستاره ۵۰۰ امتیازی",
                titleDa = "500-points stjerne",
                descFa = "کسب مجموع ۵۰۰ امتیاز در یادگیری",
                descDa = "Optjen samlet 500 point",
                emoji = "⭐",
                isUnlocked = progress.totalXp >= 500
            ),
            BadgeInfo(
                id = "grand_master",
                titleFa = "استاد بزرگ دانمارکی",
                titleDa = "Dansk Stormester",
                descFa = "پایان تمام ۲۲۵ مرحله و ۵ دنیا",
                descDa = "Fuldfør alle 225 trin og alle 5 verdener",
                emoji = "👑",
                isUnlocked = progress.completedLessonIds.contains(225)
            )
        )
    }
}
