package defpackage;

import android.content.Context;
import androidx.compose.foundation.layout.HorizontalAlignElement;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.d;
import androidx.compose.ui.graphics.a;
import com.getmaya.android.R;

/* JADX INFO: renamed from: sG, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7599sG extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ int P = 3;
    public final /* synthetic */ Object Q;
    public final /* synthetic */ Object R;
    public final /* synthetic */ Object S;
    public final /* synthetic */ Object T;
    public final /* synthetic */ Object U;
    public final /* synthetic */ Object V;
    public final /* synthetic */ Object W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7599sG(C3639dU c3639dU, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, C0853Ie2 c0853Ie2, C5286jd2 c5286jd2, Context context, InterfaceC6123mk1 interfaceC6123mk3) {
        super(2);
        this.T = c3639dU;
        this.Q = interfaceC6123mk1;
        this.R = interfaceC6123mk2;
        this.U = c0853Ie2;
        this.V = c5286jd2;
        this.W = context;
        this.S = interfaceC6123mk3;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0103  */
    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        boolean z;
        String strConcat;
        long j;
        C2527Yh1 c2527Yh1 = C2527Yh1.b;
        UG2 ug2 = UG2.a;
        Object obj3 = this.W;
        Object obj4 = this.S;
        Object obj5 = this.U;
        Object obj6 = this.V;
        Object obj7 = this.T;
        Object obj8 = this.R;
        Object obj9 = this.Q;
        switch (this.P) {
            case 0:
                C7639sQ c7639sQ = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ.F()) {
                    c7639sQ.V();
                } else {
                    Bb3.d(AbstractC9058xh3.d(d.d(c2527Yh1, 1.0f), AbstractC9058xh3.c(0, c7639sQ, 0, 1)), 0.0f, 0L, null, null, null, C8289uq0.b0, ZF2.m(1042876153, c7639sQ, new C7530s1(4, (C8322uy1) obj6, (InterfaceC6123mk1) obj9, (InterfaceC6123mk1) obj8, (InterfaceC6123mk1) obj4, (InterfaceC0763Hi0) obj7, (InterfaceC0035Ai0) obj5, (C9471zF) obj3)), c7639sQ, 14155776, 62);
                }
                return ug2;
            case 1:
                AbstractC6190n03.n((C3639dU) ((WU) obj6), (InterfaceC6123mk1) obj4, (InterfaceC6123mk1) obj3, new C4((C0853Ie2) obj7, (String) obj, (String) obj2, null, 4), new C3842eE(1, (InterfaceC6123mk1) obj9, (InterfaceC6123mk1) obj8, (Context) obj5));
                return ug2;
            case 2:
                AbstractC6190n03.g((InterfaceC6123mk1) obj9, true);
                ((InterfaceC6123mk1) obj8).setValue(null);
                AbstractC5030if3.f((WU) obj7, null, 0, new C5965m91((C0853Ie2) obj5, (C5286jd2) obj6, (String) obj, (String) obj2, (Context) obj3, (InterfaceC6123mk1) obj9, (InterfaceC6123mk1) obj4, (InterfaceC6123mk1) obj8, null), 3);
                return ug2;
            case 3:
                C7639sQ c7639sQ2 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c7639sQ2.F()) {
                    c7639sQ2.V();
                } else {
                    InterfaceC3170bi1 interfaceC3170bi1A = AbstractC8198uV2.a(d.d(c2527Yh1, 1.0f), (UU2) ((InterfaceC0555Fi0) obj7).j(c7639sQ2, 0));
                    C2505Yc c2505Yc = (C2505Yc) obj6;
                    boolean zI = c7639sQ2.i(c2505Yc);
                    Object objQ = c7639sQ2.Q();
                    C6536oI c6536oI = C6300nQ.a;
                    if (zI || objQ == c6536oI) {
                        objQ = new C4536gp0(c2505Yc, 1);
                        c7639sQ2.l0(objQ);
                    }
                    InterfaceC3170bi1 interfaceC3170bi1A2 = a.a(interfaceC3170bi1A, (InterfaceC0139Bi0) objQ);
                    MM mmA = KM.a(AbstractC8255ui.c, C8289uq0.a0, c7639sQ2, 0);
                    int i = c7639sQ2.P;
                    AB1 ab1N = c7639sQ2.n();
                    InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ2, interfaceC3170bi1A2);
                    InterfaceC5228jQ.g.getClass();
                    C4643hD0 c4643hD0 = C4962iQ.b;
                    boolean z2 = c7639sQ2.a instanceof InterfaceC5041ii;
                    if (!z2) {
                        AbstractC2904ai3.m();
                        throw null;
                    }
                    c7639sQ2.f0();
                    if (c7639sQ2.O) {
                        c7639sQ2.m(c4643hD0);
                    } else {
                        c7639sQ2.o0();
                    }
                    MP mp = C4962iQ.f;
                    Ve3.g(c7639sQ2, mp, mmA);
                    MP mp2 = C4962iQ.e;
                    Ve3.g(c7639sQ2, mp2, ab1N);
                    MP mp3 = C4962iQ.g;
                    if (c7639sQ2.O || !AbstractC2894ag3.b(c7639sQ2.Q(), Integer.valueOf(i))) {
                        AbstractC6494o8.n(i, c7639sQ2, i, mp3);
                    }
                    MP mp4 = C4962iQ.d;
                    Ve3.g(c7639sQ2, mp4, interfaceC3170bi1C);
                    NM nm = NM.a;
                    c7639sQ2.b0(-1636564008);
                    InterfaceC0555Fi0 interfaceC0555Fi0 = (InterfaceC0555Fi0) obj9;
                    if (interfaceC0555Fi0 != null) {
                        String strE = AbstractC6756p63.e(R.string.m3c_bottom_sheet_collapse_description, c7639sQ2);
                        String strE2 = AbstractC6756p63.e(R.string.m3c_bottom_sheet_dismiss_description, c7639sQ2);
                        String strE3 = AbstractC6756p63.e(R.string.m3c_bottom_sheet_expand_description, c7639sQ2);
                        HorizontalAlignElement horizontalAlignElement = new HorizontalAlignElement(C8289uq0.b0);
                        C6343na2 c6343na2 = (C6343na2) obj8;
                        InterfaceC0035Ai0 interfaceC0035Ai0 = (InterfaceC0035Ai0) obj5;
                        WU wu = (WU) obj4;
                        boolean zG = c7639sQ2.g(c6343na2) | c7639sQ2.g(strE2) | c7639sQ2.g(interfaceC0035Ai0) | c7639sQ2.g(strE3) | c7639sQ2.i(wu) | c7639sQ2.g(strE);
                        Object objQ2 = c7639sQ2.Q();
                        if (zG || objQ2 == c6536oI) {
                            objQ2 = new C2045Tr(c6343na2, strE2, strE3, strE, interfaceC0035Ai0, (C3639dU) wu, 4);
                            c7639sQ2.l0(objQ2);
                        }
                        InterfaceC3170bi1 interfaceC3170bi1B = AbstractC5673l42.b(horizontalAlignElement, true, (InterfaceC0139Bi0) objQ2);
                        InterfaceC2611Zc1 interfaceC2611Zc1E = AbstractC1837Rr.e(C8289uq0.O, false);
                        int i2 = c7639sQ2.P;
                        AB1 ab1N2 = c7639sQ2.n();
                        InterfaceC3170bi1 interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ2, interfaceC3170bi1B);
                        if (!z2) {
                            AbstractC2904ai3.m();
                            throw null;
                        }
                        c7639sQ2.f0();
                        if (c7639sQ2.O) {
                            c7639sQ2.m(c4643hD0);
                        } else {
                            c7639sQ2.o0();
                        }
                        Ve3.g(c7639sQ2, mp, interfaceC2611Zc1E);
                        Ve3.g(c7639sQ2, mp2, ab1N2);
                        if (c7639sQ2.O || !AbstractC2894ag3.b(c7639sQ2.Q(), Integer.valueOf(i2))) {
                            AbstractC6494o8.n(i2, c7639sQ2, i2, mp3);
                        }
                        Ve3.g(c7639sQ2, mp4, interfaceC3170bi1C2);
                        z = false;
                        interfaceC0555Fi0.j(c7639sQ2, 0);
                        c7639sQ2.r(true);
                    } else {
                        z = false;
                    }
                    c7639sQ2.r(z);
                    ((InterfaceC0659Gi0) obj3).i(nm, c7639sQ2, 6);
                    c7639sQ2.r(true);
                }
                return ug2;
            case 4:
                Kf3.f((InterfaceC6123mk1) obj9, true);
                AbstractC5030if3.f((WU) obj7, null, 0, new C4424gP1((Context) obj6, (String) obj, (CD1) obj2, (InterfaceC0035Ai0) obj5, (Context) obj3, (InterfaceC6123mk1) obj9, (InterfaceC6123mk1) obj8, (InterfaceC6123mk1) obj4, null), 3);
                return ug2;
            default:
                C7639sQ c7639sQ3 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ3.F()) {
                    c7639sQ3.V();
                    return ug2;
                }
                C3671db2 c3671db2 = (C3671db2) obj7;
                String str = c3671db2.c;
                if (AbstractC8011tn2.o(str)) {
                    str = c3671db2.a;
                }
                String str2 = str;
                C4506gi c4506gi = C4506gi.a;
                c4506gi.a();
                DA2.b(str2, null, C4506gi.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.L(), c7639sQ3, 0, 0, 65530);
                String strX = AbstractC5868ln2.X("https://", c3671db2.b);
                c4506gi.a();
                DA2.b(strX, null, C4506gi.c().k, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f), c7639sQ3, 0, 0, 65530);
                LQ1 lq1 = C5544kb2.a;
                String str3 = c3671db2.d;
                int iHashCode = str3.hashCode();
                String strConcat2 = "";
                if (iHashCode != -1661628965) {
                    if (iHashCode != -1309235419) {
                        if (iHashCode == 3322092 && str3.equals("live")) {
                            strConcat = "Online";
                        } else {
                            strConcat = str3;
                        }
                    } else if (str3.equals("expired")) {
                        strConcat = "Paused: the plan has ended";
                    } else {
                        strConcat = str3;
                    }
                } else if (str3.equals("suspended")) {
                    String str4 = c3671db2.e;
                    if (!(!AbstractC8011tn2.o(str4))) {
                        str4 = null;
                    }
                    String strConcat3 = str4 != null ? ": ".concat(str4) : null;
                    if (strConcat3 == null) {
                        strConcat3 = "";
                    }
                    strConcat = "Taken down by the host".concat(strConcat3);
                } else {
                    strConcat = str3;
                }
                String strG = C5544kb2.g(c3671db2.f);
                c7639sQ3.b0(2139287433);
                long j2 = c3671db2.g;
                Context context = (Context) obj6;
                String strH = j2 > 0 ? AbstractC1329Mu.h(" · ", AbstractC5952m63.j(R.string.toolsui_sites_updated_ago, new Object[]{Jh3.g(j2, context)}, c7639sQ3)) : "";
                c7639sQ3.r(false);
                int i3 = c3671db2.i;
                if (i3 > 0) {
                    strConcat2 = " · ".concat(AbstractC8765wc3.g(context, R.plurals.toolsui_sites_form_entries, i3, String.valueOf(i3)));
                }
                String strK = AbstractC1258Mc0.k(strConcat, " · ", strG, strH, strConcat2);
                if (str3.equals("live")) {
                    c4506gi.a();
                    j = C4506gi.c().q;
                } else {
                    c4506gi.a();
                    j = C4506gi.c().k;
                }
                DA2.b(strK, null, j, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f), c7639sQ3, 0, 0, 65530);
                float f = 6;
                AbstractC4857i13.a(c7639sQ3, d.f(c2527Yh1, f));
                C3118bX1 c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.a, C8289uq0.Y, c7639sQ3, 48);
                int i4 = c7639sQ3.P;
                AB1 ab1N3 = c7639sQ3.n();
                InterfaceC3170bi1 interfaceC3170bi1C3 = AbstractC3172bi3.c(c7639sQ3, c2527Yh1);
                InterfaceC5228jQ.g.getClass();
                C4643hD0 c4643hD1 = C4962iQ.b;
                if (!(c7639sQ3.a instanceof InterfaceC5041ii)) {
                    AbstractC2904ai3.m();
                    throw null;
                }
                c7639sQ3.f0();
                if (c7639sQ3.O) {
                    c7639sQ3.m(c4643hD1);
                } else {
                    c7639sQ3.o0();
                }
                Ve3.g(c7639sQ3, C4962iQ.f, c3118bX1B);
                Ve3.g(c7639sQ3, C4962iQ.e, ab1N3);
                MP mp5 = C4962iQ.g;
                if (c7639sQ3.O || !AbstractC2894ag3.b(c7639sQ3.Q(), Integer.valueOf(i4))) {
                    AbstractC6494o8.n(i4, c7639sQ3, i4, mp5);
                }
                Ve3.g(c7639sQ3, C4962iQ.d, interfaceC3170bi1C3);
                C2175Ux1 c2175Ux1 = AbstractC1984Tb2.a;
                IH.g((InterfaceC0035Ai0) obj5, null, false, null, null, null, null, c2175Ux1, null, AbstractC8171uP.p, c7639sQ3, 817889280, 382);
                AbstractC4857i13.a(c7639sQ3, d.l(c2527Yh1, f));
                IH.g((InterfaceC0035Ai0) obj9, null, false, null, null, null, null, c2175Ux1, null, AbstractC8171uP.q, c7639sQ3, 817889280, 382);
                if (1.0f <= 0.0d) {
                    throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                }
                AbstractC4857i13.a(c7639sQ3, new LayoutWeightElement(AbstractC9316yf3.e(1.0f, Float.MAX_VALUE), true));
                float f2 = 36;
                Ze3.a((InterfaceC0035Ai0) obj8, d.l(c2527Yh1, f2), false, null, null, AbstractC8171uP.r, c7639sQ3, 196656, 28);
                Ze3.a((InterfaceC0035Ai0) obj4, d.l(c2527Yh1, f2), false, null, null, AbstractC8171uP.s, c7639sQ3, 196656, 28);
                Ze3.a((InterfaceC0035Ai0) obj3, d.l(c2527Yh1, f2), false, null, null, AbstractC8171uP.t, c7639sQ3, 196656, 28);
                c7639sQ3.r(true);
                return ug2;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7599sG(WU wu, InterfaceC6123mk1 interfaceC6123mk1, Context context, InterfaceC0035Ai0 interfaceC0035Ai0, Context context2, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3) {
        super(2);
        this.T = wu;
        this.Q = interfaceC6123mk1;
        this.V = context;
        this.U = interfaceC0035Ai0;
        this.W = context2;
        this.R = interfaceC6123mk2;
        this.S = interfaceC6123mk3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7599sG(InterfaceC0555Fi0 interfaceC0555Fi0, C2505Yc c2505Yc, InterfaceC0555Fi0 interfaceC0555Fi1, C6343na2 c6343na2, InterfaceC0035Ai0 interfaceC0035Ai0, C3639dU c3639dU, JN jn) {
        super(2);
        this.T = interfaceC0555Fi0;
        this.V = c2505Yc;
        this.Q = interfaceC0555Fi1;
        this.R = c6343na2;
        this.U = interfaceC0035Ai0;
        this.S = c3639dU;
        this.W = jn;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7599sG(InterfaceC0763Hi0 interfaceC0763Hi0, InterfaceC0035Ai0 interfaceC0035Ai0, C8322uy1 c8322uy1, InterfaceC6123mk1 interfaceC6123mk1, C9471zF c9471zF, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3) {
        super(2);
        this.T = interfaceC0763Hi0;
        this.U = interfaceC0035Ai0;
        this.V = c8322uy1;
        this.Q = interfaceC6123mk1;
        this.W = c9471zF;
        this.R = interfaceC6123mk2;
        this.S = interfaceC6123mk3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7599sG(C3671db2 c3671db2, Context context, C0633Gb2 c0633Gb2, InterfaceC0035Ai0 interfaceC0035Ai0, C0633Gb2 c0633Gb3, C7038q92 c7038q92, InterfaceC0035Ai0 interfaceC0035Ai1) {
        super(2);
        this.T = c3671db2;
        this.V = context;
        this.U = c0633Gb2;
        this.Q = interfaceC0035Ai0;
        this.R = c0633Gb3;
        this.S = c7038q92;
        this.W = interfaceC0035Ai1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7599sG(C0853Ie2 c0853Ie2, InterfaceC6123mk1 interfaceC6123mk1, Context context, InterfaceC6123mk1 interfaceC6123mk2, C3639dU c3639dU, InterfaceC6123mk1 interfaceC6123mk3, InterfaceC6123mk1 interfaceC6123mk4) {
        super(2);
        this.T = c0853Ie2;
        this.Q = interfaceC6123mk1;
        this.U = context;
        this.R = interfaceC6123mk2;
        this.V = c3639dU;
        this.S = interfaceC6123mk3;
        this.W = interfaceC6123mk4;
    }
}
