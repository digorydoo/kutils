package ch.digorydoo.kutils.cjk

import kotlin.test.Test
import kotlin.test.assertEquals

internal class JoinFuriganaTest {
    @Test
    fun `should return empty furigana when both kanji and kana are empty`() {
        assertEquals("", joinFurigana("", "").raw)
    }

    @Test
    fun `should return the non-empty one when one of the inputs is empty and the other one isn't`() {
        assertEquals("猫", joinFurigana("猫", "").raw)
        assertEquals("ねこ", joinFurigana("", "ねこ").raw)
    }

    @Test
    fun `should return the kana input when both kanji and kana are the same`() {
        assertEquals("あ", joinFurigana("あ", "あ").raw)
        assertEquals("めっちゃ", joinFurigana("めっちゃ", "めっちゃ").raw)
    }

    @Test
    fun `should return one furigana pair when there is no okurigana`() {
        assertEquals("【私：わたし】", joinFurigana("私", "わたし").raw)

        // The algorithm cannot tell which kana part belongs to which kanji when there is no okurigana between.
        // The resulting furigana is not ideal, but not wrong either.
        assertEquals("【電車：でんしゃ】", joinFurigana("電車", "でんしゃ").raw)
        assertEquals("【方々：かたがた】", joinFurigana("方々", "かたがた").raw)
        assertEquals("【文章：ぶんしょう】", joinFurigana("文章", "ぶんしょう").raw)
        assertEquals("【小説：しょうせつ】", joinFurigana("小説", "しょうせつ").raw)

        // Here, the kana part must not be split, so the resulting furigana is already optimal.
        assertEquals("【今日：きょう】", joinFurigana("今日", "きょう").raw)
    }

    @Test
    fun `should allow arbitrary characters in the kanji part`() {
        assertEquals("【TV：てれび】", joinFurigana("TV", "てれび").raw)
    }

    @Test
    fun `should allow katakana and other characters as furigana`() {
        assertEquals("【私：ワタシ】", joinFurigana("私", "ワタシ").raw)
        assertEquals("【七：７】", joinFurigana("七", "７").raw)
    }

    @Test
    fun `should put shared kana in front of the furigana pair when it appears at the start`() {
        assertEquals("お【風呂：ふろ】", joinFurigana("お風呂", "おふろ").raw)
        assertEquals("ムシ【歯：ば】", joinFurigana("ムシ歯", "ムシば").raw)
    }

    @Test
    fun `should put shared kana behind the furigana pair when it appears at the end`() {
        assertEquals("【食：た】べる", joinFurigana("食べる", "たべる").raw)
    }

    @Test
    fun `should handle okurigana in the expected way`() {
        // Okurigana are deliberately not matched, because it is inherently ambiguous.
        // Trying to match these would lead to incorrect results which aren't immediately visible.

        assertEquals("【立ち場：たちば】", joinFurigana("立ち場", "たちば").raw)
        assertEquals("【乗り物：のりもの】", joinFurigana("乗り物", "のりもの").raw)
        assertEquals("【切り傷：きりきず】", joinFurigana("切り傷", "きりきず").raw)
        assertEquals("【思い思：おもいおも】い", joinFurigana("思い思い", "おもいおもい").raw)
        assertEquals("【渡り鳥：わたりどり】", joinFurigana("渡り鳥", "わたりどり").raw)

        // The git history of this project has a version of joinFurigana that tried to use Dynamic Programming to solve
        // the problem, but ultimately failed with the next two examples. In the first example, the first of the double
        // つ needs to be put in the first furigana pair, i.e. should return "【五：いつ】つ【星：ぼし】ホテル". In the second
        // example, the second of the double じ needs to be put in the second furigana pair, i.e. should return
        // "【同：おな】じ【冗談：じょうだん】". The algorithm can never tell without knowing the readings of each kanji, and
        // even then it might be ambiguous. Therefore, I reverted the algorithm to the much simpler approach that does
        // not try to be clever.

        assertEquals("【五つ星：いつつぼし】ホテル", joinFurigana("五つ星ホテル", "いつつぼしホテル").raw)
        assertEquals("【同じ冗談：おなじじょうだん】", joinFurigana("同じ冗談", "おなじじょうだん").raw)
    }

    @Test
    fun `should allow kana in the kanji part`() {
        assertEquals("【タンパク質：たんぱくしつ】", joinFurigana("タンパク質", "たんぱくしつ").raw)
        assertEquals("【ヶ月：かげつ】", joinFurigana("ヶ月", "かげつ").raw)
    }
}
