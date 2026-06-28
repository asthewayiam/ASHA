package com.asha.copilot.data.dao;

import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.room.CoroutinesRoom;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.asha.copilot.data.entity.VitalsRecord;
import java.lang.Class;
import java.lang.Exception;
import java.lang.Float;
import java.lang.Integer;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
import javax.annotation.processing.Generated;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation"})
public final class VitalsDao_Impl implements VitalsDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<VitalsRecord> __insertionAdapterOfVitalsRecord;

  private final EntityDeletionOrUpdateAdapter<VitalsRecord> __updateAdapterOfVitalsRecord;

  public VitalsDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfVitalsRecord = new EntityInsertionAdapter<VitalsRecord>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `vitals_records` (`id`,`visitId`,`bpSystolic`,`bpDiastolic`,`fundalHeight`,`haemoglobin`,`oedema`,`weight`,`pallor`,`temperature`,`pulseRate`,`fetalHeartRate`,`urineProtein`,`urineGlucose`,`anaemiaScreenResult`,`updatedAt`,`vectorClock`,`isSynced`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final VitalsRecord entity) {
        if (entity.getId() == null) {
          statement.bindNull(1);
        } else {
          statement.bindString(1, entity.getId());
        }
        if (entity.getVisitId() == null) {
          statement.bindNull(2);
        } else {
          statement.bindString(2, entity.getVisitId());
        }
        if (entity.getBpSystolic() == null) {
          statement.bindNull(3);
        } else {
          statement.bindLong(3, entity.getBpSystolic());
        }
        if (entity.getBpDiastolic() == null) {
          statement.bindNull(4);
        } else {
          statement.bindLong(4, entity.getBpDiastolic());
        }
        if (entity.getFundalHeight() == null) {
          statement.bindNull(5);
        } else {
          statement.bindDouble(5, entity.getFundalHeight());
        }
        if (entity.getHaemoglobin() == null) {
          statement.bindNull(6);
        } else {
          statement.bindDouble(6, entity.getHaemoglobin());
        }
        final int _tmp = entity.getOedema() ? 1 : 0;
        statement.bindLong(7, _tmp);
        if (entity.getWeight() == null) {
          statement.bindNull(8);
        } else {
          statement.bindDouble(8, entity.getWeight());
        }
        final int _tmp_1 = entity.getPallor() ? 1 : 0;
        statement.bindLong(9, _tmp_1);
        if (entity.getTemperature() == null) {
          statement.bindNull(10);
        } else {
          statement.bindDouble(10, entity.getTemperature());
        }
        if (entity.getPulseRate() == null) {
          statement.bindNull(11);
        } else {
          statement.bindLong(11, entity.getPulseRate());
        }
        if (entity.getFetalHeartRate() == null) {
          statement.bindNull(12);
        } else {
          statement.bindLong(12, entity.getFetalHeartRate());
        }
        if (entity.getUrineProtein() == null) {
          statement.bindNull(13);
        } else {
          statement.bindString(13, entity.getUrineProtein());
        }
        if (entity.getUrineGlucose() == null) {
          statement.bindNull(14);
        } else {
          statement.bindString(14, entity.getUrineGlucose());
        }
        if (entity.getAnaemiaScreenResult() == null) {
          statement.bindNull(15);
        } else {
          statement.bindString(15, entity.getAnaemiaScreenResult());
        }
        statement.bindLong(16, entity.getUpdatedAt());
        if (entity.getVectorClock() == null) {
          statement.bindNull(17);
        } else {
          statement.bindString(17, entity.getVectorClock());
        }
        final int _tmp_2 = entity.isSynced() ? 1 : 0;
        statement.bindLong(18, _tmp_2);
      }
    };
    this.__updateAdapterOfVitalsRecord = new EntityDeletionOrUpdateAdapter<VitalsRecord>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "UPDATE OR ABORT `vitals_records` SET `id` = ?,`visitId` = ?,`bpSystolic` = ?,`bpDiastolic` = ?,`fundalHeight` = ?,`haemoglobin` = ?,`oedema` = ?,`weight` = ?,`pallor` = ?,`temperature` = ?,`pulseRate` = ?,`fetalHeartRate` = ?,`urineProtein` = ?,`urineGlucose` = ?,`anaemiaScreenResult` = ?,`updatedAt` = ?,`vectorClock` = ?,`isSynced` = ? WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final VitalsRecord entity) {
        if (entity.getId() == null) {
          statement.bindNull(1);
        } else {
          statement.bindString(1, entity.getId());
        }
        if (entity.getVisitId() == null) {
          statement.bindNull(2);
        } else {
          statement.bindString(2, entity.getVisitId());
        }
        if (entity.getBpSystolic() == null) {
          statement.bindNull(3);
        } else {
          statement.bindLong(3, entity.getBpSystolic());
        }
        if (entity.getBpDiastolic() == null) {
          statement.bindNull(4);
        } else {
          statement.bindLong(4, entity.getBpDiastolic());
        }
        if (entity.getFundalHeight() == null) {
          statement.bindNull(5);
        } else {
          statement.bindDouble(5, entity.getFundalHeight());
        }
        if (entity.getHaemoglobin() == null) {
          statement.bindNull(6);
        } else {
          statement.bindDouble(6, entity.getHaemoglobin());
        }
        final int _tmp = entity.getOedema() ? 1 : 0;
        statement.bindLong(7, _tmp);
        if (entity.getWeight() == null) {
          statement.bindNull(8);
        } else {
          statement.bindDouble(8, entity.getWeight());
        }
        final int _tmp_1 = entity.getPallor() ? 1 : 0;
        statement.bindLong(9, _tmp_1);
        if (entity.getTemperature() == null) {
          statement.bindNull(10);
        } else {
          statement.bindDouble(10, entity.getTemperature());
        }
        if (entity.getPulseRate() == null) {
          statement.bindNull(11);
        } else {
          statement.bindLong(11, entity.getPulseRate());
        }
        if (entity.getFetalHeartRate() == null) {
          statement.bindNull(12);
        } else {
          statement.bindLong(12, entity.getFetalHeartRate());
        }
        if (entity.getUrineProtein() == null) {
          statement.bindNull(13);
        } else {
          statement.bindString(13, entity.getUrineProtein());
        }
        if (entity.getUrineGlucose() == null) {
          statement.bindNull(14);
        } else {
          statement.bindString(14, entity.getUrineGlucose());
        }
        if (entity.getAnaemiaScreenResult() == null) {
          statement.bindNull(15);
        } else {
          statement.bindString(15, entity.getAnaemiaScreenResult());
        }
        statement.bindLong(16, entity.getUpdatedAt());
        if (entity.getVectorClock() == null) {
          statement.bindNull(17);
        } else {
          statement.bindString(17, entity.getVectorClock());
        }
        final int _tmp_2 = entity.isSynced() ? 1 : 0;
        statement.bindLong(18, _tmp_2);
        if (entity.getId() == null) {
          statement.bindNull(19);
        } else {
          statement.bindString(19, entity.getId());
        }
      }
    };
  }

  @Override
  public Object insert(final VitalsRecord vitals, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __insertionAdapterOfVitalsRecord.insert(vitals);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object update(final VitalsRecord vitals, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __updateAdapterOfVitalsRecord.handle(vitals);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object getVitalsForVisit(final String visitId,
      final Continuation<? super VitalsRecord> $completion) {
    final String _sql = "SELECT * FROM vitals_records WHERE visitId = ? LIMIT 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    if (visitId == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, visitId);
    }
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<VitalsRecord>() {
      @Override
      @Nullable
      public VitalsRecord call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfVisitId = CursorUtil.getColumnIndexOrThrow(_cursor, "visitId");
          final int _cursorIndexOfBpSystolic = CursorUtil.getColumnIndexOrThrow(_cursor, "bpSystolic");
          final int _cursorIndexOfBpDiastolic = CursorUtil.getColumnIndexOrThrow(_cursor, "bpDiastolic");
          final int _cursorIndexOfFundalHeight = CursorUtil.getColumnIndexOrThrow(_cursor, "fundalHeight");
          final int _cursorIndexOfHaemoglobin = CursorUtil.getColumnIndexOrThrow(_cursor, "haemoglobin");
          final int _cursorIndexOfOedema = CursorUtil.getColumnIndexOrThrow(_cursor, "oedema");
          final int _cursorIndexOfWeight = CursorUtil.getColumnIndexOrThrow(_cursor, "weight");
          final int _cursorIndexOfPallor = CursorUtil.getColumnIndexOrThrow(_cursor, "pallor");
          final int _cursorIndexOfTemperature = CursorUtil.getColumnIndexOrThrow(_cursor, "temperature");
          final int _cursorIndexOfPulseRate = CursorUtil.getColumnIndexOrThrow(_cursor, "pulseRate");
          final int _cursorIndexOfFetalHeartRate = CursorUtil.getColumnIndexOrThrow(_cursor, "fetalHeartRate");
          final int _cursorIndexOfUrineProtein = CursorUtil.getColumnIndexOrThrow(_cursor, "urineProtein");
          final int _cursorIndexOfUrineGlucose = CursorUtil.getColumnIndexOrThrow(_cursor, "urineGlucose");
          final int _cursorIndexOfAnaemiaScreenResult = CursorUtil.getColumnIndexOrThrow(_cursor, "anaemiaScreenResult");
          final int _cursorIndexOfUpdatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "updatedAt");
          final int _cursorIndexOfVectorClock = CursorUtil.getColumnIndexOrThrow(_cursor, "vectorClock");
          final int _cursorIndexOfIsSynced = CursorUtil.getColumnIndexOrThrow(_cursor, "isSynced");
          final VitalsRecord _result;
          if (_cursor.moveToFirst()) {
            final String _tmpId;
            if (_cursor.isNull(_cursorIndexOfId)) {
              _tmpId = null;
            } else {
              _tmpId = _cursor.getString(_cursorIndexOfId);
            }
            final String _tmpVisitId;
            if (_cursor.isNull(_cursorIndexOfVisitId)) {
              _tmpVisitId = null;
            } else {
              _tmpVisitId = _cursor.getString(_cursorIndexOfVisitId);
            }
            final Integer _tmpBpSystolic;
            if (_cursor.isNull(_cursorIndexOfBpSystolic)) {
              _tmpBpSystolic = null;
            } else {
              _tmpBpSystolic = _cursor.getInt(_cursorIndexOfBpSystolic);
            }
            final Integer _tmpBpDiastolic;
            if (_cursor.isNull(_cursorIndexOfBpDiastolic)) {
              _tmpBpDiastolic = null;
            } else {
              _tmpBpDiastolic = _cursor.getInt(_cursorIndexOfBpDiastolic);
            }
            final Float _tmpFundalHeight;
            if (_cursor.isNull(_cursorIndexOfFundalHeight)) {
              _tmpFundalHeight = null;
            } else {
              _tmpFundalHeight = _cursor.getFloat(_cursorIndexOfFundalHeight);
            }
            final Float _tmpHaemoglobin;
            if (_cursor.isNull(_cursorIndexOfHaemoglobin)) {
              _tmpHaemoglobin = null;
            } else {
              _tmpHaemoglobin = _cursor.getFloat(_cursorIndexOfHaemoglobin);
            }
            final boolean _tmpOedema;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfOedema);
            _tmpOedema = _tmp != 0;
            final Float _tmpWeight;
            if (_cursor.isNull(_cursorIndexOfWeight)) {
              _tmpWeight = null;
            } else {
              _tmpWeight = _cursor.getFloat(_cursorIndexOfWeight);
            }
            final boolean _tmpPallor;
            final int _tmp_1;
            _tmp_1 = _cursor.getInt(_cursorIndexOfPallor);
            _tmpPallor = _tmp_1 != 0;
            final Float _tmpTemperature;
            if (_cursor.isNull(_cursorIndexOfTemperature)) {
              _tmpTemperature = null;
            } else {
              _tmpTemperature = _cursor.getFloat(_cursorIndexOfTemperature);
            }
            final Integer _tmpPulseRate;
            if (_cursor.isNull(_cursorIndexOfPulseRate)) {
              _tmpPulseRate = null;
            } else {
              _tmpPulseRate = _cursor.getInt(_cursorIndexOfPulseRate);
            }
            final Integer _tmpFetalHeartRate;
            if (_cursor.isNull(_cursorIndexOfFetalHeartRate)) {
              _tmpFetalHeartRate = null;
            } else {
              _tmpFetalHeartRate = _cursor.getInt(_cursorIndexOfFetalHeartRate);
            }
            final String _tmpUrineProtein;
            if (_cursor.isNull(_cursorIndexOfUrineProtein)) {
              _tmpUrineProtein = null;
            } else {
              _tmpUrineProtein = _cursor.getString(_cursorIndexOfUrineProtein);
            }
            final String _tmpUrineGlucose;
            if (_cursor.isNull(_cursorIndexOfUrineGlucose)) {
              _tmpUrineGlucose = null;
            } else {
              _tmpUrineGlucose = _cursor.getString(_cursorIndexOfUrineGlucose);
            }
            final String _tmpAnaemiaScreenResult;
            if (_cursor.isNull(_cursorIndexOfAnaemiaScreenResult)) {
              _tmpAnaemiaScreenResult = null;
            } else {
              _tmpAnaemiaScreenResult = _cursor.getString(_cursorIndexOfAnaemiaScreenResult);
            }
            final long _tmpUpdatedAt;
            _tmpUpdatedAt = _cursor.getLong(_cursorIndexOfUpdatedAt);
            final String _tmpVectorClock;
            if (_cursor.isNull(_cursorIndexOfVectorClock)) {
              _tmpVectorClock = null;
            } else {
              _tmpVectorClock = _cursor.getString(_cursorIndexOfVectorClock);
            }
            final boolean _tmpIsSynced;
            final int _tmp_2;
            _tmp_2 = _cursor.getInt(_cursorIndexOfIsSynced);
            _tmpIsSynced = _tmp_2 != 0;
            _result = new VitalsRecord(_tmpId,_tmpVisitId,_tmpBpSystolic,_tmpBpDiastolic,_tmpFundalHeight,_tmpHaemoglobin,_tmpOedema,_tmpWeight,_tmpPallor,_tmpTemperature,_tmpPulseRate,_tmpFetalHeartRate,_tmpUrineProtein,_tmpUrineGlucose,_tmpAnaemiaScreenResult,_tmpUpdatedAt,_tmpVectorClock,_tmpIsSynced);
          } else {
            _result = null;
          }
          return _result;
        } finally {
          _cursor.close();
          _statement.release();
        }
      }
    }, $completion);
  }

  @Override
  public Object getLatestVitalsForPatient(final String patientId,
      final Continuation<? super VitalsRecord> $completion) {
    final String _sql = "\n"
            + "        SELECT vr.* FROM vitals_records vr\n"
            + "        INNER JOIN visits v ON vr.visitId = v.id\n"
            + "        WHERE v.patientId = ?\n"
            + "        ORDER BY v.visitDate DESC\n"
            + "        LIMIT 1\n"
            + "        ";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    if (patientId == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, patientId);
    }
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<VitalsRecord>() {
      @Override
      @Nullable
      public VitalsRecord call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfVisitId = CursorUtil.getColumnIndexOrThrow(_cursor, "visitId");
          final int _cursorIndexOfBpSystolic = CursorUtil.getColumnIndexOrThrow(_cursor, "bpSystolic");
          final int _cursorIndexOfBpDiastolic = CursorUtil.getColumnIndexOrThrow(_cursor, "bpDiastolic");
          final int _cursorIndexOfFundalHeight = CursorUtil.getColumnIndexOrThrow(_cursor, "fundalHeight");
          final int _cursorIndexOfHaemoglobin = CursorUtil.getColumnIndexOrThrow(_cursor, "haemoglobin");
          final int _cursorIndexOfOedema = CursorUtil.getColumnIndexOrThrow(_cursor, "oedema");
          final int _cursorIndexOfWeight = CursorUtil.getColumnIndexOrThrow(_cursor, "weight");
          final int _cursorIndexOfPallor = CursorUtil.getColumnIndexOrThrow(_cursor, "pallor");
          final int _cursorIndexOfTemperature = CursorUtil.getColumnIndexOrThrow(_cursor, "temperature");
          final int _cursorIndexOfPulseRate = CursorUtil.getColumnIndexOrThrow(_cursor, "pulseRate");
          final int _cursorIndexOfFetalHeartRate = CursorUtil.getColumnIndexOrThrow(_cursor, "fetalHeartRate");
          final int _cursorIndexOfUrineProtein = CursorUtil.getColumnIndexOrThrow(_cursor, "urineProtein");
          final int _cursorIndexOfUrineGlucose = CursorUtil.getColumnIndexOrThrow(_cursor, "urineGlucose");
          final int _cursorIndexOfAnaemiaScreenResult = CursorUtil.getColumnIndexOrThrow(_cursor, "anaemiaScreenResult");
          final int _cursorIndexOfUpdatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "updatedAt");
          final int _cursorIndexOfVectorClock = CursorUtil.getColumnIndexOrThrow(_cursor, "vectorClock");
          final int _cursorIndexOfIsSynced = CursorUtil.getColumnIndexOrThrow(_cursor, "isSynced");
          final VitalsRecord _result;
          if (_cursor.moveToFirst()) {
            final String _tmpId;
            if (_cursor.isNull(_cursorIndexOfId)) {
              _tmpId = null;
            } else {
              _tmpId = _cursor.getString(_cursorIndexOfId);
            }
            final String _tmpVisitId;
            if (_cursor.isNull(_cursorIndexOfVisitId)) {
              _tmpVisitId = null;
            } else {
              _tmpVisitId = _cursor.getString(_cursorIndexOfVisitId);
            }
            final Integer _tmpBpSystolic;
            if (_cursor.isNull(_cursorIndexOfBpSystolic)) {
              _tmpBpSystolic = null;
            } else {
              _tmpBpSystolic = _cursor.getInt(_cursorIndexOfBpSystolic);
            }
            final Integer _tmpBpDiastolic;
            if (_cursor.isNull(_cursorIndexOfBpDiastolic)) {
              _tmpBpDiastolic = null;
            } else {
              _tmpBpDiastolic = _cursor.getInt(_cursorIndexOfBpDiastolic);
            }
            final Float _tmpFundalHeight;
            if (_cursor.isNull(_cursorIndexOfFundalHeight)) {
              _tmpFundalHeight = null;
            } else {
              _tmpFundalHeight = _cursor.getFloat(_cursorIndexOfFundalHeight);
            }
            final Float _tmpHaemoglobin;
            if (_cursor.isNull(_cursorIndexOfHaemoglobin)) {
              _tmpHaemoglobin = null;
            } else {
              _tmpHaemoglobin = _cursor.getFloat(_cursorIndexOfHaemoglobin);
            }
            final boolean _tmpOedema;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfOedema);
            _tmpOedema = _tmp != 0;
            final Float _tmpWeight;
            if (_cursor.isNull(_cursorIndexOfWeight)) {
              _tmpWeight = null;
            } else {
              _tmpWeight = _cursor.getFloat(_cursorIndexOfWeight);
            }
            final boolean _tmpPallor;
            final int _tmp_1;
            _tmp_1 = _cursor.getInt(_cursorIndexOfPallor);
            _tmpPallor = _tmp_1 != 0;
            final Float _tmpTemperature;
            if (_cursor.isNull(_cursorIndexOfTemperature)) {
              _tmpTemperature = null;
            } else {
              _tmpTemperature = _cursor.getFloat(_cursorIndexOfTemperature);
            }
            final Integer _tmpPulseRate;
            if (_cursor.isNull(_cursorIndexOfPulseRate)) {
              _tmpPulseRate = null;
            } else {
              _tmpPulseRate = _cursor.getInt(_cursorIndexOfPulseRate);
            }
            final Integer _tmpFetalHeartRate;
            if (_cursor.isNull(_cursorIndexOfFetalHeartRate)) {
              _tmpFetalHeartRate = null;
            } else {
              _tmpFetalHeartRate = _cursor.getInt(_cursorIndexOfFetalHeartRate);
            }
            final String _tmpUrineProtein;
            if (_cursor.isNull(_cursorIndexOfUrineProtein)) {
              _tmpUrineProtein = null;
            } else {
              _tmpUrineProtein = _cursor.getString(_cursorIndexOfUrineProtein);
            }
            final String _tmpUrineGlucose;
            if (_cursor.isNull(_cursorIndexOfUrineGlucose)) {
              _tmpUrineGlucose = null;
            } else {
              _tmpUrineGlucose = _cursor.getString(_cursorIndexOfUrineGlucose);
            }
            final String _tmpAnaemiaScreenResult;
            if (_cursor.isNull(_cursorIndexOfAnaemiaScreenResult)) {
              _tmpAnaemiaScreenResult = null;
            } else {
              _tmpAnaemiaScreenResult = _cursor.getString(_cursorIndexOfAnaemiaScreenResult);
            }
            final long _tmpUpdatedAt;
            _tmpUpdatedAt = _cursor.getLong(_cursorIndexOfUpdatedAt);
            final String _tmpVectorClock;
            if (_cursor.isNull(_cursorIndexOfVectorClock)) {
              _tmpVectorClock = null;
            } else {
              _tmpVectorClock = _cursor.getString(_cursorIndexOfVectorClock);
            }
            final boolean _tmpIsSynced;
            final int _tmp_2;
            _tmp_2 = _cursor.getInt(_cursorIndexOfIsSynced);
            _tmpIsSynced = _tmp_2 != 0;
            _result = new VitalsRecord(_tmpId,_tmpVisitId,_tmpBpSystolic,_tmpBpDiastolic,_tmpFundalHeight,_tmpHaemoglobin,_tmpOedema,_tmpWeight,_tmpPallor,_tmpTemperature,_tmpPulseRate,_tmpFetalHeartRate,_tmpUrineProtein,_tmpUrineGlucose,_tmpAnaemiaScreenResult,_tmpUpdatedAt,_tmpVectorClock,_tmpIsSynced);
          } else {
            _result = null;
          }
          return _result;
        } finally {
          _cursor.close();
          _statement.release();
        }
      }
    }, $completion);
  }

  @Override
  public Object getUnsyncedVitals(final Continuation<? super List<VitalsRecord>> $completion) {
    final String _sql = "SELECT * FROM vitals_records WHERE isSynced = 0";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<List<VitalsRecord>>() {
      @Override
      @NonNull
      public List<VitalsRecord> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfVisitId = CursorUtil.getColumnIndexOrThrow(_cursor, "visitId");
          final int _cursorIndexOfBpSystolic = CursorUtil.getColumnIndexOrThrow(_cursor, "bpSystolic");
          final int _cursorIndexOfBpDiastolic = CursorUtil.getColumnIndexOrThrow(_cursor, "bpDiastolic");
          final int _cursorIndexOfFundalHeight = CursorUtil.getColumnIndexOrThrow(_cursor, "fundalHeight");
          final int _cursorIndexOfHaemoglobin = CursorUtil.getColumnIndexOrThrow(_cursor, "haemoglobin");
          final int _cursorIndexOfOedema = CursorUtil.getColumnIndexOrThrow(_cursor, "oedema");
          final int _cursorIndexOfWeight = CursorUtil.getColumnIndexOrThrow(_cursor, "weight");
          final int _cursorIndexOfPallor = CursorUtil.getColumnIndexOrThrow(_cursor, "pallor");
          final int _cursorIndexOfTemperature = CursorUtil.getColumnIndexOrThrow(_cursor, "temperature");
          final int _cursorIndexOfPulseRate = CursorUtil.getColumnIndexOrThrow(_cursor, "pulseRate");
          final int _cursorIndexOfFetalHeartRate = CursorUtil.getColumnIndexOrThrow(_cursor, "fetalHeartRate");
          final int _cursorIndexOfUrineProtein = CursorUtil.getColumnIndexOrThrow(_cursor, "urineProtein");
          final int _cursorIndexOfUrineGlucose = CursorUtil.getColumnIndexOrThrow(_cursor, "urineGlucose");
          final int _cursorIndexOfAnaemiaScreenResult = CursorUtil.getColumnIndexOrThrow(_cursor, "anaemiaScreenResult");
          final int _cursorIndexOfUpdatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "updatedAt");
          final int _cursorIndexOfVectorClock = CursorUtil.getColumnIndexOrThrow(_cursor, "vectorClock");
          final int _cursorIndexOfIsSynced = CursorUtil.getColumnIndexOrThrow(_cursor, "isSynced");
          final List<VitalsRecord> _result = new ArrayList<VitalsRecord>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final VitalsRecord _item;
            final String _tmpId;
            if (_cursor.isNull(_cursorIndexOfId)) {
              _tmpId = null;
            } else {
              _tmpId = _cursor.getString(_cursorIndexOfId);
            }
            final String _tmpVisitId;
            if (_cursor.isNull(_cursorIndexOfVisitId)) {
              _tmpVisitId = null;
            } else {
              _tmpVisitId = _cursor.getString(_cursorIndexOfVisitId);
            }
            final Integer _tmpBpSystolic;
            if (_cursor.isNull(_cursorIndexOfBpSystolic)) {
              _tmpBpSystolic = null;
            } else {
              _tmpBpSystolic = _cursor.getInt(_cursorIndexOfBpSystolic);
            }
            final Integer _tmpBpDiastolic;
            if (_cursor.isNull(_cursorIndexOfBpDiastolic)) {
              _tmpBpDiastolic = null;
            } else {
              _tmpBpDiastolic = _cursor.getInt(_cursorIndexOfBpDiastolic);
            }
            final Float _tmpFundalHeight;
            if (_cursor.isNull(_cursorIndexOfFundalHeight)) {
              _tmpFundalHeight = null;
            } else {
              _tmpFundalHeight = _cursor.getFloat(_cursorIndexOfFundalHeight);
            }
            final Float _tmpHaemoglobin;
            if (_cursor.isNull(_cursorIndexOfHaemoglobin)) {
              _tmpHaemoglobin = null;
            } else {
              _tmpHaemoglobin = _cursor.getFloat(_cursorIndexOfHaemoglobin);
            }
            final boolean _tmpOedema;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfOedema);
            _tmpOedema = _tmp != 0;
            final Float _tmpWeight;
            if (_cursor.isNull(_cursorIndexOfWeight)) {
              _tmpWeight = null;
            } else {
              _tmpWeight = _cursor.getFloat(_cursorIndexOfWeight);
            }
            final boolean _tmpPallor;
            final int _tmp_1;
            _tmp_1 = _cursor.getInt(_cursorIndexOfPallor);
            _tmpPallor = _tmp_1 != 0;
            final Float _tmpTemperature;
            if (_cursor.isNull(_cursorIndexOfTemperature)) {
              _tmpTemperature = null;
            } else {
              _tmpTemperature = _cursor.getFloat(_cursorIndexOfTemperature);
            }
            final Integer _tmpPulseRate;
            if (_cursor.isNull(_cursorIndexOfPulseRate)) {
              _tmpPulseRate = null;
            } else {
              _tmpPulseRate = _cursor.getInt(_cursorIndexOfPulseRate);
            }
            final Integer _tmpFetalHeartRate;
            if (_cursor.isNull(_cursorIndexOfFetalHeartRate)) {
              _tmpFetalHeartRate = null;
            } else {
              _tmpFetalHeartRate = _cursor.getInt(_cursorIndexOfFetalHeartRate);
            }
            final String _tmpUrineProtein;
            if (_cursor.isNull(_cursorIndexOfUrineProtein)) {
              _tmpUrineProtein = null;
            } else {
              _tmpUrineProtein = _cursor.getString(_cursorIndexOfUrineProtein);
            }
            final String _tmpUrineGlucose;
            if (_cursor.isNull(_cursorIndexOfUrineGlucose)) {
              _tmpUrineGlucose = null;
            } else {
              _tmpUrineGlucose = _cursor.getString(_cursorIndexOfUrineGlucose);
            }
            final String _tmpAnaemiaScreenResult;
            if (_cursor.isNull(_cursorIndexOfAnaemiaScreenResult)) {
              _tmpAnaemiaScreenResult = null;
            } else {
              _tmpAnaemiaScreenResult = _cursor.getString(_cursorIndexOfAnaemiaScreenResult);
            }
            final long _tmpUpdatedAt;
            _tmpUpdatedAt = _cursor.getLong(_cursorIndexOfUpdatedAt);
            final String _tmpVectorClock;
            if (_cursor.isNull(_cursorIndexOfVectorClock)) {
              _tmpVectorClock = null;
            } else {
              _tmpVectorClock = _cursor.getString(_cursorIndexOfVectorClock);
            }
            final boolean _tmpIsSynced;
            final int _tmp_2;
            _tmp_2 = _cursor.getInt(_cursorIndexOfIsSynced);
            _tmpIsSynced = _tmp_2 != 0;
            _item = new VitalsRecord(_tmpId,_tmpVisitId,_tmpBpSystolic,_tmpBpDiastolic,_tmpFundalHeight,_tmpHaemoglobin,_tmpOedema,_tmpWeight,_tmpPallor,_tmpTemperature,_tmpPulseRate,_tmpFetalHeartRate,_tmpUrineProtein,_tmpUrineGlucose,_tmpAnaemiaScreenResult,_tmpUpdatedAt,_tmpVectorClock,_tmpIsSynced);
            _result.add(_item);
          }
          return _result;
        } finally {
          _cursor.close();
          _statement.release();
        }
      }
    }, $completion);
  }

  @NonNull
  public static List<Class<?>> getRequiredConverters() {
    return Collections.emptyList();
  }
}
