package com.example.pickleball;

import androidx.annotation.NonNull;
import androidx.room.EntityDeleteOrUpdateAdapter;
import androidx.room.EntityInsertAdapter;
import androidx.room.RoomDatabase;
import androidx.room.coroutines.FlowUtil;
import androidx.room.util.DBUtil;
import androidx.room.util.SQLiteStatementUtil;
import androidx.sqlite.SQLiteStatement;
import java.lang.Class;
import java.lang.NullPointerException;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;

@SuppressWarnings({"unchecked", "deprecation", "removal"})
public final class BookingDao_Impl implements BookingDao {
    private final RoomDatabase __db;

    private final EntityInsertAdapter<Booking> __insertAdapterOfBooking;

    private final EntityDeleteOrUpdateAdapter<Booking> __updateAdapterOfBooking;

    public BookingDao_Impl(@NonNull final RoomDatabase __db) {
        this.__db = __db;
        this.__insertAdapterOfBooking = new EntityInsertAdapter<Booking>() {
            @Override
            @NonNull
            protected String createQuery() {
                return "INSERT OR REPLACE INTO `bookings` (`id`,`courtName`,`facilityName`,`date`,`time`,`status`,`imageUrl`,`price`) VALUES (?,?,?,?,?,?,?,?)";
            }

            @Override
            protected void bind(@NonNull final SQLiteStatement statement, @NonNull final Booking entity) {
                if (entity.getId() == null) {
                    statement.bindNull(1);
                } else {
                    statement.bindText(1, entity.getId());
                }
                if (entity.getCourtName() == null) {
                    statement.bindNull(2);
                } else {
                    statement.bindText(2, entity.getCourtName());
                }
                if (entity.getFacilityName() == null) {
                    statement.bindNull(3);
                } else {
                    statement.bindText(3, entity.getFacilityName());
                }
                if (entity.getDate() == null) {
                    statement.bindNull(4);
                } else {
                    statement.bindText(4, entity.getDate());
                }
                if (entity.getTime() == null) {
                    statement.bindNull(5);
                } else {
                    statement.bindText(5, entity.getTime());
                }
                if (entity.getStatus() == null) {
                    statement.bindNull(6);
                } else {
                    statement.bindText(6, entity.getStatus());
                }
                if (entity.getImageUrl() == null) {
                    statement.bindNull(7);
                } else {
                    statement.bindText(7, entity.getImageUrl());
                }
                if (entity.getPrice() == null) {
                    statement.bindNull(8);
                } else {
                    statement.bindText(8, entity.getPrice());
                }
            }
        };
        this.__updateAdapterOfBooking = new EntityDeleteOrUpdateAdapter<Booking>() {
            @Override
            @NonNull
            protected String createQuery() {
                return "UPDATE OR ABORT `bookings` SET `id` = ?,`courtName` = ?,`facilityName` = ?,`date` = ?,`time` = ?,`status` = ?,`imageUrl` = ?,`price` = ? WHERE `id` = ?";
            }

            @Override
            protected void bind(@NonNull final SQLiteStatement statement, @NonNull final Booking entity) {
                if (entity.getId() == null) {
                    statement.bindNull(1);
                } else {
                    statement.bindText(1, entity.getId());
                }
                if (entity.getCourtName() == null) {
                    statement.bindNull(2);
                } else {
                    statement.bindText(2, entity.getCourtName());
                }
                if (entity.getFacilityName() == null) {
                    statement.bindNull(3);
                } else {
                    statement.bindText(3, entity.getFacilityName());
                }
                if (entity.getDate() == null) {
                    statement.bindNull(4);
                } else {
                    statement.bindText(4, entity.getDate());
                }
                if (entity.getTime() == null) {
                    statement.bindNull(5);
                } else {
                    statement.bindText(5, entity.getTime());
                }
                if (entity.getStatus() == null) {
                    statement.bindNull(6);
                } else {
                    statement.bindText(6, entity.getStatus());
                }
                if (entity.getImageUrl() == null) {
                    statement.bindNull(7);
                } else {
                    statement.bindText(7, entity.getImageUrl());
                }
                if (entity.getPrice() == null) {
                    statement.bindNull(8);
                } else {
                    statement.bindText(8, entity.getPrice());
                }
                if (entity.getId() == null) {
                    statement.bindNull(9);
                } else {
                    statement.bindText(9, entity.getId());
                }
            }
        };
    }

    @Override
    public Object insertBooking(final Booking booking, final Continuation<? super Unit> $completion) {
        if (booking == null) throw new NullPointerException();
        return DBUtil.performSuspending(__db, false, true, (_connection) -> {
            __insertAdapterOfBooking.insert(_connection, booking);
            return Unit.INSTANCE;
        }, $completion);
    }

    @Override
    public Object updateBooking(final Booking booking, final Continuation<? super Unit> $completion) {
        if (booking == null) throw new NullPointerException();
        return DBUtil.performSuspending(__db, false, true, (_connection) -> {
            __updateAdapterOfBooking.handle(_connection, booking);
            return Unit.INSTANCE;
        }, $completion);
    }

    @Override
    public Flow<List<Booking>> getAllBookings() {
        final String _sql = "SELECT * FROM bookings";
        return FlowUtil.createFlow(__db, false, new String[] {"bookings"}, (_connection) -> {
            final SQLiteStatement _stmt = _connection.prepare(_sql);
            try {
                final int _columnIndexOfId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "id");
                final int _columnIndexOfCourtName = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "courtName");
                final int _columnIndexOfFacilityName = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "facilityName");
                final int _columnIndexOfDate = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "date");
                final int _columnIndexOfTime = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "time");
                final int _columnIndexOfStatus = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "status");
                final int _columnIndexOfImageUrl = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "imageUrl");
                final int _columnIndexOfPrice = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "price");
                final List<Booking> _result = new ArrayList<Booking>();
                while (_stmt.step()) {
                    final Booking _item;
                    final String _tmpId;
                    if (_stmt.isNull(_columnIndexOfId)) {
                        _tmpId = null;
                    } else {
                        _tmpId = _stmt.getText(_columnIndexOfId);
                    }
                    final String _tmpCourtName;
                    if (_stmt.isNull(_columnIndexOfCourtName)) {
                        _tmpCourtName = null;
                    } else {
                        _tmpCourtName = _stmt.getText(_columnIndexOfCourtName);
                    }
                    final String _tmpFacilityName;
                    if (_stmt.isNull(_columnIndexOfFacilityName)) {
                        _tmpFacilityName = null;
                    } else {
                        _tmpFacilityName = _stmt.getText(_columnIndexOfFacilityName);
                    }
                    final String _tmpDate;
                    if (_stmt.isNull(_columnIndexOfDate)) {
                        _tmpDate = null;
                    } else {
                        _tmpDate = _stmt.getText(_columnIndexOfDate);
                    }
                    final String _tmpTime;
                    if (_stmt.isNull(_columnIndexOfTime)) {
                        _tmpTime = null;
                    } else {
                        _tmpTime = _stmt.getText(_columnIndexOfTime);
                    }
                    final String _tmpStatus;
                    if (_stmt.isNull(_columnIndexOfStatus)) {
                        _tmpStatus = null;
                    } else {
                        _tmpStatus = _stmt.getText(_columnIndexOfStatus);
                    }
                    final String _tmpImageUrl;
                    if (_stmt.isNull(_columnIndexOfImageUrl)) {
                        _tmpImageUrl = null;
                    } else {
                        _tmpImageUrl = _stmt.getText(_columnIndexOfImageUrl);
                    }
                    final String _tmpPrice;
                    if (_stmt.isNull(_columnIndexOfPrice)) {
                        _tmpPrice = null;
                    } else {
                        _tmpPrice = _stmt.getText(_columnIndexOfPrice);
                    }
                    _item = new Booking(_tmpId,_tmpCourtName,_tmpFacilityName,_tmpDate,_tmpTime,_tmpStatus,_tmpImageUrl,_tmpPrice);
                    _result.add(_item);
                }
                return _result;
            } finally {
                _stmt.close();
            }
        });
    }

    @NonNull
    public static List<Class<?>> getRequiredConverters() {
        return Collections.emptyList();
    }
}
