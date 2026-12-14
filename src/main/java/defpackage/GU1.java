package defpackage;

import java.io.Closeable;

/* JADX INFO: loaded from: classes2.dex */
public final class GU1 implements Closeable {
    public final LT1 O;
    public final FM1 P;
    public final String Q;
    public final int R;
    public final C1622Pp0 S;
    public final C2558Yp0 T;
    public final C6026mO1 U;
    public final GU1 V;
    public final GU1 W;
    public final GU1 X;
    public final long Y;
    public final long Z;
    public final Z70 a0;

    public GU1(LT1 lt1, FM1 fm1, String str, int i, C1622Pp0 c1622Pp0, C2558Yp0 c2558Yp0, C6026mO1 c6026mO1, GU1 gu1, GU1 gu2, GU1 gu3, long j, long j2, Z70 z70) {
        this.O = lt1;
        this.P = fm1;
        this.Q = str;
        this.R = i;
        this.S = c1622Pp0;
        this.T = c2558Yp0;
        this.U = c6026mO1;
        this.V = gu1;
        this.W = gu2;
        this.X = gu3;
        this.Y = j;
        this.Z = j2;
        this.a0 = z70;
    }

    public final boolean c() {
        int i = this.R;
        return 200 <= i && i < 300;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        C6026mO1 c6026mO1 = this.U;
        if (c6026mO1 == null) {
            throw new IllegalStateException("response is not eligible for a body and must not be closed".toString());
        }
        c6026mO1.close();
    }

    public final FU1 d() {
        FU1 fu1 = new FU1();
        fu1.a = this.O;
        fu1.b = this.P;
        fu1.c = this.R;
        fu1.d = this.Q;
        fu1.e = this.S;
        fu1.f = this.T.f();
        fu1.g = this.U;
        fu1.h = this.V;
        fu1.i = this.W;
        fu1.j = this.X;
        fu1.k = this.Y;
        fu1.l = this.Z;
        fu1.m = this.a0;
        return fu1;
    }

    public final String toString() {
        return "Response{protocol=" + this.P + ", code=" + this.R + ", message=" + this.Q + ", url=" + this.O.a + '}';
    }
}
