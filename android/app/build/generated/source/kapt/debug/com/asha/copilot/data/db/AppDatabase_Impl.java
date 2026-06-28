package com.asha.copilot.data.db;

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
import com.asha.copilot.data.dao.PatientDao;
import com.asha.copilot.data.dao.PatientDao_Impl;
import com.asha.copilot.data.dao.SyncQueueDao;
import com.asha.copilot.data.dao.SyncQueueDao_Impl;
import com.asha.copilot.data.dao.VisitDao;
import com.asha.copilot.data.dao.VisitDao_Impl;
import com.asha.copilot.data.dao.VitalsDao;
import com.asha.copilot.data.dao.VitalsDao_Impl;
import java.lang.Class;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.annotation.processing.Generated;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation"})
public final class AppDatabase_Impl extends AppDatabase {
  private volatile PatientDao _patientDao;

  private volatile VisitDao _visitDao;

  private volatile VitalsDao _vitalsDao;

  private volatile SyncQueueDao _syncQueueDao;

  @Override
  @NonNull
  protected SupportSQLiteOpenHelper createOpenHelper(@NonNull final DatabaseConfiguration config) {
    final SupportSQLiteOpenHelper.Callback _openCallback = new RoomOpenHelper(config, new RoomOpenHelper.Delegate(1) {
      @Override
      public void createAllTables(@NonNull final SupportSQLiteDatabase db) {
        db.execSQL("CREATE TABLE IF NOT EXISTS `patients` (`id` TEXT NOT NULL, `fullName` TEXT NOT NULL, `abhaId` TEXT, `village` TEXT NOT NULL, `subCenter` TEXT NOT NULL, `age` INTEGER NOT NULL, `gender` TEXT NOT NULL, `isPregnant` INTEGER NOT NULL, `gestationalAgeWeeks` INTEGER, `gravida` INTEGER NOT NULL, `trimester` INTEGER, `riskTier` TEXT NOT NULL, `phoneNumber` TEXT, `createdAt` INTEGER NOT NULL, `updatedAt` INTEGER NOT NULL, `vectorClock` TEXT NOT NULL, `isSynced` INTEGER NOT NULL, PRIMARY KEY(`id`))");
        db.execSQL("CREATE INDEX IF NOT EXISTS `index_patients_riskTier` ON `patients` (`riskTier`)");
        db.execSQL("CREATE INDEX IF NOT EXISTS `index_patients_village` ON `patients` (`village`)");
        db.execSQL("CREATE TABLE IF NOT EXISTS `visits` (`id` TEXT NOT NULL, `patientId` TEXT NOT NULL, `visitDate` INTEGER NOT NULL, `visitType` TEXT NOT NULL, `notes` TEXT, `riskTierAtVisit` TEXT NOT NULL, `updatedAt` INTEGER NOT NULL, `vectorClock` TEXT NOT NULL, `isSynced` INTEGER NOT NULL, PRIMARY KEY(`id`), FOREIGN KEY(`patientId`) REFERENCES `patients`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE )");
        db.execSQL("CREATE INDEX IF NOT EXISTS `index_visits_patientId` ON `visits` (`patientId`)");
        db.execSQL("CREATE TABLE IF NOT EXISTS `vitals_records` (`id` TEXT NOT NULL, `visitId` TEXT NOT NULL, `bpSystolic` INTEGER, `bpDiastolic` INTEGER, `fundalHeight` REAL, `haemoglobin` REAL, `oedema` INTEGER NOT NULL, `weight` REAL, `pallor` INTEGER NOT NULL, `temperature` REAL, `pulseRate` INTEGER, `fetalHeartRate` INTEGER, `urineProtein` TEXT, `urineGlucose` TEXT, `anaemiaScreenResult` TEXT, `updatedAt` INTEGER NOT NULL, `vectorClock` TEXT NOT NULL, `isSynced` INTEGER NOT NULL, PRIMARY KEY(`id`), FOREIGN KEY(`visitId`) REFERENCES `visits`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE )");
        db.execSQL("CREATE INDEX IF NOT EXISTS `index_vitals_records_visitId` ON `vitals_records` (`visitId`)");
        db.execSQL("CREATE TABLE IF NOT EXISTS `sync_queue` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `entityType` TEXT NOT NULL, `entityId` TEXT NOT NULL, `payload` TEXT NOT NULL, `createdAt` INTEGER NOT NULL, `retryCount` INTEGER NOT NULL, `lastError` TEXT)");
        db.execSQL("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
        db.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, 'c7c35bc87f1f02ef3d8ca4b4a4af64ed')");
      }

      @Override
      public void dropAllTables(@NonNull final SupportSQLiteDatabase db) {
        db.execSQL("DROP TABLE IF EXISTS `patients`");
        db.execSQL("DROP TABLE IF EXISTS `visits`");
        db.execSQL("DROP TABLE IF EXISTS `vitals_records`");
        db.execSQL("DROP TABLE IF EXISTS `sync_queue`");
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
        db.execSQL("PRAGMA foreign_keys = ON");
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
        final HashMap<String, TableInfo.Column> _columnsPatients = new HashMap<String, TableInfo.Column>(17);
        _columnsPatients.put("id", new TableInfo.Column("id", "TEXT", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPatients.put("fullName", new TableInfo.Column("fullName", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPatients.put("abhaId", new TableInfo.Column("abhaId", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPatients.put("village", new TableInfo.Column("village", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPatients.put("subCenter", new TableInfo.Column("subCenter", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPatients.put("age", new TableInfo.Column("age", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPatients.put("gender", new TableInfo.Column("gender", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPatients.put("isPregnant", new TableInfo.Column("isPregnant", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPatients.put("gestationalAgeWeeks", new TableInfo.Column("gestationalAgeWeeks", "INTEGER", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPatients.put("gravida", new TableInfo.Column("gravida", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPatients.put("trimester", new TableInfo.Column("trimester", "INTEGER", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPatients.put("riskTier", new TableInfo.Column("riskTier", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPatients.put("phoneNumber", new TableInfo.Column("phoneNumber", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPatients.put("createdAt", new TableInfo.Column("createdAt", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPatients.put("updatedAt", new TableInfo.Column("updatedAt", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPatients.put("vectorClock", new TableInfo.Column("vectorClock", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPatients.put("isSynced", new TableInfo.Column("isSynced", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysPatients = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesPatients = new HashSet<TableInfo.Index>(2);
        _indicesPatients.add(new TableInfo.Index("index_patients_riskTier", false, Arrays.asList("riskTier"), Arrays.asList("ASC")));
        _indicesPatients.add(new TableInfo.Index("index_patients_village", false, Arrays.asList("village"), Arrays.asList("ASC")));
        final TableInfo _infoPatients = new TableInfo("patients", _columnsPatients, _foreignKeysPatients, _indicesPatients);
        final TableInfo _existingPatients = TableInfo.read(db, "patients");
        if (!_infoPatients.equals(_existingPatients)) {
          return new RoomOpenHelper.ValidationResult(false, "patients(com.asha.copilot.data.entity.Patient).\n"
                  + " Expected:\n" + _infoPatients + "\n"
                  + " Found:\n" + _existingPatients);
        }
        final HashMap<String, TableInfo.Column> _columnsVisits = new HashMap<String, TableInfo.Column>(9);
        _columnsVisits.put("id", new TableInfo.Column("id", "TEXT", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsVisits.put("patientId", new TableInfo.Column("patientId", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsVisits.put("visitDate", new TableInfo.Column("visitDate", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsVisits.put("visitType", new TableInfo.Column("visitType", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsVisits.put("notes", new TableInfo.Column("notes", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsVisits.put("riskTierAtVisit", new TableInfo.Column("riskTierAtVisit", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsVisits.put("updatedAt", new TableInfo.Column("updatedAt", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsVisits.put("vectorClock", new TableInfo.Column("vectorClock", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsVisits.put("isSynced", new TableInfo.Column("isSynced", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysVisits = new HashSet<TableInfo.ForeignKey>(1);
        _foreignKeysVisits.add(new TableInfo.ForeignKey("patients", "CASCADE", "NO ACTION", Arrays.asList("patientId"), Arrays.asList("id")));
        final HashSet<TableInfo.Index> _indicesVisits = new HashSet<TableInfo.Index>(1);
        _indicesVisits.add(new TableInfo.Index("index_visits_patientId", false, Arrays.asList("patientId"), Arrays.asList("ASC")));
        final TableInfo _infoVisits = new TableInfo("visits", _columnsVisits, _foreignKeysVisits, _indicesVisits);
        final TableInfo _existingVisits = TableInfo.read(db, "visits");
        if (!_infoVisits.equals(_existingVisits)) {
          return new RoomOpenHelper.ValidationResult(false, "visits(com.asha.copilot.data.entity.Visit).\n"
                  + " Expected:\n" + _infoVisits + "\n"
                  + " Found:\n" + _existingVisits);
        }
        final HashMap<String, TableInfo.Column> _columnsVitalsRecords = new HashMap<String, TableInfo.Column>(18);
        _columnsVitalsRecords.put("id", new TableInfo.Column("id", "TEXT", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsVitalsRecords.put("visitId", new TableInfo.Column("visitId", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsVitalsRecords.put("bpSystolic", new TableInfo.Column("bpSystolic", "INTEGER", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsVitalsRecords.put("bpDiastolic", new TableInfo.Column("bpDiastolic", "INTEGER", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsVitalsRecords.put("fundalHeight", new TableInfo.Column("fundalHeight", "REAL", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsVitalsRecords.put("haemoglobin", new TableInfo.Column("haemoglobin", "REAL", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsVitalsRecords.put("oedema", new TableInfo.Column("oedema", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsVitalsRecords.put("weight", new TableInfo.Column("weight", "REAL", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsVitalsRecords.put("pallor", new TableInfo.Column("pallor", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsVitalsRecords.put("temperature", new TableInfo.Column("temperature", "REAL", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsVitalsRecords.put("pulseRate", new TableInfo.Column("pulseRate", "INTEGER", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsVitalsRecords.put("fetalHeartRate", new TableInfo.Column("fetalHeartRate", "INTEGER", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsVitalsRecords.put("urineProtein", new TableInfo.Column("urineProtein", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsVitalsRecords.put("urineGlucose", new TableInfo.Column("urineGlucose", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsVitalsRecords.put("anaemiaScreenResult", new TableInfo.Column("anaemiaScreenResult", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsVitalsRecords.put("updatedAt", new TableInfo.Column("updatedAt", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsVitalsRecords.put("vectorClock", new TableInfo.Column("vectorClock", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsVitalsRecords.put("isSynced", new TableInfo.Column("isSynced", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysVitalsRecords = new HashSet<TableInfo.ForeignKey>(1);
        _foreignKeysVitalsRecords.add(new TableInfo.ForeignKey("visits", "CASCADE", "NO ACTION", Arrays.asList("visitId"), Arrays.asList("id")));
        final HashSet<TableInfo.Index> _indicesVitalsRecords = new HashSet<TableInfo.Index>(1);
        _indicesVitalsRecords.add(new TableInfo.Index("index_vitals_records_visitId", false, Arrays.asList("visitId"), Arrays.asList("ASC")));
        final TableInfo _infoVitalsRecords = new TableInfo("vitals_records", _columnsVitalsRecords, _foreignKeysVitalsRecords, _indicesVitalsRecords);
        final TableInfo _existingVitalsRecords = TableInfo.read(db, "vitals_records");
        if (!_infoVitalsRecords.equals(_existingVitalsRecords)) {
          return new RoomOpenHelper.ValidationResult(false, "vitals_records(com.asha.copilot.data.entity.VitalsRecord).\n"
                  + " Expected:\n" + _infoVitalsRecords + "\n"
                  + " Found:\n" + _existingVitalsRecords);
        }
        final HashMap<String, TableInfo.Column> _columnsSyncQueue = new HashMap<String, TableInfo.Column>(7);
        _columnsSyncQueue.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSyncQueue.put("entityType", new TableInfo.Column("entityType", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSyncQueue.put("entityId", new TableInfo.Column("entityId", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSyncQueue.put("payload", new TableInfo.Column("payload", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSyncQueue.put("createdAt", new TableInfo.Column("createdAt", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSyncQueue.put("retryCount", new TableInfo.Column("retryCount", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSyncQueue.put("lastError", new TableInfo.Column("lastError", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysSyncQueue = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesSyncQueue = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoSyncQueue = new TableInfo("sync_queue", _columnsSyncQueue, _foreignKeysSyncQueue, _indicesSyncQueue);
        final TableInfo _existingSyncQueue = TableInfo.read(db, "sync_queue");
        if (!_infoSyncQueue.equals(_existingSyncQueue)) {
          return new RoomOpenHelper.ValidationResult(false, "sync_queue(com.asha.copilot.data.entity.SyncQueue).\n"
                  + " Expected:\n" + _infoSyncQueue + "\n"
                  + " Found:\n" + _existingSyncQueue);
        }
        return new RoomOpenHelper.ValidationResult(true, null);
      }
    }, "c7c35bc87f1f02ef3d8ca4b4a4af64ed", "79c62583d889049a4e98845006e540df");
    final SupportSQLiteOpenHelper.Configuration _sqliteConfig = SupportSQLiteOpenHelper.Configuration.builder(config.context).name(config.name).callback(_openCallback).build();
    final SupportSQLiteOpenHelper _helper = config.sqliteOpenHelperFactory.create(_sqliteConfig);
    return _helper;
  }

  @Override
  @NonNull
  protected InvalidationTracker createInvalidationTracker() {
    final HashMap<String, String> _shadowTablesMap = new HashMap<String, String>(0);
    final HashMap<String, Set<String>> _viewTables = new HashMap<String, Set<String>>(0);
    return new InvalidationTracker(this, _shadowTablesMap, _viewTables, "patients","visits","vitals_records","sync_queue");
  }

  @Override
  public void clearAllTables() {
    super.assertNotMainThread();
    final SupportSQLiteDatabase _db = super.getOpenHelper().getWritableDatabase();
    final boolean _supportsDeferForeignKeys = android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.LOLLIPOP;
    try {
      if (!_supportsDeferForeignKeys) {
        _db.execSQL("PRAGMA foreign_keys = FALSE");
      }
      super.beginTransaction();
      if (_supportsDeferForeignKeys) {
        _db.execSQL("PRAGMA defer_foreign_keys = TRUE");
      }
      _db.execSQL("DELETE FROM `patients`");
      _db.execSQL("DELETE FROM `visits`");
      _db.execSQL("DELETE FROM `vitals_records`");
      _db.execSQL("DELETE FROM `sync_queue`");
      super.setTransactionSuccessful();
    } finally {
      super.endTransaction();
      if (!_supportsDeferForeignKeys) {
        _db.execSQL("PRAGMA foreign_keys = TRUE");
      }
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
    _typeConvertersMap.put(PatientDao.class, PatientDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(VisitDao.class, VisitDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(VitalsDao.class, VitalsDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(SyncQueueDao.class, SyncQueueDao_Impl.getRequiredConverters());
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
  public PatientDao patientDao() {
    if (_patientDao != null) {
      return _patientDao;
    } else {
      synchronized(this) {
        if(_patientDao == null) {
          _patientDao = new PatientDao_Impl(this);
        }
        return _patientDao;
      }
    }
  }

  @Override
  public VisitDao visitDao() {
    if (_visitDao != null) {
      return _visitDao;
    } else {
      synchronized(this) {
        if(_visitDao == null) {
          _visitDao = new VisitDao_Impl(this);
        }
        return _visitDao;
      }
    }
  }

  @Override
  public VitalsDao vitalsDao() {
    if (_vitalsDao != null) {
      return _vitalsDao;
    } else {
      synchronized(this) {
        if(_vitalsDao == null) {
          _vitalsDao = new VitalsDao_Impl(this);
        }
        return _vitalsDao;
      }
    }
  }

  @Override
  public SyncQueueDao syncQueueDao() {
    if (_syncQueueDao != null) {
      return _syncQueueDao;
    } else {
      synchronized(this) {
        if(_syncQueueDao == null) {
          _syncQueueDao = new SyncQueueDao_Impl(this);
        }
        return _syncQueueDao;
      }
    }
  }
}
