package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class OO0 {
    public static final OO0 j = new OO0();
    public final InterfaceC0035Ai0 a = NO0.W;
    public volatile long b = 0;
    public volatile long c = 0;
    public int d;
    public long e;
    public int f;
    public boolean g;
    public long h;
    public long i;

    public static XO0 a(C4423gP0 c4423gP0) {
        XO0 xo0 = c4423gP0.e;
        if (xo0 == null) {
            xo0 = XO0.FAST;
        }
        XO0 xo1 = c4423gP0.d;
        if (xo1 != xo0) {
            return xo1;
        }
        XO0 xo2 = XO0.FAST;
        return xo0 == xo2 ? XO0.LIVE_38 : xo2;
    }

    public final boolean b() {
        return ((Number) this.a.a()).longValue() < this.b;
    }
}
