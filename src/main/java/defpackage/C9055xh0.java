package defpackage;

import android.database.sqlite.SQLiteProgram;

/* JADX INFO: renamed from: xh0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C9055xh0 implements InterfaceC1932So2 {
    public final SQLiteProgram O;

    public C9055xh0(SQLiteProgram sQLiteProgram) {
        this.O = sQLiteProgram;
    }

    @Override // defpackage.InterfaceC1932So2
    public final void A(int i) {
        this.O.bindNull(i);
    }

    @Override // defpackage.InterfaceC1932So2
    public final void D(int i, double d) {
        this.O.bindDouble(i, d);
    }

    @Override // defpackage.InterfaceC1932So2
    public final void b0(int i, long j) {
        this.O.bindLong(i, j);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.O.close();
    }

    @Override // defpackage.InterfaceC1932So2
    public final void h0(int i, byte[] bArr) {
        this.O.bindBlob(i, bArr);
    }

    @Override // defpackage.InterfaceC1932So2
    public final void q(int i, String str) {
        this.O.bindString(i, str);
    }
}
