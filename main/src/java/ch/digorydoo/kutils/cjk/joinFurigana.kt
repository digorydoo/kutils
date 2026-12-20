package ch.digorydoo.kutils.cjk

/**
 * Constructs a FuriganaString from the given kanji and kana. It is OK to call this function for a word that is kana
 * alone; in that case, pass the same value for `kanji` and `kana`. In case that one of kanji or kana is empty, the
 * non-empty one will be wrapped in a FuriganaString. In case no matching is possible for this given input, the function
 * will simply put `kanji` as the kanji part and `kana` as the furigana part.
 *
 * NOTE: The algorithm deliberately does not try to match okurigana between kanjis. There is a version that used Dynamic
 * Programming to try to do this, but since situations can be ambiguous, it led to situation that looked correct, but
 * weren't. By not trying to match okurigana we can make sure poor matching is immediately visible.
 *
 * @param kanji The kanji plus okurigana, e.g. 食べる
 * @param kana The same text in kana alone, e.g. たべる
 * @return A FuriganaString whose raw text is of the form "【食：た】べる"
 */
fun joinFurigana(kanji: String, kana: String): FuriganaString {
    if (kanji.isEmpty()) return FuriganaString(kana)
    if (kana.isEmpty()) return FuriganaString(kanji)

    var diffStartIdx = 0

    while (diffStartIdx < kanji.length - 1 && diffStartIdx < kana.length - 1) {
        if (kanji[diffStartIdx] != kana[diffStartIdx]) break
        else diffStartIdx++
    }

    // The end indices point to the first character beyond the diff
    var kanjiDiffEndIdx = kanji.length
    var kanaDiffEndIdx = kana.length

    while (kanjiDiffEndIdx >= 1 && kanaDiffEndIdx >= 1) {
        if (kanji[kanjiDiffEndIdx - 1] != kana[kanaDiffEndIdx - 1]) break
        kanjiDiffEndIdx--
        kanaDiffEndIdx--
    }

    if (diffStartIdx >= kanjiDiffEndIdx || diffStartIdx >= kanaDiffEndIdx) {
        if (diffStartIdx < kanjiDiffEndIdx || diffStartIdx < kanaDiffEndIdx) {
            // Okurigana completely covered one of kanji/kana while not covering the other.
            // This can only happen if the given kanji/kana pair is illegal, e.g. kanji="たば", kana="たちば".
            return FuriganaString("【$kanji, $kana】")
        } else {
            // Okurigana completely swallowed both kanji and kana, so this must be a kana-alone word.
            require(kanji == kana)
            return FuriganaString(kana)
        }
    }

    val commonStart = kanji.substring(0, diffStartIdx)
    val commonEnd = kanji.substring(kanjiDiffEndIdx)
    val actualKanji = kanji.substring(diffStartIdx, kanjiDiffEndIdx)
    val actualKana = kana.substring(diffStartIdx, kanaDiffEndIdx)
    return FuriganaString("$commonStart【$actualKanji：$actualKana】$commonEnd")
}
