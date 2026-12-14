package defpackage;

import android.content.res.Configuration;
import android.net.Uri;
import androidx.compose.foundation.a;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.d;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.security.crypto.MasterKey;
import com.getmaya.android.R;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.TextStyle;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/* JADX INFO: renamed from: Zr0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2670Zr0 {
    public static final List a = AbstractC6820pM.i(new C7866tF2("⛈️", "Thunderstorm", AbstractC6726p03.s0()), new C7866tF2("🌩️", "Thunderstorm", AbstractC6726p03.s0()), new C7866tF2("🌧️", "Rain", AbstractC6726p03.N()), new C7866tF2("🌦️", "Showers", AbstractC6726p03.N()), new C7866tF2("❄️", "Snow", AbstractC6726p03.z0()), new C7866tF2("🌫️", "Fog", AbstractC6726p03.z0()), new C7866tF2("☀️", "Clear", AbstractC6726p03.v0()), new C7866tF2("⛅", "Partly cloudy", AbstractC6726p03.z0()), new C7866tF2("☁️", "Cloudy", AbstractC6726p03.z0()));

    public static final void a(long j, boolean z, C7639sQ c7639sQ, int i) {
        c7639sQ.d0(-1862786432);
        int i2 = (i & 14) == 0 ? (c7639sQ.f(j) ? 4 : 2) | i : i;
        if ((i & 112) == 0) {
            i2 |= c7639sQ.h(z) ? 32 : 16;
        }
        if ((i2 & 91) == 18 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            BA0 ba0H = AbstractC9048xf3.h(0, c7639sQ, "spotlight");
            C9184yA0 c9184yA0C = AbstractC9048xf3.c(ba0H, 0.85f, 1.0f, Ea3.d(Ea3.h(4200, 0, AbstractC6207n40.a, 2), 2, 4), "breathe", c7639sQ, 29112, 0);
            C9184yA0 c9184yA0C2 = AbstractC9048xf3.c(ba0H, 0.0f, 1.0f, Ea3.d(Ea3.h(11000, 0, AbstractC6207n40.d, 2), 0, 6), "drift", c7639sQ, 29112, 0);
            c7639sQ.b0(-1512555537);
            Object objQ = c7639sQ.Q();
            Object obj = objQ;
            if (objQ == C6300nQ.a) {
                ArrayList arrayList = new ArrayList(14);
                for (int i3 = 0; i3 < 14; i3++) {
                    PN1.O.getClass();
                    AbstractC5918m0 abstractC5918m0 = PN1.P;
                    arrayList.add(new C7866tF2(Float.valueOf(abstractC5918m0.d()), Float.valueOf(abstractC5918m0.d()), Float.valueOf((abstractC5918m0.d() * 1.6f) + 1.1f)));
                }
                c7639sQ.l0(arrayList);
                obj = arrayList;
            }
            c7639sQ.r(false);
            AbstractC6106mg3.a(d.c, new C1838Rr0(z, j, (List) obj, c9184yA0C, c9184yA0C2), c7639sQ, 6);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C1942Sr0(i, j, z);
        }
    }

    public static final void b(long j, InterfaceC0139Bi0 interfaceC0139Bi0, InterfaceC0555Fi0 interfaceC0555Fi0, C7639sQ c7639sQ, int i) {
        int i2;
        C6536oI c6536oI;
        int i3;
        InterfaceC6123mk1 interfaceC6123mk1;
        boolean z;
        InterfaceC6123mk1 interfaceC6123mk2;
        C7639sQ c7639sQ2 = c7639sQ;
        c7639sQ2.d0(-1016675071);
        if ((i & 14) == 0) {
            i2 = (c7639sQ2.f(j) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= c7639sQ2.i(interfaceC0139Bi0) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= c7639sQ2.i(interfaceC0555Fi0) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        int i4 = i2;
        if ((i4 & 731) == 146 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            c7639sQ2.b0(-2048597251);
            Object objQ = c7639sQ.Q();
            C6536oI c6536oI2 = C6300nQ.a;
            H53 h53 = H53.Y;
            if (objQ == c6536oI2) {
                objQ = T03.h("", h53);
                c7639sQ2.l0(objQ);
            }
            InterfaceC6123mk1 interfaceC6123mk3 = (InterfaceC6123mk1) objQ;
            Object objI = AbstractC9355yo2.i(-2048595451, c7639sQ2, false);
            if (objI == c6536oI2) {
                objI = T03.h(null, h53);
                c7639sQ2.l0(objI);
            }
            InterfaceC6123mk1 interfaceC6123mk4 = (InterfaceC6123mk1) objI;
            c7639sQ2.r(false);
            I2 i5 = new I2(1);
            c7639sQ2.b0(-2048590868);
            Object objQ2 = c7639sQ.Q();
            if (objQ2 == c6536oI2) {
                objQ2 = new C1770Ra0(interfaceC6123mk4, 9);
                c7639sQ2.l0(objQ2);
            }
            c7639sQ2.r(false);
            BU0 bu0G = AbstractC7837t83.g(i5, (InterfaceC0139Bi0) objQ2, c7639sQ2, 56);
            C2527Yh1 c2527Yh1 = C2527Yh1.b;
            InterfaceC3170bi1 interfaceC3170bi1D = d.d(c2527Yh1, 1.0f);
            MM mmA = KM.a(AbstractC8255ui.c, C8289uq0.a0, c7639sQ2, 0);
            int i6 = c7639sQ2.P;
            AB1 ab1N = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ2, interfaceC3170bi1D);
            InterfaceC5228jQ.g.getClass();
            C4643hD0 c4643hD0 = C4962iQ.b;
            boolean z2 = c7639sQ2.a instanceof InterfaceC5041ii;
            if (!z2) {
                AbstractC2904ai3.m();
                throw null;
            }
            c7639sQ.f0();
            if (c7639sQ2.O) {
                c7639sQ2.m(c4643hD0);
            } else {
                c7639sQ.o0();
            }
            MP mp = C4962iQ.f;
            Ve3.g(c7639sQ2, mp, mmA);
            MP mp2 = C4962iQ.e;
            Ve3.g(c7639sQ2, mp2, ab1N);
            MP mp3 = C4962iQ.g;
            if (c7639sQ2.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i6))) {
                AbstractC6494o8.n(i6, c7639sQ2, i6, mp3);
            }
            MP mp4 = C4962iQ.d;
            Ve3.g(c7639sQ2, mp4, interfaceC3170bi1C);
            c7639sQ2.b0(1845248696);
            if (((Uri) interfaceC6123mk4.getValue()) != null) {
                InterfaceC3170bi1 interfaceC3170bi1A = AbstractC7183qh3.a(c2527Yh1, RW1.b(999));
                C4506gi c4506gi = C4506gi.a;
                c4506gi.a();
                InterfaceC3170bi1 interfaceC3170bi1B = a.b(interfaceC3170bi1A, C8427vM.b(0.42f, C4506gi.c().i), AbstractC5416k63.a);
                c7639sQ2.b0(1845255540);
                Object objQ3 = c7639sQ.Q();
                if (objQ3 == c6536oI2) {
                    objQ3 = new C1151Lb0(interfaceC6123mk4, 12);
                    c7639sQ2.l0(objQ3);
                }
                c7639sQ2.r(false);
                InterfaceC3170bi1 interfaceC3170bi1E = a.e(interfaceC3170bi1B, false, null, null, (InterfaceC0035Ai0) objQ3, 7);
                float f = AbstractC7156qc1.c;
                float f2 = AbstractC7156qc1.b;
                InterfaceC3170bi1 interfaceC3170bi1N = androidx.compose.foundation.layout.a.n(interfaceC3170bi1E, f, f2);
                C3118bX1 c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.a, C8289uq0.Y, c7639sQ2, 48);
                int i7 = c7639sQ2.P;
                AB1 ab1N2 = c7639sQ.n();
                InterfaceC3170bi1 interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ2, interfaceC3170bi1N);
                if (!z2) {
                    AbstractC2904ai3.m();
                    throw null;
                }
                c7639sQ.f0();
                if (c7639sQ2.O) {
                    c7639sQ2.m(c4643hD0);
                } else {
                    c7639sQ.o0();
                }
                Ve3.g(c7639sQ2, mp, c3118bX1B);
                Ve3.g(c7639sQ2, mp2, ab1N2);
                if (c7639sQ2.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i7))) {
                    AbstractC6494o8.n(i7, c7639sQ2, i7, mp3);
                }
                Ve3.g(c7639sQ2, mp4, interfaceC3170bi1C2);
                AbstractC3760dw0.a(AbstractC6726p03.O(), null, d.l(c2527Yh1, 14), j, c7639sQ, ((i4 << 9) & 7168) | 432, 0);
                AbstractC4857i13.a(c7639sQ2, d.p(c2527Yh1, f2));
                String strI = AbstractC5952m63.i(R.string.shell_home_image_attached, c7639sQ2);
                ZA2 za2B0 = C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f);
                c4506gi.a();
                i3 = i4;
                c6536oI = c6536oI2;
                interfaceC6123mk1 = interfaceC6123mk3;
                DA2.b(strI, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B0, c7639sQ, 0, 0, 65530);
                c7639sQ2 = c7639sQ;
                z = true;
                c7639sQ2.r(true);
                AbstractC4857i13.a(c7639sQ2, d.f(c2527Yh1, f2));
            } else {
                c6536oI = c6536oI2;
                i3 = i4;
                interfaceC6123mk1 = interfaceC6123mk3;
                z = true;
            }
            c7639sQ2.r(false);
            String str = (String) interfaceC6123mk1.getValue();
            c7639sQ2.b0(1845281867);
            Object objQ4 = c7639sQ.Q();
            C6536oI c6536oI3 = c6536oI;
            if (objQ4 == c6536oI3) {
                interfaceC6123mk2 = interfaceC6123mk1;
                objQ4 = new C1770Ra0(interfaceC6123mk2, 8);
                c7639sQ2.l0(objQ4);
            } else {
                interfaceC6123mk2 = interfaceC6123mk1;
            }
            InterfaceC0139Bi0 interfaceC0139Bi1 = (InterfaceC0139Bi0) objQ4;
            c7639sQ2.r(false);
            c7639sQ2.b0(1845283047);
            int i8 = i3;
            boolean z3 = ((i8 & 896) == 256 ? z : false) | ((i8 & 112) == 32 ? z : false);
            Object objQ5 = c7639sQ.Q();
            if (z3 || objQ5 == c6536oI3) {
                C8637w8 c8637w8 = new C8637w8(17, interfaceC0555Fi0, interfaceC0139Bi0, interfaceC6123mk2, interfaceC6123mk4, false);
                c7639sQ2.l0(c8637w8);
                objQ5 = c8637w8;
            }
            InterfaceC0035Ai0 interfaceC0035Ai0 = (InterfaceC0035Ai0) objQ5;
            c7639sQ2.r(false);
            boolean z4 = ((Uri) interfaceC6123mk4.getValue()) != null ? z : false;
            C8518vh c8518vh = new C8518vh(bu0G, 13);
            C4506gi c4506gi2 = C4506gi.a;
            c4506gi2.a();
            long jB = C8427vM.b(0.42f, C4506gi.c().i);
            c4506gi2.a();
            AbstractC7529s03.c(str, interfaceC0139Bi1, interfaceC0035Ai0, j, z4, c8518vh, null, false, 0, false, jB, C8427vM.b(0.55f, C4506gi.c().j), c7639sQ, ((i8 << 9) & 7168) | 48, 0, 960);
            c7639sQ.r(true);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C1665Qa(j, interfaceC0139Bi0, interfaceC0555Fi0, i);
        }
    }

    public static final void c(String str, int i, C6986pz0 c6986pz0, String str2, C7639sQ c7639sQ, int i2) {
        int i3;
        int i4;
        boolean z;
        boolean z2;
        C6536oI c6536oI;
        C4643hD0 c4643hD0;
        C4643hD0 c4643hD1;
        C2527Yh1 c2527Yh1;
        boolean z3;
        c7639sQ.d0(-2091468417);
        if ((i2 & 14) == 0) {
            i3 = (c7639sQ.g(str) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 112) == 0) {
            i3 |= c7639sQ.e(i) ? 32 : 16;
        }
        if ((i2 & 896) == 0) {
            i3 |= c7639sQ.g(c6986pz0) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i2 & 7168) == 0) {
            i3 |= c7639sQ.g(str2) ? 2048 : 1024;
        }
        int i5 = i3;
        if ((i5 & 5851) == 1170 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            C2527Yh1 c2527Yh2 = C2527Yh1.b;
            InterfaceC3170bi1 interfaceC3170bi1D = d.d(c2527Yh2, 1.0f);
            Ki3 ki3 = AbstractC8255ui.a;
            C3118bX1 c3118bX1B = AbstractC2850aX1.b(ki3, C8289uq0.X, c7639sQ, 0);
            int i6 = c7639sQ.P;
            AB1 ab1N = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1D);
            InterfaceC5228jQ.g.getClass();
            C4643hD0 c4643hD2 = C4962iQ.b;
            boolean z4 = c7639sQ.a instanceof InterfaceC5041ii;
            if (!z4) {
                AbstractC2904ai3.m();
                throw null;
            }
            c7639sQ.f0();
            if (c7639sQ.O) {
                c7639sQ.m(c4643hD2);
            } else {
                c7639sQ.o0();
            }
            MP mp = C4962iQ.f;
            Ve3.g(c7639sQ, mp, c3118bX1B);
            MP mp2 = C4962iQ.e;
            Ve3.g(c7639sQ, mp2, ab1N);
            MP mp3 = C4962iQ.g;
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i6))) {
                AbstractC6494o8.n(i6, c7639sQ, i6, mp3);
            }
            MP mp4 = C4962iQ.d;
            Ve3.g(c7639sQ, mp4, interfaceC3170bi1C);
            if (1.0f <= 0.0d) {
                throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
            }
            LayoutWeightElement layoutWeightElement = new LayoutWeightElement(AbstractC9316yf3.e(1.0f, Float.MAX_VALUE), true);
            C6536oI c6536oI2 = AbstractC8255ui.c;
            MM mmA = KM.a(c6536oI2, C8289uq0.a0, c7639sQ, 0);
            int i7 = c7639sQ.P;
            AB1 ab1N2 = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ, layoutWeightElement);
            if (!z4) {
                AbstractC2904ai3.m();
                throw null;
            }
            c7639sQ.f0();
            if (c7639sQ.O) {
                c7639sQ.m(c4643hD2);
            } else {
                c7639sQ.o0();
            }
            Ve3.g(c7639sQ, mp, mmA);
            Ve3.g(c7639sQ, mp2, ab1N2);
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i7))) {
                AbstractC6494o8.n(i7, c7639sQ, i7, mp3);
            }
            Ve3.g(c7639sQ, mp4, interfaceC3170bi1C2);
            int hour = LocalTime.now().getHour();
            if (hour < 5) {
                i4 = R.string.shell_home_greet_late;
            } else if (hour < 12) {
                i4 = R.string.shell_home_greet_morning;
            } else if (hour < 17) {
                i4 = R.string.shell_home_greet_afternoon;
            } else {
                i4 = hour < 21 ? R.string.shell_home_greet_evening : R.string.shell_home_greet_night;
            }
            String strI = AbstractC5952m63.i(i4, c7639sQ);
            ZA2 za2S = C6536oI.S();
            C4506gi c4506gi = C4506gi.a;
            c4506gi.a();
            DA2.b(strI, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2S, c7639sQ, 0, 0, 65530);
            c7639sQ.b0(735058462);
            String strI2 = AbstractC8011tn2.o(str) ? AbstractC5952m63.i(R.string.shell_home_name_fallback, c7639sQ) : str;
            c7639sQ.r(false);
            ZA2 za2O = C6536oI.O();
            c4506gi.a();
            DA2.b(strI2, null, C4506gi.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2O, c7639sQ, 0, 0, 65530);
            c7639sQ.b0(735064163);
            if (!AbstractC8011tn2.o(str2)) {
                AbstractC4857i13.a(c7639sQ, d.f(c2527Yh2, AbstractC7156qc1.b));
            }
            c7639sQ.r(false);
            c7639sQ.b0(735067179);
            if (!AbstractC8011tn2.o(str2)) {
                C3118bX1 c3118bX1B2 = AbstractC2850aX1.b(ki3, C8289uq0.Y, c7639sQ, 48);
                int i8 = c7639sQ.P;
                AB1 ab1N3 = c7639sQ.n();
                InterfaceC3170bi1 interfaceC3170bi1C3 = AbstractC3172bi3.c(c7639sQ, c2527Yh2);
                if (!z4) {
                    AbstractC2904ai3.m();
                    throw null;
                }
                c7639sQ.f0();
                if (c7639sQ.O) {
                    c4643hD1 = c4643hD2;
                    c7639sQ.m(c4643hD1);
                } else {
                    c4643hD1 = c4643hD2;
                    c7639sQ.o0();
                }
                Ve3.g(c7639sQ, mp, c3118bX1B2);
                Ve3.g(c7639sQ, mp2, ab1N3);
                if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i8))) {
                    AbstractC6494o8.n(i8, c7639sQ, i8, mp3);
                }
                Ve3.g(c7639sQ, mp4, interfaceC3170bi1C3);
                c7639sQ.b0(-1774759876);
                if (c6986pz0 != null) {
                    c4506gi.a();
                    c6536oI = c6536oI2;
                    c2527Yh1 = c2527Yh2;
                    z3 = false;
                    AbstractC3760dw0.a(c6986pz0, null, d.l(c2527Yh2, 14), C4506gi.c().q, c7639sQ, ((i5 >> 6) & 14) | 432, 0);
                    AbstractC4857i13.a(c7639sQ, d.p(c2527Yh1, AbstractC7156qc1.b));
                } else {
                    c2527Yh1 = c2527Yh2;
                    z3 = false;
                    c6536oI = c6536oI2;
                }
                c7639sQ.r(z3);
                ZA2 za2B0 = C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f);
                c4506gi.a();
                c2527Yh2 = c2527Yh1;
                z = z3;
                c4643hD0 = c4643hD1;
                DA2.b(str2, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B0, c7639sQ, (i5 >> 9) & 14, 0, 65530);
                z2 = true;
                c7639sQ.r(true);
            } else {
                mp = mp;
                mp2 = mp2;
                z = false;
                z2 = true;
                c6536oI = c6536oI2;
                c4643hD0 = c4643hD2;
            }
            c7639sQ.r(z);
            c7639sQ.r(z2);
            AbstractC4857i13.a(c7639sQ, d.p(c2527Yh2, AbstractC7156qc1.c));
            MM mmA2 = KM.a(c6536oI, C8289uq0.c0, c7639sQ, 48);
            int i9 = c7639sQ.P;
            AB1 ab1N4 = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C4 = AbstractC3172bi3.c(c7639sQ, c2527Yh2);
            if (!z4) {
                AbstractC2904ai3.m();
                throw null;
            }
            c7639sQ.f0();
            if (c7639sQ.O) {
                c7639sQ.m(c4643hD0);
            } else {
                c7639sQ.o0();
            }
            Ve3.g(c7639sQ, mp, mmA2);
            Ve3.g(c7639sQ, mp2, ab1N4);
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i9))) {
                AbstractC6494o8.n(i9, c7639sQ, i9, mp3);
            }
            Ve3.g(c7639sQ, mp4, interfaceC3170bi1C4);
            c7639sQ.b0(735095779);
            if (i > 0) {
                C6986pz0 c6986pz0B = Ze3.b();
                String strValueOf = String.valueOf(i);
                String strI3 = AbstractC5952m63.i(R.string.shell_home_energy, c7639sQ);
                c4506gi.a();
                AbstractC8333v03.a(c6986pz0B, strValueOf, null, strI3, C4506gi.c().m, null, c7639sQ, 0, 36);
            }
            AbstractC9355yo2.l(c7639sQ, z, z2, z2);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C2185Va(str, i, c6986pz0, str2, i2, 3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:203:0x02d2  */
    /* JADX WARN: Code duplicated, block: B:206:0x02ea  */
    /* JADX WARN: Code duplicated, block: B:209:0x02fb  */
    /* JADX WARN: Code duplicated, block: B:212:0x0313  */
    /* JADX WARN: Code duplicated, block: B:215:0x033e  */
    /* JADX WARN: Code duplicated, block: B:218:0x034f  */
    /* JADX WARN: Code duplicated, block: B:220:0x0377  */
    /* JADX WARN: Code duplicated, block: B:222:0x037b  */
    /* JADX WARN: Code duplicated, block: B:225:0x038c  */
    /* JADX WARN: Code duplicated, block: B:229:0x03bb  */
    /* JADX WARN: Code duplicated, block: B:232:0x03e5  */
    /* JADX WARN: Code duplicated, block: B:233:0x03ef  */
    /* JADX WARN: Code duplicated, block: B:236:0x0411  */
    /* JADX WARN: Code duplicated, block: B:237:0x041d  */
    /* JADX WARN: Code duplicated, block: B:240:0x0440  */
    /* JADX WARN: Code duplicated, block: B:243:0x0476  */
    /* JADX WARN: Code duplicated, block: B:245:0x047d  */
    /* JADX WARN: Code duplicated, block: B:246:0x0481  */
    /* JADX WARN: Code duplicated, block: B:251:0x04a4  */
    /* JADX WARN: Code duplicated, block: B:254:0x04d7  */
    /* JADX WARN: Code duplicated, block: B:256:0x04de  */
    /* JADX WARN: Code duplicated, block: B:257:0x04e2  */
    /* JADX WARN: Code duplicated, block: B:262:0x04fd  */
    /* JADX WARN: Code duplicated, block: B:265:0x051a  */
    /* JADX WARN: Code duplicated, block: B:266:0x051c  */
    /* JADX WARN: Code duplicated, block: B:272:0x052b  */
    /* JADX WARN: Code duplicated, block: B:275:0x0694  */
    /* JADX WARN: Code duplicated, block: B:277:0x069b  */
    /* JADX WARN: Code duplicated, block: B:279:0x06a1  */
    /* JADX WARN: Code duplicated, block: B:284:0x06bf  */
    /* JADX WARN: Code duplicated, block: B:290:0x06db  */
    /* JADX WARN: Code duplicated, block: B:291:0x06e0  */
    /* JADX WARN: Code duplicated, block: B:294:0x06e8 A[PHI: r9
  0x06e8: PHI (r9v18 pz0) = (r9v15 pz0), (r9v19 pz0) binds: [B:297:0x06f0, B:293:0x06e4] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:295:0x06ec A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:296:0x06ee  */
    /* JADX WARN: Code duplicated, block: B:299:0x06f3  */
    /* JADX WARN: Code duplicated, block: B:301:0x07d9  */
    /* JADX WARN: Code duplicated, block: B:303:0x07e7  */
    /* JADX WARN: Code duplicated, block: B:309:0x0812  */
    /* JADX WARN: Code duplicated, block: B:310:0x0814  */
    /* JADX WARN: Code duplicated, block: B:313:0x081b  */
    /* JADX WARN: Code duplicated, block: B:315:0x081e  */
    /* JADX WARN: Code duplicated, block: B:317:0x0821  */
    /* JADX WARN: Code duplicated, block: B:319:0x0824  */
    /* JADX WARN: Code duplicated, block: B:321:0x0827  */
    /* JADX WARN: Code duplicated, block: B:323:0x0833  */
    /* JADX WARN: Code duplicated, block: B:325:0x083c  */
    /* JADX WARN: Code duplicated, block: B:326:0x0844  */
    /* JADX WARN: Code duplicated, block: B:328:0x084d  */
    /* JADX WARN: Code duplicated, block: B:330:0x085a  */
    /* JADX WARN: Code duplicated, block: B:332:0x0865  */
    /* JADX WARN: Code duplicated, block: B:333:0x086d  */
    /* JADX WARN: Code duplicated, block: B:338:0x0897  */
    /* JADX WARN: Code duplicated, block: B:340:0x089a  */
    /* JADX WARN: Code duplicated, block: B:341:0x08a5  */
    /* JADX WARN: Code duplicated, block: B:345:0x08d2  */
    /* JADX WARN: Code duplicated, block: B:347:0x08ed  */
    /* JADX WARN: Code duplicated, block: B:349:0x08f4  */
    /* JADX WARN: Code duplicated, block: B:351:0x08fa  */
    /* JADX WARN: Code duplicated, block: B:354:0x0908  */
    /* JADX WARN: Code duplicated, block: B:356:0x0916  */
    /* JADX WARN: Code duplicated, block: B:359:0x092d  */
    /* JADX WARN: Code duplicated, block: B:361:0x0932  */
    /* JADX WARN: Code duplicated, block: B:364:0x094c  */
    /* JADX WARN: Code duplicated, block: B:367:0x096e  */
    /* JADX WARN: Code duplicated, block: B:369:0x098e  */
    /* JADX WARN: Code duplicated, block: B:372:0x09ba  */
    /* JADX WARN: Code duplicated, block: B:374:0x09c1  */
    /* JADX WARN: Code duplicated, block: B:375:0x09c5  */
    /* JADX WARN: Code duplicated, block: B:378:0x09d2  */
    /* JADX WARN: Code duplicated, block: B:380:0x09e0  */
    /* JADX WARN: Code duplicated, block: B:383:0x0a24  */
    /* JADX WARN: Code duplicated, block: B:386:0x0a46  */
    /* JADX WARN: Code duplicated, block: B:389:0x0a61  */
    /* JADX WARN: Code duplicated, block: B:390:0x0a63  */
    /* JADX WARN: Code duplicated, block: B:392:0x0a69  */
    /* JADX WARN: Code duplicated, block: B:394:0x0a6e  */
    /* JADX WARN: Code duplicated, block: B:397:0x0a88  */
    /* JADX WARN: Code duplicated, block: B:399:0x0acf  */
    /* JADX WARN: Code duplicated, block: B:401:0x0ad4  */
    /* JADX WARN: Code duplicated, block: B:403:0x0ae0  */
    /* JADX WARN: Code duplicated, block: B:405:0x0ae5  */
    /* JADX WARN: Code duplicated, block: B:407:0x0aea  */
    /* JADX WARN: Code duplicated, block: B:411:? A[RETURN, SYNTHETIC] */
    public static final void d(EnumC5004ia1 enumC5004ia1, EnumC5004ia1 enumC5004ia2, List list, EnumC6382ni1 enumC6382ni1, boolean z, float f, boolean z2, boolean z3, String str, EnumC4104fC1 enumC4104fC1, String str2, int i, EnumC0400Dv1 enumC0400Dv1, EnumC1543Ov1 enumC1543Ov1, C3752du0 c3752du0, boolean z4, String str3, C7121qU0 c7121qU0, InterfaceC0035Ai0 interfaceC0035Ai0, InterfaceC0139Bi0 interfaceC0139Bi0, boolean z5, InterfaceC0035Ai0 interfaceC0035Ai1, InterfaceC0139Bi0 interfaceC0139Bi1, InterfaceC0555Fi0 interfaceC0555Fi0, C7639sQ c7639sQ, int i2, int i3, int i4) {
        int i5;
        int i6;
        int i7;
        C6536oI c6536oI;
        Object next;
        String str4;
        NR2 nr2;
        Object objI;
        H53 h53;
        InterfaceC6123mk1 interfaceC6123mk1;
        Object objI2;
        InterfaceC6123mk1 interfaceC6123mk2;
        Object objI3;
        InterfaceC6123mk1 interfaceC6123mk3;
        Object objI4;
        InterfaceC6123mk1 interfaceC6123mk4;
        int iFloatValue;
        int iFloatValue2;
        Object objQ;
        InterfaceC6123mk1 interfaceC6123mk5;
        boolean zE;
        Object objQ2;
        T30 t30E;
        InterfaceC2232Vl2 interfaceC2232Vl2A;
        T30 t30E2;
        InterfaceC2232Vl2 interfaceC2232Vl2A2;
        C2527Yh1 c2527Yh1;
        FillElement fillElement;
        Object objQ3;
        C1413Np c1413Np;
        InterfaceC2611Zc1 interfaceC2611Zc1E;
        int i8;
        AB1 ab1N;
        InterfaceC3170bi1 interfaceC3170bi1C;
        C4643hD0 c4643hD0;
        InterfaceC5041ii interfaceC5041ii;
        MP mp;
        MP mp2;
        MP mp3;
        MP mp4;
        int i9;
        int i10;
        int i11;
        InterfaceC2611Zc1 interfaceC2611Zc1E2;
        int i12;
        AB1 ab1N2;
        InterfaceC3170bi1 interfaceC3170bi1C2;
        boolean z6;
        boolean z7;
        Object objQ4;
        long j;
        C6536oI c6536oI2;
        C1206Lp c1206Lp;
        C6536oI c6536oI3;
        MM mmA;
        int i13;
        AB1 ab1N3;
        InterfaceC3170bi1 interfaceC3170bi1C3;
        MP mp5;
        float f2;
        C6986pz0 c6986pz0B;
        boolean z8;
        int iOrdinal;
        boolean z9;
        boolean z10;
        int i14;
        int i15;
        int i16;
        int i17;
        String strC;
        MP mp6;
        Object objQ5;
        Object objQ6;
        MM mmA2;
        int i18;
        AB1 ab1N4;
        InterfaceC3170bi1 interfaceC3170bi1C4;
        boolean zBooleanValue;
        float f3;
        C5 c5O;
        int i19;
        float f4;
        BO1 bo1V;
        InterfaceC2611Zc1 interfaceC2611Zc1E3;
        int i20;
        AB1 ab1N5;
        InterfaceC3170bi1 interfaceC3170bi1C5;
        String strC2 = "";
        C6536oI c6536oI4 = C6300nQ.a;
        c7639sQ.d0(-1165637916);
        if ((i2 & 14) == 0) {
            i5 = (c7639sQ.g(enumC5004ia1) ? 4 : 2) | i2;
        } else {
            i5 = i2;
        }
        if ((i2 & 112) == 0) {
            i5 |= c7639sQ.g(enumC5004ia2) ? 32 : 16;
        }
        if ((i2 & 7168) == 0) {
            i5 |= c7639sQ.g(enumC6382ni1) ? 2048 : 1024;
        }
        if ((i2 & 57344) == 0) {
            i5 |= c7639sQ.h(z) ? 16384 : 8192;
        }
        if ((i2 & 458752) == 0) {
            i5 |= c7639sQ.d(f) ? 131072 : 65536;
        }
        if ((i2 & 3670016) == 0) {
            i5 |= c7639sQ.h(z2) ? 1048576 : 524288;
        }
        if ((i2 & 29360128) == 0) {
            i5 |= c7639sQ.h(z3) ? 8388608 : 4194304;
        }
        if ((i2 & 234881024) == 0) {
            i5 |= c7639sQ.g(str) ? 67108864 : 33554432;
        }
        if ((i2 & 1879048192) == 0) {
            i5 |= c7639sQ.g(enumC4104fC1) ? 536870912 : 268435456;
        }
        int i21 = i5;
        if ((i3 & 14) == 0) {
            i6 = i3 | (c7639sQ.g(str2) ? 4 : 2);
        } else {
            i6 = i3;
        }
        if ((i3 & 112) == 0) {
            i6 |= c7639sQ.e(i) ? 32 : 16;
        }
        if ((i3 & 896) == 0) {
            i6 |= c7639sQ.g(enumC0400Dv1) ? 256 : 128;
        }
        if ((i3 & 7168) == 0) {
            i6 |= c7639sQ.g(enumC1543Ov1) ? 2048 : 1024;
        }
        if ((i3 & 57344) == 0) {
            i6 |= c7639sQ.g(c3752du0) ? 16384 : 8192;
        }
        if ((i3 & 458752) == 0) {
            i6 |= c7639sQ.h(z4) ? 131072 : 65536;
        }
        if ((i3 & 3670016) == 0) {
            i6 |= c7639sQ.g(str3) ? 1048576 : 524288;
        }
        if ((i3 & 234881024) == 0) {
            i6 |= c7639sQ.i(interfaceC0035Ai0) ? 67108864 : 33554432;
        }
        if ((i3 & 1879048192) == 0) {
            i6 |= c7639sQ.i(interfaceC0139Bi0) ? 536870912 : 268435456;
        }
        if ((i4 & 14) == 0) {
            i7 = i4 | (c7639sQ.h(z5) ? 4 : 2);
        } else {
            i7 = i4;
        }
        if ((i4 & 112) == 0) {
            i7 |= c7639sQ.i(interfaceC0035Ai1) ? 32 : 16;
        }
        if ((i4 & 896) == 0) {
            i7 |= c7639sQ.i(interfaceC0139Bi1) ? 256 : 128;
        }
        if ((i4 & 7168) == 0) {
            i7 |= c7639sQ.i(interfaceC0555Fi0) ? 2048 : 1024;
        }
        c7639sQ.X();
        if ((i2 & 1) != 0 && !c7639sQ.D()) {
            c7639sQ.V();
        }
        c7639sQ.s();
        boolean z11 = (enumC5004ia1 == EnumC5004ia1.O || enumC5004ia1 == EnumC5004ia1.S) ? false : true;
        C5442kC1 c5442kC1D = AbstractC4743hb3.d(enumC4104fC1);
        c7639sQ.b0(307151707);
        boolean z12 = (i21 & 234881024) == 67108864;
        Object objQ7 = c7639sQ.Q();
        if (!z12) {
            c6536oI = c6536oI4;
            if (objQ7 == c6536oI) {
            }
            nr2 = (NR2) objQ7;
            objI = AbstractC9355yo2.i(307174599, c7639sQ, false);
            h53 = H53.Y;
            if (objI == c6536oI) {
                objI = T03.h(Float.valueOf(0.0f), h53);
                c7639sQ.l0(objI);
            }
            interfaceC6123mk1 = (InterfaceC6123mk1) objI;
            objI2 = AbstractC9355yo2.i(307176326, c7639sQ, false);
            if (objI2 == c6536oI) {
                objI2 = AbstractC7896tN0.f(0, h53, c7639sQ);
            }
            interfaceC6123mk2 = (InterfaceC6123mk1) objI2;
            objI3 = AbstractC9355yo2.i(307178087, c7639sQ, false);
            if (objI3 == c6536oI) {
                objI3 = T03.h(Float.valueOf(0.0f), h53);
                c7639sQ.l0(objI3);
            }
            interfaceC6123mk3 = (InterfaceC6123mk1) objI3;
            objI4 = AbstractC9355yo2.i(307179783, c7639sQ, false);
            if (objI4 == c6536oI) {
                objI4 = T03.h(Float.valueOf(0.0f), h53);
                c7639sQ.l0(objI4);
            }
            interfaceC6123mk4 = (InterfaceC6123mk1) objI4;
            c7639sQ.r(false);
            iFloatValue = (int) (((Number) interfaceC6123mk3.getValue()).floatValue() - ((Number) interfaceC6123mk1.getValue()).floatValue());
            if (iFloatValue < 0) {
                iFloatValue = 0;
            }
            if (((Number) interfaceC6123mk4.getValue()).floatValue() > 0.0f) {
                iFloatValue2 = (int) ((((Number) interfaceC6123mk1.getValue()).floatValue() + ((Number) interfaceC6123mk2.getValue()).intValue()) - ((Number) interfaceC6123mk4.getValue()).floatValue());
                if (iFloatValue2 < 0) {
                    iFloatValue2 = 0;
                }
            } else {
                iFloatValue2 = 0;
            }
            c7639sQ.b0(307192106);
            objQ = c7639sQ.Q();
            if (objQ == c6536oI) {
                objQ = T03.h(Boolean.FALSE, h53);
                c7639sQ.l0(objQ);
            }
            interfaceC6123mk5 = (InterfaceC6123mk1) objQ;
            c7639sQ.r(false);
            Integer numValueOf = Integer.valueOf(iFloatValue);
            Integer numValueOf2 = Integer.valueOf(iFloatValue2);
            c7639sQ.b0(307194594);
            zE = c7639sQ.e(iFloatValue) | c7639sQ.e(iFloatValue2);
            objQ2 = c7639sQ.Q();
            if (zE || objQ2 == c6536oI) {
                objQ2 = new C2046Tr0(iFloatValue, iFloatValue2, interfaceC6123mk5, null);
                c7639sQ.l0(objQ2);
            }
            c7639sQ.r(false);
            A03.f(numValueOf, numValueOf2, (InterfaceC0555Fi0) objQ2, c7639sQ);
            GY gy = (GY) c7639sQ.l(CQ.f);
            float fZ0 = gy.z0(iFloatValue);
            if (((Boolean) interfaceC6123mk5.getValue()).booleanValue()) {
                t30E = Ea3.h(300, 0, null, 6);
            } else {
                t30E = Ea3.e();
            }
            interfaceC2232Vl2A = AbstractC3143bd.a(fZ0, t30E, "orbTop", c7639sQ, 448, 8);
            float fZ1 = gy.z0(iFloatValue2);
            if (((Boolean) interfaceC6123mk5.getValue()).booleanValue()) {
                t30E2 = Ea3.h(300, 0, null, 6);
            } else {
                t30E2 = Ea3.e();
            }
            interfaceC2232Vl2A2 = AbstractC3143bd.a(fZ1, t30E2, "orbBottom", c7639sQ, 448, 8);
            c2527Yh1 = C2527Yh1.b;
            fillElement = d.c;
            c7639sQ.b0(307210328);
            objQ3 = c7639sQ.Q();
            if (objQ3 == c6536oI) {
                objQ3 = new C6201n3(interfaceC6123mk1, interfaceC6123mk2, 4);
                c7639sQ.l0(objQ3);
            }
            c7639sQ.r(false);
            InterfaceC3170bi1 interfaceC3170bi1D = androidx.compose.ui.layout.a.d(fillElement, (InterfaceC0139Bi0) objQ3);
            c1413Np = C8289uq0.O;
            interfaceC2611Zc1E = AbstractC1837Rr.e(c1413Np, false);
            i8 = c7639sQ.P;
            ab1N = c7639sQ.n();
            interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1D);
            InterfaceC5228jQ.g.getClass();
            c4643hD0 = C4962iQ.b;
            interfaceC5041ii = c7639sQ.a;
            if (interfaceC5041ii instanceof InterfaceC5041ii) {
                AbstractC2904ai3.m();
                throw null;
            }
            c7639sQ.f0();
            if (c7639sQ.O) {
                c7639sQ.m(c4643hD0);
            } else {
                c7639sQ.o0();
            }
            mp = C4962iQ.f;
            Ve3.g(c7639sQ, mp, interfaceC2611Zc1E);
            mp2 = C4962iQ.e;
            Ve3.g(c7639sQ, mp2, ab1N);
            mp3 = C4962iQ.g;
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i8))) {
                AbstractC6494o8.n(i8, c7639sQ, i8, mp3);
            }
            mp4 = C4962iQ.d;
            Ve3.g(c7639sQ, mp4, interfaceC3170bi1C);
            i9 = (i21 >> 27) & 14;
            i10 = i21 >> 6;
            i11 = i10 & 112;
            AbstractC4207fb3.d(enumC4104fC1, enumC6382ni1, z11, c7639sQ, i9 | i11);
            interfaceC2611Zc1E2 = AbstractC1837Rr.e(C8289uq0.S, false);
            i12 = c7639sQ.P;
            ab1N2 = c7639sQ.n();
            interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ, fillElement);
            if (interfaceC5041ii instanceof InterfaceC5041ii) {
                AbstractC2904ai3.m();
                throw null;
            }
            c7639sQ.f0();
            if (c7639sQ.O) {
                c7639sQ.m(c4643hD0);
            } else {
                c7639sQ.o0();
            }
            Ve3.g(c7639sQ, mp, interfaceC2611Zc1E2);
            Ve3.g(c7639sQ, mp2, ab1N2);
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i12))) {
                AbstractC6494o8.n(i12, c7639sQ, i12, mp3);
            }
            Ve3.g(c7639sQ, mp4, interfaceC3170bi1C2);
            a(c5442kC1D.d, z11, c7639sQ, 0);
            c7639sQ.b0(-1458013568);
            boolean zH = c7639sQ.h(z11);
            if ((i6 & 234881024) == 67108864) {
                z6 = true;
            } else {
                z6 = false;
            }
            z7 = zH | z6;
            objQ4 = c7639sQ.Q();
            if (z7 || objQ4 == c6536oI) {
                objQ4 = new C0174Br(4, interfaceC0035Ai0, z11);
                c7639sQ.l0(objQ4);
            }
            c7639sQ.r(false);
            boolean z13 = z11;
            j = c5442kC1D.a;
            c6536oI2 = c6536oI;
            AbstractC3672db3.a(enumC4104fC1, enumC5004ia2, enumC6382ni1, f, fillElement, z4, str3, (InterfaceC0035Ai0) objQ4, ZF2.m(1858139302, c7639sQ, new C2150Ur0(interfaceC2232Vl2A, interfaceC2232Vl2A2, enumC4104fC1, enumC5004ia2, enumC6382ni1, f, j, enumC0400Dv1, enumC1543Ov1, c3752du0, z3, z13, interfaceC0035Ai0)), c7639sQ, i9 | 100687872 | (i21 & 112) | ((i21 >> 3) & 896) | (i10 & 7168) | (i6 & 458752) | (i6 & 3670016));
            c7639sQ.r(true);
            Float fValueOf = Float.valueOf(0.0f);
            C4506gi c4506gi = C4506gi.a;
            c4506gi.a();
            C5911ly1 c5911ly1 = new C5911ly1(fValueOf, new C8427vM(C8427vM.b(0.78f, C4506gi.c().f)));
            Float fValueOf2 = Float.valueOf(0.18f);
            c4506gi.a();
            C5911ly1 c5911ly2 = new C5911ly1(fValueOf2, new C8427vM(C8427vM.b(0.1f, C4506gi.c().f)));
            C5911ly1 c5911ly3 = new C5911ly1(Float.valueOf(0.45f), new C8427vM(C8427vM.g));
            Float fValueOf3 = Float.valueOf(0.62f);
            c4506gi.a();
            C5911ly1 c5911ly4 = new C5911ly1(fValueOf3, new C8427vM(C8427vM.b(0.3f, C4506gi.c().f)));
            Float fValueOf4 = Float.valueOf(1.0f);
            c4506gi.a();
            AbstractC1837Rr.a(a.a(fillElement, C0675Gm0.e0(new C5911ly1[]{c5911ly1, c5911ly2, c5911ly3, c5911ly4, new C5911ly1(fValueOf4, new C8427vM(C8427vM.b(0.88f, C4506gi.c().f)))}, 0.0f, 14), null, 6), c7639sQ, 0);
            InterfaceC3170bi1 interfaceC3170bi1O = androidx.compose.foundation.layout.a.o(Dg3.h(fillElement), AbstractC7156qc1.e, 0.0f, 2);
            c1206Lp = C8289uq0.b0;
            c6536oI3 = AbstractC8255ui.c;
            mmA = KM.a(c6536oI3, c1206Lp, c7639sQ, 48);
            i13 = c7639sQ.P;
            ab1N3 = c7639sQ.n();
            interfaceC3170bi1C3 = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1O);
            if (interfaceC5041ii instanceof InterfaceC5041ii) {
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
            Ve3.g(c7639sQ, mp2, ab1N3);
            if (c7639sQ.O && AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i13))) {
                mp5 = mp3;
            } else {
                mp5 = mp3;
                AbstractC6494o8.n(i13, c7639sQ, i13, mp5);
            }
            Ve3.g(c7639sQ, mp4, interfaceC3170bi1C3);
            f2 = AbstractC7156qc1.b;
            AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, f2));
            if (!z2) {
                c6986pz0B = null;
            } else if (!z3 && z13) {
                c6986pz0B = AbstractC6726p03.X();
            } else if (z) {
                c6986pz0B = AbstractC5833lf3.a;
                if (c6986pz0B == null) {
                    C6450nz0 c6450nz0 = new C6450nz0("Rounded.Videocam", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                    int i22 = ZJ2.a;
                    C0453Ei2 c0453Ei2 = new C0453Ei2(C8427vM.b);
                    C0724Gy1 c0724Gy1 = new C0724Gy1();
                    c0724Gy1.i(17.0f, 10.5f);
                    c0724Gy1.l(7.0f);
                    c0724Gy1.d(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
                    c0724Gy1.e(4.0f);
                    c0724Gy1.d(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
                    c0724Gy1.m(10.0f);
                    c0724Gy1.d(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
                    c0724Gy1.f(12.0f);
                    c0724Gy1.d(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
                    c0724Gy1.m(-3.5f);
                    c0724Gy1.h(2.29f, 2.29f);
                    c0724Gy1.d(0.63f, 0.63f, 1.71f, 0.18f, 1.71f, -0.71f);
                    c0724Gy1.l(8.91f);
                    c0724Gy1.d(0.0f, -0.89f, -1.08f, -1.34f, -1.71f, -0.71f);
                    c0724Gy1.g(17.0f, 10.5f);
                    c0724Gy1.b();
                    C6450nz0.a(c6450nz0, c0724Gy1.O, "", c0453Ei2, 1.0f, null, 1.0f, 1.0f, 0, 2, 1.0f, 14336);
                    c6986pz0B = c6450nz0.b();
                    AbstractC5833lf3.a = c6986pz0B;
                }
            } else {
                c6986pz0B = null;
            }
            if (!z2) {
                if (z3 || !z13) {
                    c7639sQ.b0(-1457914298);
                    c7639sQ.b0(1049797669);
                    if (T03.b(C8806wl1.f, c7639sQ).getValue() == EnumC6663ol1.R) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    iOrdinal = enumC5004ia1.ordinal();
                    if (iOrdinal != 0) {
                        if (iOrdinal != 1) {
                            z10 = false;
                            i14 = -231269260;
                            i15 = R.string.shell_home_state_connecting;
                        } else if (iOrdinal != 2) {
                            c7639sQ.b0(-231265867);
                            if (z8) {
                                i16 = -231265490;
                                i17 = R.string.shell_home_state_name;
                            } else {
                                i16 = -231263821;
                                i17 = R.string.shell_home_state_listening;
                            }
                            strC2 = PU1.c(c7639sQ, i16, i17, c7639sQ, false);
                            c7639sQ.r(false);
                        } else if (iOrdinal != 3) {
                            z10 = false;
                            i14 = -231260942;
                            i15 = R.string.shell_home_state_speaking;
                        } else {
                            if (iOrdinal == 4) {
                                throw AbstractC3708dj.f(-232510784, c7639sQ, false);
                            }
                            i14 = -231258193;
                            i15 = R.string.shell_home_state_error;
                            z10 = false;
                        }
                        strC2 = PU1.c(c7639sQ, i14, i15, c7639sQ, z10);
                    } else {
                        c7639sQ.b0(1420543326);
                        c7639sQ.r(false);
                    }
                    if (z || !(!AbstractC8011tn2.o(strC2))) {
                        z9 = false;
                        if (z) {
                            strC2 = PU1.c(c7639sQ, -231252047, R.string.shell_home_state_sharing, c7639sQ, false);
                        } else {
                            c7639sQ.b0(-231249980);
                            c7639sQ.r(false);
                        }
                    } else {
                        c7639sQ.b0(-231254596);
                        strC2 = AbstractC5952m63.j(R.string.shell_home_state_with_sharing, new Object[]{strC2}, c7639sQ);
                        z9 = false;
                        c7639sQ.r(false);
                    }
                    c7639sQ.r(z9);
                    c7639sQ.r(z9);
                } else {
                    strC = PU1.c(c7639sQ, -1457923053, R.string.shell_home_mic_muted, c7639sQ, false);
                }
                c(str2, i, c6986pz0B, strC, c7639sQ, i6 & 126);
                c7639sQ.b0(-1457906504);
                if (z5) {
                    InterfaceC3170bi1 interfaceC3170bi1F = AbstractC9355yo2.f(c2527Yh1, f2, c7639sQ, c2527Yh1, 1.0f);
                    interfaceC2611Zc1E3 = AbstractC1837Rr.e(c1413Np, false);
                    i20 = c7639sQ.P;
                    ab1N5 = c7639sQ.n();
                    interfaceC3170bi1C5 = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1F);
                    if (!(interfaceC5041ii instanceof InterfaceC5041ii)) {
                        AbstractC2904ai3.m();
                        throw null;
                    }
                    c7639sQ.f0();
                    if (c7639sQ.O) {
                        c7639sQ.m(c4643hD0);
                    } else {
                        c7639sQ.o0();
                    }
                    mp6 = mp;
                    Ve3.g(c7639sQ, mp6, interfaceC2611Zc1E3);
                    Ve3.g(c7639sQ, mp2, ab1N5);
                    if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i20))) {
                        AbstractC6494o8.n(i20, c7639sQ, i20, mp5);
                    }
                    Ve3.g(c7639sQ, mp4, interfaceC3170bi1C5);
                    AbstractC6235n93.a(interfaceC0035Ai1, c7639sQ, 14 & (i7 >> 3));
                    c7639sQ.r(true);
                } else {
                    mp6 = 
                    /*  JADX ERROR: Method code generation error
                        jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0934: MOVE (r5v64 'mp6' MP) = (r15v12 MP) in method: Zr0.d(ia1, ia1, java.util.List, ni1, boolean, float, boolean, boolean, java.lang.String, fC1, java.lang.String, int, Dv1, Ov1, du0, boolean, java.lang.String, qU0, Ai0, Bi0, boolean, Ai0, Bi0, Fi0, sQ, int, int, int):void, file: classes.dex
                        	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                        	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                        	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                        	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                        	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:140)
                        	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                        	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                        	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                        	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                        	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:291)
                        	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:270)
                        	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
                        	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
                        	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$2(ClassGen.java:299)
                        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(Unknown Source)
                        	at java.base/java.util.ArrayList.forEach(Unknown Source)
                        	at java.base/java.util.stream.SortedOps$RefSortingSink.end(Unknown Source)
                        	at java.base/java.util.stream.Sink$ChainedReference.end(Unknown Source)
                        	at java.base/java.util.stream.ReferencePipeline$7$1FlatMap.end(Unknown Source)
                        	at java.base/java.util.stream.AbstractPipeline.copyInto(Unknown Source)
                        	at java.base/java.util.stream.AbstractPipeline.wrapAndCopyInto(Unknown Source)
                        	at java.base/java.util.stream.ForEachOps$ForEachOp.evaluateSequential(Unknown Source)
                        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.evaluateSequential(Unknown Source)
                        	at java.base/java.util.stream.AbstractPipeline.evaluate(Unknown Source)
                        	at java.base/java.util.stream.ReferencePipeline.forEach(Unknown Source)
                        	at jadx.core.codegen.ClassGen.addInnerClsAndMethods(ClassGen.java:295)
                        	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:284)
                        	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:268)
                        	at jadx.core.codegen.ClassGen.addClassCode(ClassGen.java:160)
                        	at jadx.core.codegen.ClassGen.makeClass(ClassGen.java:104)
                        	at jadx.core.codegen.CodeGen.wrapCodeGen(CodeGen.java:45)
                        	at jadx.core.codegen.CodeGen.generateJavaCode(CodeGen.java:34)
                        	at jadx.core.codegen.CodeGen.generate(CodeGen.java:22)
                        	at jadx.core.ProcessClass.process(ProcessClass.java:89)
                        	at jadx.core.ProcessClass.generateCode(ProcessClass.java:127)
                        	at jadx.core.dex.nodes.ClassNode.generateClassCode(ClassNode.java:414)
                        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:402)
                        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:320)
                        Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r15v12 MP
                        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
                        */
                    /*
                        Method dump skipped, instruction units count: 2799
                        To view this dump change 'Code comments level' option to 'DEBUG'
                    */
                    throw new UnsupportedOperationException("Method not decompiled: defpackage.AbstractC2670Zr0.d(ia1, ia1, java.util.List, ni1, boolean, float, boolean, boolean, java.lang.String, fC1, java.lang.String, int, Dv1, Ov1, du0, boolean, java.lang.String, qU0, Ai0, Bi0, boolean, Ai0, Bi0, Fi0, sQ, int, int, int):void");
                }

                /* JADX WARN: Code duplicated, block: B:52:0x008c  */
                /* JADX WARN: Code duplicated, block: B:54:0x0092  */
                /* JADX WARN: Code duplicated, block: B:56:0x0097  */
                /* JADX WARN: Code duplicated, block: B:58:0x009f  */
                /* JADX WARN: Code duplicated, block: B:59:0x00a2  */
                /* JADX WARN: Code duplicated, block: B:63:0x00a9  */
                /* JADX WARN: Code duplicated, block: B:65:0x00af  */
                /* JADX WARN: Code duplicated, block: B:67:0x00b4  */
                /* JADX WARN: Code duplicated, block: B:69:0x00bc  */
                /* JADX WARN: Code duplicated, block: B:70:0x00bf  */
                /* JADX WARN: Code duplicated, block: B:74:0x00cb  */
                /* JADX WARN: Code duplicated, block: B:78:0x00d9  */
                /* JADX WARN: Code duplicated, block: B:80:0x00dc  */
                /* JADX WARN: Code duplicated, block: B:81:0x00df  */
                /* JADX WARN: Code duplicated, block: B:83:0x00e3  */
                /* JADX WARN: Code duplicated, block: B:84:0x00e6  */
                /* JADX WARN: Code duplicated, block: B:86:0x00ea  */
                /* JADX WARN: Code duplicated, block: B:87:0x00ed  */
                /* JADX WARN: Code duplicated, block: B:91:0x0171  */
                /* JADX WARN: Code duplicated, block: B:93:? A[RETURN, SYNTHETIC] */
                public static final void e(InterfaceC3170bi1 interfaceC3170bi1, C6986pz0 c6986pz0, String str, String str2, String str3, C6986pz0 c6986pz1, String str4, InterfaceC0659Gi0 interfaceC0659Gi0, C7639sQ c7639sQ, int i, int i2) {
                    int i3;
                    C6986pz0 c6986pz2;
                    int i4;
                    String str5;
                    int i5;
                    int i6;
                    InterfaceC0659Gi0 interfaceC0659Gi1;
                    int i7;
                    C6986pz0 c6986pz3;
                    String str6;
                    InterfaceC0659Gi0 interfaceC0659Gi2;
                    C6986pz0 c6986pz4;
                    InterfaceC0659Gi0 interfaceC0659Gi3;
                    BO1 bo1V;
                    c7639sQ.d0(-1055499620);
                    if ((i & 14) == 0) {
                        i3 = (c7639sQ.g(interfaceC3170bi1) ? 4 : 2) | i;
                    } else {
                        i3 = i;
                    }
                    if ((i & 112) == 0) {
                        i3 |= c7639sQ.g(c6986pz0) ? 32 : 16;
                    }
                    if ((i & 896) == 0) {
                        i3 |= c7639sQ.g(str) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
                    }
                    if ((i & 7168) == 0) {
                        i3 |= c7639sQ.g(str2) ? 2048 : 1024;
                    }
                    if ((57344 & i) == 0) {
                        i3 |= c7639sQ.g(str3) ? 16384 : 8192;
                    }
                    int i8 = i2 & 32;
                    if (i8 == 0) {
                        if ((458752 & i) == 0) {
                            c6986pz2 = c6986pz1;
                            i3 |= c7639sQ.g(c6986pz2) ? 131072 : 65536;
                        }
                        i4 = i2 & 64;
                        if (i4 != 0) {
                            if ((3670016 & i) == 0) {
                                str5 = str4;
                                if (c7639sQ.g(str5)) {
                                    i5 = 1048576;
                                } else {
                                    i5 = 524288;
                                }
                                i3 |= i5;
                            }
                            i6 = i2 & 128;
                            if (i6 != 0) {
                                if ((29360128 & i) == 0) {
                                    interfaceC0659Gi1 = interfaceC0659Gi0;
                                    if (c7639sQ.i(interfaceC0659Gi1)) {
                                        i7 = 8388608;
                                    } else {
                                        i7 = 4194304;
                                    }
                                    i3 |= i7;
                                }
                                if ((i3 & 23967451) == 4793490 || !c7639sQ.F()) {
                                    if (i8 != 0) {
                                        c6986pz3 = null;
                                    } else {
                                        c6986pz3 = c6986pz2;
                                    }
                                    if (i4 != 0) {
                                        str6 = null;
                                    } else {
                                        str6 = str5;
                                    }
                                    if (i6 != 0) {
                                        interfaceC0659Gi2 = null;
                                    } else {
                                        interfaceC0659Gi2 = interfaceC0659Gi1;
                                    }
                                    InterfaceC3170bi1 interfaceC3170bi1K = interfaceC3170bi1.k(d.b);
                                    C4506gi c4506gi = C4506gi.a;
                                    c4506gi.a();
                                    long jB = C8427vM.b(0.42f, C4506gi.c().h);
                                    c4506gi.a();
                                    float f = AbstractC7156qc1.c;
                                    AbstractC4743hb3.b(interfaceC3170bi1K, null, null, jB, new C8427vM(C8427vM.b(0.55f, C4506gi.c().j)), 0, new C2175Ux1(f, f, f, f), ZF2.m(-1792089524, c7639sQ, new C7530s1(interfaceC0659Gi2, str2, str3, str6, c6986pz0, str, c6986pz3, 7)), c7639sQ, 14352384, 6);
                                    c6986pz4 = c6986pz3;
                                    str5 = str6;
                                    interfaceC0659Gi3 = interfaceC0659Gi2;
                                } else {
                                    c7639sQ.V();
                                    c6986pz4 = c6986pz2;
                                    interfaceC0659Gi3 = interfaceC0659Gi1;
                                }
                                bo1V = c7639sQ.v();
                                if (bo1V != null) {
                                    bo1V.d = new C9288ya0(interfaceC3170bi1, c6986pz0, str, str2, str3, c6986pz4, str5, interfaceC0659Gi3, i, i2);
                                }
                            }
                            i3 |= 12582912;
                            interfaceC0659Gi1 = interfaceC0659Gi0;
                            if ((i3 & 23967451) == 4793490) {
                                if (i8 != 0) {
                                    c6986pz3 = null;
                                } else {
                                    c6986pz3 = c6986pz2;
                                }
                                if (i4 != 0) {
                                    str6 = null;
                                } else {
                                    str6 = str5;
                                }
                                if (i6 != 0) {
                                    interfaceC0659Gi2 = null;
                                } else {
                                    interfaceC0659Gi2 = interfaceC0659Gi1;
                                }
                                InterfaceC3170bi1 interfaceC3170bi1K2 = interfaceC3170bi1.k(d.b);
                                C4506gi c4506gi2 = C4506gi.a;
                                c4506gi2.a();
                                long jB2 = C8427vM.b(0.42f, C4506gi.c().h);
                                c4506gi2.a();
                                float f2 = AbstractC7156qc1.c;
                                AbstractC4743hb3.b(interfaceC3170bi1K2, null, null, jB2, new C8427vM(C8427vM.b(0.55f, C4506gi.c().j)), 0, new C2175Ux1(f2, f2, f2, f2), ZF2.m(-1792089524, c7639sQ, new C7530s1(interfaceC0659Gi2, str2, str3, str6, c6986pz0, str, c6986pz3, 7)), c7639sQ, 14352384, 6);
                                c6986pz4 = c6986pz3;
                                str5 = str6;
                                interfaceC0659Gi3 = interfaceC0659Gi2;
                            } else {
                                if (i8 != 0) {
                                    c6986pz3 = null;
                                } else {
                                    c6986pz3 = c6986pz2;
                                }
                                if (i4 != 0) {
                                    str6 = null;
                                } else {
                                    str6 = str5;
                                }
                                if (i6 != 0) {
                                    interfaceC0659Gi2 = null;
                                } else {
                                    interfaceC0659Gi2 = interfaceC0659Gi1;
                                }
                                InterfaceC3170bi1 interfaceC3170bi1K3 = interfaceC3170bi1.k(d.b);
                                C4506gi c4506gi3 = C4506gi.a;
                                c4506gi3.a();
                                long jB3 = C8427vM.b(0.42f, C4506gi.c().h);
                                c4506gi3.a();
                                float f3 = AbstractC7156qc1.c;
                                AbstractC4743hb3.b(interfaceC3170bi1K3, null, null, jB3, new C8427vM(C8427vM.b(0.55f, C4506gi.c().j)), 0, new C2175Ux1(f3, f3, f3, f3), ZF2.m(-1792089524, c7639sQ, new C7530s1(interfaceC0659Gi2, str2, str3, str6, c6986pz0, str, c6986pz3, 7)), c7639sQ, 14352384, 6);
                                c6986pz4 = c6986pz3;
                                str5 = str6;
                                interfaceC0659Gi3 = interfaceC0659Gi2;
                            }
                            bo1V = c7639sQ.v();
                            if (bo1V != null) {
                                bo1V.d = new C9288ya0(interfaceC3170bi1, c6986pz0, str, str2, str3, c6986pz4, str5, interfaceC0659Gi3, i, i2);
                            }
                        }
                        i3 |= 1572864;
                        str5 = str4;
                        i6 = i2 & 128;
                        if (i6 != 0) {
                            if ((29360128 & i) == 0) {
                                interfaceC0659Gi1 = interfaceC0659Gi0;
                                if (c7639sQ.i(interfaceC0659Gi1)) {
                                    i7 = 8388608;
                                } else {
                                    i7 = 4194304;
                                }
                                i3 |= i7;
                            }
                            if ((i3 & 23967451) == 4793490) {
                                if (i8 != 0) {
                                    c6986pz3 = null;
                                } else {
                                    c6986pz3 = c6986pz2;
                                }
                                if (i4 != 0) {
                                    str6 = null;
                                } else {
                                    str6 = str5;
                                }
                                if (i6 != 0) {
                                    interfaceC0659Gi2 = null;
                                } else {
                                    interfaceC0659Gi2 = interfaceC0659Gi1;
                                }
                                InterfaceC3170bi1 interfaceC3170bi1K4 = interfaceC3170bi1.k(d.b);
                                C4506gi c4506gi4 = C4506gi.a;
                                c4506gi4.a();
                                long jB4 = C8427vM.b(0.42f, C4506gi.c().h);
                                c4506gi4.a();
                                float f4 = AbstractC7156qc1.c;
                                AbstractC4743hb3.b(interfaceC3170bi1K4, null, null, jB4, new C8427vM(C8427vM.b(0.55f, C4506gi.c().j)), 0, new C2175Ux1(f4, f4, f4, f4), ZF2.m(-1792089524, c7639sQ, new C7530s1(interfaceC0659Gi2, str2, str3, str6, c6986pz0, str, c6986pz3, 7)), c7639sQ, 14352384, 6);
                                c6986pz4 = c6986pz3;
                                str5 = str6;
                                interfaceC0659Gi3 = interfaceC0659Gi2;
                            } else {
                                if (i8 != 0) {
                                    c6986pz3 = null;
                                } else {
                                    c6986pz3 = c6986pz2;
                                }
                                if (i4 != 0) {
                                    str6 = null;
                                } else {
                                    str6 = str5;
                                }
                                if (i6 != 0) {
                                    interfaceC0659Gi2 = null;
                                } else {
                                    interfaceC0659Gi2 = interfaceC0659Gi1;
                                }
                                InterfaceC3170bi1 interfaceC3170bi1K5 = interfaceC3170bi1.k(d.b);
                                C4506gi c4506gi5 = C4506gi.a;
                                c4506gi5.a();
                                long jB5 = C8427vM.b(0.42f, C4506gi.c().h);
                                c4506gi5.a();
                                float f5 = AbstractC7156qc1.c;
                                AbstractC4743hb3.b(interfaceC3170bi1K5, null, null, jB5, new C8427vM(C8427vM.b(0.55f, C4506gi.c().j)), 0, new C2175Ux1(f5, f5, f5, f5), ZF2.m(-1792089524, c7639sQ, new C7530s1(interfaceC0659Gi2, str2, str3, str6, c6986pz0, str, c6986pz3, 7)), c7639sQ, 14352384, 6);
                                c6986pz4 = c6986pz3;
                                str5 = str6;
                                interfaceC0659Gi3 = interfaceC0659Gi2;
                            }
                            bo1V = c7639sQ.v();
                            if (bo1V != null) {
                                bo1V.d = new C9288ya0(interfaceC3170bi1, c6986pz0, str, str2, str3, c6986pz4, str5, interfaceC0659Gi3, i, i2);
                            }
                        }
                        i3 |= 12582912;
                        interfaceC0659Gi1 = interfaceC0659Gi0;
                        if ((i3 & 23967451) == 4793490) {
                            if (i8 != 0) {
                                c6986pz3 = null;
                            } else {
                                c6986pz3 = c6986pz2;
                            }
                            if (i4 != 0) {
                                str6 = null;
                            } else {
                                str6 = str5;
                            }
                            if (i6 != 0) {
                                interfaceC0659Gi2 = null;
                            } else {
                                interfaceC0659Gi2 = interfaceC0659Gi1;
                            }
                            InterfaceC3170bi1 interfaceC3170bi1K6 = interfaceC3170bi1.k(d.b);
                            C4506gi c4506gi6 = C4506gi.a;
                            c4506gi6.a();
                            long jB6 = C8427vM.b(0.42f, C4506gi.c().h);
                            c4506gi6.a();
                            float f6 = AbstractC7156qc1.c;
                            AbstractC4743hb3.b(interfaceC3170bi1K6, null, null, jB6, new C8427vM(C8427vM.b(0.55f, C4506gi.c().j)), 0, new C2175Ux1(f6, f6, f6, f6), ZF2.m(-1792089524, c7639sQ, new C7530s1(interfaceC0659Gi2, str2, str3, str6, c6986pz0, str, c6986pz3, 7)), c7639sQ, 14352384, 6);
                            c6986pz4 = c6986pz3;
                            str5 = str6;
                            interfaceC0659Gi3 = interfaceC0659Gi2;
                        } else {
                            if (i8 != 0) {
                                c6986pz3 = null;
                            } else {
                                c6986pz3 = c6986pz2;
                            }
                            if (i4 != 0) {
                                str6 = null;
                            } else {
                                str6 = str5;
                            }
                            if (i6 != 0) {
                                interfaceC0659Gi2 = null;
                            } else {
                                interfaceC0659Gi2 = interfaceC0659Gi1;
                            }
                            InterfaceC3170bi1 interfaceC3170bi1K7 = interfaceC3170bi1.k(d.b);
                            C4506gi c4506gi7 = C4506gi.a;
                            c4506gi7.a();
                            long jB7 = C8427vM.b(0.42f, C4506gi.c().h);
                            c4506gi7.a();
                            float f7 = AbstractC7156qc1.c;
                            AbstractC4743hb3.b(interfaceC3170bi1K7, null, null, jB7, new C8427vM(C8427vM.b(0.55f, C4506gi.c().j)), 0, new C2175Ux1(f7, f7, f7, f7), ZF2.m(-1792089524, c7639sQ, new C7530s1(interfaceC0659Gi2, str2, str3, str6, c6986pz0, str, c6986pz3, 7)), c7639sQ, 14352384, 6);
                            c6986pz4 = c6986pz3;
                            str5 = str6;
                            interfaceC0659Gi3 = interfaceC0659Gi2;
                        }
                        bo1V = c7639sQ.v();
                        if (bo1V != null) {
                            bo1V.d = new C9288ya0(interfaceC3170bi1, c6986pz0, str, str2, str3, c6986pz4, str5, interfaceC0659Gi3, i, i2);
                        }
                    }
                    i3 |= 196608;
                    c6986pz2 = c6986pz1;
                    i4 = i2 & 64;
                    if (i4 != 0) {
                        if ((3670016 & i) == 0) {
                            str5 = str4;
                            if (c7639sQ.g(str5)) {
                                i5 = 1048576;
                            } else {
                                i5 = 524288;
                            }
                            i3 |= i5;
                        }
                        i6 = i2 & 128;
                        if (i6 != 0) {
                            if ((29360128 & i) == 0) {
                                interfaceC0659Gi1 = interfaceC0659Gi0;
                                if (c7639sQ.i(interfaceC0659Gi1)) {
                                    i7 = 8388608;
                                } else {
                                    i7 = 4194304;
                                }
                                i3 |= i7;
                            }
                            if ((i3 & 23967451) == 4793490) {
                                if (i8 != 0) {
                                    c6986pz3 = null;
                                } else {
                                    c6986pz3 = c6986pz2;
                                }
                                if (i4 != 0) {
                                    str6 = null;
                                } else {
                                    str6 = str5;
                                }
                                if (i6 != 0) {
                                    interfaceC0659Gi2 = null;
                                } else {
                                    interfaceC0659Gi2 = interfaceC0659Gi1;
                                }
                                InterfaceC3170bi1 interfaceC3170bi1K8 = interfaceC3170bi1.k(d.b);
                                C4506gi c4506gi8 = C4506gi.a;
                                c4506gi8.a();
                                long jB8 = C8427vM.b(0.42f, C4506gi.c().h);
                                c4506gi8.a();
                                float f8 = AbstractC7156qc1.c;
                                AbstractC4743hb3.b(interfaceC3170bi1K8, null, null, jB8, new C8427vM(C8427vM.b(0.55f, C4506gi.c().j)), 0, new C2175Ux1(f8, f8, f8, f8), ZF2.m(-1792089524, c7639sQ, new C7530s1(interfaceC0659Gi2, str2, str3, str6, c6986pz0, str, c6986pz3, 7)), c7639sQ, 14352384, 6);
                                c6986pz4 = c6986pz3;
                                str5 = str6;
                                interfaceC0659Gi3 = interfaceC0659Gi2;
                            } else {
                                if (i8 != 0) {
                                    c6986pz3 = null;
                                } else {
                                    c6986pz3 = c6986pz2;
                                }
                                if (i4 != 0) {
                                    str6 = null;
                                } else {
                                    str6 = str5;
                                }
                                if (i6 != 0) {
                                    interfaceC0659Gi2 = null;
                                } else {
                                    interfaceC0659Gi2 = interfaceC0659Gi1;
                                }
                                InterfaceC3170bi1 interfaceC3170bi1K9 = interfaceC3170bi1.k(d.b);
                                C4506gi c4506gi9 = C4506gi.a;
                                c4506gi9.a();
                                long jB9 = C8427vM.b(0.42f, C4506gi.c().h);
                                c4506gi9.a();
                                float f9 = AbstractC7156qc1.c;
                                AbstractC4743hb3.b(interfaceC3170bi1K9, null, null, jB9, new C8427vM(C8427vM.b(0.55f, C4506gi.c().j)), 0, new C2175Ux1(f9, f9, f9, f9), ZF2.m(-1792089524, c7639sQ, new C7530s1(interfaceC0659Gi2, str2, str3, str6, c6986pz0, str, c6986pz3, 7)), c7639sQ, 14352384, 6);
                                c6986pz4 = c6986pz3;
                                str5 = str6;
                                interfaceC0659Gi3 = interfaceC0659Gi2;
                            }
                            bo1V = c7639sQ.v();
                            if (bo1V != null) {
                                bo1V.d = new C9288ya0(interfaceC3170bi1, c6986pz0, str, str2, str3, c6986pz4, str5, interfaceC0659Gi3, i, i2);
                            }
                        }
                        i3 |= 12582912;
                        interfaceC0659Gi1 = interfaceC0659Gi0;
                        if ((i3 & 23967451) == 4793490) {
                            if (i8 != 0) {
                                c6986pz3 = null;
                            } else {
                                c6986pz3 = c6986pz2;
                            }
                            if (i4 != 0) {
                                str6 = null;
                            } else {
                                str6 = str5;
                            }
                            if (i6 != 0) {
                                interfaceC0659Gi2 = null;
                            } else {
                                interfaceC0659Gi2 = interfaceC0659Gi1;
                            }
                            InterfaceC3170bi1 interfaceC3170bi1K10 = interfaceC3170bi1.k(d.b);
                            C4506gi c4506gi10 = C4506gi.a;
                            c4506gi10.a();
                            long jB10 = C8427vM.b(0.42f, C4506gi.c().h);
                            c4506gi10.a();
                            float f10 = AbstractC7156qc1.c;
                            AbstractC4743hb3.b(interfaceC3170bi1K10, null, null, jB10, new C8427vM(C8427vM.b(0.55f, C4506gi.c().j)), 0, new C2175Ux1(f10, f10, f10, f10), ZF2.m(-1792089524, c7639sQ, new C7530s1(interfaceC0659Gi2, str2, str3, str6, c6986pz0, str, c6986pz3, 7)), c7639sQ, 14352384, 6);
                            c6986pz4 = c6986pz3;
                            str5 = str6;
                            interfaceC0659Gi3 = interfaceC0659Gi2;
                        } else {
                            if (i8 != 0) {
                                c6986pz3 = null;
                            } else {
                                c6986pz3 = c6986pz2;
                            }
                            if (i4 != 0) {
                                str6 = null;
                            } else {
                                str6 = str5;
                            }
                            if (i6 != 0) {
                                interfaceC0659Gi2 = null;
                            } else {
                                interfaceC0659Gi2 = interfaceC0659Gi1;
                            }
                            InterfaceC3170bi1 interfaceC3170bi1K11 = interfaceC3170bi1.k(d.b);
                            C4506gi c4506gi11 = C4506gi.a;
                            c4506gi11.a();
                            long jB11 = C8427vM.b(0.42f, C4506gi.c().h);
                            c4506gi11.a();
                            float f11 = AbstractC7156qc1.c;
                            AbstractC4743hb3.b(interfaceC3170bi1K11, null, null, jB11, new C8427vM(C8427vM.b(0.55f, C4506gi.c().j)), 0, new C2175Ux1(f11, f11, f11, f11), ZF2.m(-1792089524, c7639sQ, new C7530s1(interfaceC0659Gi2, str2, str3, str6, c6986pz0, str, c6986pz3, 7)), c7639sQ, 14352384, 6);
                            c6986pz4 = c6986pz3;
                            str5 = str6;
                            interfaceC0659Gi3 = interfaceC0659Gi2;
                        }
                        bo1V = c7639sQ.v();
                        if (bo1V != null) {
                            bo1V.d = new C9288ya0(interfaceC3170bi1, c6986pz0, str, str2, str3, c6986pz4, str5, interfaceC0659Gi3, i, i2);
                        }
                    }
                    i3 |= 1572864;
                    str5 = str4;
                    i6 = i2 & 128;
                    if (i6 != 0) {
                        if ((29360128 & i) == 0) {
                            interfaceC0659Gi1 = interfaceC0659Gi0;
                            if (c7639sQ.i(interfaceC0659Gi1)) {
                                i7 = 8388608;
                            } else {
                                i7 = 4194304;
                            }
                            i3 |= i7;
                        }
                        if ((i3 & 23967451) == 4793490) {
                            if (i8 != 0) {
                                c6986pz3 = null;
                            } else {
                                c6986pz3 = c6986pz2;
                            }
                            if (i4 != 0) {
                                str6 = null;
                            } else {
                                str6 = str5;
                            }
                            if (i6 != 0) {
                                interfaceC0659Gi2 = null;
                            } else {
                                interfaceC0659Gi2 = interfaceC0659Gi1;
                            }
                            InterfaceC3170bi1 interfaceC3170bi1K12 = interfaceC3170bi1.k(d.b);
                            C4506gi c4506gi12 = C4506gi.a;
                            c4506gi12.a();
                            long jB12 = C8427vM.b(0.42f, C4506gi.c().h);
                            c4506gi12.a();
                            float f12 = AbstractC7156qc1.c;
                            AbstractC4743hb3.b(interfaceC3170bi1K12, null, null, jB12, new C8427vM(C8427vM.b(0.55f, C4506gi.c().j)), 0, new C2175Ux1(f12, f12, f12, f12), ZF2.m(-1792089524, c7639sQ, new C7530s1(interfaceC0659Gi2, str2, str3, str6, c6986pz0, str, c6986pz3, 7)), c7639sQ, 14352384, 6);
                            c6986pz4 = c6986pz3;
                            str5 = str6;
                            interfaceC0659Gi3 = interfaceC0659Gi2;
                        } else {
                            if (i8 != 0) {
                                c6986pz3 = null;
                            } else {
                                c6986pz3 = c6986pz2;
                            }
                            if (i4 != 0) {
                                str6 = null;
                            } else {
                                str6 = str5;
                            }
                            if (i6 != 0) {
                                interfaceC0659Gi2 = null;
                            } else {
                                interfaceC0659Gi2 = interfaceC0659Gi1;
                            }
                            InterfaceC3170bi1 interfaceC3170bi1K13 = interfaceC3170bi1.k(d.b);
                            C4506gi c4506gi13 = C4506gi.a;
                            c4506gi13.a();
                            long jB13 = C8427vM.b(0.42f, C4506gi.c().h);
                            c4506gi13.a();
                            float f13 = AbstractC7156qc1.c;
                            AbstractC4743hb3.b(interfaceC3170bi1K13, null, null, jB13, new C8427vM(C8427vM.b(0.55f, C4506gi.c().j)), 0, new C2175Ux1(f13, f13, f13, f13), ZF2.m(-1792089524, c7639sQ, new C7530s1(interfaceC0659Gi2, str2, str3, str6, c6986pz0, str, c6986pz3, 7)), c7639sQ, 14352384, 6);
                            c6986pz4 = c6986pz3;
                            str5 = str6;
                            interfaceC0659Gi3 = interfaceC0659Gi2;
                        }
                        bo1V = c7639sQ.v();
                        if (bo1V != null) {
                            bo1V.d = new C9288ya0(interfaceC3170bi1, c6986pz0, str, str2, str3, c6986pz4, str5, interfaceC0659Gi3, i, i2);
                        }
                    }
                    i3 |= 12582912;
                    interfaceC0659Gi1 = interfaceC0659Gi0;
                    if ((i3 & 23967451) == 4793490) {
                        if (i8 != 0) {
                            c6986pz3 = null;
                        } else {
                            c6986pz3 = c6986pz2;
                        }
                        if (i4 != 0) {
                            str6 = null;
                        } else {
                            str6 = str5;
                        }
                        if (i6 != 0) {
                            interfaceC0659Gi2 = null;
                        } else {
                            interfaceC0659Gi2 = interfaceC0659Gi1;
                        }
                        InterfaceC3170bi1 interfaceC3170bi1K14 = interfaceC3170bi1.k(d.b);
                        C4506gi c4506gi14 = C4506gi.a;
                        c4506gi14.a();
                        long jB14 = C8427vM.b(0.42f, C4506gi.c().h);
                        c4506gi14.a();
                        float f14 = AbstractC7156qc1.c;
                        AbstractC4743hb3.b(interfaceC3170bi1K14, null, null, jB14, new C8427vM(C8427vM.b(0.55f, C4506gi.c().j)), 0, new C2175Ux1(f14, f14, f14, f14), ZF2.m(-1792089524, c7639sQ, new C7530s1(interfaceC0659Gi2, str2, str3, str6, c6986pz0, str, c6986pz3, 7)), c7639sQ, 14352384, 6);
                        c6986pz4 = c6986pz3;
                        str5 = str6;
                        interfaceC0659Gi3 = interfaceC0659Gi2;
                    } else {
                        if (i8 != 0) {
                            c6986pz3 = null;
                        } else {
                            c6986pz3 = c6986pz2;
                        }
                        if (i4 != 0) {
                            str6 = null;
                        } else {
                            str6 = str5;
                        }
                        if (i6 != 0) {
                            interfaceC0659Gi2 = null;
                        } else {
                            interfaceC0659Gi2 = interfaceC0659Gi1;
                        }
                        InterfaceC3170bi1 interfaceC3170bi1K15 = interfaceC3170bi1.k(d.b);
                        C4506gi c4506gi15 = C4506gi.a;
                        c4506gi15.a();
                        long jB15 = C8427vM.b(0.42f, C4506gi.c().h);
                        c4506gi15.a();
                        float f15 = AbstractC7156qc1.c;
                        AbstractC4743hb3.b(interfaceC3170bi1K15, null, null, jB15, new C8427vM(C8427vM.b(0.55f, C4506gi.c().j)), 0, new C2175Ux1(f15, f15, f15, f15), ZF2.m(-1792089524, c7639sQ, new C7530s1(interfaceC0659Gi2, str2, str3, str6, c6986pz0, str, c6986pz3, 7)), c7639sQ, 14352384, 6);
                        c6986pz4 = c6986pz3;
                        str5 = str6;
                        interfaceC0659Gi3 = interfaceC0659Gi2;
                    }
                    bo1V = c7639sQ.v();
                    if (bo1V != null) {
                        bo1V.d = new C9288ya0(interfaceC3170bi1, c6986pz0, str, str2, str3, c6986pz4, str5, interfaceC0659Gi3, i, i2);
                    }
                }

                public static final void f(NR2 nr2, EnumC6382ni1 enumC6382ni1, C7639sQ c7639sQ, int i) {
                    int i2;
                    int i3;
                    int i4;
                    c7639sQ.d0(-131650382);
                    if ((i & 14) == 0) {
                        i2 = (c7639sQ.g(nr2) ? 4 : 2) | i;
                    } else {
                        i2 = i;
                    }
                    if ((i & 112) == 0) {
                        i2 |= c7639sQ.g(enumC6382ni1) ? 32 : 16;
                    }
                    if ((i2 & 91) == 18 && c7639sQ.F()) {
                        c7639sQ.V();
                    } else {
                        LocalDate localDateNow = LocalDate.now();
                        DayOfWeek dayOfWeek = localDateNow.getDayOfWeek();
                        TextStyle textStyle = TextStyle.SHORT;
                        Locale locale = Locale.ENGLISH;
                        String displayName = dayOfWeek.getDisplayName(textStyle, locale);
                        String displayName2 = localDateNow.getMonth().getDisplayName(textStyle, locale);
                        InterfaceC3170bi1 interfaceC3170bi1H = androidx.compose.foundation.layout.a.h(d.d(C2527Yh1.b, 1.0f));
                        Ki3 ki3 = AbstractC8255ui.a;
                        C3118bX1 c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.g(AbstractC7156qc1.c), C8289uq0.X, c7639sQ, 6);
                        int i5 = c7639sQ.P;
                        AB1 ab1N = c7639sQ.n();
                        InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1H);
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
                        if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i5))) {
                            AbstractC6494o8.n(i5, c7639sQ, i5, mp);
                        }
                        Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
                        C3653dX1 c3653dX1 = C3653dX1.a;
                        InterfaceC3170bi1 interfaceC3170bi1A = c3653dX1.a(true);
                        C6986pz0 c6986pz0 = nr2.d;
                        String strI = AbstractC5952m63.i(R.string.shell_home_card_weather, c7639sQ);
                        String str = nr2.a;
                        if (str == null) {
                            str = "—";
                        }
                        c7639sQ.b0(-995984602);
                        String strI2 = nr2.b;
                        if (strI2 == null) {
                            strI2 = AbstractC5952m63.i(R.string.shell_home_card_no_data, c7639sQ);
                        }
                        c7639sQ.r(false);
                        String str2 = nr2.c;
                        e(interfaceC3170bi1A, c6986pz0, strI, str, strI2, str2 != null ? AbstractC6726p03.N() : null, str2 != null ? str2.concat("%") : null, null, c7639sQ, 0, 128);
                        InterfaceC3170bi1 interfaceC3170bi1A2 = c3653dX1.a(true);
                        C6986pz0 c6986pz0B = Bf3.a;
                        if (c6986pz0B == null) {
                            C6450nz0 c6450nz0 = new C6450nz0("Rounded.CalendarToday", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                            int i6 = ZJ2.a;
                            C0453Ei2 c0453Ei2 = new C0453Ei2(C8427vM.b);
                            C0724Gy1 c0724Gy1 = new C0724Gy1();
                            c0724Gy1.i(20.0f, 3.0f);
                            c0724Gy1.f(-1.0f);
                            c0724Gy1.g(19.0f, 2.0f);
                            c0724Gy1.d(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
                            c0724Gy1.k(-1.0f, 0.45f, -1.0f, 1.0f);
                            c0724Gy1.m(1.0f);
                            c0724Gy1.g(7.0f, 3.0f);
                            c0724Gy1.g(7.0f, 2.0f);
                            c0724Gy1.d(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
                            c0724Gy1.k(-1.0f, 0.45f, -1.0f, 1.0f);
                            c0724Gy1.m(1.0f);
                            c0724Gy1.g(4.0f, 3.0f);
                            c0724Gy1.d(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
                            c0724Gy1.m(16.0f);
                            c0724Gy1.d(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
                            c0724Gy1.f(16.0f);
                            c0724Gy1.d(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
                            c0724Gy1.g(22.0f, 5.0f);
                            c0724Gy1.d(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
                            AbstractC7896tN0.k(c0724Gy1, 19.0f, 21.0f, 5.0f, 21.0f);
                            c0724Gy1.d(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
                            c0724Gy1.g(4.0f, 8.0f);
                            c0724Gy1.f(16.0f);
                            c0724Gy1.m(12.0f);
                            c0724Gy1.d(0.0f, 0.55f, -0.45f, 1.0f, -1.0f, 1.0f);
                            c0724Gy1.b();
                            C6450nz0.a(c6450nz0, c0724Gy1.O, "", c0453Ei2, 1.0f, null, 1.0f, 1.0f, 0, 2, 1.0f, 14336);
                            c6986pz0B = c6450nz0.b();
                            Bf3.a = c6986pz0B;
                        }
                        e(interfaceC3170bi1A2, c6986pz0B, AbstractC5952m63.i(R.string.shell_home_card_today, c7639sQ), String.valueOf(localDateNow.getDayOfMonth()), NK.g(displayName, ", ", displayName2), null, null, null, c7639sQ, 0, 224);
                        InterfaceC3170bi1 interfaceC3170bi1A3 = c3653dX1.a(true);
                        C6986pz0 c6986pz0B2 = N73.b();
                        String strI3 = AbstractC5952m63.i(R.string.shell_home_card_mood, c7639sQ);
                        int iOrdinal = enumC6382ni1.ordinal();
                        if (iOrdinal == 0) {
                            i3 = R.string.shell_home_mood_loving;
                        } else if (iOrdinal == 1) {
                            i3 = R.string.shell_home_mood_happy;
                        } else if (iOrdinal == 2) {
                            i3 = R.string.shell_home_mood_angry;
                        } else {
                            if (iOrdinal != 3) {
                                throw new C6288nN();
                            }
                            i3 = R.string.shell_home_mood_sulky;
                        }
                        String strI4 = AbstractC5952m63.i(i3, c7639sQ);
                        int iOrdinal2 = enumC6382ni1.ordinal();
                        if (iOrdinal2 == 0) {
                            i4 = R.string.shell_home_mood_cap_loving;
                        } else if (iOrdinal2 == 1) {
                            i4 = R.string.shell_home_mood_cap_happy;
                        } else if (iOrdinal2 == 2) {
                            i4 = R.string.shell_home_mood_cap_angry;
                        } else {
                            if (iOrdinal2 != 3) {
                                throw new C6288nN();
                            }
                            i4 = R.string.shell_home_mood_cap_sulky;
                        }
                        e(interfaceC3170bi1A3, c6986pz0B2, strI3, strI4, AbstractC5952m63.i(i4, c7639sQ), null, null, ZF2.m(-548332905, c7639sQ, new C3410cd(enumC6382ni1, 10)), c7639sQ, 12582912, 96);
                        c7639sQ.r(true);
                    }
                    BO1 bo1V = c7639sQ.v();
                    if (bo1V != null) {
                        bo1V.d = new C8602w1(nr2, enumC6382ni1, i, 22);
                    }
                }

                public static final void g(EnumC4104fC1 enumC4104fC1, InterfaceC0139Bi0 interfaceC0139Bi0, C7639sQ c7639sQ, int i) {
                    int i2;
                    List listI;
                    c7639sQ.d0(-1322114246);
                    if ((i & 14) == 0) {
                        i2 = (c7639sQ.g(enumC4104fC1) ? 4 : 2) | i;
                    } else {
                        i2 = i;
                    }
                    if ((i & 112) == 0) {
                        i2 |= c7639sQ.i(interfaceC0139Bi0) ? 32 : 16;
                    }
                    if ((i2 & 91) == 18 && c7639sQ.F()) {
                        c7639sQ.V();
                    } else {
                        int iOrdinal = enumC4104fC1.ordinal();
                        if (iOrdinal == 1) {
                            listI = AbstractC6820pM.i(new C4148fN1(R.string.shell_home_qa_focus, Jg3.f(), "Focus mode shuru karo, mujhe kaam karna hai"), new C4148fN1(R.string.shell_home_qa_tasks, AbstractC6726p03.w0(), "Aaj ke mere tasks bata"), new C4148fN1(R.string.shell_home_qa_news, Z03.c(), "Aaj ki important news sunao"), new C4148fN1(R.string.shell_home_qa_study, AbstractC6726p03.t0(), "Padhai me meri help karo"), new C4148fN1(R.string.shell_home_qa_reminder, AbstractC6726p03.j0(), "Ek reminder set karni hai"));
                        } else if (iOrdinal != 2) {
                            listI = iOrdinal != 3 ? AbstractC6820pM.i(new C4148fN1(R.string.shell_home_qa_music, AbstractC6726p03.Y(), "Koi pyaara gaana bajao"), new C4148fN1(R.string.shell_home_qa_study, AbstractC6726p03.t0(), "Padhai me meri help karo"), new C4148fN1(R.string.shell_home_qa_journal, P53.a(), "Mujhe vent karna hai, sun na"), new C4148fN1(R.string.shell_home_qa_automation, AbstractC3409cc3.c(), "Mere liye ek routine set karo"), new C4148fN1(R.string.shell_home_qa_smarthome, AbstractC9301yc3.g(), "Ghar ke devices ka status batao"), new C4148fN1(R.string.shell_home_qa_reminder, AbstractC6726p03.j0(), "Ek reminder set karni hai"), new C4148fN1(R.string.shell_home_qa_gossip, Dh3.b(), "Kuch masaledaar gossip sunao")) : AbstractC6820pM.i(new C4148fN1(R.string.shell_home_qa_tasks, AbstractC6726p03.w0(), "Aaj ke mere tasks bata do"), new C4148fN1(R.string.shell_home_qa_focus, Jg3.f(), "Focus mode shuru karo, kaam karna hai"), new C4148fN1(R.string.shell_home_qa_reminder, AbstractC6726p03.j0(), "Ek reminder set karna hai"), new C4148fN1(R.string.shell_home_qa_news, Z03.c(), "Aaj ki important news batao"), new C4148fN1(R.string.shell_home_qa_study, AbstractC6726p03.t0(), "Ek cheez samajhni hai, madad karo"), new C4148fN1(R.string.shell_home_qa_automation, AbstractC3409cc3.c(), "Mere liye ek routine set karo"));
                        } else {
                            C6986pz0 c6986pz0B = AbstractC8249ug3.a;
                            if (c6986pz0B == null) {
                                C6450nz0 c6450nz0 = new C6450nz0("Rounded.Whatshot", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                                int i3 = ZJ2.a;
                                C0453Ei2 c0453Ei2 = new C0453Ei2(C8427vM.b);
                                C0724Gy1 c0724Gy1C = AbstractC1329Mu.c(17.09f, 4.56f);
                                c0724Gy1C.d(-0.7f, -1.03f, -1.5f, -1.99f, -2.4f, -2.85f);
                                c0724Gy1C.d(-0.35f, -0.34f, -0.94f, -0.02f, -0.84f, 0.46f);
                                c0724Gy1C.d(0.19f, 0.94f, 0.39f, 2.18f, 0.39f, 3.29f);
                                c0724Gy1C.d(0.0f, 2.06f, -1.35f, 3.73f, -3.41f, 3.73f);
                                c0724Gy1C.d(-1.54f, 0.0f, -2.8f, -0.93f, -3.35f, -2.26f);
                                c0724Gy1C.d(-0.1f, -0.2f, -0.14f, -0.32f, -0.2f, -0.54f);
                                c0724Gy1C.d(-0.11f, -0.42f, -0.66f, -0.55f, -0.9f, -0.18f);
                                c0724Gy1C.d(-0.18f, 0.27f, -0.35f, 0.54f, -0.51f, 0.83f);
                                c0724Gy1C.c(4.68f, 9.08f, 4.0f, 11.46f, 4.0f, 14.0f);
                                c0724Gy1C.d(0.0f, 4.42f, 3.58f, 8.0f, 8.0f, 8.0f);
                                c0724Gy1C.k(8.0f, -3.58f, 8.0f, -8.0f);
                                c0724Gy1C.d(0.0f, -3.49f, -1.08f, -6.73f, -2.91f, -9.44f);
                                c0724Gy1C.b();
                                c0724Gy1C.i(11.71f, 19.0f);
                                c0724Gy1C.d(-1.78f, 0.0f, -3.22f, -1.4f, -3.22f, -3.14f);
                                c0724Gy1C.d(0.0f, -1.62f, 1.05f, -2.76f, 2.81f, -3.12f);
                                c0724Gy1C.d(1.47f, -0.3f, 2.98f, -0.93f, 4.03f, -1.92f);
                                c0724Gy1C.d(0.28f, -0.26f, 0.74f, -0.14f, 0.82f, 0.23f);
                                c0724Gy1C.d(0.23f, 1.02f, 0.35f, 2.08f, 0.35f, 3.15f);
                                c0724Gy1C.d(0.01f, 2.65f, -2.14f, 4.8f, -4.79f, 4.8f);
                                c0724Gy1C.b();
                                C6450nz0.a(c6450nz0, c0724Gy1C.O, "", c0453Ei2, 1.0f, null, 1.0f, 1.0f, 0, 2, 1.0f, 14336);
                                c6986pz0B = c6450nz0.b();
                                AbstractC8249ug3.a = c6986pz0B;
                            }
                            listI = AbstractC6820pM.i(new C4148fN1(R.string.shell_home_qa_roast, c6986pz0B, "Mujhe ek savage roast sunao"), new C4148fN1(R.string.shell_home_qa_music, AbstractC6726p03.Y(), "Koi mast gaana bajao"), new C4148fN1(R.string.shell_home_qa_vent, P53.a(), "Mujhe vent karna hai, sun"), new C4148fN1(R.string.shell_home_qa_study, AbstractC6726p03.t0(), "Padhai me meri help karo"), new C4148fN1(R.string.shell_home_qa_gossip, Dh3.b(), "Kuch interesting gossip sunao"), new C4148fN1(R.string.shell_home_qa_reminder, AbstractC6726p03.j0(), "Ek reminder set karni hai"));
                        }
                        float f = AbstractC7156qc1.b;
                        float f2 = 2;
                        Zg3.b(d.d(C2527Yh1.b, 1.0f), null, null, false, AbstractC8255ui.g(f), null, null, false, new C8086u5(listI, ((((Configuration) c7639sQ.l(AndroidCompositionLocals_androidKt.a)).screenWidthDp - (AbstractC7156qc1.e * f2)) - (f2 * f)) / 3.0f, interfaceC0139Bi0, 2), c7639sQ, 24582, 238);
                    }
                    BO1 bo1V = c7639sQ.v();
                    if (bo1V != null) {
                        bo1V.d = new C2462Xr0(enumC4104fC1, interfaceC0139Bi0, i, 0);
                    }
                }

                /* JADX WARN: Code duplicated, block: B:100:0x0248  */
                /* JADX WARN: Code duplicated, block: B:101:0x024c  */
                /* JADX WARN: Code duplicated, block: B:106:0x0267  */
                /* JADX WARN: Code duplicated, block: B:109:0x026f  */
                /* JADX WARN: Code duplicated, block: B:111:0x0275  */
                /* JADX WARN: Code duplicated, block: B:113:0x027c  */
                /* JADX WARN: Code duplicated, block: B:114:0x0280  */
                /* JADX WARN: Code duplicated, block: B:116:0x02a5  */
                /* JADX WARN: Code duplicated, block: B:118:0x02a9  */
                /* JADX WARN: Code duplicated, block: B:120:0x02b2  */
                /* JADX WARN: Code duplicated, block: B:122:0x02b8  */
                /* JADX WARN: Code duplicated, block: B:124:0x02bf  */
                /* JADX WARN: Code duplicated, block: B:125:0x02c3  */
                /* JADX WARN: Code duplicated, block: B:132:0x02fc  */
                /* JADX WARN: Code duplicated, block: B:55:0x0132  */
                /* JADX WARN: Code duplicated, block: B:56:0x0134  */
                /* JADX WARN: Code duplicated, block: B:59:0x0141  */
                /* JADX WARN: Code duplicated, block: B:60:0x0143  */
                /* JADX WARN: Code duplicated, block: B:64:0x014f  */
                /* JADX WARN: Code duplicated, block: B:67:0x0169  */
                /* JADX WARN: Code duplicated, block: B:68:0x016b  */
                /* JADX WARN: Code duplicated, block: B:71:0x0186  */
                /* JADX WARN: Code duplicated, block: B:72:0x018e  */
                /* JADX WARN: Code duplicated, block: B:75:0x01aa  */
                /* JADX WARN: Code duplicated, block: B:76:0x01ac  */
                /* JADX WARN: Code duplicated, block: B:80:0x01b5  */
                /* JADX WARN: Code duplicated, block: B:83:0x01e3  */
                /* JADX WARN: Code duplicated, block: B:85:0x01ea  */
                /* JADX WARN: Code duplicated, block: B:86:0x01ee  */
                /* JADX WARN: Code duplicated, block: B:91:0x020b  */
                /* JADX WARN: Code duplicated, block: B:96:0x021d  */
                /* JADX WARN: Code duplicated, block: B:98:0x0241  */
                public static final void h(boolean z, long j, C7121qU0 c7121qU0, C7639sQ c7639sQ, int i) {
                    int i2;
                    MP mp;
                    MP mp2;
                    boolean z2;
                    boolean z3;
                    boolean z4;
                    Object objQ;
                    boolean zG;
                    float f;
                    InterfaceC3170bi1 interfaceC3170bi1B;
                    boolean z5;
                    Object objQ2;
                    InterfaceC2611Zc1 interfaceC2611Zc1E;
                    int i3;
                    AB1 ab1N;
                    InterfaceC3170bi1 interfaceC3170bi1C;
                    MP mp3;
                    MP mp4;
                    boolean z6;
                    C6986pz0 c6986pz0W;
                    int i4;
                    KH kh;
                    InterfaceC2611Zc1 interfaceC2611Zc1E2;
                    int i5;
                    AB1 ab1N2;
                    InterfaceC3170bi1 interfaceC3170bi1C2;
                    C6986pz0 c6986pz0W2;
                    int i6;
                    c7639sQ.d0(1257198251);
                    if ((i & 14) == 0) {
                        i2 = (c7639sQ.h(z) ? 4 : 2) | i;
                    } else {
                        i2 = i;
                    }
                    if ((i & 112) == 0) {
                        i2 |= c7639sQ.f(j) ? 32 : 16;
                    }
                    if ((i & 896) == 0) {
                        i2 |= c7639sQ.i(c7121qU0) ? 256 : 128;
                    }
                    int i7 = i2;
                    if ((i7 & 731) == 146 && c7639sQ.F()) {
                        c7639sQ.V();
                    } else {
                        BA0 ba0H = AbstractC9048xf3.h(0, c7639sQ, "talkFab");
                        float f2 = z ? 1.05f : 1.0f;
                        CV cv = AbstractC6207n40.a;
                        C9184yA0 c9184yA0C = AbstractC9048xf3.c(ba0H, 1.0f, f2, Ea3.d(Ea3.h(1400, 0, cv, 2), 2, 4), "pulse", c7639sQ, 28728, 0);
                        C9184yA0 c9184yA0C2 = AbstractC9048xf3.c(ba0H, 0.1f, z ? 0.26f : 0.1f, Ea3.d(Ea3.h(1400, 0, cv, 2), 2, 4), "halo", c7639sQ, 28728, 0);
                        C1413Np c1413Np = C8289uq0.S;
                        C2527Yh1 c2527Yh1 = C2527Yh1.b;
                        InterfaceC3170bi1 interfaceC3170bi1L = d.l(c2527Yh1, 84);
                        InterfaceC2611Zc1 interfaceC2611Zc1E3 = AbstractC1837Rr.e(c1413Np, false);
                        int i8 = c7639sQ.P;
                        AB1 ab1N3 = c7639sQ.n();
                        InterfaceC3170bi1 interfaceC3170bi1C3 = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1L);
                        InterfaceC5228jQ.g.getClass();
                        InterfaceC0035Ai0 interfaceC0035Ai0 = C4962iQ.b;
                        boolean z7 = c7639sQ.a instanceof InterfaceC5041ii;
                        if (!z7) {
                            AbstractC2904ai3.m();
                            throw null;
                        }
                        c7639sQ.f0();
                        if (c7639sQ.O) {
                            c7639sQ.m(interfaceC0035Ai0);
                        } else {
                            c7639sQ.o0();
                        }
                        MP mp5 = C4962iQ.f;
                        Ve3.g(c7639sQ, mp5, interfaceC2611Zc1E3);
                        MP mp6 = C4962iQ.e;
                        Ve3.g(c7639sQ, mp6, ab1N3);
                        MP mp7 = C4962iQ.g;
                        if (c7639sQ.O) {
                            mp = mp6;
                        } else {
                            mp = mp6;
                            if (!AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i8))) {
                            }
                            mp2 = C4962iQ.d;
                            Ve3.g(c7639sQ, mp2, interfaceC3170bi1C3);
                            FillElement fillElement = d.c;
                            c7639sQ.b0(-810731185);
                            if ((i7 & 112) == 32) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            boolean zG2 = z2 | c7639sQ.g(c9184yA0C2);
                            if ((i7 & 14) == 4) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            z4 = zG2 | z3;
                            objQ = c7639sQ.Q();
                            Object obj = C6300nQ.a;
                            if (z4 || objQ == obj) {
                                objQ = new C7421rc(j, z, c9184yA0C2);
                                c7639sQ.l0(objQ);
                            }
                            c7639sQ.r(false);
                            AbstractC6106mg3.a(fillElement, (InterfaceC0139Bi0) objQ, c7639sQ, 6);
                            zG = AbstractC6647oh3.g();
                            if (zG) {
                                f = 66;
                            } else {
                                f = 64;
                            }
                            InterfaceC3170bi1 interfaceC3170bi1E = AbstractC5040ih3.e(d.l(c2527Yh1, f), ((Number) c9184yA0C.R.getValue()).floatValue());
                            if (zG) {
                                interfaceC3170bi1B = AbstractC6647oh3.f(c2527Yh1, KH.S, 66);
                            } else {
                                interfaceC3170bi1B = a.b(AbstractC7183qh3.a(c2527Yh1, RW1.a), j, AbstractC5416k63.a);
                            }
                            InterfaceC3170bi1 interfaceC3170bi1K = interfaceC3170bi1E.k(interfaceC3170bi1B);
                            c7639sQ.b0(-810709720);
                            if ((i7 & 896) == 256) {
                                z5 = true;
                            } else {
                                z5 = false;
                            }
                            objQ2 = c7639sQ.Q();
                            if (z5 || objQ2 == obj) {
                                objQ2 = new K4(6, c7121qU0);
                                c7639sQ.l0(objQ2);
                            }
                            c7639sQ.r(false);
                            InterfaceC3170bi1 interfaceC3170bi1E2 = a.e(interfaceC3170bi1K, false, null, null, (InterfaceC0035Ai0) objQ2, 7);
                            interfaceC2611Zc1E = AbstractC1837Rr.e(c1413Np, false);
                            i3 = c7639sQ.P;
                            ab1N = c7639sQ.n();
                            interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1E2);
                            if (z7) {
                                AbstractC2904ai3.m();
                                throw null;
                            }
                            c7639sQ.f0();
                            if (c7639sQ.O) {
                                c7639sQ.m(interfaceC0035Ai0);
                            } else {
                                c7639sQ.o0();
                            }
                            Ve3.g(c7639sQ, mp5, interfaceC2611Zc1E);
                            mp3 = mp;
                            Ve3.g(c7639sQ, mp3, ab1N);
                            if (c7639sQ.O && AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i3))) {
                                mp4 = mp7;
                            } else {
                                mp4 = mp7;
                                AbstractC6494o8.n(i3, c7639sQ, i3, mp4);
                            }
                            Ve3.g(c7639sQ, 
                            /*  JADX ERROR: Method code generation error
                                jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0218: INVOKE (r34v0 'c7639sQ' sQ), (r18v1 ?? I:??[OBJECT, ARRAY]), (r8v20 'interfaceC3170bi1C' bi1) STATIC call: Ve3.g(sQ, Fi0, java.lang.Object):void A[MD:(sQ, Fi0, java.lang.Object):void (m)] in method: Zr0.h(boolean, long, qU0, sQ, int):void, file: classes.dex
                                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                                	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                                	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:140)
                                	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:140)
                                	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:291)
                                	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:270)
                                	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
                                	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
                                	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$2(ClassGen.java:299)
                                	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(Unknown Source)
                                	at java.base/java.util.ArrayList.forEach(Unknown Source)
                                	at java.base/java.util.stream.SortedOps$RefSortingSink.end(Unknown Source)
                                	at java.base/java.util.stream.Sink$ChainedReference.end(Unknown Source)
                                	at java.base/java.util.stream.ReferencePipeline$7$1FlatMap.end(Unknown Source)
                                	at java.base/java.util.stream.AbstractPipeline.copyInto(Unknown Source)
                                	at java.base/java.util.stream.AbstractPipeline.wrapAndCopyInto(Unknown Source)
                                	at java.base/java.util.stream.ForEachOps$ForEachOp.evaluateSequential(Unknown Source)
                                	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.evaluateSequential(Unknown Source)
                                	at java.base/java.util.stream.AbstractPipeline.evaluate(Unknown Source)
                                	at java.base/java.util.stream.ReferencePipeline.forEach(Unknown Source)
                                	at jadx.core.codegen.ClassGen.addInnerClsAndMethods(ClassGen.java:295)
                                	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:284)
                                	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:268)
                                	at jadx.core.codegen.ClassGen.addClassCode(ClassGen.java:160)
                                	at jadx.core.codegen.ClassGen.makeClass(ClassGen.java:104)
                                	at jadx.core.codegen.CodeGen.wrapCodeGen(CodeGen.java:45)
                                	at jadx.core.codegen.CodeGen.generateJavaCode(CodeGen.java:34)
                                	at jadx.core.codegen.CodeGen.generate(CodeGen.java:22)
                                	at jadx.core.ProcessClass.process(ProcessClass.java:89)
                                	at jadx.core.ProcessClass.generateCode(ProcessClass.java:127)
                                	at jadx.core.dex.nodes.ClassNode.generateClassCode(ClassNode.java:414)
                                	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:402)
                                	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:320)
                                Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r18v1 ??
                                	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
                                */
                            /*
                                Method dump skipped, instruction units count: 772
                                To view this dump change 'Code comments level' option to 'DEBUG'
                            */
                            throw new UnsupportedOperationException("Method not decompiled: defpackage.AbstractC2670Zr0.h(boolean, long, qU0, sQ, int):void");
                        }
                    }
