package com.example.pickleball;

import androidx.annotation.NonNull;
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
public final class FacilityDao_Impl implements FacilityDao {
    private final RoomDatabase __db;

    private final EntityInsertAdapter<Facility> __insertAdapterOfFacility;

    private final Converters __converters = new Converters();

    public FacilityDao_Impl(@NonNull final RoomDatabase __db) {
        this.__db = __db;
        this.__insertAdapterOfFacility = new EntityInsertAdapter<Facility>() {
            @Override
            @NonNull
            protected String createQuery() {
                return "INSERT OR REPLACE INTO `facilities` (`id`,`name`,`address`,`city`,`availability`,`imageUrl`,`isComingSoon`,`description`,`courts`,`hasSpecialOffer`,`discount`) VALUES (?,?,?,?,?,?,?,?,?,?,?)";
            }

            @Override
            protected void bind(@NonNull final SQLiteStatement statement,
                                @NonNull final Facility entity) {
                statement.bindLong(1, entity.getId());
                if (entity.getName() == null) {
                    statement.bindNull(2);
                } else {
                    statement.bindText(2, entity.getName());
                }
                if (entity.getAddress() == null) {
                    statement.bindNull(3);
                } else {
                    statement.bindText(3, entity.getAddress());
                }
                if (entity.getCity() == null) {
                    statement.bindNull(4);
                } else {
                    statement.bindText(4, entity.getCity());
                }
                if (entity.getAvailability() == null) {
                    statement.bindNull(5);
                } else {
                    statement.bindText(5, entity.getAvailability());
                }
                if (entity.getImageUrl() == null) {
                    statement.bindNull(6);
                } else {
                    statement.bindText(6, entity.getImageUrl());
                }
                final int _tmp = entity.isComingSoon() ? 1 : 0;
                statement.bindLong(7, _tmp);
                if (entity.getDescription() == null) {
                    statement.bindNull(8);
                } else {
                    statement.bindText(8, entity.getDescription());
                }
                final String _tmp_1 = __converters.fromStringList(entity.getCourts());
                if (_tmp_1 == null) {
                    statement.bindNull(9);
                } else {
                    statement.bindText(9, _tmp_1);
                }
                final int _tmp_2 = entity.getHasSpecialOffer() ? 1 : 0;
                statement.bindLong(10, _tmp_2);
                if (entity.getDiscount() == null) {
                    statement.bindNull(11);
                } else {
                    statement.bindText(11, entity.getDiscount());
                }
            }
        };
    }

    @Override
    public Object insertFacilities(final List<Facility> facilities,
                                   final Continuation<? super Unit> $completion) {
        if (facilities == null) throw new NullPointerException();
        return DBUtil.performSuspending(__db, false, true, (_connection) -> {
            __insertAdapterOfFacility.insert(_connection, facilities);
            return Unit.INSTANCE;
        }, $completion);
    }

    @Override
    public Flow<List<Facility>> getAllFacilities() {
        final String _sql = "SELECT * FROM facilities";
        return FlowUtil.createFlow(__db, false, new String[] {"facilities"}, (_connection) -> {
            final SQLiteStatement _stmt = _connection.prepare(_sql);
            try {
                final int _columnIndexOfId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "id");
                final int _columnIndexOfName = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "name");
                final int _columnIndexOfAddress = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "address");
                final int _columnIndexOfCity = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "city");
                final int _columnIndexOfAvailability = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "availability");
                final int _columnIndexOfImageUrl = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "imageUrl");
                final int _columnIndexOfIsComingSoon = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "isComingSoon");
                final int _columnIndexOfDescription = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "description");
                final int _columnIndexOfCourts = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "courts");
                final int _columnIndexOfHasSpecialOffer = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "hasSpecialOffer");
                final int _columnIndexOfDiscount = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "discount");
                final List<Facility> _result = new ArrayList<Facility>();
                while (_stmt.step()) {
                    final Facility _item;
                    final int _tmpId;
                    _tmpId = (int) (_stmt.getLong(_columnIndexOfId));
                    final String _tmpName;
                    if (_stmt.isNull(_columnIndexOfName)) {
                        _tmpName = null;
                    } else {
                        _tmpName = _stmt.getText(_columnIndexOfName);
                    }
                    final String _tmpAddress;
                    if (_stmt.isNull(_columnIndexOfAddress)) {
                        _tmpAddress = null;
                    } else {
                        _tmpAddress = _stmt.getText(_columnIndexOfAddress);
                    }
                    final String _tmpCity;
                    if (_stmt.isNull(_columnIndexOfCity)) {
                        _tmpCity = null;
                    } else {
                        _tmpCity = _stmt.getText(_columnIndexOfCity);
                    }
                    final String _tmpAvailability;
                    if (_stmt.isNull(_columnIndexOfAvailability)) {
                        _tmpAvailability = null;
                    } else {
                        _tmpAvailability = _stmt.getText(_columnIndexOfAvailability);
                    }
                    final String _tmpImageUrl;
                    if (_stmt.isNull(_columnIndexOfImageUrl)) {
                        _tmpImageUrl = null;
                    } else {
                        _tmpImageUrl = _stmt.getText(_columnIndexOfImageUrl);
                    }
                    final boolean _tmpIsComingSoon;
                    final int _tmp;
                    _tmp = (int) (_stmt.getLong(_columnIndexOfIsComingSoon));
                    _tmpIsComingSoon = _tmp != 0;
                    final String _tmpDescription;
                    if (_stmt.isNull(_columnIndexOfDescription)) {
                        _tmpDescription = null;
                    } else {
                        _tmpDescription = _stmt.getText(_columnIndexOfDescription);
                    }
                    final List<String> _tmpCourts;
                    final String _tmp_1;
                    if (_stmt.isNull(_columnIndexOfCourts)) {
                        _tmp_1 = null;
                    } else {
                        _tmp_1 = _stmt.getText(_columnIndexOfCourts);
                    }
                    _tmpCourts = __converters.toStringList(_tmp_1);
                    final boolean _tmpHasSpecialOffer;
                    final int _tmp_2;
                    _tmp_2 = (int) (_stmt.getLong(_columnIndexOfHasSpecialOffer));
                    _tmpHasSpecialOffer = _tmp_2 != 0;
                    final String _tmpDiscount;
                    if (_stmt.isNull(_columnIndexOfDiscount)) {
                        _tmpDiscount = null;
                    } else {
                        _tmpDiscount = _stmt.getText(_columnIndexOfDiscount);
                    }
                    _item = new Facility(_tmpId,_tmpName,_tmpAddress,_tmpCity,_tmpAvailability,_tmpImageUrl,_tmpIsComingSoon,_tmpDescription,_tmpCourts,_tmpHasSpecialOffer,_tmpDiscount);
                    _result.add(_item);
                }
                return _result;
            } finally {
                _stmt.close();
            }
        });
    }

    @Override
    public Flow<List<Facility>> searchByCity(final String city) {
        final String _sql = "SELECT * FROM facilities WHERE city LIKE '%' || ? || '%'";
        return FlowUtil.createFlow(__db, false, new String[] {"facilities"}, (_connection) -> {
            final SQLiteStatement _stmt = _connection.prepare(_sql);
            try {
                int _argIndex = 1;
                if (city == null) {
                    _stmt.bindNull(_argIndex);
                } else {
                    _stmt.bindText(_argIndex, city);
                }
                final int _columnIndexOfId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "id");
                final int _columnIndexOfName = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "name");
                final int _columnIndexOfAddress = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "address");
                final int _columnIndexOfCity = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "city");
                final int _columnIndexOfAvailability = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "availability");
                final int _columnIndexOfImageUrl = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "imageUrl");
                final int _columnIndexOfIsComingSoon = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "isComingSoon");
                final int _columnIndexOfDescription = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "description");
                final int _columnIndexOfCourts = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "courts");
                final int _columnIndexOfHasSpecialOffer = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "hasSpecialOffer");
                final int _columnIndexOfDiscount = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "discount");
                final List<Facility> _result = new ArrayList<Facility>();
                while (_stmt.step()) {
                    final Facility _item;
                    final int _tmpId;
                    _tmpId = (int) (_stmt.getLong(_columnIndexOfId));
                    final String _tmpName;
                    if (_stmt.isNull(_columnIndexOfName)) {
                        _tmpName = null;
                    } else {
                        _tmpName = _stmt.getText(_columnIndexOfName);
                    }
                    final String _tmpAddress;
                    if (_stmt.isNull(_columnIndexOfAddress)) {
                        _tmpAddress = null;
                    } else {
                        _tmpAddress = _stmt.getText(_columnIndexOfAddress);
                    }
                    final String _tmpCity;
                    if (_stmt.isNull(_columnIndexOfCity)) {
                        _tmpCity = null;
                    } else {
                        _tmpCity = _stmt.getText(_columnIndexOfCity);
                    }
                    final String _tmpAvailability;
                    if (_stmt.isNull(_columnIndexOfAvailability)) {
                        _tmpAvailability = null;
                    } else {
                        _tmpAvailability = _stmt.getText(_columnIndexOfAvailability);
                    }
                    final String _tmpImageUrl;
                    if (_stmt.isNull(_columnIndexOfImageUrl)) {
                        _tmpImageUrl = null;
                    } else {
                        _tmpImageUrl = _stmt.getText(_columnIndexOfImageUrl);
                    }
                    final boolean _tmpIsComingSoon;
                    final int _tmp;
                    _tmp = (int) (_stmt.getLong(_columnIndexOfIsComingSoon));
                    _tmpIsComingSoon = _tmp != 0;
                    final String _tmpDescription;
                    if (_stmt.isNull(_columnIndexOfDescription)) {
                        _tmpDescription = null;
                    } else {
                        _tmpDescription = _stmt.getText(_columnIndexOfDescription);
                    }
                    final List<String> _tmpCourts;
                    final String _tmp_1;
                    if (_stmt.isNull(_columnIndexOfCourts)) {
                        _tmp_1 = null;
                    } else {
                        _tmp_1 = _stmt.getText(_columnIndexOfCourts);
                    }
                    _tmpCourts = __converters.toStringList(_tmp_1);
                    final boolean _tmpHasSpecialOffer;
                    final int _tmp_2;
                    _tmp_2 = (int) (_stmt.getLong(_columnIndexOfHasSpecialOffer));
                    _tmpHasSpecialOffer = _tmp_2 != 0;
                    final String _tmpDiscount;
                    if (_stmt.isNull(_columnIndexOfDiscount)) {
                        _tmpDiscount = null;
                    } else {
                        _tmpDiscount = _stmt.getText(_columnIndexOfDiscount);
                    }
                    _item = new Facility(_tmpId,_tmpName,_tmpAddress,_tmpCity,_tmpAvailability,_tmpImageUrl,_tmpIsComingSoon,_tmpDescription,_tmpCourts,_tmpHasSpecialOffer,_tmpDiscount);
                    _result.add(_item);
                }
                return _result;
            } finally {
                _stmt.close();
            }
        });
    }

    @Override
    public Flow<List<Facility>> getSpecialOffers() {
        final String _sql = "SELECT * FROM facilities WHERE hasSpecialOffer = 1";
        return FlowUtil.createFlow(__db, false, new String[] {"facilities"}, (_connection) -> {
            final SQLiteStatement _stmt = _connection.prepare(_sql);
            try {
                final int _columnIndexOfId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "id");
                final int _columnIndexOfName = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "name");
                final int _columnIndexOfAddress = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "address");
                final int _columnIndexOfCity = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "city");
                final int _columnIndexOfAvailability = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "availability");
                final int _columnIndexOfImageUrl = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "imageUrl");
                final int _columnIndexOfIsComingSoon = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "isComingSoon");
                final int _columnIndexOfDescription = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "description");
                final int _columnIndexOfCourts = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "courts");
                final int _columnIndexOfHasSpecialOffer = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "hasSpecialOffer");
                final int _columnIndexOfDiscount = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "discount");
                final List<Facility> _result = new ArrayList<Facility>();
                while (_stmt.step()) {
                    final Facility _item;
                    final int _tmpId;
                    _tmpId = (int) (_stmt.getLong(_columnIndexOfId));
                    final String _tmpName;
                    if (_stmt.isNull(_columnIndexOfName)) {
                        _tmpName = null;
                    } else {
                        _tmpName = _stmt.getText(_columnIndexOfName);
                    }
                    final String _tmpAddress;
                    if (_stmt.isNull(_columnIndexOfAddress)) {
                        _tmpAddress = null;
                    } else {
                        _tmpAddress = _stmt.getText(_columnIndexOfAddress);
                    }
                    final String _tmpCity;
                    if (_stmt.isNull(_columnIndexOfCity)) {
                        _tmpCity = null;
                    } else {
                        _tmpCity = _stmt.getText(_columnIndexOfCity);
                    }
                    final String _tmpAvailability;
                    if (_stmt.isNull(_columnIndexOfAvailability)) {
                        _tmpAvailability = null;
                    } else {
                        _tmpAvailability = _stmt.getText(_columnIndexOfAvailability);
                    }
                    final String _tmpImageUrl;
                    if (_stmt.isNull(_columnIndexOfImageUrl)) {
                        _tmpImageUrl = null;
                    } else {
                        _tmpImageUrl = _stmt.getText(_columnIndexOfImageUrl);
                    }
                    final boolean _tmpIsComingSoon;
                    final int _tmp;
                    _tmp = (int) (_stmt.getLong(_columnIndexOfIsComingSoon));
                    _tmpIsComingSoon = _tmp != 0;
                    final String _tmpDescription;
                    if (_stmt.isNull(_columnIndexOfDescription)) {
                        _tmpDescription = null;
                    } else {
                        _tmpDescription = _stmt.getText(_columnIndexOfDescription);
                    }
                    final List<String> _tmpCourts;
                    final String _tmp_1;
                    if (_stmt.isNull(_columnIndexOfCourts)) {
                        _tmp_1 = null;
                    } else {
                        _tmp_1 = _stmt.getText(_columnIndexOfCourts);
                    }
                    _tmpCourts = __converters.toStringList(_tmp_1);
                    final boolean _tmpHasSpecialOffer;
                    final int _tmp_2;
                    _tmp_2 = (int) (_stmt.getLong(_columnIndexOfHasSpecialOffer));
                    _tmpHasSpecialOffer = _tmp_2 != 0;
                    final String _tmpDiscount;
                    if (_stmt.isNull(_columnIndexOfDiscount)) {
                        _tmpDiscount = null;
                    } else {
                        _tmpDiscount = _stmt.getText(_columnIndexOfDiscount);
                    }
                    _item = new Facility(_tmpId,_tmpName,_tmpAddress,_tmpCity,_tmpAvailability,_tmpImageUrl,_tmpIsComingSoon,_tmpDescription,_tmpCourts,_tmpHasSpecialOffer,_tmpDiscount);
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
