package com.class4hindi.domain.repository

import com.class4hindi.domain.model.Achievement
import com.class4hindi.domain.model.ChallengeRecord
import com.class4hindi.domain.model.ChallengeType
import com.class4hindi.domain.model.Class4HindiGame
import com.class4hindi.domain.model.Class4HindiLevel
import com.class4hindi.domain.model.Difficulty
import com.class4hindi.domain.model.EconomyState
import com.class4hindi.domain.model.PuzzleProfile
import com.class4hindi.domain.model.UserStats
import kotlinx.coroutines.flow.Flow

interface GameRepository {
    suspend fun createNewGame(difficulty: Difficulty, levelNumber: Int): Class4HindiGame
    suspend fun createGameFromSeed(seed: Long, levelNumber: Int, difficulty: Difficulty): Class4HindiGame
    suspend fun createTutorialGame(tutorialIndex: Int): Class4HindiGame?
    suspend fun createEndlessGame(wave: Int): Class4HindiGame
    suspend fun saveGame(game: Class4HindiGame): Long
    suspend fun getGame(gameId: Long): Class4HindiGame?
    suspend fun getInProgressGame(): Class4HindiGame?
    fun observeInProgressGame(): Flow<Class4HindiGame?>
    suspend fun completeGame(game: Class4HindiGame): Class4HindiGame
    suspend fun abandonGame(gameId: Long)
    suspend fun getLevel(seed: Long, levelNumber: Int, difficulty: Difficulty): Class4HindiLevel
}

interface ChallengeRepository {
    suspend fun getChallenge(type: ChallengeType, key: String): ChallengeRecord?
    suspend fun createChallenge(type: ChallengeType, key: String, difficulty: Difficulty): ChallengeRecord
    suspend fun resolveActiveChallenge(type: ChallengeType): ChallengeRecord
    fun observeActiveChallenge(type: ChallengeType): Flow<ChallengeRecord?>
    suspend fun completeChallenge(record: ChallengeRecord, timeSeconds: Long, moves: Int): ChallengeRecord
    fun observeChallengeHistory(type: ChallengeType): Flow<List<ChallengeRecord>>
    suspend fun getCurrentStreak(type: ChallengeType): Int
    suspend fun getChallengeGame(record: ChallengeRecord): Class4HindiGame
}

interface ProgressionRepository {
    fun observeStats(): Flow<UserStats>
    suspend fun getStats(): UserStats
    suspend fun updateStatsAfterGame(game: Class4HindiGame)
    suspend fun grantChallengeRewards(rewardCoins: Int, rewardXp: Int)
    fun observePuzzleProfile(): Flow<PuzzleProfile>
    suspend fun getPuzzleProfile(): PuzzleProfile
    fun observeAchievements(): Flow<List<Achievement>>
    suspend fun checkAndUnlockAchievements(
        game: Class4HindiGame,
        sameDevicePlayed: Boolean = false
    ): List<Achievement>
    fun observeEconomy(): Flow<EconomyState>
    suspend fun getEconomy(): EconomyState
    suspend fun spendCoins(amount: Int): Boolean
    suspend fun earnCoins(amount: Int)
    suspend fun unlockTheme(themeId: String): Boolean
}

interface PreferencesRepository {
    fun getUserPreferences(): Flow<com.class4hindi.domain.model.UserPreferences>
    suspend fun updatePreferences(transform: (com.class4hindi.domain.model.UserPreferences) -> com.class4hindi.domain.model.UserPreferences)
    suspend fun getCampaignLevel(difficulty: Difficulty): Int
    suspend fun advanceCampaignLevel(difficulty: Difficulty): Int
}
