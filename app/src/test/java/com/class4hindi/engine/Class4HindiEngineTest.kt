package com.class4hindi.engine

import com.class4hindi.domain.model.Difficulty
import org.junit.Assert.*
import org.junit.Test

class Class4HindiEngineTest {

    @Test fun tutorialLevel_isValid() {
        val level = TutorialLevels.getTutorialLevel(0)!!
        assertTrue(Class4HindiEngine.validateLevel(level))
    }

    @Test fun nextStep_advancesFromLearnToTrace() {
        val level = TutorialLevels.getTutorialLevel(0)!!
        var game = Class4HindiEngine.createInitialGame(level)
        assertEquals(0, game.currentStepIndex)
        game = Class4HindiEngine.nextStep(game)
        assertEquals(1, game.currentStepIndex)
    }

    @Test fun completeTrace_allowsNextStep() {
        val level = TutorialLevels.getTutorialLevel(0)!!
        var game = Class4HindiEngine.createInitialGame(level)
        game = Class4HindiEngine.nextStep(game)
        game = Class4HindiEngine.completeTrace(game)
        assertTrue(game.traceCompleted)
        assertTrue(Class4HindiEngine.canNextStep(game))
    }

    @Test fun selectQuizAnswer_correctCompletesLevel() {
        val level = TutorialLevels.getTutorialLevel(0)!!
        var game = Class4HindiEngine.createInitialGame(level)
        game = Class4HindiEngine.nextStep(game)
        game = Class4HindiEngine.completeTrace(game)
        game = Class4HindiEngine.nextStep(game)
        game = Class4HindiEngine.selectQuizAnswer(game, level.quizCorrectIndex)
        assertTrue(game.isCompleted)
        assertEquals(1, game.score)
    }

    @Test fun addTracePoint_autoCompletesWhenEnoughPointsNearOutline() {
        val level = TutorialLevels.getTutorialLevel(0)!!
        var game = Class4HindiEngine.createInitialGame(level)
        game = Class4HindiEngine.nextStep(game)
        repeat(Class4HindiEngine.TRACE_MIN_POINTS) { game = Class4HindiEngine.addTracePoint(game, 0.5f, 0.5f) }
        assertTrue(game.traceCompleted)
    }

    @Test fun generatedLevel_isValid() {
        val level = Class4HindiGenerator.generate(12345L, 1, Difficulty.EASY)
        assertTrue(Class4HindiEngine.validateLevel(level))
    }

    @Test fun generator_sameSeed_producesSameQuizOptions() {
        val a = Class4HindiGenerator.generate(999L, 5, Difficulty.MEDIUM)
        val b = Class4HindiGenerator.generate(999L, 5, Difficulty.MEDIUM)
        assertEquals(a.quizOptions, b.quizOptions)
        assertEquals(a.letterIndex, b.letterIndex)
    }

    @Test fun applyHint_eliminatesWrongOption() {
        val level = TutorialLevels.getTutorialLevel(0)!!
        var game = Class4HindiEngine.createInitialGame(level)
        game = Class4HindiEngine.nextStep(game)
        game = Class4HindiEngine.completeTrace(game)
        game = Class4HindiEngine.nextStep(game)
        assertTrue(Class4HindiEngine.canApplyHint(game))
        val hinted = Class4HindiEngine.applyHint(game)
        assertTrue(hinted.eliminatedQuizOptions.isNotEmpty())
        assertFalse(hinted.eliminatedQuizOptions.contains(level.quizCorrectIndex))
    }
}
