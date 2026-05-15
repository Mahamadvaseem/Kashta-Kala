package com.mindmatrix.kashtakala.data.db;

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
  private volatile EstimateDao _estimateDao;

  private volatile PortfolioDao _portfolioDao;

  @Override
  @NonNull
  protected SupportSQLiteOpenHelper createOpenHelper(@NonNull final DatabaseConfiguration config) {
    final SupportSQLiteOpenHelper.Callback _openCallback = new RoomOpenHelper(config, new RoomOpenHelper.Delegate(1) {
      @Override
      public void createAllTables(@NonNull final SupportSQLiteDatabase db) {
        db.execSQL("CREATE TABLE IF NOT EXISTS `estimates` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `furnitureType` TEXT NOT NULL, `woodType` TEXT NOT NULL, `lengthFt` REAL NOT NULL, `widthFt` REAL NOT NULL, `heightFt` REAL NOT NULL, `woodCft` REAL NOT NULL, `materialCost` REAL NOT NULL, `laborCost` REAL NOT NULL, `totalCost` REAL NOT NULL, `laborDays` INTEGER NOT NULL, `laborRate` INTEGER NOT NULL, `createdAt` INTEGER NOT NULL)");
        db.execSQL("CREATE TABLE IF NOT EXISTS `portfolio_items` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `projectName` TEXT NOT NULL, `clientName` TEXT NOT NULL, `description` TEXT NOT NULL, `projectCost` REAL NOT NULL, `completionDate` TEXT NOT NULL, `photoUri` TEXT, `createdAt` INTEGER NOT NULL)");
        db.execSQL("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
        db.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '96705b02d67612bf6e992e46b86f646b')");
      }

      @Override
      public void dropAllTables(@NonNull final SupportSQLiteDatabase db) {
        db.execSQL("DROP TABLE IF EXISTS `estimates`");
        db.execSQL("DROP TABLE IF EXISTS `portfolio_items`");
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
        final HashMap<String, TableInfo.Column> _columnsEstimates = new HashMap<String, TableInfo.Column>(13);
        _columnsEstimates.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsEstimates.put("furnitureType", new TableInfo.Column("furnitureType", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsEstimates.put("woodType", new TableInfo.Column("woodType", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsEstimates.put("lengthFt", new TableInfo.Column("lengthFt", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsEstimates.put("widthFt", new TableInfo.Column("widthFt", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsEstimates.put("heightFt", new TableInfo.Column("heightFt", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsEstimates.put("woodCft", new TableInfo.Column("woodCft", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsEstimates.put("materialCost", new TableInfo.Column("materialCost", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsEstimates.put("laborCost", new TableInfo.Column("laborCost", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsEstimates.put("totalCost", new TableInfo.Column("totalCost", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsEstimates.put("laborDays", new TableInfo.Column("laborDays", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsEstimates.put("laborRate", new TableInfo.Column("laborRate", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsEstimates.put("createdAt", new TableInfo.Column("createdAt", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysEstimates = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesEstimates = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoEstimates = new TableInfo("estimates", _columnsEstimates, _foreignKeysEstimates, _indicesEstimates);
        final TableInfo _existingEstimates = TableInfo.read(db, "estimates");
        if (!_infoEstimates.equals(_existingEstimates)) {
          return new RoomOpenHelper.ValidationResult(false, "estimates(com.mindmatrix.kashtakala.data.model.Estimate).\n"
                  + " Expected:\n" + _infoEstimates + "\n"
                  + " Found:\n" + _existingEstimates);
        }
        final HashMap<String, TableInfo.Column> _columnsPortfolioItems = new HashMap<String, TableInfo.Column>(8);
        _columnsPortfolioItems.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPortfolioItems.put("projectName", new TableInfo.Column("projectName", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPortfolioItems.put("clientName", new TableInfo.Column("clientName", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPortfolioItems.put("description", new TableInfo.Column("description", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPortfolioItems.put("projectCost", new TableInfo.Column("projectCost", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPortfolioItems.put("completionDate", new TableInfo.Column("completionDate", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPortfolioItems.put("photoUri", new TableInfo.Column("photoUri", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPortfolioItems.put("createdAt", new TableInfo.Column("createdAt", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysPortfolioItems = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesPortfolioItems = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoPortfolioItems = new TableInfo("portfolio_items", _columnsPortfolioItems, _foreignKeysPortfolioItems, _indicesPortfolioItems);
        final TableInfo _existingPortfolioItems = TableInfo.read(db, "portfolio_items");
        if (!_infoPortfolioItems.equals(_existingPortfolioItems)) {
          return new RoomOpenHelper.ValidationResult(false, "portfolio_items(com.mindmatrix.kashtakala.data.model.PortfolioItem).\n"
                  + " Expected:\n" + _infoPortfolioItems + "\n"
                  + " Found:\n" + _existingPortfolioItems);
        }
        return new RoomOpenHelper.ValidationResult(true, null);
      }
    }, "96705b02d67612bf6e992e46b86f646b", "b906074291606c23ab0dc6410924b5d6");
    final SupportSQLiteOpenHelper.Configuration _sqliteConfig = SupportSQLiteOpenHelper.Configuration.builder(config.context).name(config.name).callback(_openCallback).build();
    final SupportSQLiteOpenHelper _helper = config.sqliteOpenHelperFactory.create(_sqliteConfig);
    return _helper;
  }

  @Override
  @NonNull
  protected InvalidationTracker createInvalidationTracker() {
    final HashMap<String, String> _shadowTablesMap = new HashMap<String, String>(0);
    final HashMap<String, Set<String>> _viewTables = new HashMap<String, Set<String>>(0);
    return new InvalidationTracker(this, _shadowTablesMap, _viewTables, "estimates","portfolio_items");
  }

  @Override
  public void clearAllTables() {
    super.assertNotMainThread();
    final SupportSQLiteDatabase _db = super.getOpenHelper().getWritableDatabase();
    try {
      super.beginTransaction();
      _db.execSQL("DELETE FROM `estimates`");
      _db.execSQL("DELETE FROM `portfolio_items`");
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
    _typeConvertersMap.put(EstimateDao.class, EstimateDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(PortfolioDao.class, PortfolioDao_Impl.getRequiredConverters());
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
  public EstimateDao estimateDao() {
    if (_estimateDao != null) {
      return _estimateDao;
    } else {
      synchronized(this) {
        if(_estimateDao == null) {
          _estimateDao = new EstimateDao_Impl(this);
        }
        return _estimateDao;
      }
    }
  }

  @Override
  public PortfolioDao portfolioDao() {
    if (_portfolioDao != null) {
      return _portfolioDao;
    } else {
      synchronized(this) {
        if(_portfolioDao == null) {
          _portfolioDao = new PortfolioDao_Impl(this);
        }
        return _portfolioDao;
      }
    }
  }
}
