package defpackage;

import android.content.Context;
import androidx.compose.foundation.layout.d;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;

/* JADX INFO: renamed from: Pr, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1629Pr {
    public static final C9476zG0 a = new C9476zG0(0, Boolean.FALSE, 7, 0, 120);

    public static final void a(boolean z, String str, InterfaceC0035Ai0 interfaceC0035Ai0, C7599sG c7599sG, C7639sQ c7639sQ, int i) {
        int i2;
        c7639sQ.d0(-1434901422);
        if ((i & 14) == 0) {
            i2 = (c7639sQ.h(z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= c7639sQ.g(str) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= c7639sQ.i(interfaceC0035Ai0) ? 256 : 128;
        }
        if ((i & 7168) == 0) {
            i2 |= c7639sQ.i(c7599sG) ? 2048 : 1024;
        }
        if ((i2 & 5851) == 1170 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            c7639sQ.b0(-956792638);
            Object objQ = c7639sQ.Q();
            C6536oI c6536oI = C6300nQ.a;
            H53 h53 = H53.Y;
            if (objQ == c6536oI) {
                objQ = T03.h("", h53);
                c7639sQ.l0(objQ);
            }
            InterfaceC6123mk1 interfaceC6123mk1 = (InterfaceC6123mk1) objQ;
            Object objI = AbstractC9355yo2.i(-956790974, c7639sQ, false);
            if (objI == c6536oI) {
                objI = T03.h("", h53);
                c7639sQ.l0(objI);
            }
            InterfaceC6123mk1 interfaceC6123mk2 = (InterfaceC6123mk1) objI;
            Object objI2 = AbstractC9355yo2.i(-956789413, c7639sQ, false);
            if (objI2 == c6536oI) {
                objI2 = T03.h(null, h53);
                c7639sQ.l0(objI2);
            }
            InterfaceC6123mk1 interfaceC6123mk3 = (InterfaceC6123mk1) objI2;
            c7639sQ.r(false);
            boolean z2 = AbstractC3157bf3.g((String) interfaceC6123mk1.getValue()) != null;
            C4506gi.a.a();
            long j = C4506gi.c().h;
            c7639sQ.b0(-956783203);
            boolean z3 = ((i2 & 14) == 4) | ((i2 & 896) == 256);
            Object objQ2 = c7639sQ.Q();
            if (z3 || objQ2 == c6536oI) {
                objQ2 = new C0174Br(0, interfaceC0035Ai0, z);
                c7639sQ.l0(objQ2);
            }
            c7639sQ.r(false);
            Q93.a((InterfaceC0035Ai0) objQ2, ZF2.m(-153980662, c7639sQ, new C0278Cr(c7599sG, z, z2, interfaceC6123mk1, interfaceC6123mk2, interfaceC6123mk3)), null, ZF2.m(134838728, c7639sQ, new C0382Dr(0, interfaceC0035Ai0, z)), null, AbstractC3080bO.f, ZF2.m(568067813, c7639sQ, new C0278Cr(z, z2, str, interfaceC6123mk1, interfaceC6123mk2, interfaceC6123mk3)), null, j, 0L, 0L, 0L, 0.0f, null, c7639sQ, 1772592, 0, 16020);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C9173y8(z, str, interfaceC0035Ai0, c7599sG, i, 1);
        }
    }

    public static final void b(String str, String str2, boolean z, String str3, InterfaceC0035Ai0 interfaceC0035Ai0, InterfaceC0139Bi0 interfaceC0139Bi0, C7639sQ c7639sQ, int i) {
        int i2;
        c7639sQ.d0(1142472006);
        if ((i & 14) == 0) {
            i2 = (c7639sQ.g(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= c7639sQ.g(str2) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= c7639sQ.h(z) ? 256 : 128;
        }
        if ((i & 7168) == 0) {
            i2 |= c7639sQ.g(str3) ? 2048 : 1024;
        }
        if ((i & 57344) == 0) {
            i2 |= c7639sQ.i(interfaceC0035Ai0) ? 16384 : 8192;
        }
        if ((458752 & i) == 0) {
            i2 |= c7639sQ.i(interfaceC0139Bi0) ? 131072 : 65536;
        }
        if ((374491 & i2) == 74898 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            c7639sQ.b0(-1229547691);
            Object objQ = c7639sQ.Q();
            C6536oI c6536oI = C6300nQ.a;
            H53 h53 = H53.Y;
            if (objQ == c6536oI) {
                objQ = T03.h("", h53);
                c7639sQ.l0(objQ);
            }
            InterfaceC6123mk1 interfaceC6123mk1 = (InterfaceC6123mk1) objQ;
            Object objI = AbstractC9355yo2.i(-1229540960, c7639sQ, false);
            if (objI == c6536oI) {
                objI = T03.h(null, h53);
                c7639sQ.l0(objI);
            }
            InterfaceC6123mk1 interfaceC6123mk2 = (InterfaceC6123mk1) objI;
            c7639sQ.r(false);
            C4506gi.a.a();
            long j = C4506gi.c().h;
            c7639sQ.b0(-1229536752);
            boolean z2 = ((i2 & 896) == 256) | ((i2 & 57344) == 16384);
            Object objQ2 = c7639sQ.Q();
            if (z2 || objQ2 == c6536oI) {
                objQ2 = new C0174Br(1, interfaceC0035Ai0, z);
                c7639sQ.l0(objQ2);
            }
            c7639sQ.r(false);
            Q93.a((InterfaceC0035Ai0) objQ2, ZF2.m(-206746626, c7639sQ, new C0590Fr(interfaceC0139Bi0, z, interfaceC6123mk1, interfaceC6123mk2)), null, ZF2.m(-1129914052, c7639sQ, new C0382Dr(1, interfaceC0035Ai0, z)), null, ZF2.m(-2053081478, c7639sQ, new C2237Vn(str, 1)), ZF2.m(-367181543, c7639sQ, new C0694Gr(str2, z, str3, interfaceC6123mk1, interfaceC6123mk2)), null, j, 0L, 0L, 0L, 0.0f, null, c7639sQ, 1772592, 0, 16020);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C0798Hr(str, str2, z, str3, interfaceC0035Ai0, interfaceC0139Bi0, i, 0);
        }
    }

    public static final void c(C5286jd2 c5286jd2, boolean z, String str, InterfaceC0035Ai0 interfaceC0035Ai0, C7599sG c7599sG, C7639sQ c7639sQ, int i) {
        int i2;
        c7639sQ.d0(-546194823);
        c7639sQ.b0(-975043126);
        Object objQ = c7639sQ.Q();
        C6536oI c6536oI = C6300nQ.a;
        H53 h53 = H53.Y;
        if (objQ == c6536oI) {
            objQ = T03.h("", h53);
            c7639sQ.l0(objQ);
        }
        InterfaceC6123mk1 interfaceC6123mk1 = (InterfaceC6123mk1) objQ;
        Object objI = AbstractC9355yo2.i(-975041622, c7639sQ, false);
        if (objI == c6536oI) {
            objI = T03.h("", h53);
            c7639sQ.l0(objI);
        }
        InterfaceC6123mk1 interfaceC6123mk2 = (InterfaceC6123mk1) objI;
        Object objI2 = AbstractC9355yo2.i(-975040054, c7639sQ, false);
        if (objI2 == c6536oI) {
            objI2 = T03.h("", h53);
            c7639sQ.l0(objI2);
        }
        InterfaceC6123mk1 interfaceC6123mk3 = (InterfaceC6123mk1) objI2;
        Object objI3 = AbstractC9355yo2.i(-975038493, c7639sQ, false);
        if (objI3 == c6536oI) {
            objI3 = T03.h(null, h53);
            c7639sQ.l0(objI3);
        }
        InterfaceC6123mk1 interfaceC6123mk4 = (InterfaceC6123mk1) objI3;
        c7639sQ.r(false);
        String str2 = (String) interfaceC6123mk2.getValue();
        boolean z2 = true;
        if (str2.length() >= 4) {
            if (str2.length() <= 32) {
                int i3 = 0;
                while (true) {
                    if (i3 >= str2.length()) {
                        if (AbstractC5868ln2.E(str2) != ' ' && AbstractC5868ln2.N(str2) != ' ') {
                            if (!str2.equals("admin")) {
                                i2 = 0;
                                break;
                            } else {
                                i2 = 4;
                                break;
                            }
                        }
                        break;
                    }
                    char cCharAt = str2.charAt(i3);
                    if (cCharAt >= ' ' && cCharAt <= '~') {
                        i3++;
                    }
                    i2 = 3;
                    break;
                }
            }
            i2 = 2;
        } else {
            i2 = 1;
        }
        boolean z3 = ((String) interfaceC6123mk3.getValue()).length() > 0 && !AbstractC2894ag3.b((String) interfaceC6123mk3.getValue(), (String) interfaceC6123mk2.getValue());
        C4506gi.a.a();
        long j = C4506gi.c().h;
        c7639sQ.b0(-975030555);
        boolean z4 = (((i & 112) ^ 48) > 32 && c7639sQ.h(z)) || (i & 48) == 32;
        if ((((i & 7168) ^ 3072) <= 2048 || !c7639sQ.g(interfaceC0035Ai0)) && (i & 3072) != 2048) {
            z2 = false;
        }
        boolean z5 = z4 | z2;
        Object objQ2 = c7639sQ.Q();
        if (z5 || objQ2 == c6536oI) {
            objQ2 = new C0174Br(2, interfaceC0035Ai0, z);
            c7639sQ.l0(objQ2);
        }
        c7639sQ.r(false);
        boolean z6 = c5286jd2.k;
        int i4 = i2;
        Q93.a((InterfaceC0035Ai0) objQ2, ZF2.m(577700545, c7639sQ, new C1006Jr(c7599sG, z6, z, i4, interfaceC6123mk1, interfaceC6123mk2, interfaceC6123mk4, interfaceC6123mk3)), null, ZF2.m(2024281411, c7639sQ, new C0382Dr(2, interfaceC0035Ai0, z)), null, ZF2.m(-824105019, c7639sQ, new C1110Kr(z6, 0)), ZF2.m(-100814586, c7639sQ, new Lr(z6, c5286jd2, z, i4, z3, str, interfaceC6123mk1, interfaceC6123mk2, interfaceC6123mk3, interfaceC6123mk4)), null, j, 0L, 0L, 0L, 0.0f, null, c7639sQ, 1772592, 0, 16020);
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C1317Mr(c5286jd2, z, str, interfaceC0035Ai0, c7599sG, i);
        }
    }

    public static final void d(C5286jd2 c5286jd2, InterfaceC0035Ai0 interfaceC0035Ai0, C8637w8 c8637w8, C7639sQ c7639sQ, int i) {
        c7639sQ.d0(1550669963);
        Context context = (Context) c7639sQ.l(AndroidCompositionLocals_androidKt.b);
        C4506gi.a.a();
        Q93.a(interfaceC0035Ai0, ZF2.m(564294467, c7639sQ, new U7(c5286jd2, c8637w8, context, 3)), null, ZF2.m(1239454593, c7639sQ, new C5933m3(7, interfaceC0035Ai0)), null, ZF2.m(1914614719, c7639sQ, new C1525Or(c5286jd2, 0)), ZF2.m(104711134, c7639sQ, new S8(2, c5286jd2, context)), null, C4506gi.c().h, 0L, 0L, 0L, 0.0f, null, c7639sQ, ((i >> 3) & 14) | 1772592, 0, 16020);
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new B1((Object) c5286jd2, interfaceC0035Ai0, (InterfaceC0347Di0) c8637w8, i, 8);
        }
    }

    public static final void e(int i, C7639sQ c7639sQ, String str) {
        int i2;
        c7639sQ.d0(-2038854102);
        if ((i & 14) == 0) {
            i2 = (c7639sQ.g(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 11) == 2 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            C1309Mp c1309Mp = C8289uq0.Y;
            C2527Yh1 c2527Yh1 = C2527Yh1.b;
            C3118bX1 c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.a, c1309Mp, c7639sQ, 48);
            int i3 = c7639sQ.P;
            AB1 ab1N = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, c2527Yh1);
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
            C4506gi c4506gi = C4506gi.a;
            c4506gi.a();
            AbstractC3341cM1.a(d.l(c2527Yh1, 16), C4506gi.c().k, 2, 0L, 0, c7639sQ, 390, 24);
            AbstractC4857i13.a(c7639sQ, d.p(c2527Yh1, 10));
            c4506gi.a();
            DA2.b(str, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f), c7639sQ, i2 & 14, 0, 65530);
            c7639sQ.r(true);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C7005q3(str, i, 3);
        }
    }
}
