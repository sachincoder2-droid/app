package defpackage;

import android.graphics.Bitmap;
import androidx.compose.foundation.layout.d;
import androidx.security.crypto.MasterKey;

/* JADX INFO: renamed from: ta3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC7951ta3 {
    public static final void a(InterfaceC2455Xp1 interfaceC2455Xp1, X8 x8, JN jn, C7639sQ c7639sQ, int i) {
        int i2;
        c7639sQ.d0(476043083);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? c7639sQ.g(interfaceC2455Xp1) : c7639sQ.i(interfaceC2455Xp1) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= c7639sQ.g(x8) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= c7639sQ.i(jn) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i2 & 147) == 146 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            boolean z = false;
            boolean z2 = (i2 & 112) == 32;
            if ((i2 & 14) == 4 || ((i2 & 8) != 0 && c7639sQ.g(interfaceC2455Xp1))) {
                z = true;
            }
            boolean z3 = z2 | z;
            Object objQ = c7639sQ.Q();
            if (z3 || objQ == C6300nQ.a) {
                objQ = new C6142mp0(x8, interfaceC2455Xp1);
                c7639sQ.l0(objQ);
            }
            AbstractC4208fc.a((C6142mp0) objQ, null, new KJ1(false, true, true, 1, true, false), jn, c7639sQ, ((i2 << 3) & 7168) | 384, 2);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new B1((Object) interfaceC2455Xp1, (Object) x8, (Object) jn, i, 4);
        }
    }

    public static final void b(InterfaceC2455Xp1 interfaceC2455Xp1, boolean z, EnumC6050mU1 enumC6050mU1, boolean z2, long j, InterfaceC3170bi1 interfaceC3170bi1, C7639sQ c7639sQ, int i) {
        int i2;
        int i3;
        long j2;
        boolean z3;
        long j3;
        c7639sQ.d0(-843755800);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? c7639sQ.g(interfaceC2455Xp1) : c7639sQ.i(interfaceC2455Xp1) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= c7639sQ.h(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= c7639sQ.g(enumC6050mU1) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= c7639sQ.h(z2) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= c7639sQ.g(interfaceC3170bi1) ? 131072 : 65536;
        }
        if ((74899 & i2) == 74898 && c7639sQ.F()) {
            c7639sQ.V();
            j3 = j;
        } else {
            c7639sQ.X();
            if ((i & 1) == 0 || c7639sQ.D()) {
                i3 = i2 & (-57345);
                j2 = 9205357640488583168L;
            } else {
                c7639sQ.V();
                i3 = i2 & (-57345);
                j2 = j;
            }
            c7639sQ.s();
            EnumC6050mU1 enumC6050mU2 = EnumC6050mU1.P;
            EnumC6050mU1 enumC6050mU3 = EnumC6050mU1.O;
            if (z) {
                float f = AbstractC5132j32.a;
                z3 = (enumC6050mU1 == enumC6050mU3 && !z2) || (enumC6050mU1 == enumC6050mU2 && z2);
            } else {
                float f2 = AbstractC5132j32.a;
                z3 = !((enumC6050mU1 == enumC6050mU3 && !z2) || (enumC6050mU1 == enumC6050mU2 && z2));
            }
            C1102Kp c1102Kp = z3 ? AbstractC8292ur.b : AbstractC8292ur.a;
            int i4 = i3 & 14;
            boolean zH = ((i3 & 112) == 32) | (i4 == 4 || ((i3 & 8) != 0 && c7639sQ.i(interfaceC2455Xp1))) | c7639sQ.h(z3);
            Object objQ = c7639sQ.Q();
            if (zH || objQ == C6300nQ.a) {
                objQ = new C6618oc(interfaceC2455Xp1, z, z3);
                c7639sQ.l0(objQ);
            }
            a(interfaceC2455Xp1, c1102Kp, ZF2.m(280174801, c7639sQ, new C6082mc((JL2) c7639sQ.l(CQ.q), j2, z3, AbstractC5673l42.b(interfaceC3170bi1, false, (InterfaceC0139Bi0) objQ), interfaceC2455Xp1)), c7639sQ, i4 | 384);
            j3 = j2;
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C6350nc(interfaceC2455Xp1, z, enumC6050mU1, z2, j3, interfaceC3170bi1, i);
        }
    }

    public static final void c(int i, C7639sQ c7639sQ, InterfaceC0035Ai0 interfaceC0035Ai0, InterfaceC3170bi1 interfaceC3170bi1, boolean z) {
        int i2;
        c7639sQ.d0(2111672474);
        if ((i & 6) == 0) {
            i2 = (c7639sQ.g(interfaceC3170bi1) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= c7639sQ.i(interfaceC0035Ai0) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= c7639sQ.h(z) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i2 & 147) == 146 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            AbstractC4857i13.a(c7639sQ, AbstractC3172bi3.a(d.m(interfaceC3170bi1, AbstractC5132j32.a, AbstractC5132j32.b), new C7689sc(interfaceC0035Ai0, z, 0)));
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C6886pc(interfaceC3170bi1, interfaceC0035Ai0, z, i);
        }
    }

    public static final void d(boolean z, EnumC6050mU1 enumC6050mU1, C4901iA2 c4901iA2, C7639sQ c7639sQ, int i) {
        int i2;
        c7639sQ.d0(-1344558920);
        if ((i & 6) == 0) {
            i2 = (c7639sQ.h(z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= c7639sQ.g(enumC6050mU1) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= c7639sQ.i(c4901iA2) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i2 & 147) == 146 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            int i3 = i2 & 14;
            boolean zG = (i3 == 4) | c7639sQ.g(c4901iA2);
            Object objQ = c7639sQ.Q();
            Object obj = C6300nQ.a;
            if (zG || objQ == obj) {
                objQ = new C7275r32(c4901iA2, z);
                c7639sQ.l0(objQ);
            }
            InterfaceC0937Iz2 interfaceC0937Iz2 = (InterfaceC0937Iz2) objQ;
            boolean zI = c7639sQ.i(c4901iA2) | (i3 == 4);
            Object objQ2 = c7639sQ.Q();
            if (zI || objQ2 == obj) {
                objQ2 = new C5167jA2(c4901iA2, z);
                c7639sQ.l0(objQ2);
            }
            InterfaceC2455Xp1 interfaceC2455Xp1 = (InterfaceC2455Xp1) objQ2;
            boolean zF = SA2.f(c4901iA2.l().b);
            C2527Yh1 c2527Yh1 = C2527Yh1.b;
            boolean zI2 = c7639sQ.i(interfaceC0937Iz2);
            Object objQ3 = c7639sQ.Q();
            if (zI2 || objQ3 == obj) {
                objQ3 = new C5435kA2(interfaceC0937Iz2, null);
                c7639sQ.l0(objQ3);
            }
            b(interfaceC2455Xp1, z, enumC6050mU1, zF, 0L, AbstractC2456Xp2.a(c2527Yh1, interfaceC0937Iz2, (InterfaceC0555Fi0) objQ3), c7639sQ, (i2 << 3) & 1008);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new BR(z, enumC6050mU1, c4901iA2, i, 10);
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0029  */
    public static final C6613ob e(C2369Wu c2369Wu, float f) {
        C4898iA c4898iA;
        int iCeil = ((int) Math.ceil(f)) * 2;
        C6613ob c6613obB = Qb3.a;
        InterfaceC3024bA interfaceC3024bAA = Qb3.b;
        C4898iA c4898iA2 = Qb3.c;
        if (c6613obB == null || interfaceC3024bAA == null) {
            c6613obB = AbstractC2889af3.b(iCeil, iCeil, 1);
            Qb3.a = c6613obB;
            interfaceC3024bAA = AbstractC5838lg3.a(c6613obB);
            Qb3.b = interfaceC3024bAA;
        } else {
            Bitmap bitmap = c6613obB.a;
            if (iCeil > bitmap.getWidth() || iCeil > bitmap.getHeight()) {
                c6613obB = AbstractC2889af3.b(iCeil, iCeil, 1);
                Qb3.a = c6613obB;
                interfaceC3024bAA = AbstractC5838lg3.a(c6613obB);
                Qb3.b = interfaceC3024bAA;
            }
        }
        C6613ob c6613ob = c6613obB;
        InterfaceC3024bA interfaceC3024bA = interfaceC3024bAA;
        if (c4898iA2 == null) {
            c4898iA = new C4898iA();
            Qb3.c = c4898iA;
        } else {
            c4898iA = c4898iA2;
        }
        EnumC8144uI0 layoutDirection = c2369Wu.O.getLayoutDirection();
        Bitmap bitmap2 = c6613ob.a;
        long jA = AbstractC4986iW.a(bitmap2.getWidth(), bitmap2.getHeight());
        C4630hA c4630hA = c4898iA.O;
        GY gy = c4630hA.a;
        EnumC8144uI0 enumC8144uI0 = c4630hA.b;
        InterfaceC3024bA interfaceC3024bA2 = c4630hA.c;
        long j = c4630hA.d;
        c4630hA.a = c2369Wu;
        c4630hA.b = layoutDirection;
        c4630hA.c = interfaceC3024bA;
        c4630hA.d = jA;
        interfaceC3024bA.o();
        C4898iA c4898iA3 = c4898iA;
        InterfaceC2990b30.e0(c4898iA3, C8427vM.b, 0L, c4898iA.d(), 0.0f, null, 58);
        InterfaceC2990b30.e0(c4898iA3, Qh3.d(4278190080L), 0L, AbstractC4986iW.a(f, f), 0.0f, null, 120);
        C4898iA c4898iA4 = c4898iA;
        c4898iA4.G(Qh3.d(4278190080L), f, (120 & 4) != 0 ? c4898iA4.b0() : R73.a(f, f), 1.0f, (120 & 16) != 0 ? C6892pd0.a : null, null, 3);
        interfaceC3024bA.k();
        c4630hA.a = gy;
        c4630hA.b = enumC8144uI0;
        c4630hA.c = interfaceC3024bA2;
        c4630hA.d = j;
        return c6613ob;
    }

    public static final boolean f(C4901iA2 c4901iA2, boolean z) {
        InterfaceC7876tI0 interfaceC7876tI0C;
        C3875eM0 c3875eM0 = c4901iA2.d;
        if (c3875eM0 == null || (interfaceC7876tI0C = c3875eM0.c()) == null) {
            return false;
        }
        return AbstractC8363v63.a(AbstractC8363v63.e(interfaceC7876tI0C), c4901iA2.k(z));
    }

    public static long g(String str) {
        String string;
        Double dI;
        if (str == null || (string = AbstractC5868ln2.s0(str).toString()) == null) {
            return 0L;
        }
        String strZ = AbstractC5868ln2.Z(string, "s");
        if (strZ.length() <= 0) {
            strZ = null;
        }
        if (strZ == null || (dI = AbstractC7475rn2.i(strZ)) == null) {
            return 0L;
        }
        return AbstractC9316yf3.c((long) (dI.doubleValue() * ((double) 1000)), 0L);
    }
}
