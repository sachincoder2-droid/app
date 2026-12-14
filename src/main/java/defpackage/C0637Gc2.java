package defpackage;

import androidx.compose.foundation.a;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.foundation.layout.d;
import androidx.security.crypto.MasterKey;

/* JADX INFO: renamed from: Gc2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0637Gc2 {
    public static final C0637Gc2 a = new C0637Gc2();
    public static final float b;
    public static final float c;
    public static final C1461Ob d;

    static {
        float f = AbstractC1676Qc2.e;
        b = f;
        c = f;
        d = AbstractC7148qa3.a();
    }

    public static C0117Bc2 c(long j, long j2, long j3, long j4, long j5, C7639sQ c7639sQ, int i) {
        long j6 = (i & 4) != 0 ? C8427vM.h : j3;
        long j7 = (i & 8) != 0 ? C8427vM.h : j4;
        long j8 = (i & 16) != 0 ? C8427vM.h : j5;
        long j9 = C8427vM.h;
        C0117Bc2 c0117Bc2E = e((AM) c7639sQ.l(BM.a));
        long j10 = j != 16 ? j : c0117Bc2E.a;
        long j11 = j2 != 16 ? j2 : c0117Bc2E.b;
        if (j6 == 16) {
            j6 = c0117Bc2E.c;
        }
        long j12 = j6;
        if (j7 == 16) {
            j7 = c0117Bc2E.d;
        }
        long j13 = j7;
        if (j8 == 16) {
            j8 = c0117Bc2E.e;
        }
        long j14 = j8;
        long j15 = j9 != 16 ? j9 : c0117Bc2E.f;
        long j16 = j9 != 16 ? j9 : c0117Bc2E.g;
        long j17 = j9 != 16 ? j9 : c0117Bc2E.h;
        long j18 = j9 != 16 ? j9 : c0117Bc2E.i;
        if (j9 == 16) {
            j9 = c0117Bc2E.j;
        }
        return new C0117Bc2(j10, j11, j12, j13, j14, j15, j16, j17, j18, j9);
    }

    public static void d(InterfaceC2990b30 interfaceC2990b30, long j, long j2, long j3, float f, float f2) {
        long jA = AbstractC6923pj1.a(f, f);
        long jA2 = AbstractC6923pj1.a(f2, f2);
        C6298nP1 c6298nP1B = Mf3.b(R73.a(C1935Sp1.e(j), 0.0f), AbstractC4986iW.a(C2088Ub2.d(j2), C2088Ub2.b(j2)));
        PW1 pw1 = new PW1(c6298nP1B.a, c6298nP1B.b, c6298nP1B.c, c6298nP1B.d, jA, jA2, jA2, jA);
        C1461Ob c1461Ob = d;
        InterfaceC0620Fy1.c(c1461Ob, pw1);
        InterfaceC2990b30.Q(interfaceC2990b30, c1461Ob, j3, null, 60);
        c1461Ob.a.rewind();
    }

    public static C0117Bc2 e(AM am) {
        C0117Bc2 c0117Bc2 = am.U;
        if (c0117Bc2 != null) {
            return c0117Bc2;
        }
        float f = AbstractC1676Qc2.a;
        C0117Bc2 c0117Bc3 = new C0117Bc2(BM.c(am, 26), BM.c(am, 26), BM.c(am, 32), BM.c(am, 32), BM.c(am, 26), Qh3.g(C8427vM.b(0.38f, BM.c(am, 18)), am.p), C8427vM.b(0.38f, BM.c(am, 18)), C8427vM.b(0.12f, BM.c(am, 18)), C8427vM.b(0.12f, BM.c(am, 18)), C8427vM.b(0.38f, BM.c(am, 18)));
        am.U = c0117Bc3;
        return c0117Bc3;
    }

    public final void a(C1703Qj1 c1703Qj1, InterfaceC3170bi1 interfaceC3170bi1, C0117Bc2 c0117Bc2, boolean z, long j, C7639sQ c7639sQ, int i) {
        int i2;
        InterfaceC3170bi1 interfaceC3170bi2;
        long j2;
        long jFloatToRawIntBits;
        InterfaceC3170bi1 interfaceC3170bi3;
        long j3;
        c7639sQ.d0(-290277409);
        if ((i & 6) == 0) {
            i2 = (c7639sQ.g(c1703Qj1) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        int i3 = i2 | 48;
        if ((i & 384) == 0) {
            i3 |= c7639sQ.g(c0117Bc2) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= c7639sQ.h(z) ? 2048 : 1024;
        }
        int i4 = i3 | 24576;
        if ((196608 & i) == 0) {
            i4 |= c7639sQ.g(this) ? 131072 : 65536;
        }
        if ((74899 & i4) == 74898 && c7639sQ.F()) {
            c7639sQ.V();
            interfaceC3170bi3 = interfaceC3170bi1;
            j3 = j;
        } else {
            c7639sQ.X();
            if ((i & 1) == 0 || c7639sQ.D()) {
                interfaceC3170bi2 = C2527Yh1.b;
                j2 = AbstractC1364Nc2.c;
            } else {
                c7639sQ.V();
                interfaceC3170bi2 = interfaceC3170bi1;
                j2 = j;
            }
            c7639sQ.s();
            Object objQ = c7639sQ.Q();
            C6536oI c6536oI = C6300nQ.a;
            if (objQ == c6536oI) {
                objQ = AbstractC3708dj.h(c7639sQ);
            }
            C2628Zg2 c2628Zg2 = (C2628Zg2) objQ;
            boolean z2 = (i4 & 14) == 4;
            Object objQ2 = c7639sQ.Q();
            if (z2 || objQ2 == c6536oI) {
                objQ2 = new C0325Dc2(c1703Qj1, c2628Zg2, null);
                c7639sQ.l0(objQ2);
            }
            A03.e(c7639sQ, (InterfaceC0555Fi0) objQ2, c1703Qj1);
            if (true ^ c2628Zg2.isEmpty()) {
                jFloatToRawIntBits = (((long) Float.floatToRawIntBits(N10.b(j2) / 2)) << 32) | (((long) Float.floatToRawIntBits(N10.a(j2))) & 4294967295L);
            } else {
                jFloatToRawIntBits = j2;
            }
            FillElement fillElement = d.a;
            InterfaceC3170bi1 interfaceC3170bi1G = a.g(d.m(interfaceC3170bi2, N10.b(jFloatToRawIntBits), N10.a(jFloatToRawIntBits)), c1703Qj1);
            long j4 = z ? c0117Bc2.a : c0117Bc2.f;
            float f = AbstractC1676Qc2.a;
            AbstractC4857i13.a(c7639sQ, a.b(interfaceC3170bi1G, j4, I92.a(5, c7639sQ)));
            interfaceC3170bi3 = interfaceC3170bi2;
            j3 = j2;
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C6667om1(this, c1703Qj1, interfaceC3170bi3, c0117Bc2, z, j3, i);
        }
    }

    public final void b(C1572Pc2 c1572Pc2, InterfaceC3170bi1 interfaceC3170bi1, boolean z, C0117Bc2 c0117Bc2, InterfaceC0555Fi0 interfaceC0555Fi0, InterfaceC0659Gi0 interfaceC0659Gi0, float f, float f2, C7639sQ c7639sQ, int i) {
        int i2;
        int i3;
        InterfaceC3170bi1 interfaceC3170bi2;
        InterfaceC0659Gi0 interfaceC0659Gi1;
        float f3;
        float f4;
        InterfaceC0555Fi0 interfaceC0555Fi1;
        InterfaceC0555Fi0 interfaceC0555Fi2;
        InterfaceC3170bi1 interfaceC3170bi3;
        C7639sQ c7639sQ2;
        InterfaceC0659Gi0 interfaceC0659Gi2;
        float f5;
        float f6;
        InterfaceC3170bi1 interfaceC3170bi4;
        InterfaceC0555Fi0 interfaceC0555Fi3;
        c7639sQ.d0(49984771);
        if ((i & 6) == 0) {
            i2 = (c7639sQ.i(c1572Pc2) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        int i4 = i2 | 48;
        if ((i & 384) == 0) {
            i4 |= c7639sQ.h(z) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i4 |= c7639sQ.g(c0117Bc2) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i4 |= 8192;
        }
        int i5 = i4 | 14352384;
        if ((100663296 & i) == 0) {
            i5 |= c7639sQ.g(this) ? 67108864 : 33554432;
        }
        if ((38347923 & i5) == 38347922 && c7639sQ.F()) {
            c7639sQ.V();
            interfaceC3170bi4 = interfaceC3170bi1;
            interfaceC0555Fi3 = interfaceC0555Fi0;
            interfaceC0659Gi2 = interfaceC0659Gi0;
            f5 = f;
            f6 = f2;
        } else {
            c7639sQ.X();
            int i6 = i & 1;
            C6536oI c6536oI = C6300nQ.a;
            if (i6 == 0 || c7639sQ.D()) {
                C2527Yh1 c2527Yh1 = C2527Yh1.b;
                boolean z2 = ((i5 & 896) == 256) | ((((i5 & 7168) ^ 3072) > 2048 && c7639sQ.g(c0117Bc2)) || (i5 & 3072) == 2048);
                Object objQ = c7639sQ.Q();
                if (z2 || objQ == c6536oI) {
                    objQ = new C8671wG(c0117Bc2, z, 1);
                    c7639sQ.l0(objQ);
                }
                InterfaceC0555Fi0 interfaceC0555Fi4 = (InterfaceC0555Fi0) objQ;
                i3 = i5 & (-57345);
                interfaceC3170bi2 = c2527Yh1;
                interfaceC0659Gi1 = TP.p0;
                f3 = AbstractC1364Nc2.d;
                f4 = AbstractC1364Nc2.e;
                interfaceC0555Fi1 = interfaceC0555Fi4;
            } else {
                c7639sQ.V();
                i3 = i5 & (-57345);
                interfaceC3170bi2 = interfaceC3170bi1;
                interfaceC0555Fi1 = interfaceC0555Fi0;
                interfaceC0659Gi1 = interfaceC0659Gi0;
                f3 = f;
                f4 = f2;
            }
            c7639sQ.s();
            long jA = c0117Bc2.a(z, false);
            InterfaceC3170bi1 interfaceC3170bi5 = interfaceC3170bi2;
            long jA2 = c0117Bc2.a(z, true);
            long j = z ? c0117Bc2.e : c0117Bc2.j;
            long j2 = z ? c0117Bc2.c : c0117Bc2.h;
            InterfaceC3170bi1 interfaceC3170bi1E = Tg3.e(d.f(d.d(interfaceC3170bi5, 1.0f), AbstractC1364Nc2.a), c7639sQ.l(CQ.l) == EnumC8144uI0.P ? 180.0f : 0.0f);
            InterfaceC0555Fi0 interfaceC0555Fi5 = interfaceC0555Fi1;
            boolean zI = ((i3 & 458752) == 131072) | c7639sQ.i(c1572Pc2) | c7639sQ.f(jA) | c7639sQ.f(jA2) | c7639sQ.f(j) | c7639sQ.f(j2) | ((3670016 & i3) == 1048576) | ((29360128 & i3) == 8388608) | c7639sQ.g(interfaceC0555Fi5);
            Object objQ2 = c7639sQ.Q();
            if (zI || objQ2 == c6536oI) {
                interfaceC0555Fi2 = interfaceC0555Fi5;
                interfaceC3170bi3 = interfaceC3170bi5;
                c7639sQ2 = c7639sQ;
                C0429Ec2 c0429Ec2 = new C0429Ec2(c1572Pc2, jA, jA2, j, j2, f3, f4, interfaceC0555Fi2, interfaceC0659Gi1);
                c7639sQ2.l0(c0429Ec2);
                objQ2 = c0429Ec2;
            } else {
                interfaceC3170bi3 = interfaceC3170bi5;
                interfaceC0555Fi2 = interfaceC0555Fi5;
                c7639sQ2 = c7639sQ;
            }
            AbstractC6106mg3.a(interfaceC3170bi1E, (InterfaceC0139Bi0) objQ2, c7639sQ2, 0);
            interfaceC0659Gi2 = interfaceC0659Gi1;
            f5 = f3;
            f6 = f4;
            interfaceC3170bi4 = interfaceC3170bi3;
            interfaceC0555Fi3 = interfaceC0555Fi2;
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C0533Fc2(this, c1572Pc2, interfaceC3170bi4, z, c0117Bc2, interfaceC0555Fi3, interfaceC0659Gi2, f5, f6, i);
        }
    }
}
