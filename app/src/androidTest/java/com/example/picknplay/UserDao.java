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
public final class UserDao_Impl implements UserDao {
    private final RoomDatabase __db;

    private final EntityInsertAdapter<User> __insertAdapterOfUser;

    public UserDao_Impl(@NonNull final RoomDatabase __db) {
        this.__db = __db;
        this.__insertAdapterOfUser = new EntityInsertAdapter<User>() {
            @Override
            @NonNull
            protected String createQuery() {
                return "INSERT OR REPLACE INTO `users` (`email`,`firstName`,`lastName`,`phone`,`password`,`isAdmin`) VALUES (?,?,?,?,?,?)";
            }

            @Override
            protected void bind(@NonNull final SQLiteStatement statement, @NonNull final User entity) {
                if (entity.getEmail() == null) {
                    statement.bindNull(1);
                } else {
                    statement.bindText(1, entity.getEmail());
                }
                if (entity.getFirstName() == null) {
                    statement.bindNull(2);
                } else {
                    statement.bindText(2, entity.getFirstName());
                }
                if (entity.getLastName() == null) {
                    statement.bindNull(3);
                } else {
                    statement.bindText(3, entity.getLastName());
                }
                if (entity.getPhone() == null) {
                    statement.bindNull(4);
                } else {
                    statement.bindText(4, entity.getPhone());
                }
                if (entity.getPassword() == null) {
                    statement.bindNull(5);
                } else {
                    statement.bindText(5, entity.getPassword());
                }
                final int _tmp = entity.isAdmin() ? 1 : 0;
                statement.bindLong(6, _tmp);
            }
        };
    }

    @Override
    public Object insertUser(final User user, final Continuation<? super Unit> $completion) {
        if (user == null) throw new NullPointerException();
        return DBUtil.performSuspending(__db, false, true, (_connection) -> {
            __insertAdapterOfUser.insert(_connection, user);
            return Unit.INSTANCE;
        }, $completion);
    }

    @Override
    public Flow<List<User>> getAllUsers() {
        final String _sql = "SELECT * FROM users";
        return FlowUtil.createFlow(__db, false, new String[] {"users"}, (_connection) -> {
            final SQLiteStatement _stmt = _connection.prepare(_sql);
            try {
                final int _columnIndexOfEmail = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "email");
                final int _columnIndexOfFirstName = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "firstName");
                final int _columnIndexOfLastName = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "lastName");
                final int _columnIndexOfPhone = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "phone");
                final int _columnIndexOfPassword = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "password");
                final int _columnIndexOfIsAdmin = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "isAdmin");
                final List<User> _result = new ArrayList<User>();
                while (_stmt.step()) {
                    final User _item;
                    final String _tmpEmail;
                    if (_stmt.isNull(_columnIndexOfEmail)) {
                        _tmpEmail = null;
                    } else {
                        _tmpEmail = _stmt.getText(_columnIndexOfEmail);
                    }
                    final String _tmpFirstName;
                    if (_stmt.isNull(_columnIndexOfFirstName)) {
                        _tmpFirstName = null;
                    } else {
                        _tmpFirstName = _stmt.getText(_columnIndexOfFirstName);
                    }
                    final String _tmpLastName;
                    if (_stmt.isNull(_columnIndexOfLastName)) {
                        _tmpLastName = null;
                    } else {
                        _tmpLastName = _stmt.getText(_columnIndexOfLastName);
                    }
                    final String _tmpPhone;
                    if (_stmt.isNull(_columnIndexOfPhone)) {
                        _tmpPhone = null;
                    } else {
                        _tmpPhone = _stmt.getText(_columnIndexOfPhone);
                    }
                    final String _tmpPassword;
                    if (_stmt.isNull(_columnIndexOfPassword)) {
                        _tmpPassword = null;
                    } else {
                        _tmpPassword = _stmt.getText(_columnIndexOfPassword);
                    }
                    final boolean _tmpIsAdmin;
                    final int _tmp;
                    _tmp = (int) (_stmt.getLong(_columnIndexOfIsAdmin));
                    _tmpIsAdmin = _tmp != 0;
                    _item = new User(_tmpEmail,_tmpFirstName,_tmpLastName,_tmpPhone,_tmpPassword,_tmpIsAdmin);
                    _result.add(_item);
                }
                return _result;
            } finally {
                _stmt.close();
            }
        });
    }

    @Override
    public Object getUserByEmail(final String email, final Continuation<? super User> $completion) {
        final String _sql = "SELECT * FROM users WHERE email = ? LIMIT 1";
        return DBUtil.performSuspending(__db, true, false, (_connection) -> {
            final SQLiteStatement _stmt = _connection.prepare(_sql);
            try {
                int _argIndex = 1;
                if (email == null) {
                    _stmt.bindNull(_argIndex);
                } else {
                    _stmt.bindText(_argIndex, email);
                }
                final int _columnIndexOfEmail = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "email");
                final int _columnIndexOfFirstName = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "firstName");
                final int _columnIndexOfLastName = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "lastName");
                final int _columnIndexOfPhone = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "phone");
                final int _columnIndexOfPassword = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "password");
                final int _columnIndexOfIsAdmin = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "isAdmin");
                final User _result;
                if (_stmt.step()) {
                    final String _tmpEmail;
                    if (_stmt.isNull(_columnIndexOfEmail)) {
                        _tmpEmail = null;
                    } else {
                        _tmpEmail = _stmt.getText(_columnIndexOfEmail);
                    }
                    final String _tmpFirstName;
                    if (_stmt.isNull(_columnIndexOfFirstName)) {
                        _tmpFirstName = null;
                    } else {
                        _tmpFirstName = _stmt.getText(_columnIndexOfFirstName);
                    }
                    final String _tmpLastName;
                    if (_stmt.isNull(_columnIndexOfLastName)) {
                        _tmpLastName = null;
                    } else {
                        _tmpLastName = _stmt.getText(_columnIndexOfLastName);
                    }
                    final String _tmpPhone;
                    if (_stmt.isNull(_columnIndexOfPhone)) {
                        _tmpPhone = null;
                    } else {
                        _tmpPhone = _stmt.getText(_columnIndexOfPhone);
                    }
                    final String _tmpPassword;
                    if (_stmt.isNull(_columnIndexOfPassword)) {
                        _tmpPassword = null;
                    } else {
                        _tmpPassword = _stmt.getText(_columnIndexOfPassword);
                    }
                    final boolean _tmpIsAdmin;
                    final int _tmp;
                    _tmp = (int) (_stmt.getLong(_columnIndexOfIsAdmin));
                    _tmpIsAdmin = _tmp != 0;
                    _result = new User(_tmpEmail,_tmpFirstName,_tmpLastName,_tmpPhone,_tmpPassword,_tmpIsAdmin);
                } else {
                    _result = null;
                }
                return _result;
            } finally {
                _stmt.close();
            }
        }, $completion);
    }

    @NonNull
    public static List<Class<?>> getRequiredConverters() {
        return Collections.emptyList();
    }
}
