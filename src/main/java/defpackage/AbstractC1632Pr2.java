package defpackage;

import androidx.security.crypto.MasterKey;

/* JADX INFO: renamed from: Pr2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1632Pr2 {
    public static final float a = 90;
    public static final RF2 b;
    public static final RF2 c;

    static {
        CV cv = AbstractC6207n40.a;
        b = Ea3.h(250, 0, cv, 2);
        c = Ea3.h(250, 0, cv, 2);
    }

    public static final void a(int i, InterfaceC3170bi1 interfaceC3170bi1, long j, long j2, float f, InterfaceC0659Gi0 interfaceC0659Gi0, InterfaceC0555Fi0 interfaceC0555Fi0, JN jn, C7639sQ c7639sQ, int i2) {
        int i3;
        InterfaceC3170bi1 interfaceC3170bi2;
        InterfaceC0659Gi0 interfaceC0659Gi0M;
        InterfaceC0555Fi0 interfaceC0555Fi1;
        InterfaceC3170bi1 interfaceC3170bi3;
        InterfaceC0659Gi0 interfaceC0659Gi1;
        InterfaceC0555Fi0 interfaceC0555Fi2;
        c7639sQ.d0(-497821003);
        if ((i2 & 6) == 0) {
            i3 = (c7639sQ.e(i) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        int i4 = i3 | 48;
        if ((i2 & 384) == 0) {
            i4 |= c7639sQ.f(j) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i2 & 3072) == 0) {
            i4 |= c7639sQ.f(j2) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i4 |= c7639sQ.d(f) ? 16384 : 8192;
        }
        int i5 = i4 | 1769472;
        if ((12582912 & i2) == 0) {
            i5 |= c7639sQ.i(jn) ? 8388608 : 4194304;
        }
        if ((4793491 & i5) == 4793490 && c7639sQ.F()) {
            c7639sQ.V();
            interfaceC3170bi3 = interfaceC3170bi1;
            interfaceC0659Gi1 = interfaceC0659Gi0;
            interfaceC0555Fi2 = interfaceC0555Fi0;
        } else {
            c7639sQ.X();
            if ((i2 & 1) == 0 || c7639sQ.D()) {
                interfaceC3170bi2 = C2527Yh1.b;
                interfaceC0659Gi0M = ZF2.m(-913748678, c7639sQ, new C0801Hr2(i, 0));
                interfaceC0555Fi1 = BP.b;
            } else {
                c7639sQ.V();
                interfaceC3170bi2 = interfaceC3170bi1;
                interfaceC0659Gi0M = interfaceC0659Gi0;
                interfaceC0555Fi1 = interfaceC0555Fi0;
            }
            c7639sQ.s();
            int i6 = i5 << 3;
            b(i, interfaceC0659Gi0M, interfaceC3170bi2, j, j2, f, interfaceC0555Fi1, jn, AbstractC9058xh3.c(0, c7639sQ, 0, 1), c7639sQ, (i5 & 14) | ((i5 >> 12) & 112) | (i6 & 896) | (i6 & 7168) | (57344 & i6) | (i6 & 458752) | (3670016 & i5) | (i5 & 29360128));
            interfaceC3170bi3 = interfaceC3170bi2;
            interfaceC0659Gi1 = interfaceC0659Gi0M;
            interfaceC0555Fi2 = interfaceC0555Fi1;
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C0905Ir2(i, interfaceC3170bi3, j, j2, f, interfaceC0659Gi1, interfaceC0555Fi2, jn, i2);
        }
    }

    public static final void b(int i, InterfaceC0659Gi0 interfaceC0659Gi0, InterfaceC3170bi1 interfaceC3170bi1, long j, long j2, float f, InterfaceC0555Fi0 interfaceC0555Fi0, JN jn, X02 x02, C7639sQ c7639sQ, int i2) {
        int i3;
        c7639sQ.d0(-955409947);
        if ((i2 & 6) == 0) {
            i3 = (c7639sQ.e(i) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= c7639sQ.i(interfaceC0659Gi0) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= c7639sQ.g(interfaceC3170bi1) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= c7639sQ.f(j) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= c7639sQ.f(j2) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i3 |= c7639sQ.d(f) ? 131072 : 65536;
        }
        if ((1572864 & i2) == 0) {
            i3 |= c7639sQ.i(interfaceC0555Fi0) ? 1048576 : 524288;
        }
        if ((i2 & 12582912) == 0) {
            i3 |= c7639sQ.i(jn) ? 8388608 : 4194304;
        }
        if ((100663296 & i2) == 0) {
            i3 |= c7639sQ.g(x02) ? 67108864 : 33554432;
        }
        if ((38347923 & i3) == 38347922 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            c7639sQ.X();
            if ((i2 & 1) != 0 && !c7639sQ.D()) {
                c7639sQ.V();
            }
            c7639sQ.s();
            int i4 = ((i3 >> 6) & 14) | 12582912;
            int i5 = i3 >> 3;
            AbstractC0169Bp2.a(interfaceC3170bi1, null, j, j2, 0.0f, 0.0f, null, ZF2.m(-1572959552, c7639sQ, new C1216Lr2(x02, f, jn, interfaceC0555Fi0, interfaceC0659Gi0, i)), c7639sQ, i4 | (i5 & 896) | (i5 & 7168), 114);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C1320Mr2(i, interfaceC0659Gi0, interfaceC3170bi1, j, j2, f, interfaceC0555Fi0, jn, x02, i2);
        }
    }

    public static final void c(int i, InterfaceC3170bi1 interfaceC3170bi1, long j, long j2, InterfaceC0659Gi0 interfaceC0659Gi0, InterfaceC0555Fi0 interfaceC0555Fi0, JN jn, C7639sQ c7639sQ, int i2) {
        int i3;
        InterfaceC3170bi1 interfaceC3170bi2;
        InterfaceC0659Gi0 interfaceC0659Gi0M;
        InterfaceC0555Fi0 interfaceC0555Fi1;
        InterfaceC3170bi1 interfaceC3170bi3;
        InterfaceC0659Gi0 interfaceC0659Gi1;
        InterfaceC0555Fi0 interfaceC0555Fi2;
        c7639sQ.d0(-1199178586);
        if ((i2 & 6) == 0) {
            i3 = (c7639sQ.e(i) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        int i4 = i3 | 48;
        if ((i2 & 384) == 0) {
            i4 |= c7639sQ.f(j) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i2 & 3072) == 0) {
            i4 |= c7639sQ.f(j2) ? 2048 : 1024;
        }
        int i5 = i4 | 221184;
        if ((1572864 & i2) == 0) {
            i5 |= c7639sQ.i(jn) ? 1048576 : 524288;
        }
        if ((599187 & i5) == 599186 && c7639sQ.F()) {
            c7639sQ.V();
            interfaceC3170bi3 = interfaceC3170bi1;
            interfaceC0659Gi1 = interfaceC0659Gi0;
            interfaceC0555Fi2 = interfaceC0555Fi0;
        } else {
            c7639sQ.X();
            if ((i2 & 1) == 0 || c7639sQ.D()) {
                interfaceC3170bi2 = C2527Yh1.b;
                interfaceC0659Gi0M = ZF2.m(-2052073983, c7639sQ, new C0801Hr2(i, 1));
                interfaceC0555Fi1 = BP.a;
            } else {
                c7639sQ.V();
                interfaceC3170bi2 = interfaceC3170bi1;
                interfaceC0659Gi0M = interfaceC0659Gi0;
                interfaceC0555Fi1 = interfaceC0555Fi0;
            }
            c7639sQ.s();
            d(interfaceC3170bi2, j, j2, interfaceC0659Gi0M, interfaceC0555Fi1, jn, c7639sQ, (i5 >> 3) & 524286);
            interfaceC3170bi3 = interfaceC3170bi2;
            interfaceC0659Gi1 = interfaceC0659Gi0M;
            interfaceC0555Fi2 = interfaceC0555Fi1;
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C2446Xn0(i, interfaceC3170bi3, j, j2, interfaceC0659Gi1, interfaceC0555Fi2, jn, i2);
        }
    }

    public static final void d(InterfaceC3170bi1 interfaceC3170bi1, long j, long j2, InterfaceC0659Gi0 interfaceC0659Gi0, InterfaceC0555Fi0 interfaceC0555Fi0, JN jn, C7639sQ c7639sQ, int i) {
        int i2;
        c7639sQ.d0(-160898917);
        if ((i & 6) == 0) {
            i2 = (c7639sQ.g(interfaceC3170bi1) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= c7639sQ.f(j) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= c7639sQ.f(j2) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= c7639sQ.i(interfaceC0659Gi0) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= c7639sQ.i(interfaceC0555Fi0) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= c7639sQ.i(jn) ? 131072 : 65536;
        }
        if ((74899 & i2) == 74898 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            int i3 = i2 << 3;
            AbstractC0169Bp2.a(AbstractC5673l42.b(interfaceC3170bi1, false, C5395k22.R), null, j, j2, 0.0f, 0.0f, null, ZF2.m(-1617702432, c7639sQ, new C1528Or2(jn, interfaceC0555Fi0, interfaceC0659Gi0, 1)), c7639sQ, (i3 & 896) | 12582912 | (i3 & 7168), 114);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C0920Iv1(interfaceC3170bi1, j, j2, interfaceC0659Gi0, interfaceC0555Fi0, jn, i);
        }
    }
}
