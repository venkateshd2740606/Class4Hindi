package com.class4hindi.multiplayer

import com.class4hindi.domain.model.Class4HindiGame
import com.class4hindi.domain.model.Difficulty
import com.class4hindi.domain.model.LearningStepMode
import com.class4hindi.domain.model.MultiplayerMode
import com.class4hindi.domain.model.MultiplayerSession
import com.class4hindi.engine.Class4HindiEngine
import com.class4hindi.engine.Class4HindiGenerator
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class PuzzleBotSession @Inject constructor() {
    private val _session = MutableStateFlow<MultiplayerSession?>(null)
    val session: StateFlow<MultiplayerSession?> = _session.asStateFlow()

    private var playerGame: Class4HindiGame? = null
    private var botGame: Class4HindiGame? = null
    private var playerName = "You"
    private val botName = "AI Bot"

    fun start(player: String, difficulty: Difficulty, seed: Long = System.currentTimeMillis()) {
        playerName = player
        val level = Class4HindiGenerator.generate(seed, 1, difficulty)
        val game = Class4HindiEngine.createInitialGame(level)
        playerGame = game
        botGame = game
        _session.value = MultiplayerSession(
            mode = MultiplayerMode.SAME_DEVICE,
            localPlayerName = playerName,
            remotePlayerName = botName,
            activePlayerName = playerName,
            isActive = true,
            seed = seed,
            difficulty = difficulty
        )
    }

    fun getPlayerGame(): Class4HindiGame? = playerGame

    fun applyPlayerAction(game: Class4HindiGame, action: (Class4HindiGame) -> Class4HindiGame): Class4HindiGame? {
        val current = playerGame ?: return null
        if (current != game) return null
        val updated = action(current)
        playerGame = updated
        botGame = updated
        return updated
    }

    fun applyBotMove(): Class4HindiGame? {
        var game = botGame ?: return null
        game = when (game.currentStep) {
            LearningStepMode.LEARN -> Class4HindiEngine.nextStep(game)
            LearningStepMode.TRACE -> {
                var traced = game
                repeat(8) {
                    traced = Class4HindiEngine.addTracePoint(traced, 0.5f, 0.5f)
                }
                Class4HindiEngine.completeTrace(traced)
            }
            LearningStepMode.QUIZ -> {
                val answer = Class4HindiEngine.botQuizAnswer(game) ?: return game
                Class4HindiEngine.selectQuizAnswer(game, answer)
            }
            null -> game
        }
        playerGame = game
        botGame = game
        val session = _session.value
        if (session != null && game.isCompleted) {
            _session.value = session.copy(
                remoteScore = session.remoteScore + 1,
                activePlayerName = playerName
            )
        }
        return game
    }

    fun onPlayerWon() {
        val session = _session.value ?: return
        _session.value = session.copy(
            localScore = session.localScore + 1,
            activePlayerName = playerName
        )
        startNewRound(session)
    }

    fun onBotWon() {
        val session = _session.value ?: return
        _session.value = session.copy(
            remoteScore = session.remoteScore + 1,
            activePlayerName = playerName
        )
        startNewRound(session)
    }

    private fun startNewRound(session: MultiplayerSession) {
        val newSeed = session.seed + session.localScore + session.remoteScore
        val level = Class4HindiGenerator.generate(newSeed, session.localScore + session.remoteScore + 1, session.difficulty)
        val game = Class4HindiEngine.createInitialGame(level)
        playerGame = game
        botGame = game
    }

    fun end() {
        _session.value = null
        playerGame = null
        botGame = null
    }
}
