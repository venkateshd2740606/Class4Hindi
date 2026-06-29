package com.class4hindi.di

import android.content.Context
import androidx.room.Room
import com.class4hindi.data.local.database.Class4HindiDatabase
import com.class4hindi.data.local.database.dao.AchievementDao
import com.class4hindi.data.local.database.dao.ChallengeDao
import com.class4hindi.data.local.database.dao.EconomyDao
import com.class4hindi.data.local.database.dao.GameDao
import com.class4hindi.data.local.database.dao.ProfileDao
import com.class4hindi.data.local.database.dao.StatsDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): Class4HindiDatabase =
        Room.databaseBuilder(context, Class4HindiDatabase::class.java, "class4hindi.db")
            .fallbackToDestructiveMigration()
            .build()

    @Provides fun provideGameDao(db: Class4HindiDatabase): GameDao = db.gameDao()
    @Provides fun provideStatsDao(db: Class4HindiDatabase): StatsDao = db.statsDao()
    @Provides fun provideAchievementDao(db: Class4HindiDatabase): AchievementDao = db.achievementDao()
    @Provides fun provideChallengeDao(db: Class4HindiDatabase): ChallengeDao = db.challengeDao()
    @Provides fun provideEconomyDao(db: Class4HindiDatabase): EconomyDao = db.economyDao()
    @Provides fun provideProfileDao(db: Class4HindiDatabase): ProfileDao = db.profileDao()
}
