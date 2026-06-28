package com.asha.copilot.data.dao;

import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.annotation.NonNull;
import androidx.room.CoroutinesRoom;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.asha.copilot.data.entity.Visit;
import java.lang.Class;
import java.lang.Exception;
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
import kotlinx.coroutines.flow.Flow;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation"})
public final class VisitDao_Impl implements VisitDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<Visit> __insertionAdapterOfVisit;

  private final EntityDeletionOrUpdateAdapter<Visit> __deletionAdapterOfVisit;

  private final EntityDeletionOrUpdateAdapter<Visit> __updateAdapterOfVisit;

  public VisitDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfVisit = new EntityInsertionAdapter<Visit>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `visits` (`id`,`patientId`,`visitDate`,`visitType`,`notes`,`riskTierAtVisit`,`updatedAt`,`vectorClock`,`isSynced`) VALUES (?,?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final Visit entity) {
        if (entity.getId() == null) {
          statement.bindNull(1);
        } else {
          statement.bindString(1, entity.getId());
        }
        if (entity.getPatientId() == null) {
          statement.bindNull(2);
        } else {
          statement.bindString(2, entity.getPatientId());
        }
        statement.bindLong(3, entity.getVisitDate());
        if (entity.getVisitType() == null) {
          statement.bindNull(4);
        } else {
          statement.bindString(4, entity.getVisitType());
        }
        if (entity.getNotes() == null) {
          statement.bindNull(5);
        } else {
          statement.bindString(5, entity.getNotes());
        }
        if (entity.getRiskTierAtVisit() == null) {
          statement.bindNull(6);
        } else {
          statement.bindString(6, entity.getRiskTierAtVisit());
        }
        statement.bindLong(7, entity.getUpdatedAt());
        if (entity.getVectorClock() == null) {
          statement.bindNull(8);
        } else {
          statement.bindString(8, entity.getVectorClock());
        }
        final int _tmp = entity.isSynced() ? 1 : 0;
        statement.bindLong(9, _tmp);
      }
    };
    this.__deletionAdapterOfVisit = new EntityDeletionOrUpdateAdapter<Visit>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "DELETE FROM `visits` WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final Visit entity) {
        if (entity.getId() == null) {
          statement.bindNull(1);
        } else {
          statement.bindString(1, entity.getId());
        }
      }
    };
    this.__updateAdapterOfVisit = new EntityDeletionOrUpdateAdapter<Visit>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "UPDATE OR ABORT `visits` SET `id` = ?,`patientId` = ?,`visitDate` = ?,`visitType` = ?,`notes` = ?,`riskTierAtVisit` = ?,`updatedAt` = ?,`vectorClock` = ?,`isSynced` = ? WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final Visit entity) {
        if (entity.getId() == null) {
          statement.bindNull(1);
        } else {
          statement.bindString(1, entity.getId());
        }
        if (entity.getPatientId() == null) {
          statement.bindNull(2);
        } else {
          statement.bindString(2, entity.getPatientId());
        }
        statement.bindLong(3, entity.getVisitDate());
        if (entity.getVisitType() == null) {
          statement.bindNull(4);
        } else {
          statement.bindString(4, entity.getVisitType());
        }
        if (entity.getNotes() == null) {
          statement.bindNull(5);
        } else {
          statement.bindString(5, entity.getNotes());
        }
        if (entity.getRiskTierAtVisit() == null) {
          statement.bindNull(6);
        } else {
          statement.bindString(6, entity.getRiskTierAtVisit());
        }
        statement.bindLong(7, entity.getUpdatedAt());
        if (entity.getVectorClock() == null) {
          statement.bindNull(8);
        } else {
          statement.bindString(8, entity.getVectorClock());
        }
        final int _tmp = entity.isSynced() ? 1 : 0;
        statement.bindLong(9, _tmp);
        if (entity.getId() == null) {
          statement.bindNull(10);
        } else {
          statement.bindString(10, entity.getId());
        }
      }
    };
  }

  @Override
  public Object insert(final Visit visit, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __insertionAdapterOfVisit.insert(visit);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object delete(final Visit visit, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __deletionAdapterOfVisit.handle(visit);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object update(final Visit visit, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __updateAdapterOfVisit.handle(visit);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Flow<List<Visit>> getVisitsForPatient(final String patientId) {
    final String _sql = "SELECT * FROM visits WHERE patientId = ? ORDER BY visitDate DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    if (patientId == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, patientId);
    }
    return CoroutinesRoom.createFlow(__db, false, new String[] {"visits"}, new Callable<List<Visit>>() {
      @Override
      @NonNull
      public List<Visit> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfPatientId = CursorUtil.getColumnIndexOrThrow(_cursor, "patientId");
          final int _cursorIndexOfVisitDate = CursorUtil.getColumnIndexOrThrow(_cursor, "visitDate");
          final int _cursorIndexOfVisitType = CursorUtil.getColumnIndexOrThrow(_cursor, "visitType");
          final int _cursorIndexOfNotes = CursorUtil.getColumnIndexOrThrow(_cursor, "notes");
          final int _cursorIndexOfRiskTierAtVisit = CursorUtil.getColumnIndexOrThrow(_cursor, "riskTierAtVisit");
          final int _cursorIndexOfUpdatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "updatedAt");
          final int _cursorIndexOfVectorClock = CursorUtil.getColumnIndexOrThrow(_cursor, "vectorClock");
          final int _cursorIndexOfIsSynced = CursorUtil.getColumnIndexOrThrow(_cursor, "isSynced");
          final List<Visit> _result = new ArrayList<Visit>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final Visit _item;
            final String _tmpId;
            if (_cursor.isNull(_cursorIndexOfId)) {
              _tmpId = null;
            } else {
              _tmpId = _cursor.getString(_cursorIndexOfId);
            }
            final String _tmpPatientId;
            if (_cursor.isNull(_cursorIndexOfPatientId)) {
              _tmpPatientId = null;
            } else {
              _tmpPatientId = _cursor.getString(_cursorIndexOfPatientId);
            }
            final long _tmpVisitDate;
            _tmpVisitDate = _cursor.getLong(_cursorIndexOfVisitDate);
            final String _tmpVisitType;
            if (_cursor.isNull(_cursorIndexOfVisitType)) {
              _tmpVisitType = null;
            } else {
              _tmpVisitType = _cursor.getString(_cursorIndexOfVisitType);
            }
            final String _tmpNotes;
            if (_cursor.isNull(_cursorIndexOfNotes)) {
              _tmpNotes = null;
            } else {
              _tmpNotes = _cursor.getString(_cursorIndexOfNotes);
            }
            final String _tmpRiskTierAtVisit;
            if (_cursor.isNull(_cursorIndexOfRiskTierAtVisit)) {
              _tmpRiskTierAtVisit = null;
            } else {
              _tmpRiskTierAtVisit = _cursor.getString(_cursorIndexOfRiskTierAtVisit);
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
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsSynced);
            _tmpIsSynced = _tmp != 0;
            _item = new Visit(_tmpId,_tmpPatientId,_tmpVisitDate,_tmpVisitType,_tmpNotes,_tmpRiskTierAtVisit,_tmpUpdatedAt,_tmpVectorClock,_tmpIsSynced);
            _result.add(_item);
          }
          return _result;
        } finally {
          _cursor.close();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @Override
  public Object getRecentVisits(final int limit,
      final Continuation<? super List<Visit>> $completion) {
    final String _sql = "SELECT * FROM visits ORDER BY visitDate DESC LIMIT ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, limit);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<List<Visit>>() {
      @Override
      @NonNull
      public List<Visit> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfPatientId = CursorUtil.getColumnIndexOrThrow(_cursor, "patientId");
          final int _cursorIndexOfVisitDate = CursorUtil.getColumnIndexOrThrow(_cursor, "visitDate");
          final int _cursorIndexOfVisitType = CursorUtil.getColumnIndexOrThrow(_cursor, "visitType");
          final int _cursorIndexOfNotes = CursorUtil.getColumnIndexOrThrow(_cursor, "notes");
          final int _cursorIndexOfRiskTierAtVisit = CursorUtil.getColumnIndexOrThrow(_cursor, "riskTierAtVisit");
          final int _cursorIndexOfUpdatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "updatedAt");
          final int _cursorIndexOfVectorClock = CursorUtil.getColumnIndexOrThrow(_cursor, "vectorClock");
          final int _cursorIndexOfIsSynced = CursorUtil.getColumnIndexOrThrow(_cursor, "isSynced");
          final List<Visit> _result = new ArrayList<Visit>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final Visit _item;
            final String _tmpId;
            if (_cursor.isNull(_cursorIndexOfId)) {
              _tmpId = null;
            } else {
              _tmpId = _cursor.getString(_cursorIndexOfId);
            }
            final String _tmpPatientId;
            if (_cursor.isNull(_cursorIndexOfPatientId)) {
              _tmpPatientId = null;
            } else {
              _tmpPatientId = _cursor.getString(_cursorIndexOfPatientId);
            }
            final long _tmpVisitDate;
            _tmpVisitDate = _cursor.getLong(_cursorIndexOfVisitDate);
            final String _tmpVisitType;
            if (_cursor.isNull(_cursorIndexOfVisitType)) {
              _tmpVisitType = null;
            } else {
              _tmpVisitType = _cursor.getString(_cursorIndexOfVisitType);
            }
            final String _tmpNotes;
            if (_cursor.isNull(_cursorIndexOfNotes)) {
              _tmpNotes = null;
            } else {
              _tmpNotes = _cursor.getString(_cursorIndexOfNotes);
            }
            final String _tmpRiskTierAtVisit;
            if (_cursor.isNull(_cursorIndexOfRiskTierAtVisit)) {
              _tmpRiskTierAtVisit = null;
            } else {
              _tmpRiskTierAtVisit = _cursor.getString(_cursorIndexOfRiskTierAtVisit);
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
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsSynced);
            _tmpIsSynced = _tmp != 0;
            _item = new Visit(_tmpId,_tmpPatientId,_tmpVisitDate,_tmpVisitType,_tmpNotes,_tmpRiskTierAtVisit,_tmpUpdatedAt,_tmpVectorClock,_tmpIsSynced);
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

  @Override
  public Object getUnsyncedVisits(final Continuation<? super List<Visit>> $completion) {
    final String _sql = "SELECT * FROM visits WHERE isSynced = 0";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<List<Visit>>() {
      @Override
      @NonNull
      public List<Visit> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfPatientId = CursorUtil.getColumnIndexOrThrow(_cursor, "patientId");
          final int _cursorIndexOfVisitDate = CursorUtil.getColumnIndexOrThrow(_cursor, "visitDate");
          final int _cursorIndexOfVisitType = CursorUtil.getColumnIndexOrThrow(_cursor, "visitType");
          final int _cursorIndexOfNotes = CursorUtil.getColumnIndexOrThrow(_cursor, "notes");
          final int _cursorIndexOfRiskTierAtVisit = CursorUtil.getColumnIndexOrThrow(_cursor, "riskTierAtVisit");
          final int _cursorIndexOfUpdatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "updatedAt");
          final int _cursorIndexOfVectorClock = CursorUtil.getColumnIndexOrThrow(_cursor, "vectorClock");
          final int _cursorIndexOfIsSynced = CursorUtil.getColumnIndexOrThrow(_cursor, "isSynced");
          final List<Visit> _result = new ArrayList<Visit>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final Visit _item;
            final String _tmpId;
            if (_cursor.isNull(_cursorIndexOfId)) {
              _tmpId = null;
            } else {
              _tmpId = _cursor.getString(_cursorIndexOfId);
            }
            final String _tmpPatientId;
            if (_cursor.isNull(_cursorIndexOfPatientId)) {
              _tmpPatientId = null;
            } else {
              _tmpPatientId = _cursor.getString(_cursorIndexOfPatientId);
            }
            final long _tmpVisitDate;
            _tmpVisitDate = _cursor.getLong(_cursorIndexOfVisitDate);
            final String _tmpVisitType;
            if (_cursor.isNull(_cursorIndexOfVisitType)) {
              _tmpVisitType = null;
            } else {
              _tmpVisitType = _cursor.getString(_cursorIndexOfVisitType);
            }
            final String _tmpNotes;
            if (_cursor.isNull(_cursorIndexOfNotes)) {
              _tmpNotes = null;
            } else {
              _tmpNotes = _cursor.getString(_cursorIndexOfNotes);
            }
            final String _tmpRiskTierAtVisit;
            if (_cursor.isNull(_cursorIndexOfRiskTierAtVisit)) {
              _tmpRiskTierAtVisit = null;
            } else {
              _tmpRiskTierAtVisit = _cursor.getString(_cursorIndexOfRiskTierAtVisit);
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
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsSynced);
            _tmpIsSynced = _tmp != 0;
            _item = new Visit(_tmpId,_tmpPatientId,_tmpVisitDate,_tmpVisitType,_tmpNotes,_tmpRiskTierAtVisit,_tmpUpdatedAt,_tmpVectorClock,_tmpIsSynced);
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
