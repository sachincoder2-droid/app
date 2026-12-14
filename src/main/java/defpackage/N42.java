package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class N42 extends N {
    public static final C7781sx0 f0 = new C7781sx0();
    public final String P;
    public final String Q;
    public final long R;
    public final O2 S;
    public long T;
    public long U;
    public String V;
    public boolean W;
    public long X;
    public Boolean Y;
    public String Z;
    public String a0;
    public long b0;
    public int c0;
    public AbstractC3543d63 d0;
    public volatile boolean e0;

    public N42(String str, String str2, long j, O2 o2) {
        super(f0);
        this.P = str;
        this.Q = str2;
        this.R = j;
        this.S = o2;
        this.V = "";
        this.Z = "";
        this.a0 = "";
        this.c0 = 1;
    }

    public final synchronized String s0() {
        return this.Z;
    }

    public final synchronized boolean t0() {
        return this.X > 0;
    }

    public final synchronized long u0() {
        return this.b0;
    }

    public final synchronized long v0() {
        return this.T;
    }

    public final synchronized int w0() {
        int i;
        if (this.W) {
            i = 3;
        } else if (this.T > 0) {
            i = 4;
        } else {
            i = this.U > 0 ? 2 : 1;
        }
        return i;
    }
}
