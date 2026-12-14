package defpackage;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.CancellationSignal;
import android.text.TextUtils;
import java.io.Closeable;
import java.util.List;

/* JADX INFO: renamed from: sh0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7715sh0 implements Closeable {
    public static final String[] Q = {"", " OR ROLLBACK ", " OR ABORT ", " OR FAIL ", " OR IGNORE ", " OR REPLACE "};
    public static final String[] R = new String[0];
    public final SQLiteDatabase O;
    public final List P;

    public C7715sh0(SQLiteDatabase sQLiteDatabase) {
        this.O = sQLiteDatabase;
        this.P = sQLiteDatabase.getAttachedDbs();
    }

    public final boolean C() {
        return this.O.inTransaction();
    }

    public final boolean F() {
        return this.O.isWriteAheadLoggingEnabled();
    }

    public final Cursor H(InterfaceC2036To2 interfaceC2036To2) {
        return this.O.rawQueryWithFactory(new C7447rh0(new C1253Mb(interfaceC2036To2, 1), 1), interfaceC2036To2.c(), R, null);
    }

    public final Cursor N(InterfaceC2036To2 interfaceC2036To2, CancellationSignal cancellationSignal) {
        String strC = interfaceC2036To2.c();
        String[] strArr = R;
        return this.O.rawQueryWithFactory(new C7447rh0(interfaceC2036To2, 0), strC, strArr, null, cancellationSignal);
    }

    public final Cursor O(String str) {
        return H(new C7957tc(str));
    }

    public final void Q() {
        this.O.setTransactionSuccessful();
    }

    public final int U(ContentValues contentValues, Object[] objArr) {
        if (contentValues.size() == 0) {
            throw new IllegalArgumentException("Empty values".toString());
        }
        int size = contentValues.size();
        int length = objArr.length + size;
        Object[] objArr2 = new Object[length];
        StringBuilder sb = new StringBuilder("UPDATE ");
        sb.append(Q[3]);
        sb.append("WorkSpec SET ");
        int i = 0;
        for (String str : contentValues.keySet()) {
            sb.append(i > 0 ? "," : "");
            sb.append(str);
            objArr2[i] = contentValues.get(str);
            sb.append("=?");
            i++;
        }
        for (int i2 = size; i2 < length; i2++) {
            objArr2[i2] = objArr[i2 - size];
        }
        if (!TextUtils.isEmpty("last_enqueue_time = 0 AND interval_duration <> 0 ")) {
            sb.append(" WHERE last_enqueue_time = 0 AND interval_duration <> 0 ");
        }
        C9323yh0 c9323yh0G = g(sb.toString());
        int length2 = objArr2.length;
        int i3 = 0;
        while (i3 < length2) {
            Object obj = objArr2[i3];
            i3++;
            if (obj == null) {
                c9323yh0G.A(i3);
            } else if (obj instanceof byte[]) {
                c9323yh0G.h0(i3, (byte[]) obj);
            } else if (obj instanceof Float) {
                c9323yh0G.D(i3, ((Number) obj).floatValue());
            } else if (obj instanceof Double) {
                c9323yh0G.D(i3, ((Number) obj).doubleValue());
            } else if (obj instanceof Long) {
                c9323yh0G.b0(i3, ((Number) obj).longValue());
            } else if (obj instanceof Integer) {
                c9323yh0G.b0(i3, ((Number) obj).intValue());
            } else if (obj instanceof Short) {
                c9323yh0G.b0(i3, ((Number) obj).shortValue());
            } else if (obj instanceof Byte) {
                c9323yh0G.b0(i3, ((Number) obj).byteValue());
            } else if (obj instanceof String) {
                c9323yh0G.q(i3, (String) obj);
            } else {
                if (!(obj instanceof Boolean)) {
                    throw new IllegalArgumentException("Cannot bind " + obj + " at index " + i3 + " Supported types: Null, ByteArray, Float, Double, Long, Int, Short, Byte, String");
                }
                c9323yh0G.b0(i3, ((Boolean) obj).booleanValue() ? 1L : 0L);
            }
        }
        return c9323yh0G.P.executeUpdateDelete();
    }

    public final void c() {
        this.O.beginTransaction();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.O.close();
    }

    public final void d() {
        this.O.beginTransactionNonExclusive();
    }

    public final C9323yh0 g(String str) {
        return new C9323yh0(this.O.compileStatement(str));
    }

    public final boolean isOpen() {
        return this.O.isOpen();
    }

    public final void m() {
        this.O.endTransaction();
    }

    public final void w(String str) {
        this.O.execSQL(str);
    }

    public final void y(Object[] objArr) {
        this.O.execSQL("INSERT OR REPLACE INTO `Preference` (`key`, `long_value`) VALUES (@key, @long_value)", objArr);
    }
}
