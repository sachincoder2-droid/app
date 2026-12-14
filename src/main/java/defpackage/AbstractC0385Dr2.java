package defpackage;

import androidx.compose.foundation.layout.a;
import androidx.security.crypto.MasterKey;

/* JADX INFO: renamed from: Dr2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0385Dr2 {
    public static final float a;
    public static final float b;
    public static final float c;
    public static final float d;
    public static final float e;
    public static final long f;

    static {
        float f2 = AbstractC2802aL1.a;
        a = AbstractC2802aL1.b;
        b = 72;
        c = 16;
        d = 14;
        e = 6;
        f = Xa3.m(20);
    }

    public static final void a(boolean z, InterfaceC0035Ai0 interfaceC0035Ai0, InterfaceC3170bi1 interfaceC3170bi1, boolean z2, long j, long j2, C1703Qj1 c1703Qj1, JN jn, C7639sQ c7639sQ, int i) {
        int i2;
        c7639sQ.d0(-202735880);
        if ((i & 6) == 0) {
            i2 = (c7639sQ.h(z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= c7639sQ.i(interfaceC0035Ai0) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= c7639sQ.g(interfaceC3170bi1) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= c7639sQ.h(z2) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= c7639sQ.f(j) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= c7639sQ.f(j2) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i2 |= c7639sQ.g(c1703Qj1) ? 1048576 : 524288;
        }
        if ((12582912 & i) == 0) {
            i2 |= c7639sQ.i(jn) ? 8388608 : 4194304;
        }
        int i3 = i2;
        if ((i3 & 4793491) == 4793490 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            c7639sQ.X();
            if ((i & 1) != 0 && !c7639sQ.D()) {
                c7639sQ.V();
            }
            c7639sQ.s();
            int i4 = i3 >> 12;
            c(j, j2, z, ZF2.m(-551896140, c7639sQ, new C9635zr2(interfaceC3170bi1, z, c1703Qj1, AbstractC3649dW1.b(true, 0.0f, j, c7639sQ, ((i3 >> 6) & 896) | 6, 2), z2, interfaceC0035Ai0, jn)), c7639sQ, (i4 & 112) | (i4 & 14) | 3072 | ((i3 << 6) & 896));
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C0073Ar2(z, interfaceC0035Ai0, interfaceC3170bi1, z2, j, j2, c1703Qj1, jn, i);
        }
    }

    public static final void b(boolean z, InterfaceC0035Ai0 interfaceC0035Ai0, InterfaceC3170bi1 interfaceC3170bi1, boolean z2, InterfaceC0555Fi0 interfaceC0555Fi0, InterfaceC0555Fi0 interfaceC0555Fi1, long j, long j2, C1703Qj1 c1703Qj1, C7639sQ c7639sQ, int i) {
        int i2;
        int i3;
        InterfaceC3170bi1 interfaceC3170bi2;
        boolean z3;
        InterfaceC0555Fi0 interfaceC0555Fi2;
        C1703Qj1 c1703Qj2;
        long j3;
        long j4;
        InterfaceC0555Fi0 interfaceC0555Fi3;
        long j5;
        long j6;
        C1703Qj1 c1703Qj3;
        c7639sQ.d0(-350627181);
        if ((i & 6) == 0) {
            i2 = (c7639sQ.h(z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= c7639sQ.i(interfaceC0035Ai0) ? 32 : 16;
        }
        int i4 = i2 | 3456;
        if ((i & 24576) == 0) {
            i4 |= c7639sQ.i(interfaceC0555Fi0) ? 16384 : 8192;
        }
        int i5 = 196608 | i4;
        if ((1572864 & i) == 0) {
            i5 = 720896 | i4;
        }
        if ((i & 12582912) == 0) {
            i5 |= 4194304;
        }
        int i6 = i5 | 100663296;
        if ((38347923 & i6) == 38347922 && c7639sQ.F()) {
            c7639sQ.V();
            interfaceC3170bi2 = interfaceC3170bi1;
            z3 = z2;
            interfaceC0555Fi3 = interfaceC0555Fi1;
            j5 = j;
            j6 = j2;
            c1703Qj3 = c1703Qj1;
        } else {
            c7639sQ.X();
            if ((i & 1) == 0 || c7639sQ.D()) {
                i3 = i6 & (-33030145);
                interfaceC3170bi2 = C2527Yh1.b;
                z3 = true;
                interfaceC0555Fi2 = null;
                c1703Qj2 = null;
                j3 = ((C8427vM) c7639sQ.l(RS.a)).a;
                j4 = j3;
            } else {
                c7639sQ.V();
                i3 = i6 & (-33030145);
                interfaceC3170bi2 = interfaceC3170bi1;
                z3 = z2;
                interfaceC0555Fi2 = interfaceC0555Fi1;
                j3 = j;
                j4 = j2;
                c1703Qj2 = c1703Qj1;
            }
            c7639sQ.s();
            c7639sQ.b0(79583089);
            JN jnM = interfaceC0555Fi0 != null ? ZF2.m(708874428, c7639sQ, new I8(interfaceC0555Fi0, 13)) : null;
            c7639sQ.r(false);
            a(z, interfaceC0035Ai0, interfaceC3170bi2, z3, j3, j4, c1703Qj2, ZF2.m(1540996038, c7639sQ, new C4064f4(27, jnM, interfaceC0555Fi2)), c7639sQ, 12582912 | (i3 & 14) | (i3 & 112) | (i3 & 896) | (i3 & 7168) | ((i3 >> 6) & 3670016));
            interfaceC0555Fi3 = interfaceC0555Fi2;
            j5 = j3;
            j6 = j4;
            c1703Qj3 = c1703Qj2;
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C9367yr2(z, interfaceC0035Ai0, interfaceC3170bi2, z3, interfaceC0555Fi0, interfaceC0555Fi3, j5, j6, c1703Qj3, i);
        }
    }

    public static final void c(long j, long j2, boolean z, JN jn, C7639sQ c7639sQ, int i) {
        int i2;
        long j3;
        boolean z2;
        boolean z3;
        RF2 rf2H;
        int i3 = 16;
        c7639sQ.d0(735731848);
        if ((i & 6) == 0) {
            i2 = (c7639sQ.f(j) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= c7639sQ.f(j2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= c7639sQ.h(z) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= c7639sQ.i(jn) ? 2048 : 1024;
        }
        if ((i2 & 1171) == 1170 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            int i4 = i2 >> 6;
            OE2 oe2C = RE2.c(Boolean.valueOf(z), null, c7639sQ, i4 & 14, 2);
            C9126xy1 c9126xy1 = oe2C.d;
            boolean zBooleanValue = ((Boolean) c9126xy1.getValue()).booleanValue();
            c7639sQ.b0(-1997025499);
            long j4 = zBooleanValue ? j : j2;
            c7639sQ.r(false);
            CM cmF = C8427vM.f(j4);
            boolean zG = c7639sQ.g(cmF);
            Object objQ = c7639sQ.Q();
            if (zG || objQ == C6300nQ.a) {
                DG dg = DG.n0;
                I i5 = new I(cmF, i3);
                UF2 uf2 = VJ2.a;
                UF2 uf3 = new UF2(dg, i5);
                c7639sQ.l0(uf3);
                objQ = uf3;
            }
            UF2 uf4 = (UF2) objQ;
            boolean zBooleanValue2 = ((Boolean) oe2C.c()).booleanValue();
            c7639sQ.b0(-1997025499);
            if (zBooleanValue2) {
                z2 = false;
                j3 = j;
            } else {
                j3 = j2;
                z2 = false;
            }
            c7639sQ.r(z2);
            C8427vM c8427vM = new C8427vM(j3);
            boolean zBooleanValue3 = ((Boolean) c9126xy1.getValue()).booleanValue();
            c7639sQ.b0(-1997025499);
            long j5 = zBooleanValue3 ? j : j2;
            c7639sQ.r(false);
            C8427vM c8427vM2 = new C8427vM(j5);
            KE2 ke2F = oe2C.f();
            c7639sQ.b0(-899623535);
            if (ke2F.b(Boolean.FALSE, Boolean.TRUE)) {
                rf2H = new RF2(150, 100, AbstractC6207n40.d);
                z3 = false;
            } else {
                z3 = false;
                rf2H = Ea3.h(100, 0, AbstractC6207n40.d, 2);
            }
            c7639sQ.r(z3);
            AbstractC4242fi3.a(AbstractC6494o8.e(((C8427vM) RE2.b(oe2C, c8427vM, c8427vM2, rf2H, uf4, c7639sQ, 0).V.getValue()).a, RS.a), jn, c7639sQ, (i4 & 112) | 8);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C0281Cr2(j, j2, z, jn, i);
        }
    }

    public static final void d(JN jn, InterfaceC0555Fi0 interfaceC0555Fi0, C7639sQ c7639sQ, int i) {
        int i2;
        boolean z;
        c7639sQ.d0(514131524);
        if ((i & 6) == 0) {
            i2 = (c7639sQ.i(jn) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= c7639sQ.i(interfaceC0555Fi0) ? 32 : 16;
        }
        if ((i2 & 19) == 18 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            int i3 = i2 & 14;
            boolean z2 = (i3 == 4) | ((i2 & 112) == 32);
            Object objQ = c7639sQ.Q();
            if (z2 || objQ == C6300nQ.a) {
                objQ = new C3138bc(1, jn, interfaceC0555Fi0);
                c7639sQ.l0(objQ);
            }
            InterfaceC2611Zc1 interfaceC2611Zc1 = (InterfaceC2611Zc1) objQ;
            C2527Yh1 c2527Yh1 = C2527Yh1.b;
            int i4 = c7639sQ.P;
            AB1 ab1N = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, c2527Yh1);
            InterfaceC5228jQ.g.getClass();
            C4643hD0 c4643hD0 = C4962iQ.b;
            boolean z3 = c7639sQ.a instanceof InterfaceC5041ii;
            if (!z3) {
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
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i4))) {
                AbstractC6494o8.n(i4, c7639sQ, i4, mp3);
            }
            MP mp4 = C4962iQ.d;
            Ve3.g(c7639sQ, mp4, interfaceC3170bi1C);
            c7639sQ.b0(871566271);
            C1413Np c1413Np = C8289uq0.O;
            if (jn != null) {
                InterfaceC3170bi1 interfaceC3170bi1O = a.o(androidx.compose.ui.layout.a.c(c2527Yh1, "text"), c, 0.0f, 2);
                InterfaceC2611Zc1 interfaceC2611Zc1E = AbstractC1837Rr.e(c1413Np, false);
                int i5 = c7639sQ.P;
                AB1 ab1N2 = c7639sQ.n();
                InterfaceC3170bi1 interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1O);
                if (!z3) {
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
                if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i5))) {
                    AbstractC6494o8.n(i5, c7639sQ, i5, mp3);
                }
                Ve3.g(c7639sQ, mp4, interfaceC3170bi1C2);
                AbstractC1258Mc0.l(i3, jn, c7639sQ, true);
            }
            c7639sQ.r(false);
            c7639sQ.b0(871570579);
            if (interfaceC0555Fi0 != null) {
                InterfaceC3170bi1 interfaceC3170bi1C3 = androidx.compose.ui.layout.a.c(c2527Yh1, "icon");
                InterfaceC2611Zc1 interfaceC2611Zc1E2 = AbstractC1837Rr.e(c1413Np, false);
                int i6 = c7639sQ.P;
                AB1 ab1N3 = c7639sQ.n();
                InterfaceC3170bi1 interfaceC3170bi1C4 = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1C3);
                if (!z3) {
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
                if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i6))) {
                    AbstractC6494o8.n(i6, c7639sQ, i6, mp3);
                }
                Ve3.g(c7639sQ, mp4, interfaceC3170bi1C4);
                interfaceC0555Fi0.j(c7639sQ, Integer.valueOf((i2 >> 3) & 14));
                z = true;
                c7639sQ.r(true);
            } else {
                z = true;
            }
            c7639sQ.r(false);
            c7639sQ.r(z);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C1395Nk1(jn, interfaceC0555Fi0, i, 11);
        }
    }
}
