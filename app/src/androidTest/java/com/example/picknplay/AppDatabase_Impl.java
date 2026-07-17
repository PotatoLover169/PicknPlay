package com.example.pickleball;

import androidx.annotation.NonNull;
import androidx.room.InvalidationTracker;
import androidx.room.RoomOpenDelegate;
import androidx.room.migration.AutoMigrationSpec;
import androidx.room.migration.Migration;
import androidx.room.util.DBUtil;
import androidx.room.util.TableInfo;
import androidx.sqlite.SQLite;
import androidx.sqlite.SQLiteConnection;

import org.jetbrains.annotations.NotNull;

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

@SuppressWarnings({"unchecked", "deprecation", "removal"})
public final class AppDatabase_Impl extends AppDatabase {
    private volatile UserDao _userDao;

    private volatile FacilityDao _facilityDao;

    private volatile BookingDao _bookingDao;

    @Override
    @NonNull
    protected RoomOpenDelegate createOpenDelegate() {
        final RoomOpenDelegate _openDelegate = new RoomOpenDelegate(1, "e24202759ec629a39f4685794e043187", "4608e16fe579cca2f15d4b550e4017b3") {
            @Override
            public void createAllTables(@NonNull final SQLiteConnection connection) {
                SQLite.execSQL(connection, "CREATE TABLE IF NOT EXISTS `users` (`email` TEXT NOT NULL, `firstName` TEXT NOT NULL, `lastName` TEXT NOT NULL, `phone` TEXT NOT NULL, `password` TEXT NOT NULL, `isAdmin` INTEGER NOT NULL, PRIMARY KEY(`email`))");
                SQLite.execSQL(connection, "CREATE TABLE IF NOT EXISTS `facilities` (`id` INTEGER NOT NULL, `name` TEXT NOT NULL, `address` TEXT NOT NULL, `city` TEXT NOT NULL, `availability` TEXT NOT NULL, `imageUrl` TEXT NOT NULL, `isComingSoon` INTEGER NOT NULL, `description` TEXT NOT NULL, `courts` TEXT NOT NULL, `hasSpecialOffer` INTEGER NOT NULL, `discount` TEXT NOT NULL, PRIMARY KEY(`id`))");
                SQLite.execSQL(connection, "CREATE TABLE IF NOT EXISTS `sessions` (`id` INTEGER NOT NULL, `day` TEXT NOT NULL, `date` TEXT NOT NULL, `month` TEXT NOT NULL, `year` TEXT NOT NULL, `facilityName` TEXT NOT NULL, `court` TEXT NOT NULL, `address` TEXT NOT NULL, `time` TEXT NOT NULL, `imageUrl` TEXT NOT NULL, `status` TEXT NOT NULL, `slots` TEXT NOT NULL, `showDate` INTEGER NOT NULL, PRIMARY KEY(`id`))");
                SQLite.execSQL(connection, "CREATE TABLE IF NOT EXISTS `bookings` (`id` TEXT NOT NULL, `courtName` TEXT NOT NULL, `facilityName` TEXT NOT NULL, `date` TEXT NOT NULL, `time` TEXT NOT NULL, `status` TEXT NOT NULL, `imageUrl` TEXT NOT NULL, `price` TEXT NOT NULL, PRIMARY KEY(`id`))");
                SQLite.execSQL(connection, "CREATE TABLE IF NOT EXISTS `products` (`id` INTEGER NOT NULL, `name` TEXT NOT NULL, `category` TEXT NOT NULL, `price` TEXT NOT NULL, `imageUrl` TEXT NOT NULL, `rating` REAL NOT NULL, `reviewCount` INTEGER NOT NULL, PRIMARY KEY(`id`))");
                SQLite.execSQL(connection, "CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
                SQLite.execSQL(connection, "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, 'e24202759ec629a39f4685794e043187')");
            }

            @Override
            public void dropAllTables(@NonNull final SQLiteConnection connection) {
                SQLite.execSQL(connection, "DROP TABLE IF EXISTS `users`");
                SQLite.execSQL(connection, "DROP TABLE IF EXISTS `facilities`");
                SQLite.execSQL(connection, "DROP TABLE IF EXISTS `sessions`");
                SQLite.execSQL(connection, "DROP TABLE IF EXISTS `bookings`");
                SQLite.execSQL(connection, "DROP TABLE IF EXISTS `products`");
            }

            @Override
            public void onCreate(@NonNull final SQLiteConnection connection) {
            }

            @Override
            public void onOpen(@NonNull final SQLiteConnection connection) {
                internalInitInvalidationTracker(connection);
            }

            @Override
            public void onPreMigrate(@NonNull final SQLiteConnection connection) {
                DBUtil.dropFtsSyncTriggers(connection);
            }

            @Override
            public void onPostMigrate(@NonNull final SQLiteConnection connection) {
            }

            @Override
            @NonNull
            public RoomOpenDelegate.ValidationResult onValidateSchema(
                    @NonNull final SQLiteConnection connection) {
                final Map<String, TableInfo.Column> _columnsUsers = new HashMap<String, TableInfo.Column>(6);
                _columnsUsers.put("email", new TableInfo.Column("email", "TEXT", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
                _columnsUsers.put("firstName", new TableInfo.Column("firstName", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
                _columnsUsers.put("lastName", new TableInfo.Column("lastName", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
                _columnsUsers.put("phone", new TableInfo.Column("phone", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
                _columnsUsers.put("password", new TableInfo.Column("password", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
                _columnsUsers.put("isAdmin", new TableInfo.Column("isAdmin", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
                final Set<TableInfo.ForeignKey> _foreignKeysUsers = new HashSet<TableInfo.ForeignKey>(0);
                final Set<TableInfo.Index> _indicesUsers = new HashSet<TableInfo.Index>(0);
                final TableInfo _infoUsers = new TableInfo("users", _columnsUsers, _foreignKeysUsers, _indicesUsers);
                final TableInfo _existingUsers = TableInfo.read(connection, "users");
                if (!_infoUsers.equals(_existingUsers)) {
                    return new RoomOpenDelegate.ValidationResult(false, "users(com.example.pickleball.User).\n"
                            + " Expected:\n" + _infoUsers + "\n"
                            + " Found:\n" + _existingUsers);
                }
                final Map<String, TableInfo.Column> _columnsFacilities = new HashMap<String, TableInfo.Column>(11);
                _columnsFacilities.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
                _columnsFacilities.put("name", new TableInfo.Column("name", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
                _columnsFacilities.put("address", new TableInfo.Column("address", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
                _columnsFacilities.put("city", new TableInfo.Column("city", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
                _columnsFacilities.put("availability", new TableInfo.Column("availability", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
                _columnsFacilities.put("imageUrl", new TableInfo.Column("imageUrl", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
                _columnsFacilities.put("isComingSoon", new TableInfo.Column("isComingSoon", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
                _columnsFacilities.put("description", new TableInfo.Column("description", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
                _columnsFacilities.put("courts", new TableInfo.Column("courts", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
                _columnsFacilities.put("hasSpecialOffer", new TableInfo.Column("hasSpecialOffer", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
                _columnsFacilities.put("discount", new TableInfo.Column("discount", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
                final Set<TableInfo.ForeignKey> _foreignKeysFacilities = new HashSet<TableInfo.ForeignKey>(0);
                final Set<TableInfo.Index> _indicesFacilities = new HashSet<TableInfo.Index>(0);
                final TableInfo _infoFacilities = new TableInfo("facilities", _columnsFacilities, _foreignKeysFacilities, _indicesFacilities);
                final TableInfo _existingFacilities = TableInfo.read(connection, "facilities");
                if (!_infoFacilities.equals(_existingFacilities)) {
                    return new RoomOpenDelegate.ValidationResult(false, "facilities(com.example.pickleball.Facility).\n"
                            + " Expected:\n" + _infoFacilities + "\n"
                            + " Found:\n" + _existingFacilities);
                }
                final Map<String, TableInfo.Column> _columnsSessions = new HashMap<String, TableInfo.Column>(13);
                _columnsSessions.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
                _columnsSessions.put("day", new TableInfo.Column("day", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
                _columnsSessions.put("date", new TableInfo.Column("date", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
                _columnsSessions.put("month", new TableInfo.Column("month", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
                _columnsSessions.put("year", new TableInfo.Column("year", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
                _columnsSessions.put("facilityName", new TableInfo.Column("facilityName", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
                _columnsSessions.put("court", new TableInfo.Column("court", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
                _columnsSessions.put("address", new TableInfo.Column("address", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
                _columnsSessions.put("time", new TableInfo.Column("time", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
                _columnsSessions.put("imageUrl", new TableInfo.Column("imageUrl", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
                _columnsSessions.put("status", new TableInfo.Column("status", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
                _columnsSessions.put("slots", new TableInfo.Column("slots", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
                _columnsSessions.put("showDate", new TableInfo.Column("showDate", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
                final Set<TableInfo.ForeignKey> _foreignKeysSessions = new HashSet<TableInfo.ForeignKey>(0);
                final Set<TableInfo.Index> _indicesSessions = new HashSet<TableInfo.Index>(0);
                final TableInfo _infoSessions = new TableInfo("sessions", _columnsSessions, _foreignKeysSessions, _indicesSessions);
                final TableInfo _existingSessions = TableInfo.read(connection, "sessions");
                if (!_infoSessions.equals(_existingSessions)) {
                    return new RoomOpenDelegate.ValidationResult(false, "sessions(com.example.pickleball.Session).\n"
                            + " Expected:\n" + _infoSessions + "\n"
                            + " Found:\n" + _existingSessions);
                }
                final Map<String, TableInfo.Column> _columnsBookings = new HashMap<String, TableInfo.Column>(8);
                _columnsBookings.put("id", new TableInfo.Column("id", "TEXT", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
                _columnsBookings.put("courtName", new TableInfo.Column("courtName", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
                _columnsBookings.put("facilityName", new TableInfo.Column("facilityName", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
                _columnsBookings.put("date", new TableInfo.Column("date", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
                _columnsBookings.put("time", new TableInfo.Column("time", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
                _columnsBookings.put("status", new TableInfo.Column("status", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
                _columnsBookings.put("imageUrl", new TableInfo.Column("imageUrl", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
                _columnsBookings.put("price", new TableInfo.Column("price", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
                final Set<TableInfo.ForeignKey> _foreignKeysBookings = new HashSet<TableInfo.ForeignKey>(0);
                final Set<TableInfo.Index> _indicesBookings = new HashSet<TableInfo.Index>(0);
                final TableInfo _infoBookings = new TableInfo("bookings", _columnsBookings, _foreignKeysBookings, _indicesBookings);
                final TableInfo _existingBookings = TableInfo.read(connection, "bookings");
                if (!_infoBookings.equals(_existingBookings)) {
                    return new RoomOpenDelegate.ValidationResult(false, "bookings(com.example.pickleball.Booking).\n"
                            + " Expected:\n" + _infoBookings + "\n"
                            + " Found:\n" + _existingBookings);
                }
                final Map<String, TableInfo.Column> _columnsProducts = new HashMap<String, TableInfo.Column>(7);
                _columnsProducts.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
                _columnsProducts.put("name", new TableInfo.Column("name", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
                _columnsProducts.put("category", new TableInfo.Column("category", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
                _columnsProducts.put("price", new TableInfo.Column("price", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
                _columnsProducts.put("imageUrl", new TableInfo.Column("imageUrl", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
                _columnsProducts.put("rating", new TableInfo.Column("rating", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
                _columnsProducts.put("reviewCount", new TableInfo.Column("reviewCount", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
                final Set<TableInfo.ForeignKey> _foreignKeysProducts = new HashSet<TableInfo.ForeignKey>(0);
                final Set<TableInfo.Index> _indicesProducts = new HashSet<TableInfo.Index>(0);
                final TableInfo _infoProducts = new TableInfo("products", _columnsProducts, _foreignKeysProducts, _indicesProducts);
                final TableInfo _existingProducts = TableInfo.read(connection, "products");
                if (!_infoProducts.equals(_existingProducts)) {
                    return new RoomOpenDelegate.ValidationResult(false, "products(com.example.pickleball.Product).\n"
                            + " Expected:\n" + _infoProducts + "\n"
                            + " Found:\n" + _existingProducts);
                }
                return new RoomOpenDelegate.ValidationResult(true, null);
            }
        };
        return _openDelegate;
    }

    @Override
    @NonNull
    protected InvalidationTracker createInvalidationTracker() {
        final Map<String, String> _shadowTablesMap = new HashMap<String, String>(0);
        final Map<String, Set<String>> _viewTables = new HashMap<String, Set<String>>(0);
        return new InvalidationTracker(this, _shadowTablesMap, _viewTables, "users", "facilities", "sessions", "bookings", "products");
    }

    @Override
    public void clearAllTables() {
        super.performClear(false, "users", "facilities", "sessions", "bookings", "products");
    }

    @Override
    @NonNull
    protected Map<Class<?>, List<Class<?>>> getRequiredTypeConverters() {
        final Map<Class<?>, List<Class<?>>> _typeConvertersMap = new HashMap<Class<?>, List<Class<?>>>();
        _typeConvertersMap.put(UserDao.class, UserDao_Impl.getRequiredConverters());
        _typeConvertersMap.put(FacilityDao.class, FacilityDao_Impl.getRequiredConverters());
        _typeConvertersMap.put(BookingDao.class, BookingDao_Impl.getRequiredConverters());
        return _typeConvertersMap;
    }

    @Override
    @NonNull
    public Set<Class<? extends AutoMigrationSpec>> getRequiredAutoMigrationSpecs() {
        final Set<Class<? extends AutoMigrationSpec>> _autoMigrationSpecsSet = new HashSet<Class<? extends AutoMigrationSpec>>();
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
    public UserDao userDao() {
        if (_userDao != null) {
            return _userDao;
        } else {
            synchronized(this) {
                if(_userDao == null) {
                    _userDao = new UserDao_Impl(this);
                }
                return _userDao;
            }
        }
    }

    @Override
    public FacilityDao facilityDao() {
        if (_facilityDao != null) {
            return _facilityDao;
        } else {
            synchronized(this) {
                if(_facilityDao == null) {
                    _facilityDao = new FacilityDao_Impl(this);
                }
                return _facilityDao;
            }
        }
    }

    @Override
    public BookingDao bookingDao() {
        if (_bookingDao != null) {
            return _bookingDao;
        } else {
            synchronized(this) {
                if(_bookingDao == null) {
                    _bookingDao = new BookingDao_Impl(this);
                }
                return _bookingDao;
            }
        }
    }

    @Override
    public @NotNull SessionDao sessionDao() {
        return null;
    }

    @Override
    public @NotNull ProductDao productDao() {
        return null;
    }
}
