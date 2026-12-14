package defpackage;

import androidx.compose.foundation.layout.a;
import androidx.security.crypto.MasterKey;

/* JADX INFO: renamed from: gH, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4390gH {
    public static final float a;
    public static final C2175Ux1 b;

    static {
        float f = 8;
        a = f;
        a.b(f, 0.0f, 2);
        b = a.b(f, 0.0f, 2);
        a.b(f, 0.0f, 2);
    }

    public static final void a(boolean z, InterfaceC0035Ai0 interfaceC0035Ai0, JN jn, InterfaceC3170bi1 interfaceC3170bi1, boolean z2, InterfaceC0555Fi0 interfaceC0555Fi0, InterfaceC0555Fi0 interfaceC0555Fi1, E92 e92, J22 j22, M22 m22, C6685or c6685or, C1703Qj1 c1703Qj1, C7639sQ c7639sQ, int i, int i2) {
        int i3;
        int i4;
        c7639sQ.d0(-1711985619);
        if ((i & 6) == 0) {
            i3 = (c7639sQ.h(z) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= c7639sQ.i(interfaceC0035Ai0) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= c7639sQ.i(jn) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= c7639sQ.g(interfaceC3170bi1) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= c7639sQ.h(z2) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i3 |= c7639sQ.i(interfaceC0555Fi0) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i3 |= c7639sQ.i(interfaceC0555Fi1) ? 1048576 : 524288;
        }
        if ((i & 12582912) == 0) {
            i3 |= c7639sQ.g(e92) ? 8388608 : 4194304;
        }
        if ((i & 100663296) == 0) {
            i3 |= c7639sQ.g(j22) ? 67108864 : 33554432;
        }
        if ((i & 805306368) == 0) {
            i3 |= c7639sQ.g(m22) ? 536870912 : 268435456;
        }
        if ((i2 & 6) == 0) {
            i4 = i2 | (c7639sQ.g(c6685or) ? 4 : 2);
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= c7639sQ.g(c1703Qj1) ? 32 : 16;
        }
        if ((306783379 & i3) == 306783378 && (i4 & 19) == 18 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            c7639sQ.X();
            if ((i & 1) != 0 && !c7639sQ.D()) {
                c7639sQ.V();
            }
            c7639sQ.s();
            int i5 = i3 << 3;
            int i6 = (i5 & 896) | (i3 & 14) | 12582912 | ((i3 >> 6) & 112) | ((i3 >> 3) & 7168);
            int i7 = i3 << 6;
            int i8 = i3 >> 24;
            b(z, interfaceC3170bi1, interfaceC0035Ai0, z2, jn, AbstractC7602sG2.a(AbstractC8499vd0.p, c7639sQ), interfaceC0555Fi0, interfaceC0555Fi1, e92, j22, m22, c6685or, AbstractC8231ud0.a, b, c1703Qj1, c7639sQ, (i5 & 3670016) | i6 | (i7 & 57344) | (234881024 & i7) | (1879048192 & i7), (i8 & 112) | (i8 & 14) | 27648 | ((i4 << 6) & 896) | ((i4 << 12) & 458752));
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C3587dH(z, interfaceC0035Ai0, jn, interfaceC3170bi1, z2, interfaceC0555Fi0, interfaceC0555Fi1, e92, j22, m22, c6685or, c1703Qj1, i, i2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v9, types: [boolean, int] */
    public static final void b(boolean z, InterfaceC3170bi1 interfaceC3170bi1, InterfaceC0035Ai0 interfaceC0035Ai0, boolean z2, JN jn, ZA2 za2, InterfaceC0555Fi0 interfaceC0555Fi0, InterfaceC0555Fi0 interfaceC0555Fi1, E92 e92, J22 j22, M22 m22, C6685or c6685or, float f, C2175Ux1 c2175Ux1, C1703Qj1 c1703Qj1, C7639sQ c7639sQ, int i, int i2) {
        int i3;
        int i4;
        C1703Qj1 c1703Qj2;
        long j;
        float f2;
        boolean z3;
        C9570zd c9570zd;
        ?? r7;
        c7639sQ.d0(402951308);
        if ((i & 6) == 0) {
            i3 = (c7639sQ.h(z) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= c7639sQ.g(interfaceC3170bi1) ? 32 : 16;
        }
        int i5 = i & 384;
        int i6 = MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE;
        if (i5 == 0) {
            i3 |= c7639sQ.i(interfaceC0035Ai0) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= c7639sQ.h(z2) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= c7639sQ.i(jn) ? 16384 : 8192;
        }
        if ((i & 196608) == 0) {
            i3 |= c7639sQ.g(za2) ? 131072 : 65536;
        }
        if ((i & 1572864) == 0) {
            i3 |= c7639sQ.i(interfaceC0555Fi0) ? 1048576 : 524288;
        }
        if ((i & 12582912) == 0) {
            i3 |= c7639sQ.i(null) ? 8388608 : 4194304;
        }
        if ((i & 100663296) == 0) {
            i3 |= c7639sQ.i(interfaceC0555Fi1) ? 67108864 : 33554432;
        }
        if ((i & 805306368) == 0) {
            i3 |= c7639sQ.g(e92) ? 536870912 : 268435456;
        }
        if ((i2 & 6) == 0) {
            i4 = i2 | (c7639sQ.g(j22) ? 4 : 2);
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= c7639sQ.g(m22) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            if (!c7639sQ.g(c6685or)) {
                i6 = 128;
            }
            i4 |= i6;
        }
        if ((i2 & 3072) == 0) {
            i4 |= c7639sQ.d(f) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i4 |= c7639sQ.g(c2175Ux1) ? 16384 : 8192;
        }
        if ((i2 & 196608) == 0) {
            i4 |= c7639sQ.g(c1703Qj1) ? 131072 : 65536;
        }
        if ((i3 & 306783379) == 306783378 && (i4 & 74899) == 74898 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            c7639sQ.b0(2072749057);
            Object obj = C6300nQ.a;
            if (c1703Qj1 == null) {
                Object objQ = c7639sQ.Q();
                if (objQ == obj) {
                    objQ = AbstractC1329Mu.a(c7639sQ);
                }
                c1703Qj2 = (C1703Qj1) objQ;
            } else {
                c1703Qj2 = c1703Qj1;
            }
            c7639sQ.r(false);
            InterfaceC3170bi1 interfaceC3170bi1B = AbstractC5673l42.b(interfaceC3170bi1, false, DG.T);
            if (z2) {
                j = !z ? j22.a : j22.i;
            } else {
                j = z ? j22.j : j22.e;
            }
            long j2 = j;
            c7639sQ.b0(2072762384);
            if (m22 == null) {
                i3 = i3;
                c1703Qj2 = c1703Qj2;
                c9570zd = null;
                r7 = 0;
            } else {
                int i7 = ((i3 >> 9) & 14) | ((i4 << 3) & 896);
                Object objQ2 = c7639sQ.Q();
                if (objQ2 == obj) {
                    objQ2 = AbstractC3708dj.h(c7639sQ);
                }
                C2628Zg2 c2628Zg2 = (C2628Zg2) objQ2;
                Object objQ3 = c7639sQ.Q();
                if (objQ3 == obj) {
                    objQ3 = T03.h(null, H53.Y);
                    c7639sQ.l0(objQ3);
                }
                InterfaceC6123mk1 interfaceC6123mk1 = (InterfaceC6123mk1) objQ3;
                boolean zG = c7639sQ.g(c1703Qj2);
                Object objQ4 = c7639sQ.Q();
                if (zG || objQ4 == obj) {
                    objQ4 = new K22(c1703Qj2, c2628Zg2, null);
                    c7639sQ.l0(objQ4);
                }
                A03.e(c7639sQ, (InterfaceC0555Fi0) objQ4, c1703Qj2);
                InterfaceC5173jC0 interfaceC5173jC0 = (InterfaceC5173jC0) AbstractC6552oM.S(c2628Zg2);
                if (!z2) {
                    f2 = m22.f;
                } else if (interfaceC5173jC0 instanceof BK1) {
                    f2 = m22.b;
                } else if (interfaceC5173jC0 instanceof C7493rs0) {
                    f2 = m22.d;
                } else if (interfaceC5173jC0 instanceof C7170qf0) {
                    f2 = m22.c;
                } else {
                    f2 = interfaceC5173jC0 instanceof J20 ? m22.e : m22.a;
                }
                float f3 = f2;
                Object objQ5 = c7639sQ.Q();
                if (objQ5 == obj) {
                    objQ5 = new C2505Yc(new K10(f3), VJ2.c, null, 12);
                    c7639sQ.l0(objQ5);
                }
                C2505Yc c2505Yc = (C2505Yc) objQ5;
                K10 k10 = new K10(f3);
                boolean zI = c7639sQ.i(c2505Yc) | c7639sQ.d(f3) | ((((i7 & 14) ^ 6) > 4 && c7639sQ.h(z2)) || (i7 & 6) == 4) | c7639sQ.i(interfaceC5173jC0);
                Object objQ6 = c7639sQ.Q();
                if (zI || objQ6 == obj) {
                    i3 = i3;
                    z3 = false;
                    L22 l22 = new L22(c2505Yc, f3, z2, interfaceC5173jC0, interfaceC6123mk1, null);
                    c7639sQ.l0(l22);
                    objQ6 = l22;
                } else {
                    z3 = false;
                }
                A03.e(c7639sQ, (InterfaceC0555Fi0) objQ6, k10);
                c9570zd = c2505Yc.c;
                r7 = z3;
            }
            c7639sQ.r(r7);
            int i8 = i3;
            AbstractC0169Bp2.b(z, interfaceC0035Ai0, interfaceC3170bi1B, z2, e92, j2, c9570zd != null ? ((K10) c9570zd.P.getValue()).O : (float) r7, c6685or, c1703Qj2, ZF2.m(-577614814, c7639sQ, new C3854eH(j22, z2, z, jn, za2, interfaceC0555Fi0, interfaceC0555Fi1, f, c2175Ux1)), c7639sQ, (i8 & 14) | ((i8 >> 3) & 112) | (i8 & 7168) | ((i8 >> 15) & 57344) | ((i4 << 21) & 1879048192), 192);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C4122fH(z, interfaceC3170bi1, interfaceC0035Ai0, z2, jn, za2, interfaceC0555Fi0, interfaceC0555Fi1, e92, j22, m22, c6685or, f, c2175Ux1, c1703Qj1, i, i2);
        }
    }

    public static final void c(JN jn, ZA2 za2, long j, InterfaceC0555Fi0 interfaceC0555Fi0, InterfaceC0555Fi0 interfaceC0555Fi1, long j2, long j3, float f, C2175Ux1 c2175Ux1, C7639sQ c7639sQ, int i) {
        int i2;
        c7639sQ.d0(-782878228);
        if ((i & 6) == 0) {
            i2 = (c7639sQ.i(jn) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= c7639sQ.g(za2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= c7639sQ.f(j) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= c7639sQ.i(interfaceC0555Fi0) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= c7639sQ.i(null) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= c7639sQ.i(interfaceC0555Fi1) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i2 |= c7639sQ.f(j2) ? 1048576 : 524288;
        }
        if ((12582912 & i) == 0) {
            i2 |= c7639sQ.f(j3) ? 8388608 : 4194304;
        }
        if ((100663296 & i) == 0) {
            i2 |= c7639sQ.d(f) ? 67108864 : 33554432;
        }
        if ((805306368 & i) == 0) {
            i2 |= c7639sQ.g(c2175Ux1) ? 536870912 : 268435456;
        }
        if ((i2 & 306783379) == 306783378 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            AbstractC4242fi3.b(new JM1[]{AbstractC6494o8.e(j, RS.a), DA2.a.a(za2)}, ZF2.m(1748799148, c7639sQ, new C3052bH(f, c2175Ux1, interfaceC0555Fi0, interfaceC0555Fi1, j2, jn, j3)), c7639sQ, 56);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C3319cH(jn, za2, j, interfaceC0555Fi0, interfaceC0555Fi1, j2, j3, f, c2175Ux1, i);
        }
    }
}
