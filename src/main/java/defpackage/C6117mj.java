package defpackage;

import android.util.Range;

/* JADX INFO: renamed from: mj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6117mj implements InterfaceC8015to2 {
    public final String O;
    public final int P = 1;
    public final int Q;
    public final C7464rl R;
    public final C7197ql S;
    public final C0670Gl T;

    public C6117mj(String str, int i, C7464rl c7464rl, C7197ql c7197ql, C0670Gl c0670Gl) {
        this.O = str;
        this.Q = i;
        this.R = c7464rl;
        this.S = c7197ql;
        this.T = c0670Gl;
    }

    @Override // defpackage.InterfaceC8015to2, defpackage.KM1
    public final Object get() {
        Range range = this.R.a;
        C0670Gl c0670Gl = this.T;
        int i = c0670Gl.c;
        C7197ql c7197ql = this.S;
        int iC = Wb3.c(i, c7197ql.c, c0670Gl.e, c7197ql.b, c0670Gl.d, range);
        C5561kf c5561kf = new C5561kf();
        c5561kf.c = -1;
        String str = this.O;
        if (str == null) {
            throw new NullPointerException("Null mimeType");
        }
        c5561kf.b = str;
        c5561kf.c = Integer.valueOf(this.Q);
        int i2 = this.P;
        if (i2 == 0) {
            throw new NullPointerException("Null inputTimebase");
        }
        c5561kf.a = i2;
        c5561kf.f = Integer.valueOf(c7197ql.c);
        c5561kf.e = Integer.valueOf(c7197ql.b);
        c5561kf.d = Integer.valueOf(iC);
        return c5561kf.j();
    }
}
