package defpackage;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.os.SystemClock;
import android.util.Base64;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Objects;

/* JADX INFO: renamed from: pX1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6866pX1 implements Q70, InterfaceC2252Vq2, InterfaceC4662hI {
    public static final B60 T = new B60("proto");
    public final IZ1 O;
    public final KI2 P;
    public final KI2 Q;
    public final C1190Ll R;
    public final KM1 S;

    public C6866pX1(KI2 ki2, KI2 ki3, C1190Ll c1190Ll, IZ1 iz1, KM1 km1) {
        this.O = iz1;
        this.P = ki2;
        this.Q = ki3;
        this.R = c1190Ll;
        this.S = km1;
    }

    public static String C(Iterable iterable) {
        StringBuilder sb = new StringBuilder("(");
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            sb.append(((C4255fm) it.next()).a);
            if (it.hasNext()) {
                sb.append(',');
            }
        }
        sb.append(')');
        return sb.toString();
    }

    public static Object F(Cursor cursor, InterfaceC6330nX1 interfaceC6330nX1) {
        try {
            return interfaceC6330nX1.apply(cursor);
        } finally {
            cursor.close();
        }
    }

    public static Long d(SQLiteDatabase sQLiteDatabase, C0674Gm c0674Gm) {
        StringBuilder sb = new StringBuilder("backend_name = ? and priority = ?");
        ArrayList arrayList = new ArrayList(Arrays.asList(c0674Gm.a, String.valueOf(AbstractC3605dL1.a(c0674Gm.c))));
        byte[] bArr = c0674Gm.b;
        if (bArr != null) {
            sb.append(" and extras = ?");
            arrayList.add(Base64.encodeToString(bArr, 0));
        } else {
            sb.append(" and extras is null");
        }
        Cursor cursorQuery = sQLiteDatabase.query("transport_contexts", new String[]{"_id"}, sb.toString(), (String[]) arrayList.toArray(new String[0]), null, null, null);
        try {
            return !cursorQuery.moveToNext() ? null : Long.valueOf(cursorQuery.getLong(0));
        } finally {
            cursorQuery.close();
        }
    }

    public final SQLiteDatabase c() {
        IZ1 iz1 = this.O;
        Objects.requireNonNull(iz1);
        KI2 ki2 = this.Q;
        long jA = ki2.a();
        while (true) {
            try {
                return iz1.getWritableDatabase();
            } catch (SQLiteDatabaseLockedException e) {
                if (ki2.a() >= ((long) this.R.c) + jA) {
                    throw new C2044Tq2("Timed out while trying to open db.", e);
                }
                SystemClock.sleep(50L);
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.O.close();
    }

    public final Object g(InterfaceC6330nX1 interfaceC6330nX1) {
        SQLiteDatabase sQLiteDatabaseC = c();
        sQLiteDatabaseC.beginTransaction();
        try {
            Object objApply = interfaceC6330nX1.apply(sQLiteDatabaseC);
            sQLiteDatabaseC.setTransactionSuccessful();
            return objApply;
        } finally {
            sQLiteDatabaseC.endTransaction();
        }
    }

    public final ArrayList m(SQLiteDatabase sQLiteDatabase, C0674Gm c0674Gm, int i) {
        ArrayList arrayList = new ArrayList();
        Long lD = d(sQLiteDatabase, c0674Gm);
        if (lD == null) {
            return arrayList;
        }
        F(sQLiteDatabase.query("events", new String[]{"_id", "transport_name", "timestamp_ms", "uptime_ms", "payload_encoding", "payload", "code", "inline"}, "context_id = ?", new String[]{lD.toString()}, null, null, null, String.valueOf(i)), new C8379vA(this, arrayList, c0674Gm, 9));
        return arrayList;
    }

    public final void w(long j, EnumC4699hR0 enumC4699hR0, String str) {
        g(new C5794lX1(str, j, enumC4699hR0));
    }

    public final Object y(InterfaceC2148Uq2 interfaceC2148Uq2) {
        SQLiteDatabase sQLiteDatabaseC = c();
        KI2 ki2 = this.Q;
        long jA = ki2.a();
        while (true) {
            try {
                sQLiteDatabaseC.beginTransaction();
                try {
                    Object objB = interfaceC2148Uq2.b();
                    sQLiteDatabaseC.setTransactionSuccessful();
                    return objB;
                } finally {
                    sQLiteDatabaseC.endTransaction();
                }
            } catch (SQLiteDatabaseLockedException e) {
                if (ki2.a() >= ((long) this.R.c) + jA) {
                    throw new C2044Tq2("Timed out while trying to acquire the lock.", e);
                }
                SystemClock.sleep(50L);
            }
        }
    }
}
