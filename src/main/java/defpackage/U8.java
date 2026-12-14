package defpackage;

import androidx.compose.foundation.layout.a;
import androidx.security.crypto.MasterKey;

/* JADX INFO: loaded from: classes.dex */
public abstract class U8 {
    public static final float a = 280;
    public static final float b = 560;
    public static final float c = 8;
    public static final float d = 12;
    public static final C2175Ux1 e;
    public static final C2175Ux1 f;
    public static final C2175Ux1 g;
    public static final C2175Ux1 h;

    static {
        float f2 = 24;
        e = new C2175Ux1(f2, f2, f2, f2);
        float f3 = 16;
        f = a.d(0.0f, 0.0f, 0.0f, f3, 7);
        g = a.d(0.0f, 0.0f, 0.0f, f3, 7);
        h = a.d(0.0f, 0.0f, 0.0f, f2, 7);
    }

    public static final void a(JN jn, InterfaceC3170bi1 interfaceC3170bi1, InterfaceC0555Fi0 interfaceC0555Fi0, InterfaceC0555Fi0 interfaceC0555Fi1, InterfaceC0555Fi0 interfaceC0555Fi2, E92 e92, long j, float f2, long j2, long j3, long j4, long j5, C7639sQ c7639sQ, int i, int i2) {
        int i3;
        int i4;
        InterfaceC3170bi1 interfaceC3170bi2;
        c7639sQ.d0(1522575799);
        if ((i & 6) == 0) {
            i3 = (c7639sQ.i(jn) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i5 = i3 | 48;
        if ((i & 384) == 0) {
            i5 |= c7639sQ.i(interfaceC0555Fi0) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i & 3072) == 0) {
            i5 |= c7639sQ.i(interfaceC0555Fi1) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i5 |= c7639sQ.i(interfaceC0555Fi2) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i5 |= c7639sQ.g(e92) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i5 |= c7639sQ.f(j) ? 1048576 : 524288;
        }
        if ((i & 12582912) == 0) {
            i5 |= c7639sQ.d(f2) ? 8388608 : 4194304;
        }
        if ((100663296 & i) == 0) {
            i5 |= c7639sQ.f(j2) ? 67108864 : 33554432;
        }
        if ((805306368 & i) == 0) {
            i5 |= c7639sQ.f(j3) ? 536870912 : 268435456;
        }
        if ((i2 & 6) == 0) {
            i4 = i2 | (c7639sQ.f(j4) ? 4 : 2);
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= c7639sQ.f(j5) ? 32 : 16;
        }
        if ((306783379 & i5) == 306783378 && (i4 & 19) == 18 && c7639sQ.F()) {
            c7639sQ.V();
            interfaceC3170bi2 = interfaceC3170bi1;
        } else {
            C2527Yh1 c2527Yh1 = C2527Yh1.b;
            int i6 = i5 >> 12;
            AbstractC0169Bp2.a(c2527Yh1, e92, j, 0L, f2, 0.0f, null, ZF2.m(-2126308228, c7639sQ, new K8(interfaceC0555Fi0, interfaceC0555Fi1, interfaceC0555Fi2, j3, j4, j5, j2, jn)), c7639sQ, ((i5 >> 3) & 14) | 12582912 | (i6 & 112) | (i6 & 896) | ((i5 >> 9) & 57344), 104);
            interfaceC3170bi2 = c2527Yh1;
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new L8(jn, interfaceC3170bi2, interfaceC0555Fi0, interfaceC0555Fi1, interfaceC0555Fi2, e92, j, f2, j2, j3, j4, j5, i, i2);
        }
    }

    public static final void b(JN jn, C7639sQ c7639sQ, int i) {
        int i2;
        c7639sQ.d0(586821353);
        if ((i & 6) == 0) {
            i2 = (c7639sQ.d(c) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= c7639sQ.d(d) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= c7639sQ.i(jn) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i2 & 147) == 146 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            boolean z = ((i2 & 14) == 4) | ((i2 & 112) == 32);
            Object objQ = c7639sQ.Q();
            if (z || objQ == C6300nQ.a) {
                objQ = new N8();
                c7639sQ.l0(objQ);
            }
            InterfaceC2611Zc1 interfaceC2611Zc1 = (InterfaceC2611Zc1) objQ;
            C2527Yh1 c2527Yh1 = C2527Yh1.b;
            int i3 = c7639sQ.P;
            AB1 ab1N = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, c2527Yh1);
            InterfaceC5228jQ.g.getClass();
            C4643hD0 c4643hD0 = C4962iQ.b;
            int i4 = ((((i2 >> 6) & 14) << 6) & 896) | 6;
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
            Ve3.g(c7639sQ, C4962iQ.f, interfaceC2611Zc1);
            Ve3.g(c7639sQ, C4962iQ.e, ab1N);
            MP mp = C4962iQ.g;
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i3))) {
                AbstractC6494o8.n(i3, c7639sQ, i3, mp);
            }
            Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
            AbstractC1258Mc0.l((i4 >> 6) & 14, jn, c7639sQ, true);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new O8(jn, i);
        }
    }

    public static final void c(InterfaceC0035Ai0 interfaceC0035Ai0, JN jn, InterfaceC3170bi1 interfaceC3170bi1, InterfaceC0555Fi0 interfaceC0555Fi0, InterfaceC0555Fi0 interfaceC0555Fi1, InterfaceC0555Fi0 interfaceC0555Fi2, InterfaceC0555Fi0 interfaceC0555Fi3, E92 e92, long j, long j2, long j3, long j4, float f2, WZ wz, C7639sQ c7639sQ, int i, int i2) {
        int i3;
        int i4;
        c7639sQ.d0(-919826268);
        if ((i & 6) == 0) {
            i3 = (c7639sQ.i(interfaceC0035Ai0) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= c7639sQ.i(jn) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= c7639sQ.g(interfaceC3170bi1) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= c7639sQ.i(interfaceC0555Fi0) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= c7639sQ.i(interfaceC0555Fi1) ? 16384 : 8192;
        }
        if ((i & 196608) == 0) {
            i3 |= c7639sQ.i(interfaceC0555Fi2) ? 131072 : 65536;
        }
        if ((i & 1572864) == 0) {
            i3 |= c7639sQ.i(interfaceC0555Fi3) ? 1048576 : 524288;
        }
        if ((i & 12582912) == 0) {
            i3 |= c7639sQ.g(e92) ? 8388608 : 4194304;
        }
        if ((i & 100663296) == 0) {
            i3 |= c7639sQ.f(j) ? 67108864 : 33554432;
        }
        if ((i & 805306368) == 0) {
            i3 |= c7639sQ.f(j2) ? 536870912 : 268435456;
        }
        if ((i2 & 6) == 0) {
            i4 = i2 | (c7639sQ.f(j3) ? 4 : 2);
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= c7639sQ.f(j4) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= c7639sQ.d(f2) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i2 & 3072) == 0) {
            i4 |= c7639sQ.g(wz) ? 2048 : 1024;
        }
        if ((i3 & 306783379) == 306783378 && (i4 & 1171) == 1170 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            d(interfaceC0035Ai0, interfaceC3170bi1, wz, ZF2.m(-1852840226, c7639sQ, new P8(interfaceC0555Fi1, interfaceC0555Fi2, interfaceC0555Fi3, e92, j, f2, j2, j3, j4, interfaceC0555Fi0, jn)), c7639sQ, ((i3 >> 3) & 112) | (i3 & 14) | 3072 | ((i4 >> 3) & 896));
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new Q8(interfaceC0035Ai0, jn, interfaceC3170bi1, interfaceC0555Fi0, interfaceC0555Fi1, interfaceC0555Fi2, interfaceC0555Fi3, e92, j, j2, j3, j4, f2, wz, i, i2);
        }
    }

    public static final void d(InterfaceC0035Ai0 interfaceC0035Ai0, InterfaceC3170bi1 interfaceC3170bi1, WZ wz, JN jn, C7639sQ c7639sQ, int i) {
        int i2;
        c7639sQ.d0(-1922902937);
        if ((i & 6) == 0) {
            i2 = (c7639sQ.i(interfaceC0035Ai0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= c7639sQ.g(interfaceC3170bi1) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= c7639sQ.g(wz) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= c7639sQ.i(jn) ? 2048 : 1024;
        }
        if ((i2 & 1171) == 1170 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            Z93.a(interfaceC0035Ai0, wz, ZF2.m(905289008, c7639sQ, new S8(0, interfaceC3170bi1, jn)), c7639sQ, (i2 & 14) | 384 | ((i2 >> 3) & 112), 0);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new T8(interfaceC0035Ai0, interfaceC3170bi1, wz, jn, i, 0);
        }
    }
}
