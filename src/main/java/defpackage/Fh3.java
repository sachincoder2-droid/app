package defpackage;

import android.content.Context;
import androidx.compose.foundation.layout.a;
import androidx.compose.foundation.layout.d;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.getmaya.android.R;
import com.getmaya.android.core.MayaForegroundService;
import java.util.LinkedHashSet;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public abstract class Fh3 {
    public static final void a(int i, C7639sQ c7639sQ) {
        List listQ0;
        int i2;
        C2527Yh1 c2527Yh1;
        c7639sQ.d0(1030864383);
        if (i == 0 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            Context context = (Context) c7639sQ.l(AndroidCompositionLocals_androidKt.b);
            InterfaceC6123mk1 interfaceC6123mk1F = I2.f(MayaForegroundService.U6, c7639sQ);
            c7639sQ.b0(84601085);
            Object objQ = c7639sQ.Q();
            C6536oI c6536oI = C6300nQ.a;
            if (objQ == c6536oI) {
                objQ = R03.d(0);
                c7639sQ.l0(objQ);
            }
            C8322uy1 c8322uy1 = (C8322uy1) objQ;
            c7639sQ.r(false);
            UG2 ug2 = UG2.a;
            c7639sQ.b0(84603024);
            Object objQ2 = c7639sQ.Q();
            if (objQ2 == c6536oI) {
                objQ2 = new AJ(c8322uy1, null);
                c7639sQ.l0(objQ2);
            }
            c7639sQ.r(false);
            A03.e(c7639sQ, (InterfaceC0555Fi0) objQ2, ug2);
            int iH = c8322uy1.h();
            c7639sQ.b0(84606271);
            boolean zE = c7639sQ.e(iH);
            Object objQ3 = c7639sQ.Q();
            if (zE || objQ3 == c6536oI) {
                QK qk = QK.a;
                objQ3 = QK.b;
                c7639sQ.l0(objQ3);
            }
            String str = (String) objQ3;
            c7639sQ.r(false);
            int iH2 = c8322uy1.h();
            c7639sQ.b0(84608002);
            boolean zE2 = c7639sQ.e(iH2);
            Object objQ4 = c7639sQ.Q();
            if (zE2 || objQ4 == c6536oI) {
                QK qk2 = QK.a;
                objQ4 = Boolean.valueOf(QK.d());
                c7639sQ.l0(objQ4);
            }
            boolean zBooleanValue = ((Boolean) objQ4).booleanValue();
            c7639sQ.r(false);
            int iH3 = c8322uy1.h();
            c7639sQ.b0(84609956);
            boolean zE3 = c7639sQ.e(iH3);
            Object objQ5 = c7639sQ.Q();
            if (zE3 || objQ5 == c6536oI) {
                QK qk3 = QK.a;
                objQ5 = QK.d;
                c7639sQ.l0(objQ5);
            }
            String str2 = (String) objQ5;
            c7639sQ.r(false);
            int iH4 = c8322uy1.h();
            c7639sQ.b0(84611774);
            boolean zE4 = c7639sQ.e(iH4);
            Object objQ6 = c7639sQ.Q();
            if (zE4 || objQ6 == c6536oI) {
                QK qk4 = QK.a;
                objQ6 = QK.e;
                c7639sQ.l0(objQ6);
            }
            String str3 = (String) objQ6;
            c7639sQ.r(false);
            int iH5 = c8322uy1.h();
            c7639sQ.b0(84613373);
            boolean zE5 = c7639sQ.e(iH5);
            Object objQ7 = c7639sQ.Q();
            if (zE5 || objQ7 == c6536oI) {
                QK qk5 = QK.a;
                objQ7 = Integer.valueOf(QK.h);
                c7639sQ.l0(objQ7);
            }
            int iIntValue = ((Number) objQ7).intValue();
            c7639sQ.r(false);
            int iH6 = c8322uy1.h();
            c7639sQ.b0(84615073);
            boolean zE6 = c7639sQ.e(iH6);
            Object objQ8 = c7639sQ.Q();
            if (zE6 || objQ8 == c6536oI) {
                QK qk6 = QK.a;
                objQ8 = Integer.valueOf(QK.i);
                c7639sQ.l0(objQ8);
            }
            int iIntValue2 = ((Number) objQ8).intValue();
            c7639sQ.r(false);
            int iH7 = c8322uy1.h();
            c7639sQ.b0(84616800);
            boolean zE7 = c7639sQ.e(iH7);
            Object objQ9 = c7639sQ.Q();
            if (zE7 || objQ9 == c6536oI) {
                synchronized (QK.a) {
                    objQ9 = AbstractC6552oM.q0(QK.m);
                }
                c7639sQ.l0(objQ9);
            }
            List list = (List) objQ9;
            c7639sQ.r(false);
            int iH8 = c8322uy1.h();
            c7639sQ.b0(84618626);
            boolean zE8 = c7639sQ.e(iH8);
            Object objQ10 = c7639sQ.Q();
            if (zE8 || objQ10 == c6536oI) {
                QK qk7 = QK.a;
                objQ10 = QK.o;
                c7639sQ.l0(objQ10);
            }
            String str4 = (String) objQ10;
            c7639sQ.r(false);
            int iH9 = c8322uy1.h();
            c7639sQ.b0(84620514);
            boolean zE9 = c7639sQ.e(iH9);
            Object objQ11 = c7639sQ.Q();
            if (zE9 || objQ11 == c6536oI) {
                QK qk8 = QK.a;
                objQ11 = Long.valueOf(QK.j);
                c7639sQ.l0(objQ11);
            }
            long jLongValue = ((Number) objQ11).longValue();
            c7639sQ.r(false);
            int iH10 = c8322uy1.h();
            c7639sQ.b0(84622237);
            boolean zE10 = c7639sQ.e(iH10);
            Object objQ12 = c7639sQ.Q();
            if (zE10 || objQ12 == c6536oI) {
                QK qk9 = QK.a;
                objQ12 = QK.k;
                c7639sQ.l0(objQ12);
            }
            YJ yj = (YJ) objQ12;
            c7639sQ.r(false);
            int iH11 = c8322uy1.h();
            c7639sQ.b0(84624069);
            boolean zE11 = c7639sQ.e(iH11);
            Object objQ13 = c7639sQ.Q();
            if (zE11 || objQ13 == c6536oI) {
                QK qk10 = QK.a;
                objQ13 = Integer.valueOf(QK.l);
                c7639sQ.l0(objQ13);
            }
            int iIntValue3 = ((Number) objQ13).intValue();
            c7639sQ.r(false);
            int iH12 = c8322uy1.h();
            c7639sQ.b0(84626052);
            boolean zE12 = c7639sQ.e(iH12);
            Object objQ14 = c7639sQ.Q();
            if (zE12 || objQ14 == c6536oI) {
                synchronized (QK.a) {
                    listQ0 = AbstractC6552oM.q0(QK.n);
                }
                c7639sQ.l0(listQ0);
                objQ14 = listQ0;
            }
            List list2 = (List) objQ14;
            c7639sQ.r(false);
            int iH13 = c8322uy1.h();
            c7639sQ.b0(84627870);
            boolean zE13 = c7639sQ.e(iH13);
            Object objQ15 = c7639sQ.Q();
            if (zE13 || objQ15 == c6536oI) {
                QK qk11 = QK.a;
                objQ15 = QK.f;
                c7639sQ.l0(objQ15);
            }
            String str5 = (String) objQ15;
            c7639sQ.r(false);
            C2527Yh1 c2527Yh2 = C2527Yh1.b;
            MM mmA = KM.a(AbstractC8255ui.c, C8289uq0.a0, c7639sQ, 0);
            int i3 = c7639sQ.P;
            AB1 ab1N = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, c2527Yh2);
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
            Ve3.g(c7639sQ, C4962iQ.f, mmA);
            Ve3.g(c7639sQ, C4962iQ.e, ab1N);
            MP mp = C4962iQ.g;
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i3))) {
                AbstractC6494o8.n(i3, c7639sQ, i3, mp);
            }
            Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
            c7639sQ.b0(49316217);
            if (((C3004b6) interfaceC6123mk1F.getValue()) != null) {
                C3004b6 c3004b6 = (C3004b6) interfaceC6123mk1F.getValue();
                C4506gi.a.a();
                i2 = 12;
                c2527Yh1 = c2527Yh2;
                IH.f(d.d(c2527Yh2, 1.0f), RW1.b(16), AbstractC6642og3.b(C4506gi.c().h, c7639sQ), null, null, ZF2.m(-764859196, c7639sQ, new C3410cd(c3004b6, 7)), c7639sQ, 196614, 24);
                AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, 12));
            } else {
                i2 = 12;
                c2527Yh1 = c2527Yh2;
            }
            c7639sQ.r(false);
            C4506gi c4506gi = C4506gi.a;
            c4506gi.a();
            float f = 16;
            C2527Yh1 c2527Yh3 = c2527Yh1;
            IH.f(d.d(c2527Yh1, 1.0f), RW1.b(f), AbstractC6642og3.b(C4506gi.c().h, c7639sQ), null, null, ZF2.m(-127500823, c7639sQ, new CJ(str2, str, yj, zBooleanValue, str5, iIntValue2, iIntValue, jLongValue, context, str3, list, list2, str4, iIntValue3, c8322uy1)), c7639sQ, 196614, 24);
            AbstractC4857i13.a(c7639sQ, d.f(c2527Yh3, i2));
            c7639sQ.b0(49629735);
            Object objQ16 = c7639sQ.Q();
            if (objQ16 == c6536oI) {
                objQ16 = S72.g.d(context);
                c7639sQ.l0(objQ16);
            }
            S72 s72 = (S72) objQ16;
            c7639sQ.r(false);
            int iH14 = c8322uy1.h();
            c7639sQ.b0(49631945);
            boolean zE14 = c7639sQ.e(iH14);
            Object objQ17 = c7639sQ.Q();
            if (zE14 || objQ17 == c6536oI) {
                objQ17 = Boolean.valueOf(s72.p());
                c7639sQ.l0(objQ17);
            }
            boolean zBooleanValue2 = ((Boolean) objQ17).booleanValue();
            c7639sQ.r(false);
            int iH15 = c8322uy1.h();
            c7639sQ.b0(49634218);
            boolean zE15 = c7639sQ.e(iH15);
            Object objQ18 = c7639sQ.Q();
            if (zE15 || objQ18 == c6536oI) {
                objQ18 = s72.d();
                c7639sQ.l0(objQ18);
            }
            c7639sQ.r(false);
            c4506gi.a();
            IH.f(d.d(c2527Yh3, 1.0f), RW1.b(f), AbstractC6642og3.b(C4506gi.c().h, c7639sQ), null, null, ZF2.m(1185037984, c7639sQ, new C7689sc(zBooleanValue2, (List) objQ18, 1)), c7639sQ, 196614, 24);
            c7639sQ.r(true);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C7524s(i, 15);
        }
    }

    public static final void b(S72 s72, C7639sQ c7639sQ, int i) {
        boolean z;
        boolean z2;
        c7639sQ.d0(1891816300);
        Object objQ = c7639sQ.Q();
        C6536oI c6536oI = C6300nQ.a;
        if (objQ == c6536oI) {
            objQ = AbstractC7055qD2.j(A03.k(c7639sQ), c7639sQ);
        }
        WU wu = ((DQ) objQ).O;
        Context context = (Context) c7639sQ.l(AndroidCompositionLocals_androidKt.b);
        c7639sQ.b0(-335298086);
        Object objQ2 = c7639sQ.Q();
        H53 h53 = H53.Y;
        if (objQ2 == c6536oI) {
            objQ2 = T03.h(Boolean.FALSE, h53);
            c7639sQ.l0(objQ2);
        }
        InterfaceC6123mk1 interfaceC6123mk1 = (InterfaceC6123mk1) objQ2;
        Object objI = AbstractC9355yo2.i(-335296134, c7639sQ, false);
        if (objI == c6536oI) {
            objI = T03.h(Boolean.FALSE, h53);
            c7639sQ.l0(objI);
        }
        InterfaceC6123mk1 interfaceC6123mk2 = (InterfaceC6123mk1) objI;
        Object objI2 = AbstractC9355yo2.i(-335289254, c7639sQ, false);
        if (objI2 == c6536oI) {
            objI2 = T03.h(Boolean.FALSE, h53);
            c7639sQ.l0(objI2);
        }
        InterfaceC6123mk1 interfaceC6123mk3 = (InterfaceC6123mk1) objI2;
        Object objI3 = AbstractC9355yo2.i(-335280838, c7639sQ, false);
        if (objI3 == c6536oI) {
            objI3 = T03.h(Boolean.FALSE, h53);
            c7639sQ.l0(objI3);
        }
        InterfaceC6123mk1 interfaceC6123mk4 = (InterfaceC6123mk1) objI3;
        Object objI4 = AbstractC9355yo2.i(-335279142, c7639sQ, false);
        if (objI4 == c6536oI) {
            objI4 = T03.h(Boolean.FALSE, h53);
            c7639sQ.l0(objI4);
        }
        InterfaceC6123mk1 interfaceC6123mk5 = (InterfaceC6123mk1) objI4;
        Object objI5 = AbstractC9355yo2.i(-335268934, c7639sQ, false);
        if (objI5 == c6536oI) {
            objI5 = T03.h(Boolean.FALSE, h53);
            c7639sQ.l0(objI5);
        }
        InterfaceC6123mk1 interfaceC6123mk6 = (InterfaceC6123mk1) objI5;
        Object objI6 = AbstractC9355yo2.i(-335267174, c7639sQ, false);
        if (objI6 == c6536oI) {
            objI6 = T03.h(Boolean.FALSE, h53);
            c7639sQ.l0(objI6);
        }
        InterfaceC6123mk1 interfaceC6123mk7 = (InterfaceC6123mk1) objI6;
        Object objI7 = AbstractC9355yo2.i(-335265190, c7639sQ, false);
        if (objI7 == c6536oI) {
            objI7 = T03.h(Boolean.FALSE, h53);
            c7639sQ.l0(objI7);
        }
        InterfaceC6123mk1 interfaceC6123mk8 = (InterfaceC6123mk1) objI7;
        Object objI8 = AbstractC9355yo2.i(-335257414, c7639sQ, false);
        if (objI8 == c6536oI) {
            objI8 = T03.h(Boolean.FALSE, h53);
            c7639sQ.l0(objI8);
        }
        InterfaceC6123mk1 interfaceC6123mk9 = (InterfaceC6123mk1) objI8;
        Object objI9 = AbstractC9355yo2.i(-335255530, c7639sQ, false);
        if (objI9 == c6536oI) {
            objI9 = AbstractC7896tN0.f(0, h53, c7639sQ);
        }
        InterfaceC6123mk1 interfaceC6123mk10 = (InterfaceC6123mk1) objI9;
        Object objI10 = AbstractC9355yo2.i(-335253894, c7639sQ, false);
        if (objI10 == c6536oI) {
            objI10 = T03.h(Boolean.FALSE, h53);
            c7639sQ.l0(objI10);
        }
        InterfaceC6123mk1 interfaceC6123mk11 = (InterfaceC6123mk1) objI10;
        Object objI11 = AbstractC9355yo2.i(-335252123, c7639sQ, false);
        if (objI11 == c6536oI) {
            objI11 = T03.h(null, h53);
            c7639sQ.l0(objI11);
        }
        InterfaceC6123mk1 interfaceC6123mk12 = (InterfaceC6123mk1) objI11;
        Object objI12 = AbstractC9355yo2.i(-335249941, c7639sQ, false);
        if (objI12 == c6536oI) {
            objI12 = T03.h(EnumC8612w3.O, h53);
            c7639sQ.l0(objI12);
        }
        InterfaceC6123mk1 interfaceC6123mk13 = (InterfaceC6123mk1) objI12;
        Object objI13 = AbstractC9355yo2.i(-335247473, c7639sQ, false);
        if (objI13 == c6536oI) {
            objI13 = T03.h(null, h53);
            c7639sQ.l0(objI13);
        }
        InterfaceC6123mk1 interfaceC6123mk14 = (InterfaceC6123mk1) objI13;
        c7639sQ.r(false);
        A03.e(c7639sQ, new C6199n22(s72, context, interfaceC6123mk2, interfaceC6123mk3, interfaceC6123mk4, interfaceC6123mk5, interfaceC6123mk6, interfaceC6123mk7, interfaceC6123mk10, interfaceC6123mk11, interfaceC6123mk8, interfaceC6123mk9, interfaceC6123mk1, null), UG2.a);
        C2527Yh1 c2527Yh1 = C2527Yh1.b;
        float f = 16;
        InterfaceC3170bi1 interfaceC3170bi1N = a.n(AbstractC9058xh3.d(d.c, AbstractC9058xh3.c(0, c7639sQ, 0, 1)), 18, f);
        MM mmA = KM.a(AbstractC8255ui.c, C8289uq0.a0, c7639sQ, 0);
        int i2 = c7639sQ.P;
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
        Ve3.g(c7639sQ, C4962iQ.f, mmA);
        Ve3.g(c7639sQ, C4962iQ.e, ab1N);
        MP mp = C4962iQ.g;
        if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i2))) {
            AbstractC6494o8.n(i2, c7639sQ, i2, mp);
        }
        Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
        c7639sQ.b0(-1469930017);
        if (((Boolean) interfaceC6123mk1.getValue()).booleanValue()) {
            C3639dU c3639dU = (C3639dU) wu;
            AbstractC2904ai3.j(N73.b(), AbstractC5952m63.i(R.string.settings_core_secret_gf_title, c7639sQ), null, AbstractC5952m63.i(R.string.settings_core_secret_gf_sub, c7639sQ), 0L, null, false, "secret.gf", ZF2.m(-1273898719, c7639sQ, new C9590zh(context, interfaceC6123mk3, interfaceC6123mk2, interfaceC6123mk5, interfaceC6123mk11, interfaceC6123mk4, interfaceC6123mk7, interfaceC6123mk8, interfaceC6123mk9, interfaceC6123mk10, c3639dU, s72, interfaceC6123mk6, interfaceC6123mk13, interfaceC6123mk12, interfaceC6123mk14)), c7639sQ, 113246208, 116);
            AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, f));
            AbstractC2904ai3.j(AbstractC3707di3.d(), AbstractC5952m63.i(R.string.settings_core_secret_levels_title, c7639sQ), null, AbstractC5952m63.i(R.string.settings_core_secret_levels_sub, c7639sQ), 0L, null, false, "secret.levels", AbstractC6564oP.b, c7639sQ, 113246208, 116);
            EnumC8344v3 enumC8344v3 = (EnumC8344v3) AbstractC6494o8.i(c2527Yh1, 24, c7639sQ, interfaceC6123mk12);
            c7639sQ.b0(1476864049);
            if (enumC8344v3 == null) {
                z = false;
                z2 = true;
            } else {
                EnumC8612w3 enumC8612w3 = (EnumC8612w3) interfaceC6123mk13.getValue();
                CC0 cc0 = (CC0) interfaceC6123mk14.getValue();
                c7639sQ.b0(-1032508793);
                Object objQ3 = c7639sQ.Q();
                if (objQ3 == c6536oI) {
                    objQ3 = new C4187fX0(interfaceC6123mk12, 26);
                    c7639sQ.l0(objQ3);
                }
                InterfaceC0139Bi0 interfaceC0139Bi0 = (InterfaceC0139Bi0) objQ3;
                Object objI14 = AbstractC9355yo2.i(-1032507287, c7639sQ, false);
                if (objI14 == c6536oI) {
                    objI14 = new O91(interfaceC6123mk12, 24);
                    c7639sQ.l0(objI14);
                }
                c7639sQ.r(false);
                C7003q22 c7003q22 = new C7003q22(c3639dU, interfaceC6123mk6, s72, interfaceC6123mk13, interfaceC6123mk2, interfaceC6123mk5, interfaceC6123mk12);
                C8878x22 c8878x22 = new C8878x22(c3639dU, s72, interfaceC6123mk4, interfaceC6123mk10, interfaceC6123mk12);
                z = false;
                C8653wB1 c8653wB1 = new C8653wB1(c3639dU, interfaceC6123mk7, s72, context, interfaceC6123mk11, interfaceC6123mk8, interfaceC6123mk9, interfaceC6123mk2, interfaceC6123mk5, interfaceC6123mk12, interfaceC6123mk14);
                z2 = true;
                G83.a(enumC8344v3, enumC8612w3, cc0, interfaceC0139Bi0, (InterfaceC0035Ai0) objI14, c7003q22, c8878x22, c8653wB1, c7639sQ, 27648);
            }
            c7639sQ.r(z);
            c7639sQ.r(z);
        } else {
            c7639sQ.r(false);
            z2 = true;
        }
        c7639sQ.r(z2);
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C3796e4(s72, i, 8);
        }
    }

    public static final void c(InterfaceC6123mk1 interfaceC6123mk1, boolean z) {
        interfaceC6123mk1.setValue(Boolean.valueOf(z));
    }

    public static final void d(InterfaceC6123mk1 interfaceC6123mk1, boolean z) {
        interfaceC6123mk1.setValue(Boolean.valueOf(z));
    }

    public static final String e(FC0 fc0, C7639sQ c7639sQ) {
        int i;
        c7639sQ.b0(-469035887);
        int iOrdinal = fc0.ordinal();
        if (iOrdinal == 0) {
            i = R.string.settings_core_secret_level_friendly;
        } else if (iOrdinal == 1) {
            i = R.string.settings_core_secret_level_romantic;
        } else {
            if (iOrdinal != 2) {
                throw new C6288nN();
            }
            i = R.string.settings_core_secret_level_intense;
        }
        String strI = AbstractC5952m63.i(i, c7639sQ);
        c7639sQ.r(false);
        return strI;
    }

    public static final long f(int i) {
        int iC = AbstractC0094Ax.C(i);
        if (iC == 3) {
            C4506gi.a.a();
            return C4506gi.c().n;
        }
        if (iC == 4) {
            C4506gi.a.a();
            return C4506gi.c().k;
        }
        if (iC != 5) {
            C4506gi.a.a();
            return C4506gi.c().k;
        }
        C4506gi.a.a();
        return C4506gi.c().q;
    }

    public static LinkedHashSet g(JSONArray jSONArray) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
            if (jSONObjectOptJSONObject != null && AbstractC2894ag3.b(jSONObjectOptJSONObject.optString("platform"), "pc") && !jSONObjectOptJSONObject.optBoolean("shared", false)) {
                Object objOpt = jSONObjectOptJSONObject.opt("id");
                String string = objOpt != null ? objOpt.toString() : null;
                if (string == null) {
                    string = "";
                }
                if (string.length() > 0 && !string.equals("null")) {
                    linkedHashSet.add(string);
                }
            }
        }
        return linkedHashSet;
    }
}
