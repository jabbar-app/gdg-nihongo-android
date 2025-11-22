package id.jabbar.nihongo.data.model

data class AnalyzeResponse(
    val translation: String,
    val words: List<WordItem>,
    val grammar: String,
    val kanji: List<KanjiItem>,
    val politeness: String
)

data class WordItem(
    val word: String,
    val reading: String,
    val meaning: String
)

data class KanjiItem(
    val kanji: String,
    val meaning: String,
    val onyomi: String?,
    val kunyomi: String?
)
