package defpackage;

import androidx.compose.foundation.layout.a;

/* JADX INFO: renamed from: Bu, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0186Bu {
    public static final C2175Ux1 a;
    public static final C2175Ux1 b;
    public static final float c;
    public static final float d;

    static {
        float f = 24;
        float f2 = 8;
        a = new C2175Ux1(f, f2, f, f2);
        float f3 = 16;
        a.c(f3, f2, f, f2);
        float f4 = 12;
        b = new C2175Ux1(f4, f2, f4, f2);
        a.c(f4, f2, f3, f2);
        c = 58;
        d = 40;
        float f5 = AbstractC7427rd0.a;
    }

    public static C0082Au a(long j, long j2, long j3, long j4, C7639sQ c7639sQ, int i) {
        return c((AM) c7639sQ.l(BM.a)).a(j, (i & 2) != 0 ? C8427vM.h : j2, (i & 4) != 0 ? C8427vM.h : j3, (i & 8) != 0 ? C8427vM.h : j4);
    }

    public static C0602Fu b() {
        return new C0602Fu(AbstractC7427rd0.a, AbstractC7427rd0.i, AbstractC7427rd0.f, AbstractC7427rd0.g, AbstractC7427rd0.d);
    }

    public static C0082Au c(AM am) {
        C0082Au c0082Au = am.K;
        if (c0082Au != null) {
            return c0082Au;
        }
        float f = AbstractC7427rd0.a;
        C0082Au c0082Au2 = new C0082Au(BM.c(am, 26), BM.c(am, AbstractC7427rd0.h), C8427vM.b(0.12f, BM.c(am, AbstractC7427rd0.c)), C8427vM.b(0.38f, BM.c(am, AbstractC7427rd0.e)));
        am.K = c0082Au2;
        return c0082Au2;
    }

    public static C0082Au d(AM am) {
        C0082Au c0082Au = am.L;
        if (c0082Au != null) {
            return c0082Au;
        }
        long j = C8427vM.g;
        float f = AbstractC3761dw1.a;
        C0082Au c0082Au2 = new C0082Au(j, BM.c(am, 26), j, C8427vM.b(0.38f, BM.c(am, 18)));
        am.L = c0082Au2;
        return c0082Au2;
    }

    public static C0082Au e(long j, long j2, C7639sQ c7639sQ, int i) {
        long j3 = C8427vM.h;
        return d((AM) c7639sQ.l(BM.a)).a(j3, j, j3, (i & 8) != 0 ? j3 : j2);
    }
}
