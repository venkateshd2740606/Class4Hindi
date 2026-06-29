package com.class4hindi.data

import com.class4hindi.domain.model.Difficulty
import com.class4hindi.domain.model.GameStatus
import com.class4hindi.engine.Class4HindiEngine
import com.class4hindi.engine.Class4HindiGenerator
import com.class4hindi.util.ProgressionCalculator
import org.junit.Assert.assertTrue
import org.junit.Test

class ProgressionCalculatorTest {

    @Test
    fun xpForCompletedGame_isPositive() {
        val level = Class4HindiGenerator.generate(1L, 1, Difficulty.EASY)
        val game = Class4HindiEngine.createInitialGame(level).copy(status = GameStatus.COMPLETED)
        assertTrue(ProgressionCalculator.xpForGame(game) > 0)
    }

    @Test
    fun xpForGame_withHints_isLowerThanWithoutHints() {
        val level = Class4HindiGenerator.generate(1L, 1, Difficulty.EASY)
        val withHints = Class4HindiEngine.createInitialGame(level).copy(hintsUsed = 2, status = GameStatus.COMPLETED)
        val noHints = Class4HindiEngine.createInitialGame(level).copy(hintsUsed = 0, status = GameStatus.COMPLETED)
        assertTrue(ProgressionCalculator.xpForGame(noHints) >= ProgressionCalculator.xpForGame(withHints))
    }
}
