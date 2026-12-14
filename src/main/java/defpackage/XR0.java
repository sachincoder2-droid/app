package defpackage;

import android.content.Context;
import androidx.compose.foundation.layout.a;
import androidx.compose.foundation.layout.d;
import androidx.compose.ui.input.pointer.SuspendPointerInputElement;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.security.crypto.MasterKey;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class XR0 {
    public static final C3208br2 a = new C3208br2(C4643hD0.k0);

    public static final void a(FT0 ft0, int i, List list, int i2, C8720wS0 c8720wS0, long j, String str, InterfaceC3170bi1 interfaceC3170bi1, InterfaceC0139Bi0 interfaceC0139Bi0, C7639sQ c7639sQ, int i3, int i4) {
        c7639sQ.d0(603190449);
        C2527Yh1 c2527Yh1 = C2527Yh1.b;
        InterfaceC0139Bi0 interfaceC0139Bi1 = (i4 & MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE) != 0 ? C7872tH0.r0 : interfaceC0139Bi0;
        int iOrdinal = (7 - ft0.c(AbstractC9316yf3.i(i, 0, ft0.a - 1)).ordinal()) % 4;
        c7639sQ.b0(-1306819675);
        Object objQ = c7639sQ.Q();
        C6536oI c6536oI = C6300nQ.a;
        if (objQ == c6536oI) {
            objQ = PU0.a(0.0f);
            c7639sQ.l0(objQ);
        }
        C2505Yc c2505Yc = (C2505Yc) objQ;
        Object objI = AbstractC9355yo2.i(-1306818191, c7639sQ, false);
        if (objI == c6536oI) {
            objI = S03.e(j);
            c7639sQ.l0(objI);
        }
        C8590vy1 c8590vy1 = (C8590vy1) objI;
        Object objI2 = AbstractC9355yo2.i(-1306816309, c7639sQ, false);
        if (objI2 == c6536oI) {
            objI2 = R03.d(0);
            c7639sQ.l0(objI2);
        }
        C8322uy1 c8322uy1 = (C8322uy1) objI2;
        c7639sQ.r(false);
        A03.e(c7639sQ, new KR0((Context) c7639sQ.l(AndroidCompositionLocals_androidKt.b), null), UG2.a);
        A03.e(c7639sQ, new NR0(j, c8720wS0, c2505Yc, c8590vy1, c8322uy1, null), Long.valueOf(j));
        C9184yA0 c9184yA0C = AbstractC9048xf3.c(AbstractC9048xf3.h(0, c7639sQ, "ludo-glow"), 0.25f, 1.0f, Ea3.d(Ea3.h(650, 0, null, 6), 2, 4), "ludo-glow-a", c7639sQ, 29112, 0);
        InterfaceC3170bi1 interfaceC3170bi1A = AbstractC7183qh3.a(a.e(d.d(c2527Yh1, 1.0f), 1.0f), RW1.b(14));
        c7639sQ.b0(-1306784050);
        boolean z = (((i3 & 3670016) ^ 1572864) > 1048576 && c7639sQ.g(str)) || (i3 & 1572864) == 1048576;
        Object objQ2 = c7639sQ.Q();
        if (z || objQ2 == c6536oI) {
            objQ2 = new R8(str, 26);
            c7639sQ.l0(objQ2);
        }
        c7639sQ.r(false);
        InterfaceC3170bi1 interfaceC3170bi1B = AbstractC5673l42.b(interfaceC3170bi1A, false, (InterfaceC0139Bi0) objQ2);
        InterfaceC2611Zc1 interfaceC2611Zc1E = AbstractC1837Rr.e(C8289uq0.O, false);
        int i5 = c7639sQ.P;
        AB1 ab1N = c7639sQ.n();
        InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1B);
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
        Ve3.g(c7639sQ, C4962iQ.f, interfaceC2611Zc1E);
        Ve3.g(c7639sQ, C4962iQ.e, ab1N);
        MP mp = C4962iQ.g;
        if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i5))) {
            AbstractC6494o8.n(i5, c7639sQ, i5, mp);
        }
        Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
        InterfaceC3170bi1 interfaceC3170bi1E = a.e(d.d(c2527Yh1, 1.0f), 1.0f);
        Object[] objArr = {list, Integer.valueOf(i2), Integer.valueOf(iOrdinal), ft0};
        OR0 or0 = new OR0(list, i2, iOrdinal, ft0, interfaceC0139Bi1, null);
        C7613sJ1 c7613sJ1 = AbstractC2456Xp2.a;
        AbstractC6106mg3.a(interfaceC3170bi1E.k(new SuspendPointerInputElement(null, null, objArr, or0, 3)), new RR0(ft0, j, c2505Yc, c8720wS0, i2, list, i, iOrdinal, c8590vy1, c8322uy1, c9184yA0C), c7639sQ, 0);
        c7639sQ.r(true);
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new SR0(ft0, i, list, i2, c8720wS0, j, str, c2527Yh1, interfaceC0139Bi1, i3, i4);
        }
    }

    public static final void b(int i, long j, ZR0 zr0, boolean z, String str, float f, InterfaceC0035Ai0 interfaceC0035Ai0, C7639sQ c7639sQ, int i2) {
        int i3;
        float f2;
        c7639sQ.d0(-1936163373);
        if ((i2 & 14) == 0) {
            i3 = (c7639sQ.e(i) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 112) == 0) {
            i3 |= c7639sQ.f(j) ? 32 : 16;
        }
        if ((i2 & 896) == 0) {
            i3 |= c7639sQ.g(zr0) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i2 & 7168) == 0) {
            i3 |= c7639sQ.h(z) ? 2048 : 1024;
        }
        if ((i2 & 57344) == 0) {
            i3 |= c7639sQ.g(str) ? 16384 : 8192;
        }
        int i4 = i3 | 196608;
        if ((3670016 & i2) == 0) {
            i4 |= c7639sQ.i(interfaceC0035Ai0) ? 1048576 : 524288;
        }
        if ((2995931 & i4) == 599186 && c7639sQ.F()) {
            c7639sQ.V();
            f2 = f;
        } else {
            float f3 = 64;
            c7639sQ.b0(1534132478);
            Object objQ = c7639sQ.Q();
            C6536oI c6536oI = C6300nQ.a;
            if (objQ == c6536oI) {
                objQ = PU0.a(0.0f);
                c7639sQ.l0(objQ);
            }
            C2505Yc c2505Yc = (C2505Yc) objQ;
            Object objI = AbstractC9355yo2.i(1534133928, c7639sQ, false);
            if (objI == c6536oI) {
                objI = R03.d(i);
                c7639sQ.l0(objI);
            }
            C8322uy1 c8322uy1 = (C8322uy1) objI;
            Object objI2 = AbstractC9355yo2.i(1534135658, c7639sQ, false);
            if (objI2 == c6536oI) {
                objI2 = S03.e(j);
                c7639sQ.l0(objI2);
            }
            c7639sQ.r(false);
            A03.f(Long.valueOf(j), Integer.valueOf(i), new VR0(j, i, c2505Yc, (C8590vy1) objI2, c8322uy1, null), c7639sQ);
            float fFloatValue = z ? ((Number) AbstractC9048xf3.c(AbstractC9048xf3.h(0, c7639sQ, "dice"), 0.9f, 1.06f, Ea3.d(Ea3.h(700, 0, null, 6), 2, 4), "dice-p", c7639sQ, 29112, 0).R.getValue()).floatValue() : 1.0f;
            C2527Yh1 c2527Yh1 = C2527Yh1.b;
            float f4 = f3 * fFloatValue;
            int i5 = i4;
            InterfaceC3170bi1 interfaceC3170bi1E = androidx.compose.foundation.a.e(AbstractC7183qh3.a(Tg3.e(d.l(c2527Yh1, f4), ((Number) c2505Yc.d()).floatValue() * 720.0f), RW1.b(0.2f * f3)), z, null, null, interfaceC0035Ai0, 6);
            c7639sQ.b0(1534177479);
            boolean z2 = (i5 & 57344) == 16384;
            Object objQ2 = c7639sQ.Q();
            if (z2 || objQ2 == c6536oI) {
                objQ2 = new R8(str, 27);
                c7639sQ.l0(objQ2);
            }
            c7639sQ.r(false);
            InterfaceC3170bi1 interfaceC3170bi1B = AbstractC5673l42.b(interfaceC3170bi1E, false, (InterfaceC0139Bi0) objQ2);
            InterfaceC2611Zc1 interfaceC2611Zc1E = AbstractC1837Rr.e(C8289uq0.O, false);
            int i6 = c7639sQ.P;
            AB1 ab1N = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1B);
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
            Ve3.g(c7639sQ, C4962iQ.f, interfaceC2611Zc1E);
            Ve3.g(c7639sQ, C4962iQ.e, ab1N);
            MP mp = C4962iQ.g;
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i6))) {
                AbstractC6494o8.n(i6, c7639sQ, i6, mp);
            }
            Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
            InterfaceC3170bi1 interfaceC3170bi1L = d.l(c2527Yh1, f4);
            c7639sQ.b0(224970244);
            boolean z3 = (i5 & 896) == 256;
            Object objQ3 = c7639sQ.Q();
            if (z3 || objQ3 == c6536oI) {
                objQ3 = new C1562Pa0(13, zr0, c8322uy1);
                c7639sQ.l0(objQ3);
            }
            c7639sQ.r(false);
            AbstractC6106mg3.a(interfaceC3170bi1L, (InterfaceC0139Bi0) objQ3, c7639sQ, 0);
            c7639sQ.r(true);
            f2 = f3;
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new WR0(i, j, zr0, z, str, f2, interfaceC0035Ai0, i2);
        }
    }

    public static final void c(PR0 pr0, InterfaceC2990b30 interfaceC2990b30, float f, int i, int i2, long j) {
        float f2 = i;
        float f3 = i2;
        C1935Sp1 c1935Sp1 = (C1935Sp1) pr0.j(Float.valueOf(f2), Float.valueOf(f3));
        C1935Sp1 c1935Sp2 = (C1935Sp1) pr0.j(Float.valueOf(f2 + 1.0f), Float.valueOf(f3 + 1.0f));
        long j2 = c1935Sp1.a;
        float fE = C1935Sp1.e(j2);
        long j3 = c1935Sp2.a;
        long jA = R73.a(Math.min(fE, C1935Sp1.e(j3)), Math.min(C1935Sp1.f(j2), C1935Sp1.f(j3)));
        InterfaceC2990b30.e0(interfaceC2990b30, j, jA, AbstractC4986iW.a(f, f), 0.0f, null, 120);
        InterfaceC2990b30.e0(interfaceC2990b30, C8427vM.b(0.35f, AbstractC8452vS0.b), jA, AbstractC4986iW.a(f, f), 0.0f, new C8279un2(f * 0.03f, 0.0f, 0, 0, null, 30), 104);
    }

    public static final void d(InterfaceC2990b30 interfaceC2990b30, long j, float f, long j2) {
        C1461Ob c1461ObA = AbstractC7148qa3.a();
        for (int i = 0; i < 10; i++) {
            double d = ((((double) i) * 3.141592653589793d) / ((double) 5)) - 1.5707963267948966d;
            double d2 = i % 2 == 0 ? f : 0.45f * f;
            float fE = C1935Sp1.e(j) + ((float) (Math.cos(d) * d2));
            float f2 = C1935Sp1.f(j) + ((float) (Math.sin(d) * d2));
            if (i == 0) {
                c1461ObA.i(fE, f2);
            } else {
                c1461ObA.h(fE, f2);
            }
        }
        c1461ObA.e();
        InterfaceC2990b30.Q(interfaceC2990b30, c1461ObA, j2, null, 60);
    }
}
