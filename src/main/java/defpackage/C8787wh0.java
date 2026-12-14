package defpackage;

import android.content.Context;

/* JADX INFO: renamed from: wh0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8787wh0 implements InterfaceC1828Ro2 {
    public final Context O;
    public final String P;
    public final C0991Jn0 Q;
    public final boolean R;
    public final boolean S;
    public final C3208br2 T = new C3208br2(new C8864x(this, 25));
    public boolean U;

    public C8787wh0(Context context, String str, C0991Jn0 c0991Jn0, boolean z, boolean z2) {
        this.O = context;
        this.P = str;
        this.Q = c0991Jn0;
        this.R = z;
        this.S = z2;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.T.P != C6536oI.m0) {
            ((C8519vh0) this.T.getValue()).close();
        }
    }

    @Override // defpackage.InterfaceC1828Ro2
    public final C7715sh0 m0() {
        return ((C8519vh0) this.T.getValue()).c(true);
    }

    @Override // defpackage.InterfaceC1828Ro2
    public final void setWriteAheadLoggingEnabled(boolean z) {
        if (this.T.P != C6536oI.m0) {
            ((C8519vh0) this.T.getValue()).setWriteAheadLoggingEnabled(z);
        }
        this.U = z;
    }
}
