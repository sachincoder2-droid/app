package defpackage;

import android.content.Context;
import androidx.compose.foundation.a;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.d;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.getmaya.android.R;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes.dex */
public abstract class Bh3 {
    public static final void a(List list, InterfaceC3170bi1 interfaceC3170bi1, C7639sQ c7639sQ, int i) {
        InterfaceC6123mk1 interfaceC6123mk1;
        Object obj;
        InterfaceC6123mk1 interfaceC6123mk2;
        Object obj2;
        boolean z;
        float f;
        C1309Mp c1309Mp;
        InterfaceC5041ii interfaceC5041ii;
        C8322uy1 c8322uy1;
        InterfaceC6123mk1 interfaceC6123mk3;
        Object obj3;
        Object objPrevious;
        InterfaceC6123mk1 interfaceC6123mk4;
        InterfaceC6123mk1 interfaceC6123mk5;
        Object obj4;
        Object obj5;
        c7639sQ.d0(-1621572664);
        Context context = (Context) c7639sQ.l(AndroidCompositionLocals_androidKt.b);
        Object objQ = c7639sQ.Q();
        Object obj6 = C6300nQ.a;
        Object objJ = objQ;
        if (objQ == obj6) {
            objJ = AbstractC7055qD2.j(A03.k(c7639sQ), c7639sQ);
        }
        WU wu = ((DQ) objJ).O;
        long j = AbstractC5386k03.f().k;
        c7639sQ.b0(-1051948826);
        Object objQ2 = c7639sQ.Q();
        Object obj7 = objQ2;
        if (objQ2 == obj6) {
            Object c4410gM = new C4410gM(context.getApplicationContext());
            c7639sQ.l0(c4410gM);
            obj7 = c4410gM;
        }
        C4410gM c4410gM2 = (C4410gM) obj7;
        Object objI = AbstractC9355yo2.i(-1051946521, c7639sQ, false);
        Object obj8 = objI;
        if (objI == obj6) {
            Object objK = LJ.b.k(context.getApplicationContext());
            c7639sQ.l0(objK);
            obj8 = objK;
        }
        LJ lj = (LJ) obj8;
        Object objI2 = AbstractC9355yo2.i(-1051935574, c7639sQ, false);
        if (objI2 == obj6) {
            Context applicationContext = context.getApplicationContext();
            Context applicationContext2 = applicationContext.getApplicationContext();
            Object c5468kJ = new C5468kJ(applicationContext, new C2240Vn2(new E0(applicationContext2, 13), new E0(applicationContext2, 14), new E0(applicationContext2, 15)), new C6762p8(applicationContext, 1));
            c7639sQ.l0(c5468kJ);
            objI2 = c5468kJ;
        }
        C5468kJ c5468kJ2 = (C5468kJ) objI2;
        c7639sQ.r(false);
        c7639sQ.b0(-1051925883);
        boolean zIsEmpty = list.isEmpty();
        C2527Yh1 c2527Yh1 = C2527Yh1.b;
        if (zIsEmpty) {
            IH.f(d.d(c2527Yh1, 1.0f), RW1.b(16), AbstractC6642og3.b(AbstractC5386k03.f().h, c7639sQ), null, null, AbstractC4954iO.a, c7639sQ, 196614, 24);
            c7639sQ.r(false);
            BO1 bo1V = c7639sQ.v();
            if (bo1V != null) {
                bo1V.d = new C5736lJ(list, interfaceC3170bi1, i, 0);
                return;
            }
            return;
        }
        Object objI3 = AbstractC9355yo2.i(-1051901731, c7639sQ, false);
        H53 h53 = H53.Y;
        Object obj9 = objI3;
        if (objI3 == obj6) {
            Object objH = T03.h(AbstractC6552oM.I(list), h53);
            c7639sQ.l0(objH);
            obj9 = objH;
        }
        InterfaceC6123mk1 interfaceC6123mk6 = (InterfaceC6123mk1) obj9;
        Object objI4 = AbstractC9355yo2.i(-1051899566, c7639sQ, false);
        Object obj10 = objI4;
        if (objI4 == obj6) {
            Object objH2 = T03.h(Boolean.FALSE, h53);
            c7639sQ.l0(objH2);
            obj10 = objH2;
        }
        InterfaceC6123mk1 interfaceC6123mk7 = (InterfaceC6123mk1) obj10;
        Object objI5 = AbstractC9355yo2.i(-1051897905, c7639sQ, false);
        Object obj11 = objI5;
        if (objI5 == obj6) {
            Object objH3 = T03.h("", h53);
            c7639sQ.l0(objH3);
            obj11 = objH3;
        }
        InterfaceC6123mk1 interfaceC6123mk8 = (InterfaceC6123mk1) obj11;
        Object objI6 = AbstractC9355yo2.i(-1051896205, c7639sQ, false);
        Q50 q50 = Q50.O;
        Object obj12 = objI6;
        if (objI6 == obj6) {
            Object objH4 = T03.h(q50, h53);
            c7639sQ.l0(objH4);
            obj12 = objH4;
        }
        InterfaceC6123mk1 interfaceC6123mk9 = (InterfaceC6123mk1) obj12;
        Object objI7 = AbstractC9355yo2.i(-1051893553, c7639sQ, false);
        Object obj13 = objI7;
        if (objI7 == obj6) {
            Object objH5 = T03.h("", h53);
            c7639sQ.l0(objH5);
            obj13 = objH5;
        }
        InterfaceC6123mk1 interfaceC6123mk10 = (InterfaceC6123mk1) obj13;
        Object objI8 = AbstractC9355yo2.i(-1051891828, c7639sQ, false);
        Object obj14 = objI8;
        if (objI8 == obj6) {
            Object objH6 = T03.h(q50, h53);
            c7639sQ.l0(objH6);
            obj14 = objH6;
        }
        InterfaceC6123mk1 interfaceC6123mk11 = (InterfaceC6123mk1) obj14;
        Object objI9 = AbstractC9355yo2.i(-1051889262, c7639sQ, false);
        Object obj15 = objI9;
        if (objI9 == obj6) {
            Object objH7 = T03.h(Boolean.FALSE, h53);
            c7639sQ.l0(objH7);
            obj15 = objH7;
        }
        InterfaceC6123mk1 interfaceC6123mk12 = (InterfaceC6123mk1) obj15;
        Object objI10 = AbstractC9355yo2.i(-1051877486, c7639sQ, false);
        Object obj16 = objI10;
        if (objI10 == obj6) {
            Object objH8 = T03.h(Boolean.FALSE, h53);
            c7639sQ.l0(objH8);
            obj16 = objH8;
        }
        InterfaceC6123mk1 interfaceC6123mk13 = (InterfaceC6123mk1) obj16;
        Object objI11 = AbstractC9355yo2.i(-1051875729, c7639sQ, false);
        Object obj17 = objI11;
        if (objI11 == obj6) {
            Object objH9 = T03.h("", h53);
            c7639sQ.l0(objH9);
            obj17 = objH9;
        }
        InterfaceC6123mk1 interfaceC6123mk14 = (InterfaceC6123mk1) obj17;
        Object objI12 = AbstractC9355yo2.i(-1051874127, c7639sQ, false);
        Object obj18 = objI12;
        if (objI12 == obj6) {
            Object objD = R03.d(0);
            c7639sQ.l0(objD);
            obj18 = objD;
        }
        C8322uy1 c8322uy2 = (C8322uy1) obj18;
        c7639sQ.r(false);
        A03.f(((C3064bK) interfaceC6123mk6.getValue()).a, Integer.valueOf(c8322uy2.h()), new C6272nJ(c5468kJ2, interfaceC6123mk6, interfaceC6123mk11, interfaceC6123mk12, interfaceC6123mk13, interfaceC6123mk14, null), c7639sQ);
        BU0 bu0G = AbstractC7837t83.g(new I2(4), new Q2(wu, context, c5468kJ2, interfaceC6123mk9, interfaceC6123mk10, 6), c7639sQ, 8);
        MM mmA = KM.a(AbstractC8255ui.c, C8289uq0.a0, c7639sQ, 0);
        int i2 = c7639sQ.P;
        AB1 ab1N = c7639sQ.n();
        InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1);
        InterfaceC5228jQ.g.getClass();
        InterfaceC0035Ai0 interfaceC0035Ai0 = C4962iQ.b;
        InterfaceC5041ii interfaceC5041ii2 = c7639sQ.a;
        if (!(interfaceC5041ii2 instanceof InterfaceC5041ii)) {
            AbstractC2904ai3.m();
            throw null;
        }
        c7639sQ.f0();
        if (c7639sQ.O) {
            c7639sQ.m(interfaceC0035Ai0);
        } else {
            c7639sQ.o0();
        }
        MP mp = C4962iQ.f;
        Ve3.g(c7639sQ, mp, mmA);
        MP mp2 = C4962iQ.e;
        Ve3.g(c7639sQ, mp2, ab1N);
        MP mp3 = C4962iQ.g;
        if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i2))) {
            AbstractC6494o8.n(i2, c7639sQ, i2, mp3);
        }
        MP mp4 = C4962iQ.d;
        Ve3.g(c7639sQ, mp4, interfaceC3170bi1C);
        C1309Mp c1309Mp2 = C8289uq0.Y;
        Ki3 ki3 = AbstractC8255ui.a;
        C3118bX1 c3118bX1B = AbstractC2850aX1.b(ki3, c1309Mp2, c7639sQ, 48);
        int i3 = c7639sQ.P;
        AB1 ab1N2 = c7639sQ.n();
        InterfaceC3170bi1 interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ, c2527Yh1);
        if (!(interfaceC5041ii2 instanceof InterfaceC5041ii)) {
            AbstractC2904ai3.m();
            throw null;
        }
        c7639sQ.f0();
        if (c7639sQ.O) {
            c7639sQ.m(interfaceC0035Ai0);
        } else {
            c7639sQ.o0();
        }
        Ve3.g(c7639sQ, mp, c3118bX1B);
        Ve3.g(c7639sQ, mp2, ab1N2);
        if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i3))) {
            AbstractC6494o8.n(i3, c7639sQ, i3, mp3);
        }
        Ve3.g(c7639sQ, mp4, interfaceC3170bi1C2);
        QW1 qw1 = RW1.a;
        InterfaceC3170bi1 interfaceC3170bi1A = AbstractC7183qh3.a(c2527Yh1, qw1);
        c7639sQ.b0(2027174691);
        Object objQ3 = c7639sQ.Q();
        if (objQ3 == obj6) {
            interfaceC6123mk1 = interfaceC6123mk7;
            Object mb = new MB(interfaceC6123mk1, 28);
            c7639sQ.l0(mb);
            obj = mb;
        } else {
            interfaceC6123mk1 = interfaceC6123mk7;
            obj = objQ3;
        }
        c7639sQ.r(false);
        InterfaceC3170bi1 interfaceC3170bi1E = a.e(interfaceC3170bi1A, false, null, null, (InterfaceC0035Ai0) obj, 7);
        float f2 = AbstractC7156qc1.c;
        float f3 = AbstractC7156qc1.b;
        InterfaceC3170bi1 interfaceC3170bi1N = androidx.compose.foundation.layout.a.n(interfaceC3170bi1E, f2, f3);
        InterfaceC6123mk1 interfaceC6123mk15 = interfaceC6123mk1;
        C3118bX1 c3118bX1B2 = AbstractC2850aX1.b(ki3, c1309Mp2, c7639sQ, 48);
        int i4 = c7639sQ.P;
        AB1 ab1N3 = c7639sQ.n();
        InterfaceC3170bi1 interfaceC3170bi1C3 = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1N);
        if (!(interfaceC5041ii2 instanceof InterfaceC5041ii)) {
            AbstractC2904ai3.m();
            throw null;
        }
        c7639sQ.f0();
        if (c7639sQ.O) {
            c7639sQ.m(interfaceC0035Ai0);
        } else {
            c7639sQ.o0();
        }
        Ve3.g(c7639sQ, mp, c3118bX1B2);
        Ve3.g(c7639sQ, mp2, ab1N3);
        if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i4))) {
            AbstractC6494o8.n(i4, c7639sQ, i4, mp3);
        }
        Ve3.g(c7639sQ, mp4, interfaceC3170bi1C3);
        AbstractC3760dw0.a(AbstractC6726p03.w(), null, d.l(c2527Yh1, 15), AbstractC5386k03.f().q, c7639sQ, 432, 0);
        AbstractC4857i13.a(c7639sQ, d.p(c2527Yh1, f3));
        DA2.b(((C3064bK) interfaceC6123mk6.getValue()).b, null, AbstractC5386k03.f().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f), c7639sQ, 0, 0, 65530);
        AbstractC4857i13.a(c7639sQ, d.p(c2527Yh1, AbstractC7156qc1.a));
        float f4 = 14;
        AbstractC3760dw0.a(AbstractC6726p03.t(), AbstractC5952m63.i(R.string.toolsui_code_switch_project, c7639sQ), d.l(c2527Yh1, f4), AbstractC5386k03.f().q, c7639sQ, 384, 0);
        c7639sQ.r(true);
        boolean zBooleanValue = ((Boolean) interfaceC6123mk15.getValue()).booleanValue();
        c7639sQ.b0(2027201092);
        Object objQ4 = c7639sQ.Q();
        if (objQ4 == obj6) {
            interfaceC6123mk2 = interfaceC6123mk15;
            Object mb2 = new MB(interfaceC6123mk2, 29);
            c7639sQ.l0(mb2);
            obj2 = mb2;
        } else {
            interfaceC6123mk2 = interfaceC6123mk15;
            obj2 = objQ4;
        }
        c7639sQ.r(false);
        AbstractC0630Gb.a(zBooleanValue, (InterfaceC0035Ai0) obj2, null, 0L, null, null, null, 0L, 0.0f, 0.0f, null, ZF2.m(-541690391, c7639sQ, new C8880x3(list, interfaceC6123mk6, interfaceC6123mk2, interfaceC6123mk9, 8)), c7639sQ, 48, 48, 2044);
        if (1.0f <= 0.0d) {
            throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
        }
        AbstractC4857i13.a(c7639sQ, new LayoutWeightElement(AbstractC9316yf3.e(1.0f, Float.MAX_VALUE), true));
        c7639sQ.b0(2027213136);
        if (!((List) interfaceC6123mk11.getValue()).isEmpty()) {
            InterfaceC3170bi1 interfaceC3170bi1N2 = androidx.compose.foundation.layout.a.n(a.e(AbstractC7183qh3.a(c2527Yh1, qw1), false, null, null, new C4595h3(c5468kJ2, interfaceC6123mk6, c8322uy2, 12), 7), f2, f3);
            C3118bX1 c3118bX1B3 = AbstractC2850aX1.b(ki3, c1309Mp2, c7639sQ, 48);
            int i5 = c7639sQ.P;
            AB1 ab1N4 = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C4 = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1N2);
            interfaceC5041ii = interfaceC5041ii2;
            if (!(interfaceC5041ii instanceof InterfaceC5041ii)) {
                AbstractC2904ai3.m();
                throw null;
            }
            c7639sQ.f0();
            if (c7639sQ.O) {
                c7639sQ.m(interfaceC0035Ai0);
            } else {
                c7639sQ.o0();
            }
            Ve3.g(c7639sQ, mp, c3118bX1B3);
            Ve3.g(c7639sQ, mp2, ab1N4);
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i5))) {
                AbstractC6494o8.n(i5, c7639sQ, i5, mp3);
            }
            Ve3.g(c7639sQ, mp4, interfaceC3170bi1C4);
            c1309Mp = c1309Mp2;
            c8322uy1 = c8322uy2;
            f = 1.0f;
            AbstractC3760dw0.a(AbstractC6726p03.v(), null, d.l(c2527Yh1, f4), AbstractC5386k03.f().q, c7639sQ, 432, 0);
            AbstractC4857i13.a(c7639sQ, d.p(c2527Yh1, f3));
            DA2.b(AbstractC5952m63.i(R.string.toolsui_code_clear, c7639sQ), null, AbstractC5386k03.f().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f), c7639sQ, 0, 0, 65530);
            z = true;
            c7639sQ.r(true);
        } else {
            z = true;
            f = 1.0f;
            c1309Mp = c1309Mp2;
            interfaceC5041ii = interfaceC5041ii2;
            c8322uy1 = c8322uy2;
        }
        c7639sQ.r(false);
        c7639sQ.r(z);
        C9224yK0 c9224yK0A = AbstractC9492zK0.a(c7639sQ);
        int i6 = (((Boolean) interfaceC6123mk12.getValue()).booleanValue() ? 1 : 0) + (!AbstractC8011tn2.o((String) interfaceC6123mk14.getValue()) ? 1 : 0);
        Integer numValueOf = Integer.valueOf(((List) interfaceC6123mk11.getValue()).size());
        Boolean bool = (Boolean) interfaceC6123mk12.getValue();
        bool.getClass();
        Boolean boolValueOf = Boolean.valueOf(!AbstractC8011tn2.o((String) interfaceC6123mk14.getValue()));
        c7639sQ.b0(1788859083);
        boolean zE = c7639sQ.e(i6) | c7639sQ.g(c9224yK0A);
        Object objQ5 = c7639sQ.Q();
        if (zE || objQ5 == obj6) {
            interfaceC6123mk3 = interfaceC6123mk11;
            Object c6808pJ = new C6808pJ(i6, c9224yK0A, interfaceC6123mk3, null);
            c7639sQ.l0(c6808pJ);
            obj3 = c6808pJ;
        } else {
            interfaceC6123mk3 = interfaceC6123mk11;
            obj3 = objQ5;
        }
        c7639sQ.r(false);
        A03.g(numValueOf, bool, boolValueOf, (InterfaceC0555Fi0) obj3, c7639sQ);
        List list2 = (List) interfaceC6123mk3.getValue();
        ListIterator listIterator = list2.listIterator(list2.size());
        do {
            if (!listIterator.hasPrevious()) {
                objPrevious = null;
                break;
            }
            objPrevious = listIterator.previous();
        } while (!((C3060bJ) objPrevious).b);
        C3060bJ c3060bJ = (C3060bJ) objPrevious;
        String str = c3060bJ != null ? c3060bJ.c : null;
        String str2 = str == null ? "" : str;
        InterfaceC3170bi1 interfaceC3170bi1D = d.d(c2527Yh1, f);
        if (f <= 0.0d) {
            throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
        }
        Zg3.a(interfaceC3170bi1D.k(new LayoutWeightElement(AbstractC9316yf3.e(f, Float.MAX_VALUE), true)), c9224yK0A, null, false, null, null, null, false, new C7611sJ(interfaceC6123mk3, j, str2, interfaceC6123mk14, c5468kJ2, interfaceC6123mk6, interfaceC6123mk12), c7639sQ, 0, 252);
        c7639sQ.b0(1789019029);
        if (!((List) interfaceC6123mk9.getValue()).isEmpty()) {
            InterfaceC3170bi1 interfaceC3170bi1Q = androidx.compose.foundation.layout.a.q(d.d(c2527Yh1, f), 0.0f, 0.0f, 0.0f, 4, 7);
            C3118bX1 c3118bX1B4 = AbstractC2850aX1.b(AbstractC8255ui.a, c1309Mp, c7639sQ, 48);
            int i7 = c7639sQ.P;
            AB1 ab1N5 = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C5 = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1Q);
            InterfaceC5228jQ.g.getClass();
            InterfaceC0035Ai0 interfaceC0035Ai1 = C4962iQ.b;
            if (!(interfaceC5041ii instanceof InterfaceC5041ii)) {
                AbstractC2904ai3.m();
                throw null;
            }
            c7639sQ.f0();
            if (c7639sQ.O) {
                c7639sQ.m(interfaceC0035Ai1);
            } else {
                c7639sQ.o0();
            }
            Ve3.g(c7639sQ, C4962iQ.f, c3118bX1B4);
            Ve3.g(c7639sQ, C4962iQ.e, ab1N5);
            MP mp5 = C4962iQ.g;
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i7))) {
                AbstractC6494o8.n(i7, c7639sQ, i7, mp5);
            }
            Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C5);
            String strI = AbstractC5952m63.i(R.string.toolsui_code_image_tag, c7639sQ);
            List list3 = (List) interfaceC6123mk9.getValue();
            c7639sQ.b0(2027424642);
            boolean zG = c7639sQ.g(strI);
            Object objQ6 = c7639sQ.Q();
            Object obj19 = objQ6;
            if (zG || objQ6 == obj6) {
                Object r8 = new R8(strI, 7);
                c7639sQ.l0(r8);
                obj19 = r8;
            }
            c7639sQ.r(false);
            String strJ = AbstractC5952m63.j(R.string.toolsui_code_attached, new Object[]{AbstractC6552oM.Q(list3, ", ", null, null, (InterfaceC0139Bi0) obj19, 30)}, c7639sQ);
            C4506gi c4506gi = C4506gi.a;
            c4506gi.a();
            long j2 = C4506gi.c().q;
            ZA2 za2R = C6536oI.R();
            if (f <= 0.0d) {
                throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
            }
            DA2.b(strJ, new LayoutWeightElement(AbstractC9316yf3.e(f, Float.MAX_VALUE), true), j2, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2R, c7639sQ, 0, 0, 65528);
            C6986pz0 c6986pz0V = AbstractC6726p03.v();
            String strI2 = AbstractC5952m63.i(R.string.toolsui_common_remove, c7639sQ);
            c4506gi.a();
            long j3 = C4506gi.c().r;
            c7639sQ.b0(2027435500);
            Object objQ7 = c7639sQ.Q();
            if (objQ7 == obj6) {
                interfaceC6123mk4 = interfaceC6123mk9;
                Object c7879tJ = new C7879tJ(interfaceC6123mk4, 0);
                c7639sQ.l0(c7879tJ);
                obj5 = c7879tJ;
            } else {
                interfaceC6123mk4 = interfaceC6123mk9;
                obj5 = objQ7;
            }
            c7639sQ.r(false);
            Sg3.a(c6986pz0V, strI2, j3, (InterfaceC0035Ai0) obj5, c7639sQ, 3072);
            c7639sQ.r(true);
        } else {
            interfaceC6123mk4 = interfaceC6123mk9;
        }
        if (!AbstractC8011tn2.o((String) AbstractC6494o8.h(c7639sQ, false, 1789046437, interfaceC6123mk10))) {
            String str3 = (String) interfaceC6123mk10.getValue();
            C4506gi.a.a();
            DA2.b(str3, null, C4506gi.c().m, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.R(), c7639sQ, 0, 0, 65530);
            AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, (float) 4));
        }
        c7639sQ.r(false);
        String str4 = (String) interfaceC6123mk8.getValue();
        c7639sQ.b0(1789054621);
        Object objQ8 = c7639sQ.Q();
        if (objQ8 == obj6) {
            interfaceC6123mk5 = interfaceC6123mk8;
            Object c7540s3 = new C7540s3(interfaceC6123mk5, 19);
            c7639sQ.l0(c7540s3);
            obj4 = c7540s3;
        } else {
            interfaceC6123mk5 = interfaceC6123mk8;
            obj4 = objQ8;
        }
        c7639sQ.r(false);
        AbstractC7529s03.c(str4, (InterfaceC0139Bi0) obj4, new C1509On(c5468kJ2, c4410gM2, lj, context, interfaceC6123mk5, interfaceC6123mk6, interfaceC6123mk4, interfaceC6123mk10, c8322uy1), j, !((List) interfaceC6123mk4.getValue()).isEmpty(), new C8518vh(bu0G, 6), AbstractC5952m63.i(R.string.toolsui_code_input_hint, c7639sQ), false, 0, ((Boolean) interfaceC6123mk13.getValue()).booleanValue(), 0L, 0L, c7639sQ, 12582960, 0, 3328);
        c7639sQ.r(true);
        BO1 bo1V2 = c7639sQ.v();
        if (bo1V2 != null) {
            bo1V2.d = new C5736lJ(list, interfaceC3170bi1, i, 1);
        }
    }

    public static final void b(int i) {
        if (i < 1) {
            throw new IllegalArgumentException(AbstractC6494o8.j("Expected positive parallelism level, but got ", i).toString());
        }
    }

    public static C6060mX c(C7639sQ c7639sQ) {
        float f = AbstractC5588kk2.a;
        GY gy = (GY) c7639sQ.l(CQ.f);
        boolean zD = c7639sQ.d(gy.a());
        Object objQ = c7639sQ.Q();
        Object obj = C6300nQ.a;
        if (zD || objQ == obj) {
            objQ = new YW(new C2659Zo1(gy));
            c7639sQ.l0(objQ);
        }
        YW yw = (YW) objQ;
        boolean zG = c7639sQ.g(yw);
        Object objQ2 = c7639sQ.Q();
        if (zG || objQ2 == obj) {
            objQ2 = new C6060mX(yw);
            c7639sQ.l0(objQ2);
        }
        return (C6060mX) objQ2;
    }
}
