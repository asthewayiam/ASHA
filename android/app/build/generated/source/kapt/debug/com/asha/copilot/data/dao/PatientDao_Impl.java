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
import com.asha.copilot.data.entity.Patient;
import java.lang.Class;
import java.lang.Exception;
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
import kotlinx.coroutines.flow.Flow;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation"})
public final class PatientDao_Impl implements PatientDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<Patient> __insertionAdapterOfPatient;

  private final EntityDeletionOrUpdateAdapter<Patient> __deletionAdapterOfPatient;

  private final EntityDeletionOrUpdateAdapter<Patient> __updateAdapterOfPatient;

  public PatientDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfPatient = new EntityInsertionAdapter<Patient>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `patients` (`id`,`fullName`,`abhaId`,`village`,`subCenter`,`age`,`gender`,`isPregnant`,`gestationalAgeWeeks`,`gravida`,`trimester`,`riskTier`,`phoneNumber`,`createdAt`,`updatedAt`,`vectorClock`,`isSynced`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final Patient entity) {
        if (entity.getId() == null) {
          statement.bindNull(1);
        } else {
          statement.bindString(1, entity.getId());
        }
        if (entity.getFullName() == null) {
          statement.bindNull(2);
        } else {
          statement.bindString(2, entity.getFullName());
        }
        if (entity.getAbhaId() == null) {
          statement.bindNull(3);
        } else {
          statement.bindString(3, entity.getAbhaId());
        }
        if (entity.getVillage() == null) {
          statement.bindNull(4);
        } else {
          statement.bindString(4, entity.getVillage());
        }
        if (entity.getSubCenter() == null) {
          statement.bindNull(5);
        } else {
          statement.bindString(5, entity.getSubCenter());
        }
        statement.bindLong(6, entity.getAge());
        if (entity.getGender() == null) {
          statement.bindNull(7);
        } else {
          statement.bindString(7, entity.getGender());
        }
        final int _tmp = entity.isPregnant() ? 1 : 0;
        statement.bindLong(8, _tmp);
        if (entity.getGestationalAgeWeeks() == null) {
          statement.bindNull(9);
        } else {
          statement.bindLong(9, entity.getGestationalAgeWeeks());
        }
        statement.bindLong(10, entity.getGravida());
        if (entity.getTrimester() == null) {
          statement.bindNull(11);
        } else {
          statement.bindLong(11, entity.getTrimester());
        }
        if (entity.getRiskTier() == null) {
          statement.bindNull(12);
        } else {
          statement.bindString(12, entity.getRiskTier());
        }
        if (entity.getPhoneNumber() == null) {
          statement.bindNull(13);
        } else {
          statement.bindString(13, entity.getPhoneNumber());
        }
        statement.bindLong(14, entity.getCreatedAt());
        statement.bindLong(15, entity.getUpdatedAt());
        if (entity.getVectorClock() == null) {
          statement.bindNull(16);
        } else {
          statement.bindString(16, entity.getVectorClock());
        }
        final int _tmp_1 = entity.isSynced() ? 1 : 0;
        statement.bindLong(17, _tmp_1);
      }
    };
    this.__deletionAdapterOfPatient = new EntityDeletionOrUpdateAdapter<Patient>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "DELETE FROM `patients` WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final Patient entity) {
        if (entity.getId() == null) {
          statement.bindNull(1);
        } else {
          statement.bindString(1, entity.getId());
        }
      }
    };
    this.__updateAdapterOfPatient = new EntityDeletionOrUpdateAdapter<Patient>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "UPDATE OR ABORT `patients` SET `id` = ?,`fullName` = ?,`abhaId` = ?,`village` = ?,`subCenter` = ?,`age` = ?,`gender` = ?,`isPregnant` = ?,`gestationalAgeWeeks` = ?,`gravida` = ?,`trimester` = ?,`riskTier` = ?,`phoneNumber` = ?,`createdAt` = ?,`updatedAt` = ?,`vectorClock` = ?,`isSynced` = ? WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final Patient entity) {
        if (entity.getId() == null) {
          statement.bindNull(1);
        } else {
          statement.bindString(1, entity.getId());
        }
        if (entity.getFullName() == null) {
          statement.bindNull(2);
        } else {
          statement.bindString(2, entity.getFullName());
        }
        if (entity.getAbhaId() == null) {
          statement.bindNull(3);
        } else {
          statement.bindString(3, entity.getAbhaId());
        }
        if (entity.getVillage() == null) {
          statement.bindNull(4);
        } else {
          statement.bindString(4, entity.getVillage());
        }
        if (entity.getSubCenter() == null) {
          statement.bindNull(5);
        } else {
          statement.bindString(5, entity.getSubCenter());
        }
        statement.bindLong(6, entity.getAge());
        if (entity.getGender() == null) {
          statement.bindNull(7);
        } else {
          statement.bindString(7, entity.getGender());
        }
        final int _tmp = entity.isPregnant() ? 1 : 0;
        statement.bindLong(8, _tmp);
        if (entity.getGestationalAgeWeeks() == null) {
          statement.bindNull(9);
        } else {
          statement.bindLong(9, entity.getGestationalAgeWeeks());
        }
        statement.bindLong(10, entity.getGravida());
        if (entity.getTrimester() == null) {
          statement.bindNull(11);
        } else {
          statement.bindLong(11, entity.getTrimester());
        }
        if (entity.getRiskTier() == null) {
          statement.bindNull(12);
        } else {
          statement.bindString(12, entity.getRiskTier());
        }
        if (entity.getPhoneNumber() == null) {
          statement.bindNull(13);
        } else {
          statement.bindString(13, entity.getPhoneNumber());
        }
        statement.bindLong(14, entity.getCreatedAt());
        statement.bindLong(15, entity.getUpdatedAt());
        if (entity.getVectorClock() == null) {
          statement.bindNull(16);
        } else {
          statement.bindString(16, entity.getVectorClock());
        }
        final int _tmp_1 = entity.isSynced() ? 1 : 0;
        statement.bindLong(17, _tmp_1);
        if (entity.getId() == null) {
          statement.bindNull(18);
        } else {
          statement.bindString(18, entity.getId());
        }
      }
    };
  }

  @Override
  public Object insert(final Patient patient, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __insertionAdapterOfPatient.insert(patient);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object delete(final Patient patient, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __deletionAdapterOfPatient.handle(patient);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object update(final Patient patient, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __updateAdapterOfPatient.handle(patient);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Flow<List<Patient>> getAll() {
    final String _sql = "\n"
            + "        SELECT * FROM patients\n"
            + "        ORDER BY\n"
            + "            CASE riskTier\n"
            + "                WHEN 'HIGH'   THEN 0\n"
            + "                WHEN 'MEDIUM' THEN 1\n"
            + "                WHEN 'LOW'    THEN 2\n"
            + "                ELSE 3\n"
            + "            END,\n"
            + "            updatedAt DESC\n"
            + "        ";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"patients"}, new Callable<List<Patient>>() {
      @Override
      @NonNull
      public List<Patient> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfFullName = CursorUtil.getColumnIndexOrThrow(_cursor, "fullName");
          final int _cursorIndexOfAbhaId = CursorUtil.getColumnIndexOrThrow(_cursor, "abhaId");
          final int _cursorIndexOfVillage = CursorUtil.getColumnIndexOrThrow(_cursor, "village");
          final int _cursorIndexOfSubCenter = CursorUtil.getColumnIndexOrThrow(_cursor, "subCenter");
          final int _cursorIndexOfAge = CursorUtil.getColumnIndexOrThrow(_cursor, "age");
          final int _cursorIndexOfGender = CursorUtil.getColumnIndexOrThrow(_cursor, "gender");
          final int _cursorIndexOfIsPregnant = CursorUtil.getColumnIndexOrThrow(_cursor, "isPregnant");
          final int _cursorIndexOfGestationalAgeWeeks = CursorUtil.getColumnIndexOrThrow(_cursor, "gestationalAgeWeeks");
          final int _cursorIndexOfGravida = CursorUtil.getColumnIndexOrThrow(_cursor, "gravida");
          final int _cursorIndexOfTrimester = CursorUtil.getColumnIndexOrThrow(_cursor, "trimester");
          final int _cursorIndexOfRiskTier = CursorUtil.getColumnIndexOrThrow(_cursor, "riskTier");
          final int _cursorIndexOfPhoneNumber = CursorUtil.getColumnIndexOrThrow(_cursor, "phoneNumber");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final int _cursorIndexOfUpdatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "updatedAt");
          final int _cursorIndexOfVectorClock = CursorUtil.getColumnIndexOrThrow(_cursor, "vectorClock");
          final int _cursorIndexOfIsSynced = CursorUtil.getColumnIndexOrThrow(_cursor, "isSynced");
          final List<Patient> _result = new ArrayList<Patient>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final Patient _item;
            final String _tmpId;
            if (_cursor.isNull(_cursorIndexOfId)) {
              _tmpId = null;
            } else {
              _tmpId = _cursor.getString(_cursorIndexOfId);
            }
            final String _tmpFullName;
            if (_cursor.isNull(_cursorIndexOfFullName)) {
              _tmpFullName = null;
            } else {
              _tmpFullName = _cursor.getString(_cursorIndexOfFullName);
            }
            final String _tmpAbhaId;
            if (_cursor.isNull(_cursorIndexOfAbhaId)) {
              _tmpAbhaId = null;
            } else {
              _tmpAbhaId = _cursor.getString(_cursorIndexOfAbhaId);
            }
            final String _tmpVillage;
            if (_cursor.isNull(_cursorIndexOfVillage)) {
              _tmpVillage = null;
            } else {
              _tmpVillage = _cursor.getString(_cursorIndexOfVillage);
            }
            final String _tmpSubCenter;
            if (_cursor.isNull(_cursorIndexOfSubCenter)) {
              _tmpSubCenter = null;
            } else {
              _tmpSubCenter = _cursor.getString(_cursorIndexOfSubCenter);
            }
            final int _tmpAge;
            _tmpAge = _cursor.getInt(_cursorIndexOfAge);
            final String _tmpGender;
            if (_cursor.isNull(_cursorIndexOfGender)) {
              _tmpGender = null;
            } else {
              _tmpGender = _cursor.getString(_cursorIndexOfGender);
            }
            final boolean _tmpIsPregnant;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsPregnant);
            _tmpIsPregnant = _tmp != 0;
            final Integer _tmpGestationalAgeWeeks;
            if (_cursor.isNull(_cursorIndexOfGestationalAgeWeeks)) {
              _tmpGestationalAgeWeeks = null;
            } else {
              _tmpGestationalAgeWeeks = _cursor.getInt(_cursorIndexOfGestationalAgeWeeks);
            }
            final int _tmpGravida;
            _tmpGravida = _cursor.getInt(_cursorIndexOfGravida);
            final Integer _tmpTrimester;
            if (_cursor.isNull(_cursorIndexOfTrimester)) {
              _tmpTrimester = null;
            } else {
              _tmpTrimester = _cursor.getInt(_cursorIndexOfTrimester);
            }
            final String _tmpRiskTier;
            if (_cursor.isNull(_cursorIndexOfRiskTier)) {
              _tmpRiskTier = null;
            } else {
              _tmpRiskTier = _cursor.getString(_cursorIndexOfRiskTier);
            }
            final String _tmpPhoneNumber;
            if (_cursor.isNull(_cursorIndexOfPhoneNumber)) {
              _tmpPhoneNumber = null;
            } else {
              _tmpPhoneNumber = _cursor.getString(_cursorIndexOfPhoneNumber);
            }
            final long _tmpCreatedAt;
            _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
            final long _tmpUpdatedAt;
            _tmpUpdatedAt = _cursor.getLong(_cursorIndexOfUpdatedAt);
            final String _tmpVectorClock;
            if (_cursor.isNull(_cursorIndexOfVectorClock)) {
              _tmpVectorClock = null;
            } else {
              _tmpVectorClock = _cursor.getString(_cursorIndexOfVectorClock);
            }
            final boolean _tmpIsSynced;
            final int _tmp_1;
            _tmp_1 = _cursor.getInt(_cursorIndexOfIsSynced);
            _tmpIsSynced = _tmp_1 != 0;
            _item = new Patient(_tmpId,_tmpFullName,_tmpAbhaId,_tmpVillage,_tmpSubCenter,_tmpAge,_tmpGender,_tmpIsPregnant,_tmpGestationalAgeWeeks,_tmpGravida,_tmpTrimester,_tmpRiskTier,_tmpPhoneNumber,_tmpCreatedAt,_tmpUpdatedAt,_tmpVectorClock,_tmpIsSynced);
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
  public Object getById(final String id, final Continuation<? super Patient> $completion) {
    final String _sql = "SELECT * FROM patients WHERE id = ? LIMIT 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    if (id == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, id);
    }
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<Patient>() {
      @Override
      @Nullable
      public Patient call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfFullName = CursorUtil.getColumnIndexOrThrow(_cursor, "fullName");
          final int _cursorIndexOfAbhaId = CursorUtil.getColumnIndexOrThrow(_cursor, "abhaId");
          final int _cursorIndexOfVillage = CursorUtil.getColumnIndexOrThrow(_cursor, "village");
          final int _cursorIndexOfSubCenter = CursorUtil.getColumnIndexOrThrow(_cursor, "subCenter");
          final int _cursorIndexOfAge = CursorUtil.getColumnIndexOrThrow(_cursor, "age");
          final int _cursorIndexOfGender = CursorUtil.getColumnIndexOrThrow(_cursor, "gender");
          final int _cursorIndexOfIsPregnant = CursorUtil.getColumnIndexOrThrow(_cursor, "isPregnant");
          final int _cursorIndexOfGestationalAgeWeeks = CursorUtil.getColumnIndexOrThrow(_cursor, "gestationalAgeWeeks");
          final int _cursorIndexOfGravida = CursorUtil.getColumnIndexOrThrow(_cursor, "gravida");
          final int _cursorIndexOfTrimester = CursorUtil.getColumnIndexOrThrow(_cursor, "trimester");
          final int _cursorIndexOfRiskTier = CursorUtil.getColumnIndexOrThrow(_cursor, "riskTier");
          final int _cursorIndexOfPhoneNumber = CursorUtil.getColumnIndexOrThrow(_cursor, "phoneNumber");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final int _cursorIndexOfUpdatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "updatedAt");
          final int _cursorIndexOfVectorClock = CursorUtil.getColumnIndexOrThrow(_cursor, "vectorClock");
          final int _cursorIndexOfIsSynced = CursorUtil.getColumnIndexOrThrow(_cursor, "isSynced");
          final Patient _result;
          if (_cursor.moveToFirst()) {
            final String _tmpId;
            if (_cursor.isNull(_cursorIndexOfId)) {
              _tmpId = null;
            } else {
              _tmpId = _cursor.getString(_cursorIndexOfId);
            }
            final String _tmpFullName;
            if (_cursor.isNull(_cursorIndexOfFullName)) {
              _tmpFullName = null;
            } else {
              _tmpFullName = _cursor.getString(_cursorIndexOfFullName);
            }
            final String _tmpAbhaId;
            if (_cursor.isNull(_cursorIndexOfAbhaId)) {
              _tmpAbhaId = null;
            } else {
              _tmpAbhaId = _cursor.getString(_cursorIndexOfAbhaId);
            }
            final String _tmpVillage;
            if (_cursor.isNull(_cursorIndexOfVillage)) {
              _tmpVillage = null;
            } else {
              _tmpVillage = _cursor.getString(_cursorIndexOfVillage);
            }
            final String _tmpSubCenter;
            if (_cursor.isNull(_cursorIndexOfSubCenter)) {
              _tmpSubCenter = null;
            } else {
              _tmpSubCenter = _cursor.getString(_cursorIndexOfSubCenter);
            }
            final int _tmpAge;
            _tmpAge = _cursor.getInt(_cursorIndexOfAge);
            final String _tmpGender;
            if (_cursor.isNull(_cursorIndexOfGender)) {
              _tmpGender = null;
            } else {
              _tmpGender = _cursor.getString(_cursorIndexOfGender);
            }
            final boolean _tmpIsPregnant;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsPregnant);
            _tmpIsPregnant = _tmp != 0;
            final Integer _tmpGestationalAgeWeeks;
            if (_cursor.isNull(_cursorIndexOfGestationalAgeWeeks)) {
              _tmpGestationalAgeWeeks = null;
            } else {
              _tmpGestationalAgeWeeks = _cursor.getInt(_cursorIndexOfGestationalAgeWeeks);
            }
            final int _tmpGravida;
            _tmpGravida = _cursor.getInt(_cursorIndexOfGravida);
            final Integer _tmpTrimester;
            if (_cursor.isNull(_cursorIndexOfTrimester)) {
              _tmpTrimester = null;
            } else {
              _tmpTrimester = _cursor.getInt(_cursorIndexOfTrimester);
            }
            final String _tmpRiskTier;
            if (_cursor.isNull(_cursorIndexOfRiskTier)) {
              _tmpRiskTier = null;
            } else {
              _tmpRiskTier = _cursor.getString(_cursorIndexOfRiskTier);
            }
            final String _tmpPhoneNumber;
            if (_cursor.isNull(_cursorIndexOfPhoneNumber)) {
              _tmpPhoneNumber = null;
            } else {
              _tmpPhoneNumber = _cursor.getString(_cursorIndexOfPhoneNumber);
            }
            final long _tmpCreatedAt;
            _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
            final long _tmpUpdatedAt;
            _tmpUpdatedAt = _cursor.getLong(_cursorIndexOfUpdatedAt);
            final String _tmpVectorClock;
            if (_cursor.isNull(_cursorIndexOfVectorClock)) {
              _tmpVectorClock = null;
            } else {
              _tmpVectorClock = _cursor.getString(_cursorIndexOfVectorClock);
            }
            final boolean _tmpIsSynced;
            final int _tmp_1;
            _tmp_1 = _cursor.getInt(_cursorIndexOfIsSynced);
            _tmpIsSynced = _tmp_1 != 0;
            _result = new Patient(_tmpId,_tmpFullName,_tmpAbhaId,_tmpVillage,_tmpSubCenter,_tmpAge,_tmpGender,_tmpIsPregnant,_tmpGestationalAgeWeeks,_tmpGravida,_tmpTrimester,_tmpRiskTier,_tmpPhoneNumber,_tmpCreatedAt,_tmpUpdatedAt,_tmpVectorClock,_tmpIsSynced);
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
  public Flow<List<Patient>> searchByName(final String query) {
    final String _sql = "SELECT * FROM patients WHERE fullName LIKE '%' || ? || '%'";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    if (query == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, query);
    }
    return CoroutinesRoom.createFlow(__db, false, new String[] {"patients"}, new Callable<List<Patient>>() {
      @Override
      @NonNull
      public List<Patient> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfFullName = CursorUtil.getColumnIndexOrThrow(_cursor, "fullName");
          final int _cursorIndexOfAbhaId = CursorUtil.getColumnIndexOrThrow(_cursor, "abhaId");
          final int _cursorIndexOfVillage = CursorUtil.getColumnIndexOrThrow(_cursor, "village");
          final int _cursorIndexOfSubCenter = CursorUtil.getColumnIndexOrThrow(_cursor, "subCenter");
          final int _cursorIndexOfAge = CursorUtil.getColumnIndexOrThrow(_cursor, "age");
          final int _cursorIndexOfGender = CursorUtil.getColumnIndexOrThrow(_cursor, "gender");
          final int _cursorIndexOfIsPregnant = CursorUtil.getColumnIndexOrThrow(_cursor, "isPregnant");
          final int _cursorIndexOfGestationalAgeWeeks = CursorUtil.getColumnIndexOrThrow(_cursor, "gestationalAgeWeeks");
          final int _cursorIndexOfGravida = CursorUtil.getColumnIndexOrThrow(_cursor, "gravida");
          final int _cursorIndexOfTrimester = CursorUtil.getColumnIndexOrThrow(_cursor, "trimester");
          final int _cursorIndexOfRiskTier = CursorUtil.getColumnIndexOrThrow(_cursor, "riskTier");
          final int _cursorIndexOfPhoneNumber = CursorUtil.getColumnIndexOrThrow(_cursor, "phoneNumber");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final int _cursorIndexOfUpdatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "updatedAt");
          final int _cursorIndexOfVectorClock = CursorUtil.getColumnIndexOrThrow(_cursor, "vectorClock");
          final int _cursorIndexOfIsSynced = CursorUtil.getColumnIndexOrThrow(_cursor, "isSynced");
          final List<Patient> _result = new ArrayList<Patient>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final Patient _item;
            final String _tmpId;
            if (_cursor.isNull(_cursorIndexOfId)) {
              _tmpId = null;
            } else {
              _tmpId = _cursor.getString(_cursorIndexOfId);
            }
            final String _tmpFullName;
            if (_cursor.isNull(_cursorIndexOfFullName)) {
              _tmpFullName = null;
            } else {
              _tmpFullName = _cursor.getString(_cursorIndexOfFullName);
            }
            final String _tmpAbhaId;
            if (_cursor.isNull(_cursorIndexOfAbhaId)) {
              _tmpAbhaId = null;
            } else {
              _tmpAbhaId = _cursor.getString(_cursorIndexOfAbhaId);
            }
            final String _tmpVillage;
            if (_cursor.isNull(_cursorIndexOfVillage)) {
              _tmpVillage = null;
            } else {
              _tmpVillage = _cursor.getString(_cursorIndexOfVillage);
            }
            final String _tmpSubCenter;
            if (_cursor.isNull(_cursorIndexOfSubCenter)) {
              _tmpSubCenter = null;
            } else {
              _tmpSubCenter = _cursor.getString(_cursorIndexOfSubCenter);
            }
            final int _tmpAge;
            _tmpAge = _cursor.getInt(_cursorIndexOfAge);
            final String _tmpGender;
            if (_cursor.isNull(_cursorIndexOfGender)) {
              _tmpGender = null;
            } else {
              _tmpGender = _cursor.getString(_cursorIndexOfGender);
            }
            final boolean _tmpIsPregnant;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsPregnant);
            _tmpIsPregnant = _tmp != 0;
            final Integer _tmpGestationalAgeWeeks;
            if (_cursor.isNull(_cursorIndexOfGestationalAgeWeeks)) {
              _tmpGestationalAgeWeeks = null;
            } else {
              _tmpGestationalAgeWeeks = _cursor.getInt(_cursorIndexOfGestationalAgeWeeks);
            }
            final int _tmpGravida;
            _tmpGravida = _cursor.getInt(_cursorIndexOfGravida);
            final Integer _tmpTrimester;
            if (_cursor.isNull(_cursorIndexOfTrimester)) {
              _tmpTrimester = null;
            } else {
              _tmpTrimester = _cursor.getInt(_cursorIndexOfTrimester);
            }
            final String _tmpRiskTier;
            if (_cursor.isNull(_cursorIndexOfRiskTier)) {
              _tmpRiskTier = null;
            } else {
              _tmpRiskTier = _cursor.getString(_cursorIndexOfRiskTier);
            }
            final String _tmpPhoneNumber;
            if (_cursor.isNull(_cursorIndexOfPhoneNumber)) {
              _tmpPhoneNumber = null;
            } else {
              _tmpPhoneNumber = _cursor.getString(_cursorIndexOfPhoneNumber);
            }
            final long _tmpCreatedAt;
            _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
            final long _tmpUpdatedAt;
            _tmpUpdatedAt = _cursor.getLong(_cursorIndexOfUpdatedAt);
            final String _tmpVectorClock;
            if (_cursor.isNull(_cursorIndexOfVectorClock)) {
              _tmpVectorClock = null;
            } else {
              _tmpVectorClock = _cursor.getString(_cursorIndexOfVectorClock);
            }
            final boolean _tmpIsSynced;
            final int _tmp_1;
            _tmp_1 = _cursor.getInt(_cursorIndexOfIsSynced);
            _tmpIsSynced = _tmp_1 != 0;
            _item = new Patient(_tmpId,_tmpFullName,_tmpAbhaId,_tmpVillage,_tmpSubCenter,_tmpAge,_tmpGender,_tmpIsPregnant,_tmpGestationalAgeWeeks,_tmpGravida,_tmpTrimester,_tmpRiskTier,_tmpPhoneNumber,_tmpCreatedAt,_tmpUpdatedAt,_tmpVectorClock,_tmpIsSynced);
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
  public Flow<List<Patient>> getByVillage(final String village) {
    final String _sql = "SELECT * FROM patients WHERE village = ? ORDER BY fullName ASC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    if (village == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, village);
    }
    return CoroutinesRoom.createFlow(__db, false, new String[] {"patients"}, new Callable<List<Patient>>() {
      @Override
      @NonNull
      public List<Patient> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfFullName = CursorUtil.getColumnIndexOrThrow(_cursor, "fullName");
          final int _cursorIndexOfAbhaId = CursorUtil.getColumnIndexOrThrow(_cursor, "abhaId");
          final int _cursorIndexOfVillage = CursorUtil.getColumnIndexOrThrow(_cursor, "village");
          final int _cursorIndexOfSubCenter = CursorUtil.getColumnIndexOrThrow(_cursor, "subCenter");
          final int _cursorIndexOfAge = CursorUtil.getColumnIndexOrThrow(_cursor, "age");
          final int _cursorIndexOfGender = CursorUtil.getColumnIndexOrThrow(_cursor, "gender");
          final int _cursorIndexOfIsPregnant = CursorUtil.getColumnIndexOrThrow(_cursor, "isPregnant");
          final int _cursorIndexOfGestationalAgeWeeks = CursorUtil.getColumnIndexOrThrow(_cursor, "gestationalAgeWeeks");
          final int _cursorIndexOfGravida = CursorUtil.getColumnIndexOrThrow(_cursor, "gravida");
          final int _cursorIndexOfTrimester = CursorUtil.getColumnIndexOrThrow(_cursor, "trimester");
          final int _cursorIndexOfRiskTier = CursorUtil.getColumnIndexOrThrow(_cursor, "riskTier");
          final int _cursorIndexOfPhoneNumber = CursorUtil.getColumnIndexOrThrow(_cursor, "phoneNumber");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final int _cursorIndexOfUpdatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "updatedAt");
          final int _cursorIndexOfVectorClock = CursorUtil.getColumnIndexOrThrow(_cursor, "vectorClock");
          final int _cursorIndexOfIsSynced = CursorUtil.getColumnIndexOrThrow(_cursor, "isSynced");
          final List<Patient> _result = new ArrayList<Patient>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final Patient _item;
            final String _tmpId;
            if (_cursor.isNull(_cursorIndexOfId)) {
              _tmpId = null;
            } else {
              _tmpId = _cursor.getString(_cursorIndexOfId);
            }
            final String _tmpFullName;
            if (_cursor.isNull(_cursorIndexOfFullName)) {
              _tmpFullName = null;
            } else {
              _tmpFullName = _cursor.getString(_cursorIndexOfFullName);
            }
            final String _tmpAbhaId;
            if (_cursor.isNull(_cursorIndexOfAbhaId)) {
              _tmpAbhaId = null;
            } else {
              _tmpAbhaId = _cursor.getString(_cursorIndexOfAbhaId);
            }
            final String _tmpVillage;
            if (_cursor.isNull(_cursorIndexOfVillage)) {
              _tmpVillage = null;
            } else {
              _tmpVillage = _cursor.getString(_cursorIndexOfVillage);
            }
            final String _tmpSubCenter;
            if (_cursor.isNull(_cursorIndexOfSubCenter)) {
              _tmpSubCenter = null;
            } else {
              _tmpSubCenter = _cursor.getString(_cursorIndexOfSubCenter);
            }
            final int _tmpAge;
            _tmpAge = _cursor.getInt(_cursorIndexOfAge);
            final String _tmpGender;
            if (_cursor.isNull(_cursorIndexOfGender)) {
              _tmpGender = null;
            } else {
              _tmpGender = _cursor.getString(_cursorIndexOfGender);
            }
            final boolean _tmpIsPregnant;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsPregnant);
            _tmpIsPregnant = _tmp != 0;
            final Integer _tmpGestationalAgeWeeks;
            if (_cursor.isNull(_cursorIndexOfGestationalAgeWeeks)) {
              _tmpGestationalAgeWeeks = null;
            } else {
              _tmpGestationalAgeWeeks = _cursor.getInt(_cursorIndexOfGestationalAgeWeeks);
            }
            final int _tmpGravida;
            _tmpGravida = _cursor.getInt(_cursorIndexOfGravida);
            final Integer _tmpTrimester;
            if (_cursor.isNull(_cursorIndexOfTrimester)) {
              _tmpTrimester = null;
            } else {
              _tmpTrimester = _cursor.getInt(_cursorIndexOfTrimester);
            }
            final String _tmpRiskTier;
            if (_cursor.isNull(_cursorIndexOfRiskTier)) {
              _tmpRiskTier = null;
            } else {
              _tmpRiskTier = _cursor.getString(_cursorIndexOfRiskTier);
            }
            final String _tmpPhoneNumber;
            if (_cursor.isNull(_cursorIndexOfPhoneNumber)) {
              _tmpPhoneNumber = null;
            } else {
              _tmpPhoneNumber = _cursor.getString(_cursorIndexOfPhoneNumber);
            }
            final long _tmpCreatedAt;
            _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
            final long _tmpUpdatedAt;
            _tmpUpdatedAt = _cursor.getLong(_cursorIndexOfUpdatedAt);
            final String _tmpVectorClock;
            if (_cursor.isNull(_cursorIndexOfVectorClock)) {
              _tmpVectorClock = null;
            } else {
              _tmpVectorClock = _cursor.getString(_cursorIndexOfVectorClock);
            }
            final boolean _tmpIsSynced;
            final int _tmp_1;
            _tmp_1 = _cursor.getInt(_cursorIndexOfIsSynced);
            _tmpIsSynced = _tmp_1 != 0;
            _item = new Patient(_tmpId,_tmpFullName,_tmpAbhaId,_tmpVillage,_tmpSubCenter,_tmpAge,_tmpGender,_tmpIsPregnant,_tmpGestationalAgeWeeks,_tmpGravida,_tmpTrimester,_tmpRiskTier,_tmpPhoneNumber,_tmpCreatedAt,_tmpUpdatedAt,_tmpVectorClock,_tmpIsSynced);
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
  public Flow<List<Patient>> getHighRiskPatients() {
    final String _sql = "SELECT * FROM patients WHERE riskTier = 'HIGH' ORDER BY updatedAt DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"patients"}, new Callable<List<Patient>>() {
      @Override
      @NonNull
      public List<Patient> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfFullName = CursorUtil.getColumnIndexOrThrow(_cursor, "fullName");
          final int _cursorIndexOfAbhaId = CursorUtil.getColumnIndexOrThrow(_cursor, "abhaId");
          final int _cursorIndexOfVillage = CursorUtil.getColumnIndexOrThrow(_cursor, "village");
          final int _cursorIndexOfSubCenter = CursorUtil.getColumnIndexOrThrow(_cursor, "subCenter");
          final int _cursorIndexOfAge = CursorUtil.getColumnIndexOrThrow(_cursor, "age");
          final int _cursorIndexOfGender = CursorUtil.getColumnIndexOrThrow(_cursor, "gender");
          final int _cursorIndexOfIsPregnant = CursorUtil.getColumnIndexOrThrow(_cursor, "isPregnant");
          final int _cursorIndexOfGestationalAgeWeeks = CursorUtil.getColumnIndexOrThrow(_cursor, "gestationalAgeWeeks");
          final int _cursorIndexOfGravida = CursorUtil.getColumnIndexOrThrow(_cursor, "gravida");
          final int _cursorIndexOfTrimester = CursorUtil.getColumnIndexOrThrow(_cursor, "trimester");
          final int _cursorIndexOfRiskTier = CursorUtil.getColumnIndexOrThrow(_cursor, "riskTier");
          final int _cursorIndexOfPhoneNumber = CursorUtil.getColumnIndexOrThrow(_cursor, "phoneNumber");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final int _cursorIndexOfUpdatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "updatedAt");
          final int _cursorIndexOfVectorClock = CursorUtil.getColumnIndexOrThrow(_cursor, "vectorClock");
          final int _cursorIndexOfIsSynced = CursorUtil.getColumnIndexOrThrow(_cursor, "isSynced");
          final List<Patient> _result = new ArrayList<Patient>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final Patient _item;
            final String _tmpId;
            if (_cursor.isNull(_cursorIndexOfId)) {
              _tmpId = null;
            } else {
              _tmpId = _cursor.getString(_cursorIndexOfId);
            }
            final String _tmpFullName;
            if (_cursor.isNull(_cursorIndexOfFullName)) {
              _tmpFullName = null;
            } else {
              _tmpFullName = _cursor.getString(_cursorIndexOfFullName);
            }
            final String _tmpAbhaId;
            if (_cursor.isNull(_cursorIndexOfAbhaId)) {
              _tmpAbhaId = null;
            } else {
              _tmpAbhaId = _cursor.getString(_cursorIndexOfAbhaId);
            }
            final String _tmpVillage;
            if (_cursor.isNull(_cursorIndexOfVillage)) {
              _tmpVillage = null;
            } else {
              _tmpVillage = _cursor.getString(_cursorIndexOfVillage);
            }
            final String _tmpSubCenter;
            if (_cursor.isNull(_cursorIndexOfSubCenter)) {
              _tmpSubCenter = null;
            } else {
              _tmpSubCenter = _cursor.getString(_cursorIndexOfSubCenter);
            }
            final int _tmpAge;
            _tmpAge = _cursor.getInt(_cursorIndexOfAge);
            final String _tmpGender;
            if (_cursor.isNull(_cursorIndexOfGender)) {
              _tmpGender = null;
            } else {
              _tmpGender = _cursor.getString(_cursorIndexOfGender);
            }
            final boolean _tmpIsPregnant;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsPregnant);
            _tmpIsPregnant = _tmp != 0;
            final Integer _tmpGestationalAgeWeeks;
            if (_cursor.isNull(_cursorIndexOfGestationalAgeWeeks)) {
              _tmpGestationalAgeWeeks = null;
            } else {
              _tmpGestationalAgeWeeks = _cursor.getInt(_cursorIndexOfGestationalAgeWeeks);
            }
            final int _tmpGravida;
            _tmpGravida = _cursor.getInt(_cursorIndexOfGravida);
            final Integer _tmpTrimester;
            if (_cursor.isNull(_cursorIndexOfTrimester)) {
              _tmpTrimester = null;
            } else {
              _tmpTrimester = _cursor.getInt(_cursorIndexOfTrimester);
            }
            final String _tmpRiskTier;
            if (_cursor.isNull(_cursorIndexOfRiskTier)) {
              _tmpRiskTier = null;
            } else {
              _tmpRiskTier = _cursor.getString(_cursorIndexOfRiskTier);
            }
            final String _tmpPhoneNumber;
            if (_cursor.isNull(_cursorIndexOfPhoneNumber)) {
              _tmpPhoneNumber = null;
            } else {
              _tmpPhoneNumber = _cursor.getString(_cursorIndexOfPhoneNumber);
            }
            final long _tmpCreatedAt;
            _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
            final long _tmpUpdatedAt;
            _tmpUpdatedAt = _cursor.getLong(_cursorIndexOfUpdatedAt);
            final String _tmpVectorClock;
            if (_cursor.isNull(_cursorIndexOfVectorClock)) {
              _tmpVectorClock = null;
            } else {
              _tmpVectorClock = _cursor.getString(_cursorIndexOfVectorClock);
            }
            final boolean _tmpIsSynced;
            final int _tmp_1;
            _tmp_1 = _cursor.getInt(_cursorIndexOfIsSynced);
            _tmpIsSynced = _tmp_1 != 0;
            _item = new Patient(_tmpId,_tmpFullName,_tmpAbhaId,_tmpVillage,_tmpSubCenter,_tmpAge,_tmpGender,_tmpIsPregnant,_tmpGestationalAgeWeeks,_tmpGravida,_tmpTrimester,_tmpRiskTier,_tmpPhoneNumber,_tmpCreatedAt,_tmpUpdatedAt,_tmpVectorClock,_tmpIsSynced);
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
  public Object getUnsyncedPatients(final Continuation<? super List<Patient>> $completion) {
    final String _sql = "SELECT * FROM patients WHERE isSynced = 0";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<List<Patient>>() {
      @Override
      @NonNull
      public List<Patient> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfFullName = CursorUtil.getColumnIndexOrThrow(_cursor, "fullName");
          final int _cursorIndexOfAbhaId = CursorUtil.getColumnIndexOrThrow(_cursor, "abhaId");
          final int _cursorIndexOfVillage = CursorUtil.getColumnIndexOrThrow(_cursor, "village");
          final int _cursorIndexOfSubCenter = CursorUtil.getColumnIndexOrThrow(_cursor, "subCenter");
          final int _cursorIndexOfAge = CursorUtil.getColumnIndexOrThrow(_cursor, "age");
          final int _cursorIndexOfGender = CursorUtil.getColumnIndexOrThrow(_cursor, "gender");
          final int _cursorIndexOfIsPregnant = CursorUtil.getColumnIndexOrThrow(_cursor, "isPregnant");
          final int _cursorIndexOfGestationalAgeWeeks = CursorUtil.getColumnIndexOrThrow(_cursor, "gestationalAgeWeeks");
          final int _cursorIndexOfGravida = CursorUtil.getColumnIndexOrThrow(_cursor, "gravida");
          final int _cursorIndexOfTrimester = CursorUtil.getColumnIndexOrThrow(_cursor, "trimester");
          final int _cursorIndexOfRiskTier = CursorUtil.getColumnIndexOrThrow(_cursor, "riskTier");
          final int _cursorIndexOfPhoneNumber = CursorUtil.getColumnIndexOrThrow(_cursor, "phoneNumber");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final int _cursorIndexOfUpdatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "updatedAt");
          final int _cursorIndexOfVectorClock = CursorUtil.getColumnIndexOrThrow(_cursor, "vectorClock");
          final int _cursorIndexOfIsSynced = CursorUtil.getColumnIndexOrThrow(_cursor, "isSynced");
          final List<Patient> _result = new ArrayList<Patient>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final Patient _item;
            final String _tmpId;
            if (_cursor.isNull(_cursorIndexOfId)) {
              _tmpId = null;
            } else {
              _tmpId = _cursor.getString(_cursorIndexOfId);
            }
            final String _tmpFullName;
            if (_cursor.isNull(_cursorIndexOfFullName)) {
              _tmpFullName = null;
            } else {
              _tmpFullName = _cursor.getString(_cursorIndexOfFullName);
            }
            final String _tmpAbhaId;
            if (_cursor.isNull(_cursorIndexOfAbhaId)) {
              _tmpAbhaId = null;
            } else {
              _tmpAbhaId = _cursor.getString(_cursorIndexOfAbhaId);
            }
            final String _tmpVillage;
            if (_cursor.isNull(_cursorIndexOfVillage)) {
              _tmpVillage = null;
            } else {
              _tmpVillage = _cursor.getString(_cursorIndexOfVillage);
            }
            final String _tmpSubCenter;
            if (_cursor.isNull(_cursorIndexOfSubCenter)) {
              _tmpSubCenter = null;
            } else {
              _tmpSubCenter = _cursor.getString(_cursorIndexOfSubCenter);
            }
            final int _tmpAge;
            _tmpAge = _cursor.getInt(_cursorIndexOfAge);
            final String _tmpGender;
            if (_cursor.isNull(_cursorIndexOfGender)) {
              _tmpGender = null;
            } else {
              _tmpGender = _cursor.getString(_cursorIndexOfGender);
            }
            final boolean _tmpIsPregnant;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsPregnant);
            _tmpIsPregnant = _tmp != 0;
            final Integer _tmpGestationalAgeWeeks;
            if (_cursor.isNull(_cursorIndexOfGestationalAgeWeeks)) {
              _tmpGestationalAgeWeeks = null;
            } else {
              _tmpGestationalAgeWeeks = _cursor.getInt(_cursorIndexOfGestationalAgeWeeks);
            }
            final int _tmpGravida;
            _tmpGravida = _cursor.getInt(_cursorIndexOfGravida);
            final Integer _tmpTrimester;
            if (_cursor.isNull(_cursorIndexOfTrimester)) {
              _tmpTrimester = null;
            } else {
              _tmpTrimester = _cursor.getInt(_cursorIndexOfTrimester);
            }
            final String _tmpRiskTier;
            if (_cursor.isNull(_cursorIndexOfRiskTier)) {
              _tmpRiskTier = null;
            } else {
              _tmpRiskTier = _cursor.getString(_cursorIndexOfRiskTier);
            }
            final String _tmpPhoneNumber;
            if (_cursor.isNull(_cursorIndexOfPhoneNumber)) {
              _tmpPhoneNumber = null;
            } else {
              _tmpPhoneNumber = _cursor.getString(_cursorIndexOfPhoneNumber);
            }
            final long _tmpCreatedAt;
            _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
            final long _tmpUpdatedAt;
            _tmpUpdatedAt = _cursor.getLong(_cursorIndexOfUpdatedAt);
            final String _tmpVectorClock;
            if (_cursor.isNull(_cursorIndexOfVectorClock)) {
              _tmpVectorClock = null;
            } else {
              _tmpVectorClock = _cursor.getString(_cursorIndexOfVectorClock);
            }
            final boolean _tmpIsSynced;
            final int _tmp_1;
            _tmp_1 = _cursor.getInt(_cursorIndexOfIsSynced);
            _tmpIsSynced = _tmp_1 != 0;
            _item = new Patient(_tmpId,_tmpFullName,_tmpAbhaId,_tmpVillage,_tmpSubCenter,_tmpAge,_tmpGender,_tmpIsPregnant,_tmpGestationalAgeWeeks,_tmpGravida,_tmpTrimester,_tmpRiskTier,_tmpPhoneNumber,_tmpCreatedAt,_tmpUpdatedAt,_tmpVectorClock,_tmpIsSynced);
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
