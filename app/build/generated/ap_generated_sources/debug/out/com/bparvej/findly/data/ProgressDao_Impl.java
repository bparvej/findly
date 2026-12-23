package com.bparvej.findly.data;

import android.database.Cursor;
import androidx.annotation.NonNull;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.bparvej.findly.models.DailyChallengeEntity;
import com.bparvej.findly.models.DailyStreakEntity;
import com.bparvej.findly.models.LevelProgressEntity;
import com.bparvej.findly.models.PlayerProgressEntity;
import java.lang.Class;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import javax.annotation.processing.Generated;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation"})
public final class ProgressDao_Impl implements ProgressDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<PlayerProgressEntity> __insertionAdapterOfPlayerProgressEntity;

  private final EntityInsertionAdapter<LevelProgressEntity> __insertionAdapterOfLevelProgressEntity;

  private final EntityInsertionAdapter<DailyChallengeEntity> __insertionAdapterOfDailyChallengeEntity;

  private final EntityInsertionAdapter<DailyStreakEntity> __insertionAdapterOfDailyStreakEntity;

  public ProgressDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfPlayerProgressEntity = new EntityInsertionAdapter<PlayerProgressEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `player_progress` (`playerId`,`coins`,`totalStars`,`highestUnlockedLevel`) VALUES (?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          final PlayerProgressEntity entity) {
        statement.bindLong(1, entity.playerId);
        statement.bindLong(2, entity.coins);
        statement.bindLong(3, entity.totalStars);
        statement.bindLong(4, entity.highestUnlockedLevel);
      }
    };
    this.__insertionAdapterOfLevelProgressEntity = new EntityInsertionAdapter<LevelProgressEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `level_progress` (`levelId`,`completed`,`bestStars`,`bestMistakes`,`hintsUsed`) VALUES (?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          final LevelProgressEntity entity) {
        statement.bindLong(1, entity.levelId);
        final int _tmp = entity.completed ? 1 : 0;
        statement.bindLong(2, _tmp);
        statement.bindLong(3, entity.bestStars);
        statement.bindLong(4, entity.bestMistakes);
        statement.bindLong(5, entity.hintsUsed);
      }
    };
    this.__insertionAdapterOfDailyChallengeEntity = new EntityInsertionAdapter<DailyChallengeEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `daily_challenge_progress` (`dateKey`,`challengeId`,`completed`,`rewardClaimed`) VALUES (?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          final DailyChallengeEntity entity) {
        if (entity.dateKey == null) {
          statement.bindNull(1);
        } else {
          statement.bindString(1, entity.dateKey);
        }
        statement.bindLong(2, entity.challengeId);
        final int _tmp = entity.completed ? 1 : 0;
        statement.bindLong(3, _tmp);
        final int _tmp_1 = entity.rewardClaimed ? 1 : 0;
        statement.bindLong(4, _tmp_1);
      }
    };
    this.__insertionAdapterOfDailyStreakEntity = new EntityInsertionAdapter<DailyStreakEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `daily_streak` (`id`,`currentStreak`,`lastCompletedDateKey`,`claimedMilestonesCsv`) VALUES (?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          final DailyStreakEntity entity) {
        statement.bindLong(1, entity.id);
        statement.bindLong(2, entity.currentStreak);
        if (entity.lastCompletedDateKey == null) {
          statement.bindNull(3);
        } else {
          statement.bindString(3, entity.lastCompletedDateKey);
        }
        if (entity.claimedMilestonesCsv == null) {
          statement.bindNull(4);
        } else {
          statement.bindString(4, entity.claimedMilestonesCsv);
        }
      }
    };
  }

  @Override
  public void insertOrUpdatePlayerProgress(final PlayerProgressEntity playerProgress) {
    __db.assertNotSuspendingTransaction();
    __db.beginTransaction();
    try {
      __insertionAdapterOfPlayerProgressEntity.insert(playerProgress);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void insertOrUpdateLevelProgress(final LevelProgressEntity levelProgress) {
    __db.assertNotSuspendingTransaction();
    __db.beginTransaction();
    try {
      __insertionAdapterOfLevelProgressEntity.insert(levelProgress);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void insertOrUpdateDailyChallenge(final DailyChallengeEntity dailyChallenge) {
    __db.assertNotSuspendingTransaction();
    __db.beginTransaction();
    try {
      __insertionAdapterOfDailyChallengeEntity.insert(dailyChallenge);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void insertOrUpdateDailyStreak(final DailyStreakEntity streak) {
    __db.assertNotSuspendingTransaction();
    __db.beginTransaction();
    try {
      __insertionAdapterOfDailyStreakEntity.insert(streak);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public PlayerProgressEntity getPlayerProgress() {
    final String _sql = "SELECT * FROM player_progress WHERE playerId = 1 LIMIT 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    __db.assertNotSuspendingTransaction();
    final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
    try {
      final int _cursorIndexOfPlayerId = CursorUtil.getColumnIndexOrThrow(_cursor, "playerId");
      final int _cursorIndexOfCoins = CursorUtil.getColumnIndexOrThrow(_cursor, "coins");
      final int _cursorIndexOfTotalStars = CursorUtil.getColumnIndexOrThrow(_cursor, "totalStars");
      final int _cursorIndexOfHighestUnlockedLevel = CursorUtil.getColumnIndexOrThrow(_cursor, "highestUnlockedLevel");
      final PlayerProgressEntity _result;
      if (_cursor.moveToFirst()) {
        _result = new PlayerProgressEntity();
        _result.playerId = _cursor.getInt(_cursorIndexOfPlayerId);
        _result.coins = _cursor.getInt(_cursorIndexOfCoins);
        _result.totalStars = _cursor.getInt(_cursorIndexOfTotalStars);
        _result.highestUnlockedLevel = _cursor.getInt(_cursorIndexOfHighestUnlockedLevel);
      } else {
        _result = null;
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }

  @Override
  public LevelProgressEntity getLevelProgress(final int levelId) {
    final String _sql = "SELECT * FROM level_progress WHERE levelId = ? LIMIT 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, levelId);
    __db.assertNotSuspendingTransaction();
    final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
    try {
      final int _cursorIndexOfLevelId = CursorUtil.getColumnIndexOrThrow(_cursor, "levelId");
      final int _cursorIndexOfCompleted = CursorUtil.getColumnIndexOrThrow(_cursor, "completed");
      final int _cursorIndexOfBestStars = CursorUtil.getColumnIndexOrThrow(_cursor, "bestStars");
      final int _cursorIndexOfBestMistakes = CursorUtil.getColumnIndexOrThrow(_cursor, "bestMistakes");
      final int _cursorIndexOfHintsUsed = CursorUtil.getColumnIndexOrThrow(_cursor, "hintsUsed");
      final LevelProgressEntity _result;
      if (_cursor.moveToFirst()) {
        _result = new LevelProgressEntity();
        _result.levelId = _cursor.getInt(_cursorIndexOfLevelId);
        final int _tmp;
        _tmp = _cursor.getInt(_cursorIndexOfCompleted);
        _result.completed = _tmp != 0;
        _result.bestStars = _cursor.getInt(_cursorIndexOfBestStars);
        _result.bestMistakes = _cursor.getInt(_cursorIndexOfBestMistakes);
        _result.hintsUsed = _cursor.getInt(_cursorIndexOfHintsUsed);
      } else {
        _result = null;
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }

  @Override
  public List<LevelProgressEntity> getAllLevelProgress() {
    final String _sql = "SELECT * FROM level_progress";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    __db.assertNotSuspendingTransaction();
    final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
    try {
      final int _cursorIndexOfLevelId = CursorUtil.getColumnIndexOrThrow(_cursor, "levelId");
      final int _cursorIndexOfCompleted = CursorUtil.getColumnIndexOrThrow(_cursor, "completed");
      final int _cursorIndexOfBestStars = CursorUtil.getColumnIndexOrThrow(_cursor, "bestStars");
      final int _cursorIndexOfBestMistakes = CursorUtil.getColumnIndexOrThrow(_cursor, "bestMistakes");
      final int _cursorIndexOfHintsUsed = CursorUtil.getColumnIndexOrThrow(_cursor, "hintsUsed");
      final List<LevelProgressEntity> _result = new ArrayList<LevelProgressEntity>(_cursor.getCount());
      while (_cursor.moveToNext()) {
        final LevelProgressEntity _item;
        _item = new LevelProgressEntity();
        _item.levelId = _cursor.getInt(_cursorIndexOfLevelId);
        final int _tmp;
        _tmp = _cursor.getInt(_cursorIndexOfCompleted);
        _item.completed = _tmp != 0;
        _item.bestStars = _cursor.getInt(_cursorIndexOfBestStars);
        _item.bestMistakes = _cursor.getInt(_cursorIndexOfBestMistakes);
        _item.hintsUsed = _cursor.getInt(_cursorIndexOfHintsUsed);
        _result.add(_item);
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }

  @Override
  public DailyChallengeEntity getDailyChallengeProgress(final String dateKey) {
    final String _sql = "SELECT * FROM daily_challenge_progress WHERE dateKey = ? LIMIT 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    if (dateKey == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, dateKey);
    }
    __db.assertNotSuspendingTransaction();
    final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
    try {
      final int _cursorIndexOfDateKey = CursorUtil.getColumnIndexOrThrow(_cursor, "dateKey");
      final int _cursorIndexOfChallengeId = CursorUtil.getColumnIndexOrThrow(_cursor, "challengeId");
      final int _cursorIndexOfCompleted = CursorUtil.getColumnIndexOrThrow(_cursor, "completed");
      final int _cursorIndexOfRewardClaimed = CursorUtil.getColumnIndexOrThrow(_cursor, "rewardClaimed");
      final DailyChallengeEntity _result;
      if (_cursor.moveToFirst()) {
        final String _tmpDateKey;
        if (_cursor.isNull(_cursorIndexOfDateKey)) {
          _tmpDateKey = null;
        } else {
          _tmpDateKey = _cursor.getString(_cursorIndexOfDateKey);
        }
        final int _tmpChallengeId;
        _tmpChallengeId = _cursor.getInt(_cursorIndexOfChallengeId);
        final boolean _tmpCompleted;
        final int _tmp;
        _tmp = _cursor.getInt(_cursorIndexOfCompleted);
        _tmpCompleted = _tmp != 0;
        final boolean _tmpRewardClaimed;
        final int _tmp_1;
        _tmp_1 = _cursor.getInt(_cursorIndexOfRewardClaimed);
        _tmpRewardClaimed = _tmp_1 != 0;
        _result = new DailyChallengeEntity(_tmpDateKey,_tmpChallengeId,_tmpCompleted,_tmpRewardClaimed);
      } else {
        _result = null;
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }

  @Override
  public DailyStreakEntity getDailyStreak() {
    final String _sql = "SELECT * FROM daily_streak WHERE id = 1 LIMIT 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    __db.assertNotSuspendingTransaction();
    final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
    try {
      final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
      final int _cursorIndexOfCurrentStreak = CursorUtil.getColumnIndexOrThrow(_cursor, "currentStreak");
      final int _cursorIndexOfLastCompletedDateKey = CursorUtil.getColumnIndexOrThrow(_cursor, "lastCompletedDateKey");
      final int _cursorIndexOfClaimedMilestonesCsv = CursorUtil.getColumnIndexOrThrow(_cursor, "claimedMilestonesCsv");
      final DailyStreakEntity _result;
      if (_cursor.moveToFirst()) {
        _result = new DailyStreakEntity();
        _result.id = _cursor.getInt(_cursorIndexOfId);
        _result.currentStreak = _cursor.getInt(_cursorIndexOfCurrentStreak);
        if (_cursor.isNull(_cursorIndexOfLastCompletedDateKey)) {
          _result.lastCompletedDateKey = null;
        } else {
          _result.lastCompletedDateKey = _cursor.getString(_cursorIndexOfLastCompletedDateKey);
        }
        if (_cursor.isNull(_cursorIndexOfClaimedMilestonesCsv)) {
          _result.claimedMilestonesCsv = null;
        } else {
          _result.claimedMilestonesCsv = _cursor.getString(_cursorIndexOfClaimedMilestonesCsv);
        }
      } else {
        _result = null;
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }

  @NonNull
  public static List<Class<?>> getRequiredConverters() {
    return Collections.emptyList();
  }
}
