package com.bparvej.findly.data;

import androidx.annotation.NonNull;
import androidx.room.DatabaseConfiguration;
import androidx.room.InvalidationTracker;
import androidx.room.RoomDatabase;
import androidx.room.RoomOpenHelper;
import androidx.room.migration.AutoMigrationSpec;
import androidx.room.migration.Migration;
import androidx.room.util.DBUtil;
import androidx.room.util.TableInfo;
import androidx.sqlite.db.SupportSQLiteDatabase;
import androidx.sqlite.db.SupportSQLiteOpenHelper;
import java.lang.Class;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.annotation.processing.Generated;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation"})
public final class AppDatabase_Impl extends AppDatabase {
  private volatile ProgressDao _progressDao;

  @Override
  @NonNull
  protected SupportSQLiteOpenHelper createOpenHelper(@NonNull final DatabaseConfiguration config) {
    final SupportSQLiteOpenHelper.Callback _openCallback = new RoomOpenHelper(config, new RoomOpenHelper.Delegate(1) {
      @Override
      public void createAllTables(@NonNull final SupportSQLiteDatabase db) {
        db.execSQL("CREATE TABLE IF NOT EXISTS `player_progress` (`playerId` INTEGER NOT NULL, `coins` INTEGER NOT NULL, `totalStars` INTEGER NOT NULL, `highestUnlockedLevel` INTEGER NOT NULL, PRIMARY KEY(`playerId`))");
        db.execSQL("CREATE TABLE IF NOT EXISTS `level_progress` (`levelId` INTEGER NOT NULL, `completed` INTEGER NOT NULL, `bestStars` INTEGER NOT NULL, `bestMistakes` INTEGER NOT NULL, `hintsUsed` INTEGER NOT NULL, PRIMARY KEY(`levelId`))");
        db.execSQL("CREATE TABLE IF NOT EXISTS `daily_challenge_progress` (`dateKey` TEXT NOT NULL, `challengeId` INTEGER NOT NULL, `completed` INTEGER NOT NULL, `rewardClaimed` INTEGER NOT NULL, PRIMARY KEY(`dateKey`))");
        db.execSQL("CREATE TABLE IF NOT EXISTS `daily_streak` (`id` INTEGER NOT NULL, `currentStreak` INTEGER NOT NULL, `lastCompletedDateKey` TEXT, `claimedMilestonesCsv` TEXT, PRIMARY KEY(`id`))");
        db.execSQL("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
        db.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '35a923bfee82bbe22cc3b35c92c2f9ea')");
      }

      @Override
      public void dropAllTables(@NonNull final SupportSQLiteDatabase db) {
        db.execSQL("DROP TABLE IF EXISTS `player_progress`");
        db.execSQL("DROP TABLE IF EXISTS `level_progress`");
        db.execSQL("DROP TABLE IF EXISTS `daily_challenge_progress`");
        db.execSQL("DROP TABLE IF EXISTS `daily_streak`");
        final List<? extends RoomDatabase.Callback> _callbacks = mCallbacks;
        if (_callbacks != null) {
          for (RoomDatabase.Callback _callback : _callbacks) {
            _callback.onDestructiveMigration(db);
          }
        }
      }

      @Override
      public void onCreate(@NonNull final SupportSQLiteDatabase db) {
        final List<? extends RoomDatabase.Callback> _callbacks = mCallbacks;
        if (_callbacks != null) {
          for (RoomDatabase.Callback _callback : _callbacks) {
            _callback.onCreate(db);
          }
        }
      }

      @Override
      public void onOpen(@NonNull final SupportSQLiteDatabase db) {
        mDatabase = db;
        internalInitInvalidationTracker(db);
        final List<? extends RoomDatabase.Callback> _callbacks = mCallbacks;
        if (_callbacks != null) {
          for (RoomDatabase.Callback _callback : _callbacks) {
            _callback.onOpen(db);
          }
        }
      }

      @Override
      public void onPreMigrate(@NonNull final SupportSQLiteDatabase db) {
        DBUtil.dropFtsSyncTriggers(db);
      }

      @Override
      public void onPostMigrate(@NonNull final SupportSQLiteDatabase db) {
      }

      @Override
      @NonNull
      public RoomOpenHelper.ValidationResult onValidateSchema(
          @NonNull final SupportSQLiteDatabase db) {
        final HashMap<String, TableInfo.Column> _columnsPlayerProgress = new HashMap<String, TableInfo.Column>(4);
        _columnsPlayerProgress.put("playerId", new TableInfo.Column("playerId", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPlayerProgress.put("coins", new TableInfo.Column("coins", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPlayerProgress.put("totalStars", new TableInfo.Column("totalStars", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPlayerProgress.put("highestUnlockedLevel", new TableInfo.Column("highestUnlockedLevel", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysPlayerProgress = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesPlayerProgress = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoPlayerProgress = new TableInfo("player_progress", _columnsPlayerProgress, _foreignKeysPlayerProgress, _indicesPlayerProgress);
        final TableInfo _existingPlayerProgress = TableInfo.read(db, "player_progress");
        if (!_infoPlayerProgress.equals(_existingPlayerProgress)) {
          return new RoomOpenHelper.ValidationResult(false, "player_progress(com.bparvej.findly.models.PlayerProgressEntity).\n"
                  + " Expected:\n" + _infoPlayerProgress + "\n"
                  + " Found:\n" + _existingPlayerProgress);
        }
        final HashMap<String, TableInfo.Column> _columnsLevelProgress = new HashMap<String, TableInfo.Column>(5);
        _columnsLevelProgress.put("levelId", new TableInfo.Column("levelId", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsLevelProgress.put("completed", new TableInfo.Column("completed", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsLevelProgress.put("bestStars", new TableInfo.Column("bestStars", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsLevelProgress.put("bestMistakes", new TableInfo.Column("bestMistakes", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsLevelProgress.put("hintsUsed", new TableInfo.Column("hintsUsed", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysLevelProgress = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesLevelProgress = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoLevelProgress = new TableInfo("level_progress", _columnsLevelProgress, _foreignKeysLevelProgress, _indicesLevelProgress);
        final TableInfo _existingLevelProgress = TableInfo.read(db, "level_progress");
        if (!_infoLevelProgress.equals(_existingLevelProgress)) {
          return new RoomOpenHelper.ValidationResult(false, "level_progress(com.bparvej.findly.models.LevelProgressEntity).\n"
                  + " Expected:\n" + _infoLevelProgress + "\n"
                  + " Found:\n" + _existingLevelProgress);
        }
        final HashMap<String, TableInfo.Column> _columnsDailyChallengeProgress = new HashMap<String, TableInfo.Column>(4);
        _columnsDailyChallengeProgress.put("dateKey", new TableInfo.Column("dateKey", "TEXT", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsDailyChallengeProgress.put("challengeId", new TableInfo.Column("challengeId", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsDailyChallengeProgress.put("completed", new TableInfo.Column("completed", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsDailyChallengeProgress.put("rewardClaimed", new TableInfo.Column("rewardClaimed", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysDailyChallengeProgress = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesDailyChallengeProgress = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoDailyChallengeProgress = new TableInfo("daily_challenge_progress", _columnsDailyChallengeProgress, _foreignKeysDailyChallengeProgress, _indicesDailyChallengeProgress);
        final TableInfo _existingDailyChallengeProgress = TableInfo.read(db, "daily_challenge_progress");
        if (!_infoDailyChallengeProgress.equals(_existingDailyChallengeProgress)) {
          return new RoomOpenHelper.ValidationResult(false, "daily_challenge_progress(com.bparvej.findly.models.DailyChallengeEntity).\n"
                  + " Expected:\n" + _infoDailyChallengeProgress + "\n"
                  + " Found:\n" + _existingDailyChallengeProgress);
        }
        final HashMap<String, TableInfo.Column> _columnsDailyStreak = new HashMap<String, TableInfo.Column>(4);
        _columnsDailyStreak.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsDailyStreak.put("currentStreak", new TableInfo.Column("currentStreak", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsDailyStreak.put("lastCompletedDateKey", new TableInfo.Column("lastCompletedDateKey", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsDailyStreak.put("claimedMilestonesCsv", new TableInfo.Column("claimedMilestonesCsv", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysDailyStreak = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesDailyStreak = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoDailyStreak = new TableInfo("daily_streak", _columnsDailyStreak, _foreignKeysDailyStreak, _indicesDailyStreak);
        final TableInfo _existingDailyStreak = TableInfo.read(db, "daily_streak");
        if (!_infoDailyStreak.equals(_existingDailyStreak)) {
          return new RoomOpenHelper.ValidationResult(false, "daily_streak(com.bparvej.findly.models.DailyStreakEntity).\n"
                  + " Expected:\n" + _infoDailyStreak + "\n"
                  + " Found:\n" + _existingDailyStreak);
        }
        return new RoomOpenHelper.ValidationResult(true, null);
      }
    }, "35a923bfee82bbe22cc3b35c92c2f9ea", "0e6219098eb2dd6d5db411d08c2de403");
    final SupportSQLiteOpenHelper.Configuration _sqliteConfig = SupportSQLiteOpenHelper.Configuration.builder(config.context).name(config.name).callback(_openCallback).build();
    final SupportSQLiteOpenHelper _helper = config.sqliteOpenHelperFactory.create(_sqliteConfig);
    return _helper;
  }

  @Override
  @NonNull
  protected InvalidationTracker createInvalidationTracker() {
    final HashMap<String, String> _shadowTablesMap = new HashMap<String, String>(0);
    final HashMap<String, Set<String>> _viewTables = new HashMap<String, Set<String>>(0);
    return new InvalidationTracker(this, _shadowTablesMap, _viewTables, "player_progress","level_progress","daily_challenge_progress","daily_streak");
  }

  @Override
  public void clearAllTables() {
    super.assertNotMainThread();
    final SupportSQLiteDatabase _db = super.getOpenHelper().getWritableDatabase();
    try {
      super.beginTransaction();
      _db.execSQL("DELETE FROM `player_progress`");
      _db.execSQL("DELETE FROM `level_progress`");
      _db.execSQL("DELETE FROM `daily_challenge_progress`");
      _db.execSQL("DELETE FROM `daily_streak`");
      super.setTransactionSuccessful();
    } finally {
      super.endTransaction();
      _db.query("PRAGMA wal_checkpoint(FULL)").close();
      if (!_db.inTransaction()) {
        _db.execSQL("VACUUM");
      }
    }
  }

  @Override
  @NonNull
  protected Map<Class<?>, List<Class<?>>> getRequiredTypeConverters() {
    final HashMap<Class<?>, List<Class<?>>> _typeConvertersMap = new HashMap<Class<?>, List<Class<?>>>();
    _typeConvertersMap.put(ProgressDao.class, ProgressDao_Impl.getRequiredConverters());
    return _typeConvertersMap;
  }

  @Override
  @NonNull
  public Set<Class<? extends AutoMigrationSpec>> getRequiredAutoMigrationSpecs() {
    final HashSet<Class<? extends AutoMigrationSpec>> _autoMigrationSpecsSet = new HashSet<Class<? extends AutoMigrationSpec>>();
    return _autoMigrationSpecsSet;
  }

  @Override
  @NonNull
  public List<Migration> getAutoMigrations(
      @NonNull final Map<Class<? extends AutoMigrationSpec>, AutoMigrationSpec> autoMigrationSpecs) {
    final List<Migration> _autoMigrations = new ArrayList<Migration>();
    return _autoMigrations;
  }

  @Override
  public ProgressDao progressDao() {
    if (_progressDao != null) {
      return _progressDao;
    } else {
      synchronized(this) {
        if(_progressDao == null) {
          _progressDao = new ProgressDao_Impl(this);
        }
        return _progressDao;
      }
    }
  }
}
