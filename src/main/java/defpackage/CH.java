package defpackage;

import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class CH extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ long Q;
    public final /* synthetic */ Object R;
    public final /* synthetic */ Object S;
    public final /* synthetic */ InterfaceC0347Di0 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CH(InterfaceC6123mk1 interfaceC6123mk1, InterfaceC0139Bi0 interfaceC0139Bi0, InterfaceC0035Ai0 interfaceC0035Ai0, long j) {
        super(2);
        this.P = 2;
        this.R = interfaceC6123mk1;
        this.S = interfaceC0139Bi0;
        this.T = interfaceC0035Ai0;
        this.Q = j;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        C2527Yh1 c2527Yh1;
        boolean z;
        switch (this.P) {
            case 0:
                C7639sQ c7639sQ = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ.F()) {
                    c7639sQ.V();
                } else {
                    c7639sQ.b0(-208303700);
                    C2527Yh1 c2527Yh2 = C2527Yh1.b;
                    InterfaceC0555Fi0 interfaceC0555Fi0 = (InterfaceC0555Fi0) this.R;
                    if (interfaceC0555Fi0 != null) {
                        interfaceC0555Fi0.j(c7639sQ, 0);
                        AbstractC4857i13.a(c7639sQ, d.p(c2527Yh2, 6));
                    }
                    c7639sQ.r(false);
                    DA2.a(ZA2.b(C8289uq0.G(15.0f, C1794Rg0.X, 0.0f), this.Q, C8289uq0.G(14.0f, C1794Rg0.W, 0.0f).a.b, null, null, null, null, 0L, null, 0, 0L, null, null, 16777212), ZF2.m(-1582823026, c7639sQ, new I8((JN) ((InterfaceC0555Fi0) this.T), 8)), c7639sQ, 48);
                    InterfaceC0555Fi0 interfaceC0555Fi1 = (InterfaceC0555Fi0) this.S;
                    if (interfaceC0555Fi1 != null) {
                        AbstractC4857i13.a(c7639sQ, d.p(c2527Yh2, 6));
                        interfaceC0555Fi1.j(c7639sQ, 0);
                    }
                }
                return UG2.a;
            case 1:
                C7639sQ c7639sQ2 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ2.F()) {
                    c7639sQ2.V();
                } else {
                    C2527Yh1 c2527Yh3 = C2527Yh1.b;
                    InterfaceC3170bi1 interfaceC3170bi1D = AbstractC9058xh3.d(d.h(c2527Yh3, 0.0f, 380, 1), AbstractC9058xh3.c(0, c7639sQ2, 0, 1));
                    MM mmA = KM.a(AbstractC8255ui.c, C8289uq0.a0, c7639sQ2, 0);
                    int i = c7639sQ2.P;
                    AB1 ab1N = c7639sQ2.n();
                    InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ2, interfaceC3170bi1D);
                    InterfaceC5228jQ.g.getClass();
                    C4643hD0 c4643hD0 = C4962iQ.b;
                    if (!(c7639sQ2.a instanceof InterfaceC5041ii)) {
                        AbstractC2904ai3.m();
                        throw null;
                    }
                    c7639sQ2.f0();
                    if (c7639sQ2.O) {
                        c7639sQ2.m(c4643hD0);
                    } else {
                        c7639sQ2.o0();
                    }
                    Ve3.g(c7639sQ2, C4962iQ.f, mmA);
                    Ve3.g(c7639sQ2, C4962iQ.e, ab1N);
                    MP mp = C4962iQ.g;
                    if (c7639sQ2.O || !AbstractC2894ag3.b(c7639sQ2.Q(), Integer.valueOf(i))) {
                        AbstractC6494o8.n(i, c7639sQ2, i, mp);
                    }
                    Ve3.g(c7639sQ2, C4962iQ.d, interfaceC3170bi1C);
                    String strI = AbstractC5952m63.i(R.string.toolsui_mkt_p_phone, c7639sQ2);
                    JK0 jk0 = (JK0) this.R;
                    FL0.d(strI, jk0.d, c7639sQ2, 0);
                    FL0.d(AbstractC5952m63.i(R.string.toolsui_leads_l_email, c7639sQ2), jk0.e, c7639sQ2, 0);
                    FL0.d(AbstractC5952m63.i(R.string.toolsui_leads_l_needs, c7639sQ2), jk0.g, c7639sQ2, 0);
                    FL0.d(AbstractC5952m63.i(R.string.toolsui_leads_l_budget, c7639sQ2), jk0.h, c7639sQ2, 0);
                    FL0.d(AbstractC5952m63.i(R.string.toolsui_mkt_p_location, c7639sQ2), jk0.i, c7639sQ2, 0);
                    FL0.d(AbstractC5952m63.i(R.string.toolsui_leads_l_urgency, c7639sQ2), jk0.j, c7639sQ2, 0);
                    FL0.d(AbstractC5952m63.i(R.string.toolsui_leads_l_source, c7639sQ2), jk0.f, c7639sQ2, 0);
                    String strI2 = AbstractC5952m63.i(R.string.toolsui_leads_l_added, c7639sQ2);
                    SimpleDateFormat simpleDateFormat = FL0.b;
                    FL0.d(strI2, simpleDateFormat.format(new Date(jk0.m)), c7639sQ2, 0);
                    c7639sQ2.b0(-1139425021);
                    long j = jk0.p;
                    long j2 = this.Q;
                    if (j > 0) {
                        String strI3 = AbstractC5952m63.i(R.string.toolsui_leads_l_next, c7639sQ2);
                        c7639sQ2.b0(-1139420288);
                        String strI4 = j <= j2 ? AbstractC5952m63.i(R.string.toolsui_leads_due_now, c7639sQ2) : NK.e(j, simpleDateFormat);
                        c7639sQ2.r(false);
                        FL0.d(strI3, strI4, c7639sQ2, 0);
                    }
                    c7639sQ2.r(false);
                    c7639sQ2.b0(-1139414228);
                    List list = jk0.l;
                    if (!list.isEmpty()) {
                        String strI5 = AbstractC5952m63.i(R.string.toolsui_leads_notes, c7639sQ2);
                        ZA2 za2P = C6536oI.P();
                        C4506gi.a.a();
                        DA2.b(strI5, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2P, c7639sQ2, 0, 0, 65530);
                        c7639sQ2.b0(-1139407670);
                        for (KK0 kk0 : AbstractC6552oM.e0(AbstractC6552oM.m0(8, list))) {
                            StringBuilder sbI = AbstractC6079mb1.i(FL0.b.format(new Date(kk0.a)), " — ");
                            sbI.append(kk0.b);
                            String string = sbI.toString();
                            ZA2 za2B0 = C6536oI.b0(14.0f, 20.0f, C1794Rg0.S, 0.0f);
                            C4506gi.a.a();
                            DA2.b(string, null, C4506gi.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B0, c7639sQ2, 0, 0, 65530);
                        }
                        z = false;
                        c7639sQ2.r(false);
                        c2527Yh1 = c2527Yh3;
                        AbstractC4857i13.a(c7639sQ2, d.f(c2527Yh1, AbstractC7156qc1.b));
                    } else {
                        c2527Yh1 = c2527Yh3;
                        z = false;
                    }
                    c7639sQ2.r(z);
                    InterfaceC6123mk1 interfaceC6123mk1 = (InterfaceC6123mk1) this.S;
                    String str = (String) interfaceC6123mk1.getValue();
                    C1041Jz2 c1041Jz2N = AbstractC2904ai3.n(c7639sQ2);
                    InterfaceC3170bi1 interfaceC3170bi1D2 = d.d(c2527Yh1, 1.0f);
                    c7639sQ2.b0(-1139397538);
                    boolean zG = c7639sQ2.g(interfaceC6123mk1);
                    Object objQ = c7639sQ2.Q();
                    if (zG || objQ == C6300nQ.a) {
                        objQ = new C1770Ra0(interfaceC6123mk1, 17);
                        c7639sQ2.l0(objQ);
                    }
                    c7639sQ2.r(z);
                    IH.i(str, (InterfaceC0139Bi0) objQ, interfaceC3170bi1D2, false, false, null, IO.j, null, null, null, null, null, null, false, null, null, null, false, 0, 0, null, c1041Jz2N, c7639sQ2, 1573248, 0, 0, 2097080);
                    c7639sQ2.b0(-1139390555);
                    if (!AbstractC8011tn2.o((String) interfaceC6123mk1.getValue())) {
                        AbstractC6905pf3.c(new C7620sL0((C7081qK0) ((InterfaceC0139Bi0) this.T), jk0, j2, interfaceC6123mk1), null, false, null, null, null, null, null, null, IO.k, c7639sQ2, 805306368, 510);
                    }
                    c7639sQ2.r(false);
                    c7639sQ2.r(true);
                }
                return UG2.a;
            default:
                C7639sQ c7639sQ3 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ3.F()) {
                    c7639sQ3.V();
                } else {
                    c7639sQ3.b0(-1952676472);
                    InterfaceC6123mk1 interfaceC6123mk2 = (InterfaceC6123mk1) this.R;
                    boolean zG2 = c7639sQ3.g(interfaceC6123mk2);
                    InterfaceC0139Bi0 interfaceC0139Bi0 = (InterfaceC0139Bi0) this.S;
                    boolean zG3 = zG2 | c7639sQ3.g(interfaceC0139Bi0);
                    InterfaceC0035Ai0 interfaceC0035Ai0 = (InterfaceC0035Ai0) this.T;
                    boolean zG4 = zG3 | c7639sQ3.g(interfaceC0035Ai0);
                    Object objQ2 = c7639sQ3.Q();
                    if (zG4 || objQ2 == C6300nQ.a) {
                        objQ2 = new KP0(interfaceC0139Bi0, interfaceC0035Ai0, interfaceC6123mk2);
                        c7639sQ3.l0(objQ2);
                    }
                    c7639sQ3.r(false);
                    AbstractC6905pf3.c((InterfaceC0035Ai0) objQ2, null, false, null, null, null, null, null, null, ZF2.m(-1162271547, c7639sQ3, new F0(3, this.Q)), c7639sQ3, 805306368, 510);
                }
                return UG2.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ CH(Object obj, long j, Object obj2, InterfaceC0347Di0 interfaceC0347Di0, int i) {
        super(2);
        this.P = i;
        this.R = obj;
        this.Q = j;
        this.S = obj2;
        this.T = interfaceC0347Di0;
    }
}
