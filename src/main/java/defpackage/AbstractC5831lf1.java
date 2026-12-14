package defpackage;

import androidx.compose.foundation.layout.d;
import androidx.compose.ui.graphics.a;
import androidx.security.crypto.MasterKey;

/* JADX INFO: renamed from: lf1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC5831lf1 {
    public static final float a;
    public static final float b;
    public static final float c = 12;
    public static final float d = 8;
    public static final float e = 112;
    public static final float f = 280;

    static {
        float f2 = 48;
        a = f2;
        b = f2;
    }

    public static final void a(InterfaceC3170bi1 interfaceC3170bi1, C7195qk1 c7195qk1, InterfaceC6123mk1 interfaceC6123mk1, X02 x02, E92 e92, long j, float f2, float f3, C6685or c6685or, JN jn, C7639sQ c7639sQ, int i) {
        int i2;
        boolean z;
        float f4;
        boolean z2;
        float f5;
        boolean z3;
        RF2 rf2H;
        boolean z4;
        c7639sQ.d0(-151448888);
        if ((i & 6) == 0) {
            i2 = (c7639sQ.g(interfaceC3170bi1) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? c7639sQ.g(c7195qk1) : c7639sQ.i(c7195qk1) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= c7639sQ.g(interfaceC6123mk1) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= c7639sQ.g(x02) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= c7639sQ.g(e92) ? 16384 : 8192;
        }
        if ((i & 196608) == 0) {
            i2 |= c7639sQ.f(j) ? 131072 : 65536;
        }
        if ((i & 1572864) == 0) {
            i2 |= c7639sQ.d(f2) ? 1048576 : 524288;
        }
        if ((i & 12582912) == 0) {
            i2 |= c7639sQ.d(f3) ? 8388608 : 4194304;
        }
        if ((i & 100663296) == 0) {
            i2 |= c7639sQ.g(c6685or) ? 67108864 : 33554432;
        }
        if ((i & 805306368) == 0) {
            i2 |= c7639sQ.i(jn) ? 536870912 : 268435456;
        }
        if ((i2 & 306783379) == 306783378 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            int i3 = ((i2 >> 3) & 14) | 48;
            int i4 = RE2.a;
            boolean z5 = (((i3 & 14) ^ 6) > 4 && c7639sQ.g(c7195qk1)) || (i3 & 6) == 4;
            Object objQ = c7639sQ.Q();
            Object obj = C6300nQ.a;
            if (z5 || objQ == obj) {
                objQ = new OE2(c7195qk1, null, "DropDownMenu");
                c7639sQ.l0(objQ);
            }
            OE2 oe2 = (OE2) objQ;
            c7639sQ.b0(1030875195);
            oe2.a(c7195qk1.c.getValue(), c7639sQ, 0);
            c7639sQ.r(false);
            boolean zG = c7639sQ.g(oe2);
            Object objQ2 = c7639sQ.Q();
            if (zG || objQ2 == obj) {
                objQ2 = new C8463vV(oe2, 1);
                c7639sQ.l0(objQ2);
            }
            A03.a(oe2, (InterfaceC0139Bi0) objQ2, c7639sQ);
            UF2 uf2 = VJ2.a;
            boolean zBooleanValue = ((Boolean) oe2.c()).booleanValue();
            c7639sQ.b0(2139028452);
            if (zBooleanValue) {
                f4 = 1.0f;
                z = false;
            } else {
                z = false;
                f4 = 0.8f;
            }
            c7639sQ.r(z);
            Float fValueOf = Float.valueOf(f4);
            C9126xy1 c9126xy1 = oe2.d;
            boolean zBooleanValue2 = ((Boolean) c9126xy1.getValue()).booleanValue();
            c7639sQ.b0(2139028452);
            if (zBooleanValue2) {
                f5 = 1.0f;
                z2 = false;
            } else {
                z2 = false;
                f5 = 0.8f;
            }
            c7639sQ.r(z2);
            Float fValueOf2 = Float.valueOf(f5);
            KE2 ke2F = oe2.f();
            c7639sQ.b0(1033023423);
            Boolean bool = Boolean.FALSE;
            Boolean bool2 = Boolean.TRUE;
            if (ke2F.b(bool, bool2)) {
                z3 = true;
                rf2H = Ea3.h(120, 0, AbstractC6207n40.b, 2);
                z4 = false;
            } else {
                z3 = true;
                rf2H = Ea3.h(1, 74, null, 4);
                z4 = false;
            }
            c7639sQ.r(z4);
            boolean z6 = z3;
            ME2 me2B = RE2.b(oe2, fValueOf, fValueOf2, rf2H, uf2, c7639sQ, 0);
            boolean zBooleanValue3 = ((Boolean) oe2.c()).booleanValue();
            c7639sQ.b0(-249413128);
            float f6 = zBooleanValue3 ? 1.0f : 0.0f;
            c7639sQ.r(false);
            Float fValueOf3 = Float.valueOf(f6);
            boolean zBooleanValue4 = ((Boolean) c9126xy1.getValue()).booleanValue();
            c7639sQ.b0(-249413128);
            float f7 = zBooleanValue4 ? 1.0f : 0.0f;
            c7639sQ.r(false);
            Float fValueOf4 = Float.valueOf(f7);
            KE2 ke2F2 = oe2.f();
            c7639sQ.b0(-1355418157);
            RF2 rf2H2 = ke2F2.b(bool, bool2) ? Ea3.h(30, 0, null, 6) : Ea3.h(75, 0, null, 6);
            c7639sQ.r(false);
            ME2 me2B2 = RE2.b(oe2, fValueOf3, fValueOf4, rf2H2, uf2, c7639sQ, 0);
            boolean zBooleanValue5 = ((Boolean) c7639sQ.l(AbstractC4099fB0.a)).booleanValue();
            C2527Yh1 c2527Yh1 = C2527Yh1.b;
            boolean zH = (((i2 & 112) == 32 || ((i2 & 64) != 0 && c7639sQ.i(c7195qk1))) ? z6 : false) | c7639sQ.h(zBooleanValue5) | c7639sQ.g(me2B) | c7639sQ.g(me2B2);
            if ((i2 & 896) != 256) {
                z6 = false;
            }
            boolean z7 = zH | z6;
            Object objQ3 = c7639sQ.Q();
            if (z7 || objQ3 == obj) {
                Object bs = new BS(zBooleanValue5, c7195qk1, interfaceC6123mk1, me2B, me2B2);
                c7639sQ.l0(bs);
                objQ3 = bs;
            }
            int i5 = i2 >> 9;
            int i6 = i2 >> 6;
            AbstractC0169Bp2.a(a.a(c2527Yh1, (InterfaceC0139Bi0) objQ3), e92, j, 0L, f2, f3, c6685or, ZF2.m(1573559053, c7639sQ, new U7(interfaceC3170bi1, x02, jn, 11)), c7639sQ, (i5 & 896) | (i5 & 112) | 12582912 | (57344 & i6) | (458752 & i6) | (i6 & 3670016), 8);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C5563kf1(interfaceC3170bi1, c7195qk1, interfaceC6123mk1, x02, e92, j, f2, f3, c6685or, jn, i);
        }
    }

    public static final void b(JN jn, InterfaceC0035Ai0 interfaceC0035Ai0, InterfaceC3170bi1 interfaceC3170bi1, InterfaceC0555Fi0 interfaceC0555Fi0, InterfaceC0555Fi0 interfaceC0555Fi1, boolean z, C4493gf1 c4493gf1, InterfaceC1967Sx1 interfaceC1967Sx1, C1703Qj1 c1703Qj1, C7639sQ c7639sQ, int i) {
        int i2;
        c7639sQ.d0(-1564716777);
        if ((i & 6) == 0) {
            i2 = (c7639sQ.i(jn) ? 4 : 2) | i;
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
            i2 |= c7639sQ.i(interfaceC0555Fi0) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= c7639sQ.i(interfaceC0555Fi1) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= c7639sQ.h(z) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i2 |= c7639sQ.g(c4493gf1) ? 1048576 : 524288;
        }
        if ((12582912 & i) == 0) {
            i2 |= c7639sQ.g(interfaceC1967Sx1) ? 8388608 : 4194304;
        }
        if ((100663296 & i) == 0) {
            i2 |= c7639sQ.g(c1703Qj1) ? 67108864 : 33554432;
        }
        if ((i2 & 38347923) == 38347922 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            InterfaceC3170bi1 interfaceC3170bi1L = androidx.compose.foundation.layout.a.l(d.o(d.d(androidx.compose.foundation.a.d(interfaceC3170bi1, c1703Qj1, AbstractC3649dW1.b(true, 0.0f, 0L, c7639sQ, 6, 6), z, null, null, interfaceC0035Ai0, 24), 1.0f), e, b, f, 8), interfaceC1967Sx1);
            C3118bX1 c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.a, C8289uq0.Y, c7639sQ, 48);
            int i3 = c7639sQ.P;
            AB1 ab1N = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1L);
            InterfaceC5228jQ.g.getClass();
            C4643hD0 c4643hD0 = C4962iQ.b;
            if (!(c7639sQ.a instanceof InterfaceC5041ii)) {
                AbstractC2904ai3.m();
                throw null;
            }
            c7639sQ.f0();
            if (c7639sQ.O) {
                c7639sQ.m(c4643hD0);
            } else {
                c7639sQ.o0();
            }
            Ve3.g(c7639sQ, C4962iQ.f, c3118bX1B);
            Ve3.g(c7639sQ, C4962iQ.e, ab1N);
            MP mp = C4962iQ.g;
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i3))) {
                AbstractC6494o8.n(i3, c7639sQ, i3, mp);
            }
            Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
            DA2.a(((C7334rG2) c7639sQ.l(AbstractC7602sG2.a)).m, ZF2.m(1065051884, c7639sQ, new C0694Gr(interfaceC0555Fi0, c4493gf1, z, interfaceC0555Fi1, jn, 3)), c7639sQ, 48);
            c7639sQ.r(true);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C1203Lo0(jn, interfaceC0035Ai0, interfaceC3170bi1, interfaceC0555Fi0, interfaceC0555Fi1, z, c4493gf1, interfaceC1967Sx1, c1703Qj1, i);
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0032  */
    /* JADX WARN: Code duplicated, block: B:4:0x0009  */
    public static final long c(C2765aC0 c2765aC0, C2765aC0 c2765aC1) {
        float fMin;
        int i = c2765aC1.a;
        float fMin2 = 1.0f;
        if (i < c2765aC0.c) {
            int i2 = c2765aC1.c;
            int i3 = c2765aC0.a;
            if (i2 <= i3) {
                fMin = 1.0f;
            } else if (i2 - i == 0) {
                fMin = 0.0f;
            } else {
                fMin = (((Math.min(c2765aC0.c, i2) + Math.max(i3, i)) / 2) - i) / (i2 - c2765aC1.a);
            }
        } else {
            fMin = 0.0f;
        }
        int i4 = c2765aC1.b;
        int i5 = c2765aC0.d;
        if (i4 < i5) {
            int i6 = c2765aC1.d;
            int i7 = c2765aC0.b;
            if (i6 > i7) {
                if (c2765aC1.b() == 0) {
                    fMin2 = 0.0f;
                } else {
                    fMin2 = (((Math.min(i5, i6) + Math.max(i7, i4)) / 2) - i4) / c2765aC1.b();
                }
            }
        } else {
            fMin2 = 0.0f;
        }
        return Ub3.a(fMin, fMin2);
    }
}
