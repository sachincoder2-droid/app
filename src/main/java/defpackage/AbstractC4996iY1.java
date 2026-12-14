package defpackage;

import androidx.security.crypto.MasterKey;
import java.util.WeakHashMap;

/* JADX INFO: renamed from: iY1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4996iY1 {
    public static final float a = 16;

    public static final void a(InterfaceC3170bi1 interfaceC3170bi1, InterfaceC0555Fi0 interfaceC0555Fi0, InterfaceC0555Fi0 interfaceC0555Fi1, InterfaceC0555Fi0 interfaceC0555Fi2, InterfaceC0555Fi0 interfaceC0555Fi3, int i, long j, long j2, UU2 uu2, JN jn, C7639sQ c7639sQ, int i2) {
        UU2 uu3;
        int i3;
        InterfaceC3170bi1 interfaceC3170bi2;
        int i4;
        InterfaceC0555Fi0 interfaceC0555Fi4;
        InterfaceC0555Fi0 interfaceC0555Fi5;
        long j3;
        InterfaceC0555Fi0 interfaceC0555Fi6;
        InterfaceC0555Fi0 interfaceC0555Fi7;
        int i5;
        long j4;
        InterfaceC3170bi1 interfaceC3170bi3;
        UU2 uu4;
        int i6 = 12;
        c7639sQ.d0(-1219521777);
        int i7 = i2 | 6;
        if ((i2 & 48) == 0) {
            i7 |= c7639sQ.i(interfaceC0555Fi0) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i7 |= c7639sQ.i(interfaceC0555Fi1) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        int i8 = i7 | 224256;
        if ((1572864 & i2) == 0) {
            i8 |= c7639sQ.f(j) ? 1048576 : 524288;
        }
        if ((i2 & 12582912) == 0) {
            i8 |= 4194304;
        }
        if ((100663296 & i2) == 0) {
            i8 |= 33554432;
        }
        if ((805306368 & i2) == 0) {
            i8 |= c7639sQ.i(jn) ? 536870912 : 268435456;
        }
        if ((306783379 & i8) == 306783378 && c7639sQ.F()) {
            c7639sQ.V();
            interfaceC3170bi3 = interfaceC3170bi1;
            interfaceC0555Fi6 = interfaceC0555Fi2;
            interfaceC0555Fi7 = interfaceC0555Fi3;
            i5 = i;
            j4 = j2;
            uu4 = uu2;
        } else {
            c7639sQ.X();
            if ((i2 & 1) == 0 || c7639sQ.D()) {
                C2527Yh1 c2527Yh1 = C2527Yh1.b;
                JN jn2 = AbstractC5760lP.a;
                JN jn3 = AbstractC5760lP.b;
                long jB = BM.b(j, c7639sQ);
                WeakHashMap weakHashMap = C7930tV2.v;
                uu3 = UF0.o(c7639sQ).g;
                i3 = i8 & (-264241153);
                interfaceC3170bi2 = c2527Yh1;
                i4 = 2;
                interfaceC0555Fi4 = jn2;
                interfaceC0555Fi5 = jn3;
                j3 = jB;
            } else {
                c7639sQ.V();
                interfaceC0555Fi4 = interfaceC0555Fi2;
                interfaceC0555Fi5 = interfaceC0555Fi3;
                i4 = i;
                j3 = j2;
                uu3 = uu2;
                i3 = i8 & (-264241153);
                interfaceC3170bi2 = interfaceC3170bi1;
            }
            c7639sQ.s();
            boolean zG = c7639sQ.g(uu3);
            Object objQ = c7639sQ.Q();
            Object obj = C6300nQ.a;
            if (zG || objQ == obj) {
                objQ = new C8534vk1(uu3);
                c7639sQ.l0(objQ);
            }
            C8534vk1 c8534vk1 = (C8534vk1) objQ;
            boolean zG2 = c7639sQ.g(c8534vk1) | c7639sQ.g(uu3);
            Object objQ2 = c7639sQ.Q();
            if (zG2 || objQ2 == obj) {
                objQ2 = new C5891lt1(i6, c8534vk1, uu3);
                c7639sQ.l0(objQ2);
            }
            HM1 hm1 = AbstractC8198uV2.a;
            UU2 uu5 = uu3;
            AbstractC0169Bp2.a(AbstractC3172bi3.a(interfaceC3170bi2, new C7536s20(3, (InterfaceC0139Bi0) objQ2)), null, j, j3, 0.0f, 0.0f, null, ZF2.m(-1979205334, c7639sQ, new C5665l3(i4, interfaceC0555Fi0, jn, interfaceC0555Fi4, interfaceC0555Fi5, c8534vk1, interfaceC0555Fi1)), c7639sQ, ((i3 >> 12) & 896) | 12582912, 114);
            interfaceC0555Fi6 = interfaceC0555Fi4;
            interfaceC0555Fi7 = interfaceC0555Fi5;
            i5 = i4;
            j4 = j3;
            interfaceC3170bi3 = interfaceC3170bi2;
            uu4 = uu5;
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C4460gY1(interfaceC3170bi3, interfaceC0555Fi0, interfaceC0555Fi1, interfaceC0555Fi6, interfaceC0555Fi7, i5, j, j4, uu4, jn, i2);
        }
    }

    public static final void b(int i, InterfaceC0555Fi0 interfaceC0555Fi0, JN jn, InterfaceC0555Fi0 interfaceC0555Fi1, InterfaceC0555Fi0 interfaceC0555Fi2, UU2 uu2, InterfaceC0555Fi0 interfaceC0555Fi3, C7639sQ c7639sQ, int i2) {
        int i3;
        c7639sQ.d0(-975511942);
        if ((i2 & 6) == 0) {
            i3 = (c7639sQ.e(i) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= c7639sQ.i(interfaceC0555Fi0) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= c7639sQ.i(jn) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= c7639sQ.i(interfaceC0555Fi1) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= c7639sQ.i(interfaceC0555Fi2) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i3 |= c7639sQ.g(uu2) ? 131072 : 65536;
        }
        if ((1572864 & i2) == 0) {
            i3 |= c7639sQ.i(interfaceC0555Fi3) ? 1048576 : 524288;
        }
        if ((i3 & 599187) == 599186 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            boolean z = ((i3 & 112) == 32) | ((i3 & 7168) == 2048) | ((458752 & i3) == 131072) | ((57344 & i3) == 16384) | ((i3 & 14) == 4) | ((3670016 & i3) == 1048576) | ((i3 & 896) == 256);
            Object objQ = c7639sQ.Q();
            if (z || objQ == C6300nQ.a) {
                objQ = new C5665l3(interfaceC0555Fi0, interfaceC0555Fi1, interfaceC0555Fi2, i, uu2, interfaceC0555Fi3, jn, 12);
                c7639sQ.l0(objQ);
            }
            AbstractC3548d73.a(null, (InterfaceC0555Fi0) objQ, c7639sQ, 0, 1);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C5577ki0(i, interfaceC0555Fi0, jn, interfaceC0555Fi1, interfaceC0555Fi2, uu2, interfaceC0555Fi3, i2);
        }
    }
}
