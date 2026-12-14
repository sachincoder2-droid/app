package defpackage;

import androidx.compose.ui.layout.a;
import androidx.security.crypto.MasterKey;
import java.util.WeakHashMap;

/* JADX INFO: renamed from: if, reason: invalid class name */
/* JADX INFO: loaded from: classes.dex */
public abstract class Cif {
    public static final float a;
    public static final float b;

    static {
        new CV(0.8f, 0.0f, 0.8f, 0.15f);
        float f = 4;
        a = f;
        b = 16 - f;
    }

    public static final void a(JN jn, InterfaceC3170bi1 interfaceC3170bi1, InterfaceC0555Fi0 interfaceC0555Fi0, InterfaceC0659Gi0 interfaceC0659Gi0, float f, UU2 uu2, OC2 oc2, C7639sQ c7639sQ, int i) {
        int i2;
        int i3;
        InterfaceC3170bi1 interfaceC3170bi2;
        float f2;
        UU2 c8700wN0;
        InterfaceC3170bi1 interfaceC3170bi3;
        UU2 uu3;
        float f3;
        c7639sQ.d0(1952988048);
        if ((i & 6) == 0) {
            i2 = (c7639sQ.i(jn) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        int i4 = i2 | 48;
        if ((i & 384) == 0) {
            i4 |= c7639sQ.i(interfaceC0555Fi0) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i & 3072) == 0) {
            i4 |= c7639sQ.i(interfaceC0659Gi0) ? 2048 : 1024;
        }
        int i5 = i4 | 24576;
        if ((196608 & i) == 0) {
            i5 = 90112 | i4;
        }
        if ((1572864 & i) == 0) {
            i5 |= c7639sQ.g(oc2) ? 1048576 : 524288;
        }
        int i6 = 12582912 | i5;
        if ((4793491 & i6) == 4793490 && c7639sQ.F()) {
            c7639sQ.V();
            interfaceC3170bi3 = interfaceC3170bi1;
            f3 = f;
            uu3 = uu2;
        } else {
            c7639sQ.X();
            if ((i & 1) == 0 || c7639sQ.D()) {
                C2527Yh1 c2527Yh1 = C2527Yh1.b;
                float f4 = PC2.a;
                WeakHashMap weakHashMap = C7930tV2.v;
                i3 = i6 & (-458753);
                interfaceC3170bi2 = c2527Yh1;
                f2 = f4;
                c8700wN0 = new C8700wN0(UF0.o(c7639sQ).g, Eg3.f | 16);
            } else {
                c7639sQ.V();
                i3 = i6 & (-458753);
                interfaceC3170bi2 = interfaceC3170bi1;
                f2 = f;
                c8700wN0 = uu2;
            }
            c7639sQ.s();
            int i7 = ((i3 >> 3) & 14) | 3072 | ((i3 << 3) & 112);
            int i8 = i3 << 6;
            b(interfaceC3170bi2, jn, AbstractC7602sG2.a(TC2.b, c7639sQ), interfaceC0555Fi0, interfaceC0659Gi0, (K10.a(f2, Float.NaN) || K10.a(f2, Float.POSITIVE_INFINITY)) ? PC2.a : f2, c8700wN0, oc2, c7639sQ, i7 | (57344 & i8) | (458752 & i8) | (234881024 & i8) | (i8 & 1879048192));
            interfaceC3170bi3 = interfaceC3170bi2;
            uu3 = c8700wN0;
            f3 = f2;
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C3153bf(jn, interfaceC3170bi3, interfaceC0555Fi0, interfaceC0659Gi0, f3, uu3, oc2, i);
        }
    }

    public static final void b(InterfaceC3170bi1 interfaceC3170bi1, JN jn, ZA2 za2, InterfaceC0555Fi0 interfaceC0555Fi0, InterfaceC0659Gi0 interfaceC0659Gi0, float f, UU2 uu2, OC2 oc2, C7639sQ c7639sQ, int i) {
        int i2;
        c7639sQ.d0(-342194911);
        if ((i & 6) == 0) {
            i2 = (c7639sQ.g(interfaceC3170bi1) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= c7639sQ.i(jn) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= c7639sQ.g(za2) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= c7639sQ.h(true) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= c7639sQ.i(interfaceC0555Fi0) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= c7639sQ.i(interfaceC0659Gi0) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i2 |= c7639sQ.d(f) ? 1048576 : 524288;
        }
        if ((12582912 & i) == 0) {
            i2 |= c7639sQ.g(uu2) ? 8388608 : 4194304;
        }
        if ((100663296 & i) == 0) {
            i2 |= c7639sQ.g(oc2) ? 67108864 : 33554432;
        }
        if ((805306368 & i) == 0) {
            i2 |= c7639sQ.g(null) ? 536870912 : 268435456;
        }
        if ((306783379 & i2) != 306783378 || !c7639sQ.F()) {
            if (!Float.isNaN(f)) {
                if (!(f == Float.POSITIVE_INFINITY)) {
                    int i3 = i2 & 1879048192;
                    boolean zD = (i3 == 536870912) | c7639sQ.d(AbstractC9316yf3.b(((GY) c7639sQ.l(CQ.f)).C(f), 0.0f));
                    Object objQ = c7639sQ.Q();
                    C6536oI c6536oI = C6300nQ.a;
                    if (zD || objQ == c6536oI) {
                        objQ = new SK2(0, 8);
                        c7639sQ.l0(objQ);
                    }
                    A03.j((InterfaceC0035Ai0) objQ, c7639sQ);
                    boolean z = i3 == 536870912;
                    Object objQ2 = c7639sQ.Q();
                    if (z || objQ2 == c6536oI) {
                        objQ2 = T03.d(new SK2(0, 9));
                        c7639sQ.l0(objQ2);
                    }
                    float fFloatValue = ((Number) ((InterfaceC2232Vl2) objQ2).getValue()).floatValue();
                    oc2.getClass();
                    InterfaceC2232Vl2 interfaceC2232Vl2A = AbstractC1460Oa2.a(Qh3.l(AbstractC6207n40.c.b(fFloatValue), oc2.a, oc2.b), Ea3.f(0.0f, 400.0f, null, 5), null, c7639sQ, 48, 12);
                    JN jnM = ZF2.m(1370231018, c7639sQ, new C3955ef(interfaceC0659Gi0, 0));
                    c7639sQ.b0(-1193605157);
                    C2527Yh1 c2527Yh1 = C2527Yh1.b;
                    c7639sQ.r(false);
                    AbstractC0169Bp2.a(interfaceC3170bi1.k(c2527Yh1), null, ((C8427vM) interfaceC2232Vl2A.getValue()).a, 0L, 0.0f, 0.0f, null, ZF2.m(-1943739546, c7639sQ, new C3420cf(uu2, f, oc2, jn, za2, interfaceC0555Fi0, jnM)), c7639sQ, 12582912, 122);
                }
            }
            throw new IllegalArgumentException("The expandedHeight is expected to be specified and finite".toString());
        }
        c7639sQ.V();
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C3688df(interfaceC3170bi1, jn, za2, interfaceC0555Fi0, interfaceC0659Gi0, f, uu2, oc2, i);
        }
    }

    public static final void c(InterfaceC3170bi1 interfaceC3170bi1, C2485Xx c2485Xx, long j, long j2, long j3, JN jn, ZA2 za2, C6648oi c6648oi, InterfaceC6916pi interfaceC6916pi, InterfaceC0555Fi0 interfaceC0555Fi0, JN jn2, C7639sQ c7639sQ, int i, int i2) {
        int i3;
        int i4;
        c7639sQ.d0(-742442296);
        if ((i & 6) == 0) {
            i3 = (c7639sQ.g(interfaceC3170bi1) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= (i & 64) == 0 ? c7639sQ.g(c2485Xx) : c7639sQ.i(c2485Xx) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= c7639sQ.f(j) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= c7639sQ.f(j2) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= c7639sQ.f(j3) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i3 |= c7639sQ.i(jn) ? 131072 : 65536;
        }
        if ((i & 1572864) == 0) {
            i3 |= c7639sQ.g(za2) ? 1048576 : 524288;
        }
        if ((i & 12582912) == 0) {
            i3 |= c7639sQ.d(1.0f) ? 8388608 : 4194304;
        }
        if ((i & 100663296) == 0) {
            i3 |= c7639sQ.g(c6648oi) ? 67108864 : 33554432;
        }
        if ((i & 805306368) == 0) {
            i3 |= c7639sQ.g(interfaceC6916pi) ? 536870912 : 268435456;
        }
        if ((i2 & 6) == 0) {
            i4 = i2 | (c7639sQ.e(0) ? 4 : 2);
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= c7639sQ.h(false) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= c7639sQ.i(interfaceC0555Fi0) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i4 |= c7639sQ.i(jn2) ? 2048 : 1024;
        }
        int i5 = i4;
        if ((i3 & 306783379) == 306783378 && (i5 & 1171) == 1170 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            boolean z = ((i3 & 112) == 32 || ((i3 & 64) != 0 && c7639sQ.i(c2485Xx))) | ((1879048192 & i3) == 536870912) | ((234881024 & i3) == 67108864) | ((i5 & 14) == 4);
            Object objQ = c7639sQ.Q();
            if (z || objQ == C6300nQ.a) {
                objQ = new C4491gf(c2485Xx, interfaceC6916pi, c6648oi);
                c7639sQ.l0(objQ);
            }
            InterfaceC2611Zc1 interfaceC2611Zc1 = (InterfaceC2611Zc1) objQ;
            int i6 = c7639sQ.P;
            AB1 ab1N = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1);
            InterfaceC5228jQ.g.getClass();
            C4643hD0 c4643hD0 = C4962iQ.b;
            boolean z2 = c7639sQ.a instanceof InterfaceC5041ii;
            if (!z2) {
                AbstractC2904ai3.m();
                throw null;
            }
            c7639sQ.f0();
            if (c7639sQ.O) {
                c7639sQ.m(c4643hD0);
            } else {
                c7639sQ.o0();
            }
            MP mp = C4962iQ.f;
            Ve3.g(c7639sQ, mp, interfaceC2611Zc1);
            MP mp2 = C4962iQ.e;
            Ve3.g(c7639sQ, mp2, ab1N);
            MP mp3 = C4962iQ.g;
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i6))) {
                AbstractC6494o8.n(i6, c7639sQ, i6, mp3);
            }
            MP mp4 = C4962iQ.d;
            Ve3.g(c7639sQ, mp4, interfaceC3170bi1C);
            C2527Yh1 c2527Yh1 = C2527Yh1.b;
            InterfaceC3170bi1 interfaceC3170bi1C2 = a.c(c2527Yh1, "navigationIcon");
            float f = a;
            InterfaceC3170bi1 interfaceC3170bi1Q = androidx.compose.foundation.layout.a.q(interfaceC3170bi1C2, f, 0.0f, 0.0f, 0.0f, 14);
            C1413Np c1413Np = C8289uq0.O;
            int i7 = i3;
            InterfaceC2611Zc1 interfaceC2611Zc1E = AbstractC1837Rr.e(c1413Np, false);
            int i8 = c7639sQ.P;
            AB1 ab1N2 = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C3 = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1Q);
            if (!z2) {
                AbstractC2904ai3.m();
                throw null;
            }
            c7639sQ.f0();
            if (c7639sQ.O) {
                c7639sQ.m(c4643hD0);
            } else {
                c7639sQ.o0();
            }
            Ve3.g(c7639sQ, mp, interfaceC2611Zc1E);
            Ve3.g(c7639sQ, mp2, ab1N2);
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i8))) {
                AbstractC6494o8.n(i8, c7639sQ, i8, mp3);
            }
            Ve3.g(c7639sQ, mp4, interfaceC3170bi1C3);
            EQ eq = RS.a;
            AbstractC4242fi3.a(AbstractC6494o8.e(j, eq), interfaceC0555Fi0, c7639sQ, ((i5 >> 3) & 112) | 8);
            c7639sQ.r(true);
            InterfaceC3170bi1 interfaceC3170bi1B = androidx.compose.ui.graphics.a.b(androidx.compose.foundation.layout.a.o(a.c(c2527Yh1, "title"), f, 0.0f, 2).k(c2527Yh1), 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, null, false, 131067);
            InterfaceC2611Zc1 interfaceC2611Zc1E2 = AbstractC1837Rr.e(c1413Np, false);
            int i9 = c7639sQ.P;
            AB1 ab1N3 = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C4 = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1B);
            if (!z2) {
                AbstractC2904ai3.m();
                throw null;
            }
            c7639sQ.f0();
            if (c7639sQ.O) {
                c7639sQ.m(c4643hD0);
            } else {
                c7639sQ.o0();
            }
            Ve3.g(c7639sQ, mp, interfaceC2611Zc1E2);
            Ve3.g(c7639sQ, mp2, ab1N3);
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i9))) {
                AbstractC6494o8.n(i9, c7639sQ, i9, mp3);
            }
            Ve3.g(c7639sQ, mp4, interfaceC3170bi1C4);
            int i10 = i7 >> 9;
            AbstractC4227ff3.a(j2, za2, jn, c7639sQ, (i10 & 14) | ((i7 >> 15) & 112) | (i10 & 896));
            c7639sQ.r(true);
            InterfaceC3170bi1 interfaceC3170bi1Q2 = androidx.compose.foundation.layout.a.q(a.c(c2527Yh1, "actionIcons"), 0.0f, 0.0f, f, 0.0f, 11);
            InterfaceC2611Zc1 interfaceC2611Zc1E3 = AbstractC1837Rr.e(c1413Np, false);
            int i11 = c7639sQ.P;
            AB1 ab1N4 = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C5 = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1Q2);
            if (!z2) {
                AbstractC2904ai3.m();
                throw null;
            }
            c7639sQ.f0();
            if (c7639sQ.O) {
                c7639sQ.m(c4643hD0);
            } else {
                c7639sQ.o0();
            }
            Ve3.g(c7639sQ, mp, interfaceC2611Zc1E3);
            Ve3.g(c7639sQ, mp2, ab1N4);
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i11))) {
                AbstractC6494o8.n(i11, c7639sQ, i11, mp3);
            }
            Ve3.g(c7639sQ, mp4, interfaceC3170bi1C5);
            AbstractC4242fi3.a(eq.a(new C8427vM(j3)), jn2, c7639sQ, ((i5 >> 6) & 112) | 8);
            c7639sQ.r(true);
            c7639sQ.r(true);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C4759hf(interfaceC3170bi1, c2485Xx, j, j2, j3, jn, za2, c6648oi, interfaceC6916pi, interfaceC0555Fi0, jn2, i, i2);
        }
    }
}
