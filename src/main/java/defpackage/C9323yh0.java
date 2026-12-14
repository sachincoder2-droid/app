package defpackage;

import android.database.sqlite.SQLiteStatement;

/* JADX INFO: renamed from: yh0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9323yh0 extends C9055xh0 implements InterfaceC1932So2 {
    public final SQLiteStatement P;

    public C9323yh0(SQLiteStatement sQLiteStatement) {
        super(sQLiteStatement);
        this.P = sQLiteStatement;
    }

    public final long c() {
        return this.P.executeInsert();
    }

    public final int d() {
        return this.P.executeUpdateDelete();
    }
}
