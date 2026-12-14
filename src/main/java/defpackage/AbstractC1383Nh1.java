package defpackage;

import androidx.compose.foundation.layout.b;
import androidx.compose.foundation.layout.d;
import androidx.compose.ui.input.nestedscroll.a;
import androidx.security.crypto.MasterKey;
import com.getmaya.android.R;

/* JADX INFO: renamed from: Nh1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1383Nh1 {
    public static final float a = 48;
    public static final float b = 24;
    public static final long c = Ub3.a(0.5f, 0.0f);

    public static final void a(InterfaceC0035Ai0 interfaceC0035Ai0, InterfaceC3170bi1 interfaceC3170bi1, C6343na2 c6343na2, float f, E92 e92, long j, long j2, float f2, long j3, InterfaceC0555Fi0 interfaceC0555Fi0, InterfaceC0555Fi0 interfaceC0555Fi1, C1487Oh1 c1487Oh1, JN jn, C7639sQ c7639sQ, int i, int i2, int i3) {
        int i4;
        long jB;
        InterfaceC0555Fi0 interfaceC0555Fi2;
        C6343na2 c6343na2F;
        float f3;
        InterfaceC3170bi1 interfaceC3170bi2;
        E92 e93;
        int i5;
        long j4;
        InterfaceC0555Fi0 interfaceC0555Fi3;
        InterfaceC0555Fi0 interfaceC0555Fi4;
        long j5;
        C1487Oh1 c1487Oh2;
        float f4;
        C6343na2 c6343na3;
        int i6;
        C6343na2 c6343na4;
        InterfaceC3170bi1 interfaceC3170bi3;
        float f5;
        E92 e94;
        float f6;
        long j6;
        InterfaceC0555Fi0 interfaceC0555Fi5;
        InterfaceC0555Fi0 interfaceC0555Fi6;
        C1487Oh1 c1487Oh3;
        boolean z = true;
        c7639sQ.d0(2132719801);
        if ((i & 6) == 0) {
            i4 = (c7639sQ.i(interfaceC0035Ai0) ? 4 : 2) | i;
        } else {
            i4 = i;
        }
        int i7 = i4 | 48;
        if ((i & 384) == 0) {
            i7 |= ((i3 & 4) == 0 && c7639sQ.g(c6343na2)) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        int i8 = i7 | 3072;
        if ((i & 24576) == 0) {
            i8 = i7 | 11264;
        }
        if ((196608 & i) == 0) {
            i8 |= c7639sQ.f(j) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            jB = j2;
            i8 |= ((i3 & 64) == 0 && c7639sQ.f(jB)) ? 1048576 : 524288;
        } else {
            jB = j2;
        }
        int i9 = 12582912 | i8;
        if ((i & 100663296) == 0) {
            i9 = 46137344 | i8;
        }
        int i10 = i3 & 512;
        if (i10 != 0) {
            i9 |= 805306368;
            interfaceC0555Fi2 = interfaceC0555Fi0;
        } else {
            interfaceC0555Fi2 = interfaceC0555Fi0;
            if ((i & 805306368) == 0) {
                i9 |= c7639sQ.i(interfaceC0555Fi2) ? 536870912 : 268435456;
            }
        }
        int i11 = ((i2 & 6) == 0 ? i2 | 2 : i2) | 48;
        if ((i2 & 384) == 0) {
            i11 |= c7639sQ.i(jn) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        int i12 = i11;
        if ((i9 & 306783379) == 306783378 && (i12 & 147) == 146 && c7639sQ.F()) {
            c7639sQ.V();
            interfaceC3170bi3 = interfaceC3170bi1;
            c6343na4 = c6343na2;
            f5 = f;
            e94 = e92;
            f6 = f2;
            j6 = j3;
            interfaceC0555Fi6 = interfaceC0555Fi1;
            c1487Oh3 = c1487Oh1;
            interfaceC0555Fi5 = interfaceC0555Fi2;
        } else {
            c7639sQ.X();
            if ((i & 1) == 0 || c7639sQ.D()) {
                C2527Yh1 c2527Yh1 = C2527Yh1.b;
                if ((i3 & 4) != 0) {
                    c6343na2F = f(0, 3, c7639sQ, false);
                    i9 &= -897;
                } else {
                    c6343na2F = c6343na2;
                }
                f3 = C8024tr.b;
                C8024tr c8024tr = C8024tr.a;
                float f7 = AbstractC5271ja2.a;
                E92 e92A = I92.a(2, c7639sQ);
                int i13 = i9 & (-57345);
                if ((i3 & 64) != 0) {
                    jB = BM.b(j, c7639sQ);
                    i13 = i9 & (-3727361);
                }
                C6343na2 c6343na5 = c6343na2F;
                float f8 = 0;
                long jB2 = C8427vM.b(0.32f, BM.d(30, c7639sQ));
                int i14 = i13 & (-234881025);
                if (i10 != 0) {
                    interfaceC0555Fi2 = WO.a;
                }
                interfaceC3170bi2 = c2527Yh1;
                e93 = e92A;
                i5 = i12 & (-15);
                j4 = jB2;
                interfaceC0555Fi3 = interfaceC0555Fi2;
                interfaceC0555Fi4 = C7884tK0.S;
                j5 = jB;
                c1487Oh2 = AbstractC2735a53.a;
                f4 = f8;
                c6343na3 = c6343na5;
                i6 = i14;
            } else {
                c7639sQ.V();
                if ((i3 & 4) != 0) {
                    i9 &= -897;
                }
                int i15 = i9 & (-57345);
                if ((i3 & 64) != 0) {
                    i15 = i9 & (-3727361);
                }
                interfaceC3170bi2 = interfaceC3170bi1;
                f3 = f;
                e93 = e92;
                f4 = f2;
                j4 = j3;
                interfaceC0555Fi4 = interfaceC0555Fi1;
                c1487Oh2 = c1487Oh1;
                i5 = i12 & (-15);
                i6 = i15 & (-234881025);
                interfaceC0555Fi3 = interfaceC0555Fi2;
                j5 = jB;
                c6343na3 = c6343na2;
            }
            c7639sQ.s();
            Object objQ = c7639sQ.Q();
            Object obj = C6300nQ.a;
            if (objQ == obj) {
                objQ = AbstractC7055qD2.j(A03.k(c7639sQ), c7639sQ);
            }
            Object obj2 = ((DQ) objQ).O;
            int i16 = (i6 & 896) ^ 384;
            int i17 = i6 & 14;
            boolean zI = ((i16 > 256 && c7639sQ.g(c6343na3)) || (i6 & 384) == 256) | c7639sQ.i(obj2) | (i17 == 4);
            Object objQ2 = c7639sQ.Q();
            if (zI || objQ2 == obj) {
                objQ2 = new TW0(c6343na3, (C3639dU) obj2, interfaceC0035Ai0, 7);
                c7639sQ.l0(objQ2);
            }
            InterfaceC0035Ai0 interfaceC0035Ai1 = (InterfaceC0035Ai0) objQ2;
            boolean zI2 = c7639sQ.i(obj2) | ((i16 > 256 && c7639sQ.g(c6343na3)) || (i6 & 384) == 256) | (i17 == 4);
            Object objQ3 = c7639sQ.Q();
            if (zI2 || objQ3 == obj) {
                objQ3 = new C7081qK0((C3639dU) obj2, c6343na3, interfaceC0035Ai0, 10);
                c7639sQ.l0(objQ3);
            }
            InterfaceC0139Bi0 interfaceC0139Bi0 = (InterfaceC0139Bi0) objQ3;
            Object objQ4 = c7639sQ.Q();
            if (objQ4 == obj) {
                objQ4 = PU0.a(0.0f);
                c7639sQ.l0(objQ4);
            }
            C2505Yc c2505Yc = (C2505Yc) objQ4;
            boolean zI3 = ((i16 > 256 && c7639sQ.g(c6343na3)) || (i6 & 384) == 256) | c7639sQ.i(obj2) | c7639sQ.i(c2505Yc) | (i17 == 4);
            Object objQ5 = c7639sQ.Q();
            if (zI3 || objQ5 == obj) {
                objQ5 = new C8637w8(29, c6343na3, (C3639dU) obj2, c2505Yc, interfaceC0035Ai0, false);
                c7639sQ.l0(objQ5);
            }
            int i18 = i6;
            C6343na2 c6343na6 = c6343na3;
            S53.a((InterfaceC0035Ai0) objQ5, c1487Oh2, c2505Yc, ZF2.m(-314673510, c7639sQ, new C0032Ah1(j4, interfaceC0035Ai1, c6343na3, c2505Yc, (C3639dU) obj2, interfaceC0139Bi0, interfaceC3170bi2, f3, e93, j, j5, f4, interfaceC0555Fi3, interfaceC0555Fi4, jn)), c7639sQ, (i5 & 112) | 3584);
            if (c6343na6.c.f().a.containsKey(EnumC6611oa2.P)) {
                if ((i16 <= 256 || !c7639sQ.g(c6343na6)) && (i18 & 384) != 256) {
                    z = false;
                }
                Object objQ6 = c7639sQ.Q();
                if (z || objQ6 == obj) {
                    objQ6 = new C0136Bh1(c6343na6, null);
                    c7639sQ.l0(objQ6);
                }
                A03.e(c7639sQ, (InterfaceC0555Fi0) objQ6, c6343na6);
            }
            c6343na4 = c6343na6;
            interfaceC3170bi3 = interfaceC3170bi2;
            f5 = f3;
            e94 = e93;
            jB = j5;
            f6 = f4;
            j6 = j4;
            interfaceC0555Fi5 = interfaceC0555Fi3;
            interfaceC0555Fi6 = interfaceC0555Fi4;
            c1487Oh3 = c1487Oh2;
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C0240Ch1(interfaceC0035Ai0, interfaceC3170bi3, c6343na4, f5, e94, j, jB, f6, j6, interfaceC0555Fi5, interfaceC0555Fi6, c1487Oh3, jn, i, i2, i3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:189:0x0291  */
    public static final void b(C2505Yc c2505Yc, C3639dU c3639dU, InterfaceC0035Ai0 interfaceC0035Ai0, InterfaceC0139Bi0 interfaceC0139Bi0, InterfaceC3170bi1 interfaceC3170bi1, C6343na2 c6343na2, float f, E92 e92, long j, long j2, float f2, InterfaceC0555Fi0 interfaceC0555Fi0, InterfaceC0555Fi0 interfaceC0555Fi1, JN jn, C7639sQ c7639sQ, int i, int i2) {
        int i3;
        int i4;
        Object obj;
        boolean z;
        Object objQ;
        b bVar = b.a;
        c7639sQ.d0(-1676960531);
        if ((i & 6) == 0) {
            i3 = (c7639sQ.g(bVar) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= (i & 64) == 0 ? c7639sQ.g(c2505Yc) : c7639sQ.i(c2505Yc) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= c7639sQ.i(c3639dU) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= c7639sQ.i(interfaceC0035Ai0) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= c7639sQ.i(interfaceC0139Bi0) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i3 |= c7639sQ.g(interfaceC3170bi1) ? 131072 : 65536;
        }
        if ((i & 1572864) == 0) {
            i3 |= c7639sQ.g(c6343na2) ? 1048576 : 524288;
        }
        if ((i & 12582912) == 0) {
            i3 |= c7639sQ.d(f) ? 8388608 : 4194304;
        }
        if ((i & 100663296) == 0) {
            i3 |= c7639sQ.g(e92) ? 67108864 : 33554432;
        }
        if ((i & 805306368) == 0) {
            i3 |= c7639sQ.f(j) ? 536870912 : 268435456;
        }
        int i5 = i3;
        if ((i2 & 6) == 0) {
            i4 = i2 | (c7639sQ.f(j2) ? 4 : 2);
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= c7639sQ.d(f2) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= c7639sQ.i(interfaceC0555Fi0) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i4 |= c7639sQ.i(interfaceC0555Fi1) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i4 |= c7639sQ.i(jn) ? 16384 : 8192;
        }
        int i6 = i4;
        if ((i5 & 306783379) == 306783378 && (i6 & 9363) == 9362 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            c7639sQ.X();
            if ((i & 1) != 0 && !c7639sQ.D()) {
                c7639sQ.V();
            }
            c7639sQ.s();
            String strE = AbstractC6756p63.e(R.string.m3c_bottom_sheet_pane_title, c7639sQ);
            InterfaceC3170bi1 interfaceC3170bi1D = d.d(d.q(bVar.b(interfaceC3170bi1, C8289uq0.P), f), 1.0f);
            int i7 = (i5 & 3670016) ^ 1572864;
            boolean z2 = (i7 > 1048576 && c7639sQ.g(c6343na2)) || (i5 & 1572864) == 1048576;
            Object objQ2 = c7639sQ.Q();
            Object obj2 = C6300nQ.a;
            if (z2 || objQ2 == obj2) {
                float f3 = AbstractC6075ma2.a;
                objQ2 = new C5539ka2(c6343na2, interfaceC0139Bi0);
                c7639sQ.l0(objQ2);
            }
            InterfaceC3170bi1 interfaceC3170bi1A = a.a(interfaceC3170bi1D, (InterfaceC1611Pm1) objQ2, null);
            C9274yW2 c9274yW2 = c6343na2.c;
            EnumC1855Rv1 enumC1855Rv1 = EnumC1855Rv1.O;
            boolean z3 = (i7 > 1048576 && c7639sQ.g(c6343na2)) || (i5 & 1572864) == 1048576;
            Object objQ3 = c7639sQ.Q();
            if (z3 || objQ3 == obj2) {
                objQ3 = new K(c6343na2, 23);
                c7639sQ.l0(objQ3);
            }
            InterfaceC3170bi1 interfaceC3170bi1C = androidx.compose.material3.internal.a.c(interfaceC3170bi1A, c9274yW2, (InterfaceC0555Fi0) objQ3);
            AW2 aw2 = (AW2) c6343na2.c.f;
            boolean zC = c6343na2.c();
            boolean z4 = ((C9126xy1) c6343na2.c.l).getValue() != null;
            boolean z5 = (i5 & 57344) == 16384;
            Object objQ4 = c7639sQ.Q();
            if (z5 || objQ4 == obj2) {
                objQ4 = new C0656Gh1(interfaceC0139Bi0, null);
                c7639sQ.l0(objQ4);
            }
            InterfaceC3170bi1 interfaceC3170bi1A2 = O20.a(interfaceC3170bi1C, aw2, enumC1855Rv1, zC, null, z4, (InterfaceC0659Gi0) objQ4, false, 168);
            boolean zG = c7639sQ.g(strE);
            Object objQ5 = c7639sQ.Q();
            if (zG || objQ5 == obj2) {
                objQ5 = new BY0(strE, 8);
                c7639sQ.l0(objQ5);
            }
            boolean z6 = false;
            InterfaceC3170bi1 interfaceC3170bi1B = AbstractC5673l42.b(interfaceC3170bi1A2, false, (InterfaceC0139Bi0) objQ5);
            boolean z7 = (i7 > 1048576 && c7639sQ.g(c6343na2)) || (i5 & 1572864) == 1048576;
            if ((i5 & 112) != 32) {
                obj = c2505Yc;
                if ((i5 & 64) != 0 && c7639sQ.i(obj)) {
                }
                z = z7 | z6;
                objQ = c7639sQ.Q();
                if (z || objQ == obj2) {
                    objQ = new C1562Pa0(24, c6343na2, obj);
                    c7639sQ.l0(objQ);
                }
                int i8 = i5 >> 21;
                int i9 = i6 << 9;
                AbstractC0169Bp2.a(androidx.compose.ui.graphics.a.a(interfaceC3170bi1B, (InterfaceC0139Bi0) objQ), e92, j, j2, f2, 0.0f, null, ZF2.m(-692668920, c7639sQ, new C7599sG(interfaceC0555Fi1, c2505Yc, interfaceC0555Fi0, c6343na2, interfaceC0035Ai0, c3639dU, jn)), c7639sQ, (i8 & 896) | (i8 & 112) | 12582912 | (i9 & 7168) | (i9 & 57344), 96);
            } else {
                obj = c2505Yc;
            }
            z6 = true;
            z = z7 | z6;
            objQ = c7639sQ.Q();
            if (z) {
                objQ = new C1562Pa0(24, c6343na2, obj);
                c7639sQ.l0(objQ);
            } else {
                objQ = new C1562Pa0(24, c6343na2, obj);
                c7639sQ.l0(objQ);
            }
            int i10 = i5 >> 21;
            int i11 = i6 << 9;
            AbstractC0169Bp2.a(androidx.compose.ui.graphics.a.a(interfaceC3170bi1B, (InterfaceC0139Bi0) objQ), e92, j, j2, f2, 0.0f, null, ZF2.m(-692668920, c7639sQ, new C7599sG(interfaceC0555Fi1, c2505Yc, interfaceC0555Fi0, c6343na2, interfaceC0035Ai0, c3639dU, jn)), c7639sQ, (i10 & 896) | (i10 & 112) | 12582912 | (i11 & 7168) | (i11 & 57344), 96);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C0968Jh1(c2505Yc, c3639dU, interfaceC0035Ai0, interfaceC0139Bi0, interfaceC3170bi1, c6343na2, f, e92, j, j2, f2, interfaceC0555Fi0, interfaceC0555Fi1, jn, i, i2);
        }
    }

    public static final void c(long j, InterfaceC0035Ai0 interfaceC0035Ai0, boolean z, C7639sQ c7639sQ, int i) {
        int i2;
        boolean z2;
        c7639sQ.d0(951870469);
        if ((i & 6) == 0) {
            i2 = (c7639sQ.f(j) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= c7639sQ.i(interfaceC0035Ai0) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= c7639sQ.h(z) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        int i3 = i2;
        if ((i3 & 147) == 146 && c7639sQ.F()) {
            c7639sQ.V();
        } else if (j != 16) {
            InterfaceC2232Vl2 interfaceC2232Vl2B = AbstractC3143bd.b(z ? 1.0f : 0.0f, new RF2(0, (InterfaceC5939m40) null, 7), null, null, c7639sQ, 48, 28);
            String strE = AbstractC6756p63.e(R.string.close_sheet, c7639sQ);
            c7639sQ.b0(-1785653838);
            Object obj = C6300nQ.a;
            InterfaceC3170bi1 interfaceC3170bi1B = C2527Yh1.b;
            if (z) {
                int i4 = i3 & 112;
                boolean z3 = i4 == 32;
                Object objQ = c7639sQ.Q();
                if (z3 || objQ == obj) {
                    objQ = new C1176Lh1(interfaceC0035Ai0, null);
                    c7639sQ.l0(objQ);
                }
                InterfaceC3170bi1 interfaceC3170bi1A = AbstractC2456Xp2.a(interfaceC3170bi1B, interfaceC0035Ai0, (InterfaceC0555Fi0) objQ);
                boolean zG = c7639sQ.g(strE) | (i4 == 32);
                Object objQ2 = c7639sQ.Q();
                if (zG || objQ2 == obj) {
                    objQ2 = new C1279Mh1(0, interfaceC0035Ai0, strE);
                    c7639sQ.l0(objQ2);
                }
                z2 = true;
                interfaceC3170bi1B = AbstractC5673l42.b(interfaceC3170bi1A, true, (InterfaceC0139Bi0) objQ2);
            } else {
                z2 = true;
            }
            c7639sQ.r(false);
            InterfaceC3170bi1 interfaceC3170bi1K = d.c.k(interfaceC3170bi1B);
            boolean zG2 = c7639sQ.g(interfaceC2232Vl2B) | ((i3 & 14) == 4 ? z2 : false);
            Object objQ3 = c7639sQ.Q();
            if (zG2 || objQ3 == obj) {
                objQ3 = new C1072Kh1(j, interfaceC2232Vl2B, 0);
                c7639sQ.l0(objQ3);
            }
            AbstractC6106mg3.a(interfaceC3170bi1K, (InterfaceC0139Bi0) objQ3, c7639sQ, 0);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C2566Yr0(j, interfaceC0035Ai0, z, i);
        }
    }

    public static final float d(QU1 qu1, float f) {
        float fD = C2088Ub2.d(qu1.f0);
        if (Float.isNaN(fD) || fD == 0.0f) {
            return 1.0f;
        }
        return 1.0f - (ZF2.j(0.0f, Math.min(qu1.a() * a, fD), f) / fD);
    }

    public static final float e(QU1 qu1, float f) {
        float fB = C2088Ub2.b(qu1.f0);
        if (Float.isNaN(fB) || fB == 0.0f) {
            return 1.0f;
        }
        return 1.0f - (ZF2.j(0.0f, Math.min(qu1.a() * b, fB), f) / fB);
    }

    public static final C6343na2 f(int i, int i2, C7639sQ c7639sQ, boolean z) {
        EnumC6611oa2 enumC6611oa2 = EnumC6611oa2.O;
        boolean z2 = true;
        if ((i2 & 1) != 0) {
            z = false;
        }
        C1371Ne1 c1371Ne1 = C1371Ne1.X;
        int i3 = (i & 14) | 384;
        float f = AbstractC6075ma2.a;
        GY gy = (GY) c7639sQ.l(CQ.f);
        Object[] objArr = {Boolean.valueOf(z), c1371Ne1, Boolean.FALSE};
        C3924eY1 c3924eY1 = C3924eY1.p0;
        DU du = new DU(z, gy, c1371Ne1, false);
        YJ1 yj1 = AbstractC3389cY1.a;
        YJ1 yj2 = new YJ1(16, c3924eY1, du);
        if ((((i3 & 14) ^ 6) <= 4 || !c7639sQ.h(z)) && (i3 & 6) != 4) {
            z2 = false;
        }
        boolean zG = c7639sQ.g(gy) | z2 | c7639sQ.g(c1371Ne1) | c7639sQ.h(false);
        Object objQ = c7639sQ.Q();
        if (zG || objQ == C6300nQ.a) {
            objQ = new C5807la2(z, gy, enumC6611oa2, (InterfaceC0139Bi0) c1371Ne1, false);
            c7639sQ.l0(objQ);
        }
        return (C6343na2) AbstractC6374ng3.d(objArr, yj2, (InterfaceC0035Ai0) objQ, c7639sQ, 0, 4);
    }
}
