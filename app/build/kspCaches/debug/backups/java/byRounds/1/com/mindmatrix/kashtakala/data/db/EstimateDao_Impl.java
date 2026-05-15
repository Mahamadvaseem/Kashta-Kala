package com.mindmatrix.kashtakala.data.db;

import android.database.Cursor;
import androidx.annotation.NonNull;
import androidx.room.CoroutinesRoom;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.mindmatrix.kashtakala.data.model.Estimate;
import java.lang.Class;
import java.lang.Exception;
import java.lang.Integer;
import java.lang.Long;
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
public final class EstimateDao_Impl implements EstimateDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<Estimate> __insertionAdapterOfEstimate;

  private final EntityDeletionOrUpdateAdapter<Estimate> __deletionAdapterOfEstimate;

  private final SharedSQLiteStatement __preparedStmtOfDeleteById;

  public EstimateDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfEstimate = new EntityInsertionAdapter<Estimate>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `estimates` (`id`,`furnitureType`,`woodType`,`lengthFt`,`widthFt`,`heightFt`,`woodCft`,`materialCost`,`laborCost`,`totalCost`,`laborDays`,`laborRate`,`createdAt`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final Estimate entity) {
        statement.bindLong(1, entity.getId());
        statement.bindString(2, entity.getFurnitureType());
        statement.bindString(3, entity.getWoodType());
        statement.bindDouble(4, entity.getLengthFt());
        statement.bindDouble(5, entity.getWidthFt());
        statement.bindDouble(6, entity.getHeightFt());
        statement.bindDouble(7, entity.getWoodCft());
        statement.bindDouble(8, entity.getMaterialCost());
        statement.bindDouble(9, entity.getLaborCost());
        statement.bindDouble(10, entity.getTotalCost());
        statement.bindLong(11, entity.getLaborDays());
        statement.bindLong(12, entity.getLaborRate());
        statement.bindLong(13, entity.getCreatedAt());
      }
    };
    this.__deletionAdapterOfEstimate = new EntityDeletionOrUpdateAdapter<Estimate>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "DELETE FROM `estimates` WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final Estimate entity) {
        statement.bindLong(1, entity.getId());
      }
    };
    this.__preparedStmtOfDeleteById = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "DELETE FROM estimates WHERE id = ?";
        return _query;
      }
    };
  }

  @Override
  public Object insertEstimate(final Estimate estimate,
      final Continuation<? super Long> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Long>() {
      @Override
      @NonNull
      public Long call() throws Exception {
        __db.beginTransaction();
        try {
          final Long _result = __insertionAdapterOfEstimate.insertAndReturnId(estimate);
          __db.setTransactionSuccessful();
          return _result;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object deleteEstimate(final Estimate estimate,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __deletionAdapterOfEstimate.handle(estimate);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object deleteById(final int id, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfDeleteById.acquire();
        int _argIndex = 1;
        _stmt.bindLong(_argIndex, id);
        try {
          __db.beginTransaction();
          try {
            _stmt.executeUpdateDelete();
            __db.setTransactionSuccessful();
            return Unit.INSTANCE;
          } finally {
            __db.endTransaction();
          }
        } finally {
          __preparedStmtOfDeleteById.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Flow<List<Estimate>> getAllEstimates() {
    final String _sql = "SELECT * FROM estimates ORDER BY createdAt DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"estimates"}, new Callable<List<Estimate>>() {
      @Override
      @NonNull
      public List<Estimate> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfFurnitureType = CursorUtil.getColumnIndexOrThrow(_cursor, "furnitureType");
          final int _cursorIndexOfWoodType = CursorUtil.getColumnIndexOrThrow(_cursor, "woodType");
          final int _cursorIndexOfLengthFt = CursorUtil.getColumnIndexOrThrow(_cursor, "lengthFt");
          final int _cursorIndexOfWidthFt = CursorUtil.getColumnIndexOrThrow(_cursor, "widthFt");
          final int _cursorIndexOfHeightFt = CursorUtil.getColumnIndexOrThrow(_cursor, "heightFt");
          final int _cursorIndexOfWoodCft = CursorUtil.getColumnIndexOrThrow(_cursor, "woodCft");
          final int _cursorIndexOfMaterialCost = CursorUtil.getColumnIndexOrThrow(_cursor, "materialCost");
          final int _cursorIndexOfLaborCost = CursorUtil.getColumnIndexOrThrow(_cursor, "laborCost");
          final int _cursorIndexOfTotalCost = CursorUtil.getColumnIndexOrThrow(_cursor, "totalCost");
          final int _cursorIndexOfLaborDays = CursorUtil.getColumnIndexOrThrow(_cursor, "laborDays");
          final int _cursorIndexOfLaborRate = CursorUtil.getColumnIndexOrThrow(_cursor, "laborRate");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final List<Estimate> _result = new ArrayList<Estimate>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final Estimate _item;
            final int _tmpId;
            _tmpId = _cursor.getInt(_cursorIndexOfId);
            final String _tmpFurnitureType;
            _tmpFurnitureType = _cursor.getString(_cursorIndexOfFurnitureType);
            final String _tmpWoodType;
            _tmpWoodType = _cursor.getString(_cursorIndexOfWoodType);
            final double _tmpLengthFt;
            _tmpLengthFt = _cursor.getDouble(_cursorIndexOfLengthFt);
            final double _tmpWidthFt;
            _tmpWidthFt = _cursor.getDouble(_cursorIndexOfWidthFt);
            final double _tmpHeightFt;
            _tmpHeightFt = _cursor.getDouble(_cursorIndexOfHeightFt);
            final double _tmpWoodCft;
            _tmpWoodCft = _cursor.getDouble(_cursorIndexOfWoodCft);
            final double _tmpMaterialCost;
            _tmpMaterialCost = _cursor.getDouble(_cursorIndexOfMaterialCost);
            final double _tmpLaborCost;
            _tmpLaborCost = _cursor.getDouble(_cursorIndexOfLaborCost);
            final double _tmpTotalCost;
            _tmpTotalCost = _cursor.getDouble(_cursorIndexOfTotalCost);
            final int _tmpLaborDays;
            _tmpLaborDays = _cursor.getInt(_cursorIndexOfLaborDays);
            final int _tmpLaborRate;
            _tmpLaborRate = _cursor.getInt(_cursorIndexOfLaborRate);
            final long _tmpCreatedAt;
            _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
            _item = new Estimate(_tmpId,_tmpFurnitureType,_tmpWoodType,_tmpLengthFt,_tmpWidthFt,_tmpHeightFt,_tmpWoodCft,_tmpMaterialCost,_tmpLaborCost,_tmpTotalCost,_tmpLaborDays,_tmpLaborRate,_tmpCreatedAt);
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
  public Flow<List<Estimate>> getRecentEstimates() {
    final String _sql = "SELECT * FROM estimates ORDER BY createdAt DESC LIMIT 5";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"estimates"}, new Callable<List<Estimate>>() {
      @Override
      @NonNull
      public List<Estimate> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfFurnitureType = CursorUtil.getColumnIndexOrThrow(_cursor, "furnitureType");
          final int _cursorIndexOfWoodType = CursorUtil.getColumnIndexOrThrow(_cursor, "woodType");
          final int _cursorIndexOfLengthFt = CursorUtil.getColumnIndexOrThrow(_cursor, "lengthFt");
          final int _cursorIndexOfWidthFt = CursorUtil.getColumnIndexOrThrow(_cursor, "widthFt");
          final int _cursorIndexOfHeightFt = CursorUtil.getColumnIndexOrThrow(_cursor, "heightFt");
          final int _cursorIndexOfWoodCft = CursorUtil.getColumnIndexOrThrow(_cursor, "woodCft");
          final int _cursorIndexOfMaterialCost = CursorUtil.getColumnIndexOrThrow(_cursor, "materialCost");
          final int _cursorIndexOfLaborCost = CursorUtil.getColumnIndexOrThrow(_cursor, "laborCost");
          final int _cursorIndexOfTotalCost = CursorUtil.getColumnIndexOrThrow(_cursor, "totalCost");
          final int _cursorIndexOfLaborDays = CursorUtil.getColumnIndexOrThrow(_cursor, "laborDays");
          final int _cursorIndexOfLaborRate = CursorUtil.getColumnIndexOrThrow(_cursor, "laborRate");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final List<Estimate> _result = new ArrayList<Estimate>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final Estimate _item;
            final int _tmpId;
            _tmpId = _cursor.getInt(_cursorIndexOfId);
            final String _tmpFurnitureType;
            _tmpFurnitureType = _cursor.getString(_cursorIndexOfFurnitureType);
            final String _tmpWoodType;
            _tmpWoodType = _cursor.getString(_cursorIndexOfWoodType);
            final double _tmpLengthFt;
            _tmpLengthFt = _cursor.getDouble(_cursorIndexOfLengthFt);
            final double _tmpWidthFt;
            _tmpWidthFt = _cursor.getDouble(_cursorIndexOfWidthFt);
            final double _tmpHeightFt;
            _tmpHeightFt = _cursor.getDouble(_cursorIndexOfHeightFt);
            final double _tmpWoodCft;
            _tmpWoodCft = _cursor.getDouble(_cursorIndexOfWoodCft);
            final double _tmpMaterialCost;
            _tmpMaterialCost = _cursor.getDouble(_cursorIndexOfMaterialCost);
            final double _tmpLaborCost;
            _tmpLaborCost = _cursor.getDouble(_cursorIndexOfLaborCost);
            final double _tmpTotalCost;
            _tmpTotalCost = _cursor.getDouble(_cursorIndexOfTotalCost);
            final int _tmpLaborDays;
            _tmpLaborDays = _cursor.getInt(_cursorIndexOfLaborDays);
            final int _tmpLaborRate;
            _tmpLaborRate = _cursor.getInt(_cursorIndexOfLaborRate);
            final long _tmpCreatedAt;
            _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
            _item = new Estimate(_tmpId,_tmpFurnitureType,_tmpWoodType,_tmpLengthFt,_tmpWidthFt,_tmpHeightFt,_tmpWoodCft,_tmpMaterialCost,_tmpLaborCost,_tmpTotalCost,_tmpLaborDays,_tmpLaborRate,_tmpCreatedAt);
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
  public Flow<Integer> getCount() {
    final String _sql = "SELECT COUNT(*) FROM estimates";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"estimates"}, new Callable<Integer>() {
      @Override
      @NonNull
      public Integer call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final Integer _result;
          if (_cursor.moveToFirst()) {
            final int _tmp;
            _tmp = _cursor.getInt(0);
            _result = _tmp;
          } else {
            _result = 0;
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

  @NonNull
  public static List<Class<?>> getRequiredConverters() {
    return Collections.emptyList();
  }
}
