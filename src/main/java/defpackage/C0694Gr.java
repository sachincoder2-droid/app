package defpackage;

import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.a;
import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/* JADX INFO: renamed from: Gr, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0694Gr extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ boolean Q;
    public final /* synthetic */ Object R;
    public final /* synthetic */ Object S;
    public final /* synthetic */ Object T;
    public final /* synthetic */ Object U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0694Gr(WU wu, C5398k30 c5398k30, C3454cm1 c3454cm1, String str, boolean z) {
        super(2);
        this.P = 2;
        this.Q = z;
        this.T = wu;
        this.R = c5398k30;
        this.S = str;
        this.U = c3454cm1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        boolean z;
        String strG;
        C2527Yh1 c2527Yh1;
        ArrayList arrayListA;
        C2527Yh1 c2527Yh2;
        String strG2;
        C2527Yh1 c2527Yh3 = C2527Yh1.b;
        int i = 11;
        UG2 ug2 = UG2.a;
        Object obj3 = this.T;
        Object obj4 = this.U;
        boolean z2 = this.Q;
        Object obj5 = this.S;
        Object obj6 = this.R;
        switch (this.P) {
            case 0:
                C7639sQ c7639sQ = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ.F()) {
                    c7639sQ.V();
                } else {
                    MM mmA = KM.a(AbstractC8255ui.g(10), C8289uq0.a0, c7639sQ, 6);
                    int i2 = c7639sQ.P;
                    AB1 ab1N = c7639sQ.n();
                    InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, c2527Yh3);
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
                    C4506gi c4506gi = C4506gi.a;
                    c4506gi.a();
                    DA2.b((String) obj5, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f), c7639sQ, 0, 0, 65530);
                    InterfaceC6123mk1 interfaceC6123mk1 = (InterfaceC6123mk1) obj6;
                    String str = (String) interfaceC6123mk1.getValue();
                    boolean z3 = !z2;
                    C9476zG0 c9476zG0 = AbstractC1629Pr.a;
                    C1041Jz2 c1041Jz2N = AbstractC2904ai3.n(c7639sQ);
                    InterfaceC3170bi1 interfaceC3170bi1D = d.d(c2527Yh3, 1.0f);
                    c7639sQ.b0(1581059266);
                    Object objQ = c7639sQ.Q();
                    if (objQ == C6300nQ.a) {
                        objQ = new C7540s3(interfaceC6123mk1, 10);
                        c7639sQ.l0(objQ);
                    }
                    c7639sQ.r(false);
                    IH.i(str, (InterfaceC0139Bi0) objQ, interfaceC3170bi1D, z3, false, null, AbstractC3080bO.c, null, null, null, null, null, null, false, null, c9476zG0, null, true, 0, 0, null, c1041Jz2N, c7639sQ, 1573296, 12779520, 0, 1933232);
                    c7639sQ.b0(1581072052);
                    if (z2) {
                        z = false;
                        AbstractC1629Pr.e(0, c7639sQ, AbstractC5952m63.i(R.string.toolsui_home_asking_box, c7639sQ));
                    } else {
                        z = false;
                    }
                    c7639sQ.r(z);
                    String str2 = (String) obj3;
                    String str3 = (str2 == null || !AbstractC2894ag3.b((String) ((InterfaceC6123mk1) obj4).getValue(), (String) interfaceC6123mk1.getValue())) ? null : str2;
                    c7639sQ.b0(1581076472);
                    if (str3 != null) {
                        c4506gi.a();
                        DA2.b(str3, null, C4506gi.c().o, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f), c7639sQ, 0, 0, 65530);
                    }
                    c7639sQ.r(false);
                    c7639sQ.r(true);
                }
                return ug2;
            case 1:
                C7639sQ c7639sQ2 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ2.F()) {
                    c7639sQ2.V();
                } else if (z2) {
                    C2628Zg2 c2628Zg2 = (C2628Zg2) obj5;
                    if (!c2628Zg2.isEmpty()) {
                        c7639sQ2.b0(2071384047);
                        InterfaceC0139Bi0 interfaceC0139Bi0 = (InterfaceC0139Bi0) obj3;
                        InterfaceC0035Ai0 interfaceC0035Ai0 = (InterfaceC0035Ai0) obj4;
                        boolean zG = c7639sQ2.g(interfaceC0139Bi0) | c7639sQ2.g(interfaceC0035Ai0);
                        Object objQ2 = c7639sQ2.Q();
                        if (zG || objQ2 == C6300nQ.a) {
                            objQ2 = new C8637w8(interfaceC0139Bi0, c2628Zg2, interfaceC0035Ai0, (InterfaceC6123mk1) obj6, 9);
                            c7639sQ2.l0(objQ2);
                        }
                        c7639sQ2.r(false);
                        AbstractC6905pf3.c((InterfaceC0035Ai0) objQ2, null, false, null, null, null, null, null, null, ZF2.m(329034292, c7639sQ2, new C9523zS(c2628Zg2, 0)), c7639sQ2, 805306368, 510);
                    }
                }
                return ug2;
            case 2:
                C7639sQ c7639sQ3 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ3.F()) {
                    c7639sQ3.V();
                } else {
                    C5398k30 c5398k30 = (C5398k30) obj6;
                    WU wu = (WU) obj3;
                    if (z2) {
                        c7639sQ3.b0(1267562365);
                        Ze3.a(new C9016xZ0(wu, c5398k30, 1), null, false, null, null, PO.e, c7639sQ3, 196608, 30);
                        c7639sQ3.r(false);
                    } else {
                        c7639sQ3.b0(1268045097);
                        Ze3.a(new C5533kZ0(wu, c5398k30, (C3454cm1) obj4, (String) obj5), null, false, null, null, PO.f, c7639sQ3, 196608, 30);
                        c7639sQ3.r(false);
                    }
                }
                return ug2;
            case 3:
                C7639sQ c7639sQ4 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c7639sQ4.F()) {
                    c7639sQ4.V();
                } else {
                    c7639sQ4.b0(1264683960);
                    C4493gf1 c4493gf1 = (C4493gf1) obj3;
                    InterfaceC0555Fi0 interfaceC0555Fi0 = (InterfaceC0555Fi0) obj5;
                    if (interfaceC0555Fi0 != null) {
                        AbstractC4242fi3.a(AbstractC6494o8.e(z2 ? c4493gf1.b : c4493gf1.e, RS.a), ZF2.m(2035552199, c7639sQ4, new I8(interfaceC0555Fi0, 10)), c7639sQ4, 56);
                    }
                    c7639sQ4.r(false);
                    EQ eq = RS.a;
                    InterfaceC0555Fi0 interfaceC0555Fi1 = (InterfaceC0555Fi0) obj6;
                    AbstractC4242fi3.a(AbstractC6494o8.e(z2 ? c4493gf1.a : c4493gf1.d, eq), ZF2.m(-1728894036, c7639sQ4, new Z6(interfaceC0555Fi0, interfaceC0555Fi1, (JN) ((InterfaceC0555Fi0) obj4))), c7639sQ4, 56);
                    if (interfaceC0555Fi1 != null) {
                        AbstractC4242fi3.a(AbstractC6494o8.e(z2 ? c4493gf1.c : c4493gf1.f, eq), ZF2.m(580312062, c7639sQ4, new I8(interfaceC0555Fi1, i)), c7639sQ4, 56);
                    }
                }
                return ug2;
            case 4:
                C7639sQ c7639sQ5 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c7639sQ5.F()) {
                    c7639sQ5.V();
                } else {
                    C2527Yh1 c2527Yh4 = C2527Yh1.b;
                    InterfaceC3170bi1 interfaceC3170bi1Q = a.q(c2527Yh4, 16, 0.0f, 24, 0.0f, 10);
                    C3118bX1 c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.a, C8289uq0.Y, c7639sQ5, 48);
                    int i3 = c7639sQ5.P;
                    AB1 ab1N2 = c7639sQ5.n();
                    InterfaceC3170bi1 interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ5, interfaceC3170bi1Q);
                    InterfaceC5228jQ.g.getClass();
                    C4643hD0 c4643hD1 = C4962iQ.b;
                    boolean z4 = c7639sQ5.a instanceof InterfaceC5041ii;
                    if (!z4) {
                        AbstractC2904ai3.m();
                        throw null;
                    }
                    c7639sQ5.f0();
                    if (c7639sQ5.O) {
                        c7639sQ5.m(c4643hD1);
                    } else {
                        c7639sQ5.o0();
                    }
                    MP mp2 = C4962iQ.f;
                    Ve3.g(c7639sQ5, mp2, c3118bX1B);
                    MP mp3 = C4962iQ.e;
                    Ve3.g(c7639sQ5, mp3, ab1N2);
                    MP mp4 = C4962iQ.g;
                    if (c7639sQ5.O || !AbstractC2894ag3.b(c7639sQ5.Q(), Integer.valueOf(i3))) {
                        AbstractC6494o8.n(i3, c7639sQ5, i3, mp4);
                    }
                    MP mp5 = C4962iQ.d;
                    Ve3.g(c7639sQ5, mp5, interfaceC3170bi1C2);
                    c7639sQ5.b0(-449407448);
                    InterfaceC0555Fi0 interfaceC0555Fi2 = (InterfaceC0555Fi0) obj5;
                    C4722hX c4722hX = (C4722hX) obj3;
                    if (interfaceC0555Fi2 != null) {
                        c4722hX.getClass();
                        c7639sQ5.b0(1141354218);
                        InterfaceC6123mk1 interfaceC6123mk1O = T03.o(new C8427vM(z2 ? c4722hX.a : c4722hX.b), c7639sQ5);
                        c7639sQ5.r(false);
                        AbstractC4242fi3.a(AbstractC6494o8.e(((C8427vM) interfaceC6123mk1O.getValue()).a, RS.a), interfaceC0555Fi2, c7639sQ5, 8);
                        AbstractC4857i13.a(c7639sQ5, d.p(c2527Yh4, 12));
                    }
                    c7639sQ5.r(false);
                    if (1.0f <= 0.0d) {
                        throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                    }
                    LayoutWeightElement layoutWeightElement = new LayoutWeightElement(AbstractC9316yf3.e(1.0f, Float.MAX_VALUE), true);
                    InterfaceC2611Zc1 interfaceC2611Zc1E = AbstractC1837Rr.e(C8289uq0.O, false);
                    int i4 = c7639sQ5.P;
                    AB1 ab1N3 = c7639sQ5.n();
                    InterfaceC3170bi1 interfaceC3170bi1C3 = AbstractC3172bi3.c(c7639sQ5, layoutWeightElement);
                    if (!z4) {
                        AbstractC2904ai3.m();
                        throw null;
                    }
                    c7639sQ5.f0();
                    if (c7639sQ5.O) {
                        c7639sQ5.m(c4643hD1);
                    } else {
                        c7639sQ5.o0();
                    }
                    Ve3.g(c7639sQ5, mp2, interfaceC2611Zc1E);
                    Ve3.g(c7639sQ5, mp3, ab1N3);
                    if (c7639sQ5.O || !AbstractC2894ag3.b(c7639sQ5.Q(), Integer.valueOf(i4))) {
                        AbstractC6494o8.n(i4, c7639sQ5, i4, mp4);
                    }
                    Ve3.g(c7639sQ5, mp5, interfaceC3170bi1C3);
                    c4722hX.getClass();
                    c7639sQ5.b0(1275109558);
                    InterfaceC6123mk1 interfaceC6123mk1O2 = T03.o(new C8427vM(z2 ? c4722hX.c : c4722hX.d), c7639sQ5);
                    c7639sQ5.r(false);
                    long j = ((C8427vM) interfaceC6123mk1O2.getValue()).a;
                    EQ eq2 = RS.a;
                    AbstractC4242fi3.a(AbstractC6494o8.e(j, eq2), (InterfaceC0555Fi0) obj4, c7639sQ5, 8);
                    c7639sQ5.r(true);
                    c7639sQ5.b0(-449392467);
                    InterfaceC0555Fi0 interfaceC0555Fi3 = (InterfaceC0555Fi0) obj6;
                    if (interfaceC0555Fi3 != null) {
                        AbstractC4857i13.a(c7639sQ5, d.p(c2527Yh4, 12));
                        c7639sQ5.b0(-561675044);
                        InterfaceC6123mk1 interfaceC6123mk1O3 = T03.o(new C8427vM(z2 ? c4722hX.g : c4722hX.h), c7639sQ5);
                        c7639sQ5.r(false);
                        AbstractC4242fi3.a(AbstractC6494o8.e(((C8427vM) interfaceC6123mk1O3.getValue()).a, eq2), interfaceC0555Fi3, c7639sQ5, 8);
                    }
                    c7639sQ5.r(false);
                    c7639sQ5.r(true);
                }
                return ug2;
            default:
                C7639sQ c7639sQ6 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ6.F()) {
                    c7639sQ6.V();
                    return ug2;
                }
                C3118bX1 c3118bX1B2 = AbstractC2850aX1.b(AbstractC8255ui.a, C8289uq0.Y, c7639sQ6, 48);
                int i5 = c7639sQ6.P;
                AB1 ab1N4 = c7639sQ6.n();
                InterfaceC3170bi1 interfaceC3170bi1C4 = AbstractC3172bi3.c(c7639sQ6, c2527Yh3);
                InterfaceC5228jQ.g.getClass();
                C4643hD0 c4643hD2 = C4962iQ.b;
                if (!(c7639sQ6.a instanceof InterfaceC5041ii)) {
                    AbstractC2904ai3.m();
                    throw null;
                }
                c7639sQ6.f0();
                if (c7639sQ6.O) {
                    c7639sQ6.m(c4643hD2);
                } else {
                    c7639sQ6.o0();
                }
                Ve3.g(c7639sQ6, C4962iQ.f, c3118bX1B2);
                Ve3.g(c7639sQ6, C4962iQ.e, ab1N4);
                MP mp6 = C4962iQ.g;
                if (c7639sQ6.O || !AbstractC2894ag3.b(c7639sQ6.Q(), Integer.valueOf(i5))) {
                    AbstractC6494o8.n(i5, c7639sQ6, i5, mp6);
                }
                Ve3.g(c7639sQ6, C4962iQ.d, interfaceC3170bi1C4);
                C6352nc1 c6352nc1 = (C6352nc1) obj5;
                String str4 = c6352nc1.a;
                if (AbstractC2894ag3.b(str4, "active")) {
                    strG = AbstractC7896tN0.g(c7639sQ6, -171720620, R.string.toolsui_sites_plan_on, c7639sQ6, false);
                } else if (AbstractC2894ag3.b(str4, "expired")) {
                    strG = AbstractC7896tN0.g(c7639sQ6, -171718057, R.string.toolsui_sites_plan_ended, c7639sQ6, false);
                } else {
                    c7639sQ6.b0(-893085064);
                    c7639sQ6.r(false);
                    strG = "Maya Sites";
                }
                C4506gi c4506gi2 = C4506gi.a;
                c4506gi2.a();
                long j2 = C4506gi.c().p;
                ZA2 za2L = C6536oI.L();
                if (1.0f <= 0.0d) {
                    throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                }
                DA2.b(strG, new LayoutWeightElement(AbstractC9316yf3.e(1.0f, Float.MAX_VALUE), true), j2, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2L, c7639sQ6, 0, 0, 65528);
                Ze3.a((InterfaceC0035Ai0) obj4, d.l(c2527Yh3, 32), !z2, null, null, ZF2.m(-1342146478, c7639sQ6, new C1110Kr(z2, 10)), c7639sQ6, 196656, 24);
                c7639sQ6.r(true);
                AbstractC4857i13.a(c7639sQ6, d.f(c2527Yh3, 4));
                LQ1 lq1 = C5544kb2.a;
                String strQ = AbstractC6552oM.Q(c6352nc1.b, ", ", null, null, C5395k22.h0, 30);
                String str5 = c6352nc1.a;
                boolean zB = AbstractC2894ag3.b(str5, "active");
                int i6 = c6352nc1.d;
                int i7 = c6352nc1.c;
                C4206fb2 c4206fb2 = (C4206fb2) obj3;
                if (zB) {
                    c7639sQ6.b0(-564158536);
                    c7639sQ6.b0(-564157815);
                    c2527Yh1 = c2527Yh3;
                    long j3 = c4206fb2.b;
                    String strJ = j3 > 0 ? AbstractC5952m63.j(R.string.toolsui_sites_until, new Object[]{NK.e(j3, new SimpleDateFormat("d MMM yyyy", Locale.ENGLISH))}, c7639sQ6) : null;
                    c7639sQ6.r(false);
                    c7639sQ6.b0(-564154080);
                    List list = c4206fb2.c;
                    String strJ2 = list != null ? AbstractC5952m63.j(R.string.toolsui_sites_in_use, new Object[]{String.valueOf(list.size()), String.valueOf(i7)}, c7639sQ6) : null;
                    c7639sQ6.r(false);
                    arrayListA = AbstractC0450Ei.A(new String[]{strJ, strJ2, AbstractC5952m63.j(R.string.toolsui_sites_db_each, new Object[]{String.valueOf(i6)}, c7639sQ6)});
                    c7639sQ6.r(false);
                } else {
                    c2527Yh1 = c2527Yh3;
                    if (AbstractC2894ag3.b(str5, "expired")) {
                        c7639sQ6.b0(-564145992);
                        c7639sQ6.b0(-564145172);
                        long j4 = c4206fb2.b;
                        String strJ3 = j4 > 0 ? AbstractC5952m63.j(R.string.toolsui_sites_ended_on, new Object[]{NK.e(j4, new SimpleDateFormat("d MMM yyyy", Locale.ENGLISH))}, c7639sQ6) : null;
                        c7639sQ6.r(false);
                        arrayListA = AbstractC0450Ei.A(new String[]{strJ3, AbstractC5952m63.i(R.string.toolsui_sites_paused, c7639sQ6), strQ.length() > 0 ? strQ.concat(".") : null});
                        c7639sQ6.r(false);
                    } else {
                        c7639sQ6.b0(-564136656);
                        arrayListA = AbstractC0450Ei.A(new String[]{AbstractC5952m63.j(R.string.toolsui_sites_pitch, new Object[]{String.valueOf(i7), String.valueOf(i6)}, c7639sQ6), strQ.length() > 0 ? strQ.concat(".") : null});
                        c7639sQ6.r(false);
                    }
                }
                String strQ2 = AbstractC6552oM.Q(arrayListA, " ", null, null, null, 62);
                c4506gi2.a();
                DA2.b(strQ2, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f), c7639sQ6, 0, 0, 65530);
                c7639sQ6.b0(-564125112);
                if (c4206fb2.d) {
                    c2527Yh2 = c2527Yh1;
                    AbstractC4857i13.a(c7639sQ6, d.f(c2527Yh2, 6));
                    String str6 = c4206fb2.e;
                    if (!AbstractC8011tn2.o(str6)) {
                        c7639sQ6.b0(-564121334);
                        strG2 = AbstractC5952m63.j(R.string.toolsui_sites_blocked_why, new Object[]{str6}, c7639sQ6);
                        c7639sQ6.r(false);
                    } else {
                        strG2 = AbstractC7896tN0.g(c7639sQ6, -564118507, R.string.toolsui_sites_blocked, c7639sQ6, false);
                    }
                    String str7 = strG2;
                    c4506gi2.a();
                    DA2.b(str7, null, C4506gi.c().k, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f), c7639sQ6, 0, 0, 65530);
                } else {
                    c2527Yh2 = c2527Yh1;
                }
                c7639sQ6.r(false);
                AbstractC4857i13.a(c7639sQ6, d.f(c2527Yh2, 10));
                if (AbstractC2894ag3.b(str5, "active")) {
                    c7639sQ6.b0(-307601977);
                    IH.g((InterfaceC0035Ai0) obj6, null, false, null, null, null, null, null, null, AbstractC8171uP.o, c7639sQ6, 805306368, 510);
                    c7639sQ6.r(false);
                    return ug2;
                }
                c7639sQ6.b0(-307467251);
                C2175Ux1 c2175Ux1 = AbstractC0186Bu.a;
                c4506gi2.a();
                IH.c((InterfaceC0035Ai0) obj6, null, false, null, AbstractC0186Bu.a(C4506gi.c().k, 0L, 0L, 0L, c7639sQ6, 14), null, null, null, null, ZF2.m(-329605492, c7639sQ6, new C3410cd(c6352nc1, 23)), c7639sQ6, 805306368, 494);
                String strH = AbstractC7896tN0.h(c2527Yh2, 6, c7639sQ6, R.string.toolsui_sites_opens_browser, c7639sQ6);
                c4506gi2.a();
                DA2.b(strH, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.R(), c7639sQ6, 0, 0, 65530);
                c7639sQ6.r(false);
                return ug2;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0694Gr(InterfaceC0555Fi0 interfaceC0555Fi0, Object obj, boolean z, InterfaceC0555Fi0 interfaceC0555Fi1, JN jn, int i) {
        super(2);
        this.P = i;
        this.S = interfaceC0555Fi0;
        this.T = obj;
        this.Q = z;
        this.R = interfaceC0555Fi1;
        this.U = jn;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0694Gr(C6352nc1 c6352nc1, C4206fb2 c4206fb2, TW0 tw0, boolean z, InterfaceC0035Ai0 interfaceC0035Ai0) {
        super(2);
        this.P = 5;
        this.S = c6352nc1;
        this.T = c4206fb2;
        this.R = tw0;
        this.Q = z;
        this.U = interfaceC0035Ai0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0694Gr(String str, boolean z, String str2, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2) {
        super(2);
        this.P = 0;
        this.S = str;
        this.Q = z;
        this.T = str2;
        this.R = interfaceC6123mk1;
        this.U = interfaceC6123mk2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0694Gr(boolean z, C2628Zg2 c2628Zg2, InterfaceC0139Bi0 interfaceC0139Bi0, InterfaceC0035Ai0 interfaceC0035Ai0, InterfaceC6123mk1 interfaceC6123mk1) {
        super(2);
        this.P = 1;
        this.Q = z;
        this.S = c2628Zg2;
        this.T = interfaceC0139Bi0;
        this.U = interfaceC0035Ai0;
        this.R = interfaceC6123mk1;
    }
}
