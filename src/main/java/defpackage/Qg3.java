package defpackage;

import android.content.Context;
import android.text.Layout;
import androidx.compose.foundation.a;
import androidx.compose.foundation.layout.d;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.security.crypto.MasterKey;
import com.getmaya.android.R;
import java.text.SimpleDateFormat;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public abstract class Qg3 {
    public static final void a(long j, InterfaceC0035Ai0 interfaceC0035Ai0, C7639sQ c7639sQ, int i) {
        int i2;
        c7639sQ.d0(68759823);
        if ((i & 14) == 0) {
            i2 = i | (c7639sQ.f(j) ? 4 : 2);
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= c7639sQ.i(interfaceC0035Ai0) ? 32 : 16;
        }
        if ((i2 & 91) == 18 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            float f = 14;
            AbstractC4743hb3.a(a.e(d.d(C2527Yh1.b, 1.0f), false, null, null, interfaceC0035Ai0, 7), j, 18, new C2175Ux1(f, f, f, f), UP.s, c7639sQ, ((i2 << 3) & 112) | 28032, 0);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new U60(i, 2, j, interfaceC0035Ai0);
        }
    }

    public static final void b(long j, InterfaceC0035Ai0 interfaceC0035Ai0, C7639sQ c7639sQ, int i) {
        int i2;
        H53 h53;
        InterfaceC6123mk1 interfaceC6123mk1;
        H53 h54;
        C6536oI c6536oI;
        InterfaceC6123mk1 interfaceC6123mk2;
        C6536oI c6536oI2;
        C7639sQ c7639sQ2;
        boolean z;
        InterfaceC6123mk1 interfaceC6123mk3;
        C6536oI c6536oI3;
        InterfaceC6123mk1 interfaceC6123mk4;
        C6536oI c6536oI4;
        boolean z2;
        InterfaceC6123mk1 interfaceC6123mk5;
        c7639sQ.d0(771781282);
        if ((i & 14) == 0) {
            i2 = i | (c7639sQ.f(j) ? 4 : 2);
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= c7639sQ.i(interfaceC0035Ai0) ? 32 : 16;
        }
        if ((i2 & 91) == 18 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            Context context = (Context) c7639sQ.l(AndroidCompositionLocals_androidKt.b);
            Object objQ = c7639sQ.Q();
            C6536oI c6536oI5 = C6300nQ.a;
            if (objQ == c6536oI5) {
                objQ = AbstractC7055qD2.j(A03.k(c7639sQ), c7639sQ);
            }
            WU wu = ((DQ) objQ).O;
            c7639sQ.b0(-515564654);
            Object objQ2 = c7639sQ.Q();
            if (objQ2 == c6536oI5) {
                objQ2 = AbstractC3708dj.h(c7639sQ);
            }
            C2628Zg2 c2628Zg2 = (C2628Zg2) objQ2;
            Object objI = AbstractC9355yo2.i(-515559944, c7639sQ, false);
            if (objI == c6536oI5) {
                objI = AbstractC3708dj.h(c7639sQ);
            }
            C2628Zg2 c2628Zg3 = (C2628Zg2) objI;
            Object objI2 = AbstractC9355yo2.i(-515542389, c7639sQ, false);
            H53 h55 = H53.Y;
            if (objI2 == c6536oI5) {
                objI2 = AbstractC7896tN0.f(60, h55, c7639sQ);
            }
            InterfaceC6123mk1 interfaceC6123mk6 = (InterfaceC6123mk1) objI2;
            Object objI3 = AbstractC9355yo2.i(-515540760, c7639sQ, false);
            if (objI3 == c6536oI5) {
                objI3 = AbstractC7896tN0.f(0, h55, c7639sQ);
            }
            InterfaceC6123mk1 interfaceC6123mk7 = (InterfaceC6123mk1) objI3;
            Object objI4 = AbstractC9355yo2.i(-515534023, c7639sQ, false);
            if (objI4 == c6536oI5) {
                objI4 = T03.h(new BL1(), h55);
                c7639sQ.l0(objI4);
            }
            InterfaceC6123mk1 interfaceC6123mk8 = (InterfaceC6123mk1) objI4;
            Object objI5 = AbstractC9355yo2.i(-515531997, c7639sQ, false);
            if (objI5 == c6536oI5) {
                objI5 = AbstractC3708dj.h(c7639sQ);
            }
            C2628Zg2 c2628Zg4 = (C2628Zg2) objI5;
            Object objI6 = AbstractC9355yo2.i(-515529448, c7639sQ, false);
            if (objI6 == c6536oI5) {
                objI6 = AbstractC3708dj.h(c7639sQ);
            }
            C2628Zg2 c2628Zg5 = (C2628Zg2) objI6;
            Object objI7 = AbstractC9355yo2.i(-515527220, c7639sQ, false);
            if (objI7 == c6536oI5) {
                objI7 = T03.h(Boolean.FALSE, h55);
                c7639sQ.l0(objI7);
            }
            InterfaceC6123mk1 interfaceC6123mk9 = (InterfaceC6123mk1) objI7;
            Object objI8 = AbstractC9355yo2.i(-515525396, c7639sQ, false);
            if (objI8 == c6536oI5) {
                objI8 = T03.h(Boolean.FALSE, h55);
                c7639sQ.l0(objI8);
            }
            InterfaceC6123mk1 interfaceC6123mk10 = (InterfaceC6123mk1) objI8;
            Object objI9 = AbstractC9355yo2.i(-515523489, c7639sQ, false);
            if (objI9 == c6536oI5) {
                objI9 = T03.h(null, h55);
                c7639sQ.l0(objI9);
            }
            InterfaceC6123mk1 interfaceC6123mk11 = (InterfaceC6123mk1) objI9;
            Object objI10 = AbstractC9355yo2.i(-515521031, c7639sQ, false);
            if (objI10 == c6536oI5) {
                objI10 = T03.h(null, h55);
                c7639sQ.l0(objI10);
            }
            InterfaceC6123mk1 interfaceC6123mk12 = (InterfaceC6123mk1) objI10;
            Object objI11 = AbstractC9355yo2.i(-515518936, c7639sQ, false);
            if (objI11 == c6536oI5) {
                objI11 = AbstractC7896tN0.f(0, h55, c7639sQ);
            }
            InterfaceC6123mk1 interfaceC6123mk13 = (InterfaceC6123mk1) objI11;
            Object objI12 = AbstractC9355yo2.i(-515509204, c7639sQ, false);
            if (objI12 == c6536oI5) {
                objI12 = T03.h(Boolean.FALSE, h55);
                c7639sQ.l0(objI12);
            }
            InterfaceC6123mk1 interfaceC6123mk14 = (InterfaceC6123mk1) objI12;
            c7639sQ.r(false);
            A03.f(Integer.valueOf(((Number) interfaceC6123mk6.getValue()).intValue()), Integer.valueOf(((Number) interfaceC6123mk13.getValue()).intValue()), new C4725hX2(c2628Zg2, c2628Zg3, context, c2628Zg4, c2628Zg5, interfaceC6123mk8, interfaceC6123mk9, interfaceC6123mk6, interfaceC6123mk7, interfaceC6123mk14, null), c7639sQ);
            c7639sQ.b0(-515453077);
            Object objQ3 = c7639sQ.Q();
            if (objQ3 == c6536oI5) {
                objQ3 = new SimpleDateFormat("dd MMM yyyy", Locale.getDefault());
                c7639sQ.l0(objQ3);
            }
            SimpleDateFormat simpleDateFormat = (SimpleDateFormat) objQ3;
            Object objI13 = AbstractC9355yo2.i(-515448071, c7639sQ, false);
            if (objI13 == c6536oI5) {
                objI13 = T03.h(null, h55);
                c7639sQ.l0(objI13);
            }
            InterfaceC6123mk1 interfaceC6123mk15 = (InterfaceC6123mk1) objI13;
            Object objI14 = AbstractC9355yo2.i(-515445895, c7639sQ, false);
            if (objI14 == c6536oI5) {
                objI14 = T03.h(null, h55);
                c7639sQ.l0(objI14);
            }
            InterfaceC6123mk1 interfaceC6123mk16 = (InterfaceC6123mk1) objI14;
            Object objI15 = AbstractC9355yo2.i(-515436088, c7639sQ, false);
            if (objI15 == c6536oI5) {
                objI15 = AbstractC7896tN0.f(0, h55, c7639sQ);
            }
            InterfaceC6123mk1 interfaceC6123mk17 = (InterfaceC6123mk1) objI15;
            if (!((Boolean) AbstractC6494o8.h(c7639sQ, false, -515434660, interfaceC6123mk14)).booleanValue()) {
                AbstractC1837Rr.a(d.c, c7639sQ, 6);
                c7639sQ.r(false);
                BO1 bo1V = c7639sQ.v();
                if (bo1V != null) {
                    bo1V.d = new U60(i, 4, j, interfaceC0035Ai0);
                    return;
                }
                return;
            }
            c7639sQ.r(false);
            c7639sQ.b0(-515424184);
            if (c2628Zg2.isEmpty() && c2628Zg3.isEmpty() && ((BL1) interfaceC6123mk8.getValue()).a.isEmpty() && c2628Zg4.isEmpty()) {
                C2527Yh1 c2527Yh1 = C2527Yh1.b;
                InterfaceC3170bi1 interfaceC3170bi1M = androidx.compose.foundation.layout.a.m(d.c, 32);
                InterfaceC2611Zc1 interfaceC2611Zc1E = AbstractC1837Rr.e(C8289uq0.S, false);
                int i3 = c7639sQ.P;
                AB1 ab1N = c7639sQ.n();
                InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1M);
                InterfaceC5228jQ.g.getClass();
                C4643hD0 c4643hD0 = C4962iQ.b;
                boolean z3 = c7639sQ.a instanceof InterfaceC5041ii;
                if (!z3) {
                    AbstractC2904ai3.m();
                    throw null;
                }
                c7639sQ.f0();
                if (c7639sQ.O) {
                    c7639sQ.m(c4643hD0);
                } else {
                    c7639sQ.o0();
                }
                MP mp = C4962iQ.f;
                Ve3.g(c7639sQ, mp, interfaceC2611Zc1E);
                MP mp2 = C4962iQ.e;
                Ve3.g(c7639sQ, mp2, ab1N);
                MP mp3 = C4962iQ.g;
                if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i3))) {
                    AbstractC6494o8.n(i3, c7639sQ, i3, mp3);
                }
                MP mp4 = C4962iQ.d;
                Ve3.g(c7639sQ, mp4, interfaceC3170bi1C);
                MM mmA = KM.a(AbstractC8255ui.c, C8289uq0.b0, c7639sQ, 48);
                int i4 = c7639sQ.P;
                AB1 ab1N2 = c7639sQ.n();
                InterfaceC3170bi1 interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ, c2527Yh1);
                if (!z3) {
                    AbstractC2904ai3.m();
                    throw null;
                }
                c7639sQ.f0();
                if (c7639sQ.O) {
                    c7639sQ.m(c4643hD0);
                } else {
                    c7639sQ.o0();
                }
                Ve3.g(c7639sQ, mp, mmA);
                Ve3.g(c7639sQ, mp2, ab1N2);
                if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i4))) {
                    AbstractC6494o8.n(i4, c7639sQ, i4, mp3);
                }
                Ve3.g(c7639sQ, mp4, interfaceC3170bi1C2);
                String strI = AbstractC5952m63.i(R.string.shell_yaad_empty, c7639sQ);
                C4506gi.a.a();
                DA2.b(strI, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, Xa3.m(22), 0, false, 0, 0, null, C6536oI.b0(16.0f, 24.0f, C1794Rg0.S, 0.0f), c7639sQ, 0, 6, 64506);
                AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, 20));
                a(j, interfaceC0035Ai0, c7639sQ, i2 & 126);
                c7639sQ.r(true);
                c7639sQ.r(true);
                c7639sQ.r(false);
                BO1 bo1V2 = c7639sQ.v();
                if (bo1V2 != null) {
                    bo1V2.d = new U60(i, 5, j, interfaceC0035Ai0);
                    return;
                }
                return;
            }
            c7639sQ.r(false);
            float f = 16;
            C3639dU c3639dU = (C3639dU) wu;
            Zg3.a(d.c, null, new C2175Ux1(f, f, f, f), false, AbstractC8255ui.g(12), null, null, false, new C7938tX2(c2628Zg4, c2628Zg2, c2628Zg3, c2628Zg5, interfaceC6123mk8, j, simpleDateFormat, interfaceC6123mk11, c3639dU, context, interfaceC6123mk12, interfaceC6123mk15, interfaceC6123mk16, interfaceC6123mk7, interfaceC6123mk6, interfaceC6123mk10, interfaceC6123mk13, interfaceC6123mk9, interfaceC0035Ai0, interfaceC6123mk17), c7639sQ, 24966, 234);
            C3952ee1 c3952ee1 = (C3952ee1) interfaceC6123mk15.getValue();
            C7639sQ c7639sQ3 = c7639sQ;
            c7639sQ3.b0(-515196462);
            if (c3952ee1 == null) {
                h54 = h55;
                c6536oI = c6536oI5;
            } else {
                c7639sQ3.b0(2019653846);
                boolean zF = c7639sQ3.f(c3952ee1.a);
                Object objQ4 = c7639sQ.Q();
                if (zF || objQ4 == c6536oI5) {
                    h53 = h55;
                    objQ4 = T03.h(c3952ee1.b, h53);
                    c7639sQ3.l0(objQ4);
                } else {
                    h53 = h55;
                }
                InterfaceC6123mk1 interfaceC6123mk18 = (InterfaceC6123mk1) objQ4;
                Object objI16 = AbstractC9355yo2.i(2019656955, c7639sQ3, false);
                if (objI16 == c6536oI5) {
                    interfaceC6123mk1 = interfaceC6123mk15;
                    objI16 = new C5372jx2(interfaceC6123mk1, 22);
                    c7639sQ3.l0(objI16);
                } else {
                    interfaceC6123mk1 = interfaceC6123mk15;
                }
                c7639sQ3.r(false);
                h54 = h53;
                c6536oI = c6536oI5;
                Q93.a((InterfaceC0035Ai0) objI16, ZF2.m(1604654886, c7639sQ3, new C8742wX2(c3639dU, c2628Zg3, interfaceC6123mk18, context, c3952ee1, interfaceC6123mk1, j)), null, ZF2.m(236194276, c7639sQ3, new C2116Ui2(interfaceC6123mk1, 6)), null, UP.j, ZF2.m(-1816496639, c7639sQ3, new S91(interfaceC6123mk18, j, 1)), null, 0L, 0L, 0L, 0L, 0.0f, null, c7639sQ, 1772598, 0, 16276);
                c7639sQ3 = c7639sQ;
            }
            c7639sQ3.r(false);
            CL1 cl1 = (CL1) interfaceC6123mk11.getValue();
            c7639sQ3.b0(-515124495);
            if (cl1 == null) {
                c7639sQ2 = c7639sQ3;
                z = false;
                c6536oI2 = c6536oI;
            } else {
                c7639sQ3.b0(2019726080);
                String str = cl1.a;
                boolean zG = c7639sQ3.g(str);
                Object objQ5 = c7639sQ.Q();
                C6536oI c6536oI6 = c6536oI;
                if (zG || objQ5 == c6536oI6) {
                    objQ5 = T03.h(GL1.c.contains(str) ? "" : cl1.b, h54);
                    c7639sQ3.l0(objQ5);
                }
                InterfaceC6123mk1 interfaceC6123mk19 = (InterfaceC6123mk1) objQ5;
                Object objI17 = AbstractC9355yo2.i(2019730496, c7639sQ3, false);
                if (objI17 == c6536oI6) {
                    interfaceC6123mk2 = interfaceC6123mk11;
                    objI17 = new C5372jx2(interfaceC6123mk2, 24);
                    c7639sQ3.l0(objI17);
                } else {
                    interfaceC6123mk2 = interfaceC6123mk11;
                }
                c7639sQ3.r(false);
                c6536oI2 = c6536oI6;
                Q93.a((InterfaceC0035Ai0) objI17, ZF2.m(1053591654, c7639sQ3, new C8742wX2(c3639dU, interfaceC6123mk19, context, cl1, interfaceC6123mk13, interfaceC6123mk2, j)), null, ZF2.m(363760164, c7639sQ3, new C2116Ui2(interfaceC6123mk2, 7)), null, ZF2.m(-326071326, c7639sQ3, new C9009xX1(cl1, 18)), ZF2.m(-670987071, c7639sQ3, new S91(interfaceC6123mk19, j, 2)), null, 0L, 0L, 0L, 0L, 0.0f, null, c7639sQ, 1772598, 0, 16276);
                c7639sQ2 = c7639sQ;
                z = false;
            }
            c7639sQ2.r(z);
            JJ2 jj2 = (JJ2) interfaceC6123mk12.getValue();
            c7639sQ2.b0(-515062507);
            if (jj2 == null) {
                c6536oI3 = c6536oI2;
            } else {
                c7639sQ2.b0(2019790015);
                Object objQ6 = c7639sQ.Q();
                C6536oI c6536oI7 = c6536oI2;
                if (objQ6 == c6536oI7) {
                    interfaceC6123mk3 = interfaceC6123mk12;
                    objQ6 = new C5372jx2(interfaceC6123mk3, 26);
                    c7639sQ2.l0(objQ6);
                } else {
                    interfaceC6123mk3 = interfaceC6123mk12;
                }
                c7639sQ2.r(z);
                c6536oI3 = c6536oI7;
                Q93.a((InterfaceC0035Ai0) objQ6, ZF2.m(2016629733, c7639sQ2, new C3945ed(c3639dU, c2628Zg4, context, (Object) jj2, interfaceC6123mk13, interfaceC6123mk3, 12)), null, ZF2.m(-1769558749, c7639sQ2, new C2116Ui2(interfaceC6123mk3, 8)), null, UP.n, ZF2.m(-1006390528, c7639sQ2, new C9009xX1(jj2, 19)), null, 0L, 0L, 0L, 0L, 0.0f, null, c7639sQ, 1772598, 0, 16276);
            }
            if (((Number) AbstractC6494o8.h(c7639sQ, false, -515031583, interfaceC6123mk17)).intValue() > 0) {
                boolean z4 = ((Number) interfaceC6123mk17.getValue()).intValue() == 2;
                c7639sQ.b0(-515031044);
                Object objQ7 = c7639sQ.Q();
                C6536oI c6536oI8 = c6536oI3;
                if (objQ7 == c6536oI8) {
                    objQ7 = new C5372jx2(interfaceC6123mk17, 15);
                    c7639sQ.l0(objQ7);
                }
                c7639sQ.r(false);
                interfaceC6123mk4 = interfaceC6123mk7;
                c6536oI4 = c6536oI8;
                Q93.a((InterfaceC0035Ai0) objQ7, ZF2.m(-1383996243, c7639sQ, new RP0(z4, c3639dU, c2628Zg3, c2628Zg4, c2628Zg5, context, interfaceC6123mk7, interfaceC6123mk8, interfaceC6123mk17)), null, ZF2.m(-1813654549, c7639sQ, new C2116Ui2(interfaceC6123mk17, 4)), null, ZF2.m(2051654441, c7639sQ, new C1110Kr(z4, 11)), ZF2.m(1836825288, c7639sQ, new C8671wG(z4, interfaceC6123mk7, 4)), null, 0L, 0L, 0L, 0L, 0.0f, null, c7639sQ, 1772598, 0, 16276);
                z2 = false;
            } else {
                interfaceC6123mk4 = interfaceC6123mk7;
                c6536oI4 = c6536oI3;
                z2 = false;
            }
            c7639sQ.r(z2);
            C3952ee1 c3952ee2 = (C3952ee1) interfaceC6123mk16.getValue();
            if (c3952ee2 != null) {
                c7639sQ.b0(2019916508);
                Object objQ8 = c7639sQ.Q();
                if (objQ8 == c6536oI4) {
                    interfaceC6123mk5 = interfaceC6123mk16;
                    objQ8 = new C5372jx2(interfaceC6123mk5, 17);
                    c7639sQ.l0(objQ8);
                } else {
                    interfaceC6123mk5 = interfaceC6123mk16;
                }
                c7639sQ.r(z2);
                Q93.a((InterfaceC0035Ai0) objQ8, ZF2.m(-781624929, c7639sQ, new C3945ed(c3639dU, c2628Zg3, context, (Object) c3952ee2, interfaceC6123mk4, interfaceC6123mk5, 11)), null, ZF2.m(-1612278563, c7639sQ, new C2116Ui2(interfaceC6123mk5, 5)), null, UP.r, ZF2.m(1436708282, c7639sQ, new C9009xX1(c3952ee2, 17)), null, 0L, 0L, 0L, 0L, 0.0f, null, c7639sQ, 1772598, 0, 16276);
            }
        }
        BO1 bo1V3 = c7639sQ.v();
        if (bo1V3 != null) {
            bo1V3.d = new U60(i, 3, j, interfaceC0035Ai0);
        }
    }

    public static final void c(C2837aU0 c2837aU0, long j, C7038q92 c7038q92, C1591Ph1 c1591Ph1, C7639sQ c7639sQ, int i) {
        c7639sQ.d0(-1482010337);
        float f = 14;
        AbstractC4743hb3.a(d.d(C2527Yh1.b, 1.0f), j, 18, new C2175Ux1(f, f, f, f), ZF2.m(204295180, c7639sQ, new C2411Xe1(j, c7038q92, c2837aU0, c1591Ph1)), c7639sQ, (i & 112) | 28038, 0);
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C5448kE(c2837aU0, j, c7038q92, c1591Ph1, i, 5);
        }
    }

    public static final void d(C3952ee1 c3952ee1, long j, String str, InterfaceC0035Ai0 interfaceC0035Ai0, InterfaceC0035Ai0 interfaceC0035Ai1, C7639sQ c7639sQ, int i) {
        int i2;
        c7639sQ.d0(1915559316);
        if ((i & 14) == 0) {
            i2 = (c7639sQ.g(c3952ee1) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= c7639sQ.f(j) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= c7639sQ.g(str) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i & 7168) == 0) {
            i2 |= c7639sQ.i(interfaceC0035Ai0) ? 2048 : 1024;
        }
        if ((57344 & i) == 0) {
            i2 |= c7639sQ.i(interfaceC0035Ai1) ? 16384 : 8192;
        }
        if ((46811 & i2) == 9362 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            float f = 14;
            AbstractC4743hb3.a(d.d(C2527Yh1.b, 1.0f), j, 18, new C2175Ux1(f, f, f, f), ZF2.m(1091827137, c7639sQ, new Q91(c3952ee1, str, j, interfaceC0035Ai0, interfaceC0035Ai1, 2)), c7639sQ, (i2 & 112) | 28038, 0);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new R91(c3952ee1, j, str, interfaceC0035Ai0, interfaceC0035Ai1, i, 3);
        }
    }

    public static final void e(String str, long j, InterfaceC0035Ai0 interfaceC0035Ai0, C7639sQ c7639sQ, int i) {
        int i2;
        c7639sQ.d0(1041428609);
        if ((i & 14) == 0) {
            i2 = (c7639sQ.g(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= c7639sQ.f(j) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= c7639sQ.i(interfaceC0035Ai0) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i2 & 731) == 146 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            InterfaceC3170bi1 interfaceC3170bi1N = androidx.compose.foundation.layout.a.n(a.e(AbstractC7183qh3.a(C2527Yh1.b, RW1.b(14)), false, null, null, interfaceC0035Ai0, 7), 12, 8);
            InterfaceC2611Zc1 interfaceC2611Zc1E = AbstractC1837Rr.e(C8289uq0.S, false);
            int i3 = c7639sQ.P;
            AB1 ab1N = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1N);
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
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i3))) {
                AbstractC6494o8.n(i3, c7639sQ, i3, mp);
            }
            Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
            DA2.b(str, null, j, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f), c7639sQ, (i2 & 14) | ((i2 << 3) & 896), 0, 65530);
            c7639sQ.r(true);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new P91(str, j, interfaceC0035Ai0, i, 3);
        }
    }

    public static final int f(InterfaceC6123mk1 interfaceC6123mk1) {
        return ((Number) interfaceC6123mk1.getValue()).intValue();
    }

    public static void g(int i) {
        if (new ZB0(2, 36, 1).e(i)) {
            return;
        }
        StringBuilder sbH = AbstractC6079mb1.h("radix ", i, " was not in valid range ");
        sbH.append(new ZB0(2, 36, 1));
        throw new IllegalArgumentException(sbH.toString());
    }

    public static boolean h(char c, char c2, boolean z) {
        if (c == c2) {
            return true;
        }
        if (!z) {
            return false;
        }
        char upperCase = Character.toUpperCase(c);
        char upperCase2 = Character.toUpperCase(c2);
        return upperCase == upperCase2 || Character.toLowerCase(upperCase) == Character.toLowerCase(upperCase2);
    }

    public static final int i(Layout layout, int i, boolean z) {
        if (i <= 0) {
            return 0;
        }
        if (i >= layout.getText().length()) {
            return layout.getLineCount() - 1;
        }
        int lineForOffset = layout.getLineForOffset(i);
        int lineStart = layout.getLineStart(lineForOffset);
        int lineEnd = layout.getLineEnd(lineForOffset);
        if (lineStart != i && lineEnd != i) {
            return lineForOffset;
        }
        if (lineStart == i) {
            return z ? lineForOffset - 1 : lineForOffset;
        }
        return z ? lineForOffset : lineForOffset + 1;
    }

    public static boolean j(char c) {
        return Character.isWhitespace(c) || Character.isSpaceChar(c);
    }
}
