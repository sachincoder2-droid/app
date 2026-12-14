package defpackage;

import android.content.Context;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.a;
import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;
import java.text.SimpleDateFormat;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class HV0 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ int P = 3;
    public final /* synthetic */ InterfaceC6123mk1 Q;
    public final /* synthetic */ InterfaceC6123mk1 R;
    public final /* synthetic */ WU S;
    public final /* synthetic */ Object T;
    public final /* synthetic */ Object U;
    public final /* synthetic */ Object V;
    public final /* synthetic */ Object W;
    public final /* synthetic */ Object X;
    public final /* synthetic */ Object Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HV0(C3639dU c3639dU, C3644dV0 c3644dV0, VV0 vv0, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3, InterfaceC6123mk1 interfaceC6123mk4, InterfaceC6123mk1 interfaceC6123mk5, InterfaceC6123mk1 interfaceC6123mk6) {
        super(2);
        this.V = vv0;
        this.S = c3639dU;
        this.W = c3644dV0;
        this.Q = interfaceC6123mk1;
        this.X = interfaceC6123mk2;
        this.Y = interfaceC6123mk3;
        this.R = interfaceC6123mk4;
        this.T = interfaceC6123mk5;
        this.U = interfaceC6123mk6;
    }

    /* JADX WARN: Code duplicated, block: B:145:0x0795  */
    /* JADX WARN: Code duplicated, block: B:147:0x07b5  */
    /* JADX WARN: Code duplicated, block: B:149:0x07be  */
    /* JADX WARN: Code duplicated, block: B:150:0x07c2  */
    /* JADX WARN: Code duplicated, block: B:155:0x07dd  */
    /* JADX WARN: Code duplicated, block: B:158:0x0847  */
    /* JADX WARN: Code duplicated, block: B:160:0x085c  */
    /* JADX WARN: Code duplicated, block: B:163:0x08b8  */
    /* JADX WARN: Code duplicated, block: B:225:0x0958 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:226:0x0953 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:229:0x08f1 A[SYNTHETIC] */
    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        InterfaceC6123mk1 interfaceC6123mk1;
        boolean z;
        boolean z2;
        InterfaceC6123mk1 interfaceC6123mk2;
        MP mp;
        C2527Yh1 c2527Yh1;
        float f;
        MM mmA;
        int i;
        AB1 ab1N;
        InterfaceC3170bi1 interfaceC3170bi1C;
        C4506gi c4506gi;
        long j;
        String strH;
        int i2;
        UG2 ug2;
        InterfaceC6123mk1 interfaceC6123mk3 = this.Q;
        C2527Yh1 c2527Yh2 = C2527Yh1.b;
        C6536oI c6536oI = C6300nQ.a;
        UG2 ug3 = UG2.a;
        Object obj3 = this.Y;
        Object obj4 = this.X;
        Object obj5 = this.U;
        WU wu = this.S;
        Object obj6 = this.W;
        Object obj7 = this.T;
        Object obj8 = this.V;
        switch (this.P) {
            case 0:
                ((VV0) obj8).c((String) obj, (String) obj2, "");
                AbstractC5030if3.f(wu, null, 0, new GV0((C3644dV0) obj6, this.Q, (InterfaceC6123mk1) ((InterfaceC2232Vl2) obj4), (InterfaceC6123mk1) ((InterfaceC2232Vl2) obj3), this.R, (InterfaceC6123mk1) obj7, (InterfaceC6123mk1) obj5, null), 3);
                return ug3;
            case 1:
                C7639sQ c7639sQ = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ.F()) {
                    c7639sQ.V();
                } else {
                    InterfaceC3170bi1 interfaceC3170bi1D = AbstractC9058xh3.d(d.h(c2527Yh2, 0.0f, 440, 1), AbstractC9058xh3.c(0, c7639sQ, 0, 1));
                    C6536oI c6536oI2 = AbstractC8255ui.c;
                    C1206Lp c1206Lp = C8289uq0.a0;
                    MM mmA2 = KM.a(c6536oI2, c1206Lp, c7639sQ, 0);
                    int i3 = c7639sQ.P;
                    AB1 ab1N2 = c7639sQ.n();
                    InterfaceC3170bi1 interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1D);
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
                    Ve3.g(c7639sQ, C4962iQ.f, mmA2);
                    Ve3.g(c7639sQ, C4962iQ.e, ab1N2);
                    MP mp2 = C4962iQ.g;
                    if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i3))) {
                        AbstractC6494o8.n(i3, c7639sQ, i3, mp2);
                    }
                    Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C2);
                    C3671db2 c3671db2 = (C3671db2) obj8;
                    String strX = AbstractC5868ln2.X("https://", c3671db2.b);
                    long j2 = AbstractC5386k03.f().k;
                    C6536oI c6536oI3 = C6536oI.Z;
                    DA2.b(strX, null, j2, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.R(), c7639sQ, 0, 0, 65530);
                    float f2 = 8;
                    AbstractC4857i13.a(c7639sQ, d.f(c2527Yh2, f2));
                    InterfaceC6123mk1 interfaceC6123mk4 = this.Q;
                    InterfaceC2604Za2 interfaceC2604Za2 = (InterfaceC2604Za2) interfaceC6123mk4.getValue();
                    if (AbstractC2894ag3.b(interfaceC2604Za2, C2292Wa2.a)) {
                        c7639sQ.b0(-1445145864);
                        DA2.b(AbstractC5952m63.i(R.string.toolsui_common_loading, c7639sQ), null, AbstractC5386k03.f().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, c6536oI3.M(), c7639sQ, 0, 0, 65530);
                        c7639sQ.r(false);
                    } else if (interfaceC2604Za2 instanceof C2188Va2) {
                        c7639sQ.b0(-1849672339);
                        DA2.b(((C2188Va2) interfaceC2604Za2).a, null, AbstractC5386k03.f().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, c6536oI3.M(), c7639sQ, 0, 0, 65530);
                        AbstractC4857i13.a(c7639sQ, d.f(c2527Yh2, 10));
                        c7639sQ.b0(-1445133837);
                        Object objQ = c7639sQ.Q();
                        if (objQ == c6536oI) {
                            objQ = new C8250uh(26, (C8322uy1) obj6);
                            c7639sQ.l0(objQ);
                        }
                        c7639sQ.r(false);
                        IH.g((InterfaceC0035Ai0) objQ, null, false, null, null, null, null, null, null, AbstractC8171uP.w, c7639sQ, 805306374, 510);
                        c7639sQ.r(false);
                    } else if (interfaceC2604Za2 instanceof C2396Xa2) {
                        c7639sQ.b0(-1445128217);
                        DA2.b(((C2396Xa2) interfaceC2604Za2).a, null, AbstractC5386k03.f().k, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, c6536oI3.M(), c7639sQ, 0, 0, 65530);
                        c7639sQ.r(false);
                    } else {
                        boolean z4 = interfaceC2604Za2 instanceof C2084Ua2;
                        InterfaceC6123mk1 interfaceC6123mk5 = this.R;
                        Context context = (Context) obj4;
                        if (z4) {
                            c7639sQ.b0(-1849110681);
                            C2084Ua2 c2084Ua2 = (C2084Ua2) interfaceC2604Za2;
                            if (c2084Ua2.a.isEmpty()) {
                                c7639sQ.b0(-1849128568);
                                DA2.b("Nobody has saved anything on this site yet. Entries appear here when a visitor fills in a form or the page saves a score.", null, AbstractC5386k03.f().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, c6536oI3.M(), c7639sQ, 6, 0, 65530);
                                c7639sQ.r(false);
                                z2 = false;
                            } else {
                                c7639sQ.b0(-1848917241);
                                LQ1 lq1 = C5544kb2.a;
                                String strG = C5544kb2.g(c2084Ua2.b);
                                long j3 = c2084Ua2.c;
                                String strH2 = j3 > 0 ? AbstractC1329Mu.h(" of ", C5544kb2.g(j3)) : "";
                                List list = c2084Ua2.a;
                                Iterator it = list.iterator();
                                int i4 = 0;
                                while (it.hasNext()) {
                                    i4 += ((C1980Ta2) it.next()).b;
                                }
                                DA2.b(AbstractC7055qD2.k(strG, strH2, " used · ", C5544kb2.c(i4)), null, AbstractC5386k03.f().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, c6536oI3.M(), c7639sQ, 0, 0, 65530);
                                AbstractC4857i13.a(c7639sQ, d.f(c2527Yh2, 6));
                                Iterator it2 = list.iterator();
                                while (it2.hasNext()) {
                                    C1980Ta2 c1980Ta2 = (C1980Ta2) it2.next();
                                    C1309Mp c1309Mp = C8289uq0.Y;
                                    InterfaceC3170bi1 interfaceC3170bi1D2 = d.d(c2527Yh2, 1.0f);
                                    c7639sQ.b0(1201582066);
                                    boolean zG = c7639sQ.g(c1980Ta2);
                                    Object objQ2 = c7639sQ.Q();
                                    if (zG || objQ2 == c6536oI) {
                                        objQ2 = new C7038q92(2, c1980Ta2, interfaceC6123mk5);
                                        c7639sQ.l0(objQ2);
                                    }
                                    c7639sQ.r(false);
                                    InterfaceC3170bi1 interfaceC3170bi1O = a.o(androidx.compose.foundation.a.e(interfaceC3170bi1D2, false, null, null, (InterfaceC0035Ai0) objQ2, 7), 0.0f, f2, 1);
                                    C3118bX1 c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.a, c1309Mp, c7639sQ, 48);
                                    int i5 = c7639sQ.P;
                                    AB1 ab1N3 = c7639sQ.n();
                                    InterfaceC3170bi1 interfaceC3170bi1C3 = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1O);
                                    InterfaceC5228jQ.g.getClass();
                                    Iterator it3 = it2;
                                    C4643hD0 c4643hD1 = C4962iQ.b;
                                    if (!z3) {
                                        AbstractC2904ai3.m();
                                        throw null;
                                    }
                                    c7639sQ.f0();
                                    if (c7639sQ.O) {
                                        c7639sQ.m(c4643hD1);
                                    } else {
                                        c7639sQ.o0();
                                    }
                                    MP mp3 = C4962iQ.f;
                                    Ve3.g(c7639sQ, mp3, c3118bX1B);
                                    MP mp4 = C4962iQ.e;
                                    Ve3.g(c7639sQ, mp4, ab1N3);
                                    MP mp5 = C4962iQ.g;
                                    C6536oI c6536oI4 = c6536oI;
                                    if (c7639sQ.O) {
                                        interfaceC6123mk2 = interfaceC6123mk5;
                                    } else {
                                        interfaceC6123mk2 = interfaceC6123mk5;
                                        if (!AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i5))) {
                                        }
                                        mp = C4962iQ.d;
                                        Ve3.g(c7639sQ, mp, interfaceC3170bi1C3);
                                        c2527Yh1 = c2527Yh2;
                                        f = f2;
                                        if (1.0f > 0.0d) {
                                            throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                                        }
                                        LayoutWeightElement layoutWeightElement = new LayoutWeightElement(AbstractC9316yf3.e(1.0f, Float.MAX_VALUE), true);
                                        mmA = KM.a(AbstractC8255ui.c, c1206Lp, c7639sQ, 0);
                                        i = c7639sQ.P;
                                        ab1N = c7639sQ.n();
                                        interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, layoutWeightElement);
                                        if (z3) {
                                            AbstractC2904ai3.m();
                                            throw null;
                                        }
                                        c7639sQ.f0();
                                        boolean z5 = z3;
                                        if (c7639sQ.O) {
                                            c7639sQ.m(c4643hD1);
                                        } else {
                                            c7639sQ.o0();
                                        }
                                        Ve3.g(c7639sQ, mp3, mmA);
                                        Ve3.g(c7639sQ, mp4, ab1N);
                                        if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i))) {
                                            AbstractC6494o8.n(i, c7639sQ, i, mp5);
                                        }
                                        Ve3.g(c7639sQ, mp, interfaceC3170bi1C);
                                        String str = c1980Ta2.a;
                                        c4506gi = C4506gi.a;
                                        c4506gi.a();
                                        DA2.b(str, null, C4506gi.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.L(), c7639sQ, 0, 0, 65530);
                                        int i6 = c1980Ta2.b;
                                        String strG2 = AbstractC8765wc3.g(context, R.plurals.toolsui_sites_entries, i6, String.valueOf(i6));
                                        LQ1 lq2 = C5544kb2.a;
                                        String strG3 = C5544kb2.g(c1980Ta2.c);
                                        c7639sQ.b0(-907262505);
                                        j = c1980Ta2.d;
                                        if (j > 0) {
                                            strH = AbstractC1329Mu.h(" · ", AbstractC5952m63.j(R.string.toolsui_sites_last_ago, new Object[]{Jh3.g(j, context)}, c7639sQ));
                                        } else {
                                            strH = "";
                                        }
                                        c7639sQ.r(false);
                                        c4506gi.a();
                                        DA2.b(strG2 + " · " + strG3 + strH, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, c6536oI3.M(), c7639sQ, 0, 0, 65530);
                                        c7639sQ.b0(-907252592);
                                        if (c1980Ta2.e) {
                                            c4506gi.a();
                                            DA2.b("Only you can read this one. Contact forms save here.", null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.R(), c7639sQ, 6, 0, 65530);
                                        }
                                        c7639sQ.r(false);
                                        c7639sQ.r(true);
                                        AbstractC4857i13.a(c7639sQ, d.l(c2527Yh1, f));
                                        String strI = AbstractC5952m63.i(R.string.toolsui_sites_view, c7639sQ);
                                        c4506gi.a();
                                        DA2.b(strI, null, C4506gi.c().k, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.L(), c7639sQ, 0, 0, 65530);
                                        c7639sQ.r(true);
                                        it2 = it3;
                                        f2 = f;
                                        c2527Yh2 = c2527Yh1;
                                        z3 = z5;
                                        c6536oI = c6536oI4;
                                        interfaceC6123mk5 = interfaceC6123mk2;
                                    }
                                    AbstractC6494o8.n(i5, c7639sQ, i5, mp5);
                                    mp = C4962iQ.d;
                                    Ve3.g(c7639sQ, mp, interfaceC3170bi1C3);
                                    c2527Yh1 = c2527Yh2;
                                    f = f2;
                                    if (1.0f > 0.0d) {
                                        throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                                    }
                                    LayoutWeightElement layoutWeightElement2 = new LayoutWeightElement(AbstractC9316yf3.e(1.0f, Float.MAX_VALUE), true);
                                    mmA = KM.a(AbstractC8255ui.c, c1206Lp, c7639sQ, 0);
                                    i = c7639sQ.P;
                                    ab1N = c7639sQ.n();
                                    interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, layoutWeightElement2);
                                    if (z3) {
                                        AbstractC2904ai3.m();
                                        throw null;
                                    }
                                    c7639sQ.f0();
                                    boolean z6 = z3;
                                    if (c7639sQ.O) {
                                        c7639sQ.m(c4643hD1);
                                    } else {
                                        c7639sQ.o0();
                                    }
                                    Ve3.g(c7639sQ, mp3, mmA);
                                    Ve3.g(c7639sQ, mp4, ab1N);
                                    if (c7639sQ.O) {
                                        AbstractC6494o8.n(i, c7639sQ, i, mp5);
                                    } else {
                                        AbstractC6494o8.n(i, c7639sQ, i, mp5);
                                    }
                                    Ve3.g(c7639sQ, mp, interfaceC3170bi1C);
                                    String str2 = c1980Ta2.a;
                                    c4506gi = C4506gi.a;
                                    c4506gi.a();
                                    DA2.b(str2, null, C4506gi.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.L(), c7639sQ, 0, 0, 65530);
                                    int i7 = c1980Ta2.b;
                                    String strG4 = AbstractC8765wc3.g(context, R.plurals.toolsui_sites_entries, i7, String.valueOf(i7));
                                    LQ1 lq3 = C5544kb2.a;
                                    String strG5 = C5544kb2.g(c1980Ta2.c);
                                    c7639sQ.b0(-907262505);
                                    j = c1980Ta2.d;
                                    if (j > 0) {
                                        strH = AbstractC1329Mu.h(" · ", AbstractC5952m63.j(R.string.toolsui_sites_last_ago, new Object[]{Jh3.g(j, context)}, c7639sQ));
                                    } else {
                                        strH = "";
                                    }
                                    c7639sQ.r(false);
                                    c4506gi.a();
                                    DA2.b(strG4 + " · " + strG5 + strH, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, c6536oI3.M(), c7639sQ, 0, 0, 65530);
                                    c7639sQ.b0(-907252592);
                                    if (c1980Ta2.e) {
                                        c4506gi.a();
                                        DA2.b("Only you can read this one. Contact forms save here.", null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.R(), c7639sQ, 6, 0, 65530);
                                    }
                                    c7639sQ.r(false);
                                    c7639sQ.r(true);
                                    AbstractC4857i13.a(c7639sQ, d.l(c2527Yh1, f));
                                    String strI2 = AbstractC5952m63.i(R.string.toolsui_sites_view, c7639sQ);
                                    c4506gi.a();
                                    DA2.b(strI2, null, C4506gi.c().k, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.L(), c7639sQ, 0, 0, 65530);
                                    c7639sQ.r(true);
                                    it2 = it3;
                                    f2 = f;
                                    c2527Yh2 = c2527Yh1;
                                    z3 = z6;
                                    c6536oI = c6536oI4;
                                    interfaceC6123mk5 = interfaceC6123mk2;
                                }
                                z2 = false;
                                c7639sQ.r(false);
                            }
                            c7639sQ.r(z2);
                        } else if (interfaceC2604Za2 instanceof C2500Ya2) {
                            c7639sQ.b0(-1846751116);
                            c7639sQ.b0(-1445048277);
                            C1980Ta2 c1980Ta3 = (C1980Ta2) interfaceC6123mk5.getValue();
                            if (c1980Ta3 != null && c1980Ta3.e) {
                                DA2.b("Only you can read this one. Contact forms save here.", null, AbstractC5386k03.f().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.R(), c7639sQ, 6, 0, 65530);
                                AbstractC4857i13.a(c7639sQ, d.f(c2527Yh2, 6));
                            }
                            c7639sQ.r(false);
                            C2500Ya2 c2500Ya2 = (C2500Ya2) interfaceC2604Za2;
                            if (c2500Ya2.b.isEmpty()) {
                                c7639sQ.b0(-1846553553);
                                DA2.b("This collection is empty.", null, AbstractC5386k03.f().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, c6536oI3.M(), c7639sQ, 6, 0, 65530);
                                c7639sQ.r(false);
                                z = false;
                            } else {
                                c7639sQ.b0(-1846322231);
                                DA2.b(AbstractC5952m63.i(R.string.toolsui_sites_newest_first, c7639sQ), null, AbstractC5386k03.f().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.R(), c7639sQ, 0, 0, 65530);
                                AbstractC4857i13.a(c7639sQ, d.f(c2527Yh2, f2));
                                c7639sQ.b0(-1445023856);
                                for (Iterator it4 = c2500Ya2.b.iterator(); it4.hasNext(); it4 = it4) {
                                    C3403cb2 c3403cb2 = (C3403cb2) it4.next();
                                    c7639sQ.b0(-1445022629);
                                    long j4 = c3403cb2.b;
                                    if (j4 > 0) {
                                        String strE = NK.e(j4, new SimpleDateFormat("d MMM yyyy, HH:mm", Locale.ENGLISH));
                                        C4506gi.a.a();
                                        DA2.b(strE, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.R(), c7639sQ, 0, 0, 65530);
                                    }
                                    c7639sQ.r(false);
                                    c7639sQ.b0(-1445015517);
                                    for (String str3 : c3403cb2.c) {
                                        C4506gi.a.a();
                                        DA2.b(str3, null, C4506gi.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, c6536oI3.M(), c7639sQ, 0, 0, 65530);
                                    }
                                    c7639sQ.r(false);
                                    AbstractC4857i13.a(c7639sQ, d.f(c2527Yh2, 10));
                                }
                                c7639sQ.r(false);
                                c7639sQ.b0(-1445005009);
                                if (c2500Ya2.c.length() > 0) {
                                    InterfaceC6123mk1 interfaceC6123mk6 = (InterfaceC6123mk1) obj7;
                                    IH.g(new FR((C3639dU) wu, interfaceC6123mk6, context, (C7955tb2) obj3, c3671db2, (C2500Ya2) interfaceC2604Za2, interfaceC6123mk4, 13), null, !((Boolean) interfaceC6123mk6.getValue()).booleanValue(), null, null, null, null, null, null, ZF2.m(300699964, c7639sQ, new C3698dh(interfaceC6123mk6, 19)), c7639sQ, 805306368, 506);
                                    AbstractC4857i13.a(c7639sQ, d.f(c2527Yh2, 10));
                                }
                                Object objI = AbstractC9355yo2.i(-1444948354, c7639sQ, false);
                                if (objI == c6536oI) {
                                    interfaceC6123mk1 = interfaceC6123mk5;
                                    objI = new C6643oh(interfaceC6123mk1, (InterfaceC6123mk1) obj5, 14);
                                    c7639sQ.l0(objI);
                                } else {
                                    interfaceC6123mk1 = interfaceC6123mk5;
                                }
                                InterfaceC0035Ai0 interfaceC0035Ai0 = (InterfaceC0035Ai0) objI;
                                c7639sQ.r(false);
                                IH.g(interfaceC0035Ai0, null, ((C1980Ta2) interfaceC6123mk1.getValue()) != null, null, null, null, null, null, null, AbstractC8171uP.x, c7639sQ, 805306374, 506);
                                z = false;
                                c7639sQ.r(false);
                            }
                            c7639sQ.r(z);
                        } else {
                            c7639sQ.b0(-1843466821);
                            c7639sQ.r(false);
                        }
                    }
                    c7639sQ.r(true);
                }
                return ug3;
            case 2:
                C7639sQ c7639sQ2 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ2.F()) {
                    c7639sQ2.V();
                } else {
                    C3639dU c3639dU = (C3639dU) wu;
                    InterfaceC6123mk1 interfaceC6123mk7 = this.Q;
                    C1509On c1509On = new C1509On(c3639dU, interfaceC6123mk7, (Context) obj8, (C7955tb2) obj6, (C4410gM) obj7, (C3671db2) obj5, (InterfaceC0035Ai0) obj4, this.R, (C8322uy1) obj3);
                    boolean zBooleanValue = true ^ ((Boolean) interfaceC6123mk7.getValue()).booleanValue();
                    C2175Ux1 c2175Ux1 = AbstractC0186Bu.a;
                    C4506gi.a.a();
                    IH.c(c1509On, null, zBooleanValue, null, AbstractC0186Bu.a(C4506gi.c().k, 0L, 0L, 0L, c7639sQ2, 14), null, null, null, null, ZF2.m(2052204786, c7639sQ2, new C3698dh(interfaceC6123mk3, 21)), c7639sQ2, 805306368, 490);
                }
                return ug3;
            default:
                C7639sQ c7639sQ3 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ3.F()) {
                    c7639sQ3.V();
                    return ug3;
                }
                C2628Zg2 c2628Zg2 = (C2628Zg2) obj8;
                boolean zIsEmpty = c2628Zg2.isEmpty();
                InterfaceC6123mk1 interfaceC6123mk8 = (InterfaceC6123mk1) obj7;
                InterfaceC6123mk1 interfaceC6123mk9 = this.R;
                if (zIsEmpty) {
                    c7639sQ3.b0(473130630);
                    String strI3 = AbstractC5952m63.i(R.string.settings_safety_sos_none, c7639sQ3);
                    C4506gi.a.a();
                    DA2.b(strI3, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f), c7639sQ3, 0, 0, 65530);
                    c7639sQ3.r(false);
                    ug2 = ug3;
                } else {
                    c7639sQ3.b0(473367315);
                    String strValueOf = String.valueOf(c2628Zg2.size());
                    if (c2628Zg2.isEmpty()) {
                        i2 = 0;
                    } else {
                        ListIterator listIterator = c2628Zg2.listIterator();
                        i2 = 0;
                        while (true) {
                            C2042Tq0 c2042Tq0 = (C2042Tq0) listIterator;
                            if (c2042Tq0.hasNext()) {
                                if (((C5013ic0) c2042Tq0.next()).e && (i2 = i2 + 1) < 0) {
                                    AbstractC6820pM.p();
                                    throw null;
                                }
                            }
                        }
                    }
                    String strJ = AbstractC5952m63.j(R.string.settings_safety_sos_summary, new Object[]{strValueOf, String.valueOf(i2)}, c7639sQ3);
                    C4506gi.a.a();
                    ug2 = ug3;
                    DA2.b(strJ, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f), c7639sQ3, 0, 0, 65530);
                    AbstractC4857i13.a(c7639sQ3, d.f(c2527Yh2, 8));
                    List<C5013ic0> listL0 = ((Boolean) interfaceC6123mk3.getValue()).booleanValue() ? c2628Zg2 : AbstractC6552oM.l0(c2628Zg2, 20);
                    c7639sQ3.b0(1816409077);
                    for (C5013ic0 c5013ic0 : listL0) {
                        c7639sQ3.b0(1652004102);
                        boolean zG2 = c7639sQ3.g(c5013ic0);
                        Object objQ3 = c7639sQ3.Q();
                        if (zG2 || objQ3 == c6536oI) {
                            objQ3 = new C0761Hh2(c5013ic0, interfaceC6123mk9, interfaceC6123mk8, 3);
                            c7639sQ3.l0(objQ3);
                        }
                        c7639sQ3.r(false);
                        AbstractC4321g13.f(c5013ic0, (InterfaceC0035Ai0) objQ3, new C1591Ph1((C3639dU) wu, (C6887pc0) obj6, c5013ic0, c2628Zg2, 15), c7639sQ3, 0);
                        AbstractC4857i13.a(c7639sQ3, d.f(c2527Yh2, 6));
                    }
                    c7639sQ3.r(false);
                    if (c2628Zg2.size() > 20) {
                        c7639sQ3.b0(1816426489);
                        Object objQ4 = c7639sQ3.Q();
                        if (objQ4 == c6536oI) {
                            objQ4 = new C9176y82(interfaceC6123mk3, 22);
                            c7639sQ3.l0(objQ4);
                        }
                        c7639sQ3.r(false);
                        AbstractC6905pf3.c((InterfaceC0035Ai0) objQ4, null, false, null, null, null, null, null, null, ZF2.m(1867925801, c7639sQ3, new C4064f4(25, c2628Zg2, interfaceC6123mk3)), c7639sQ3, 805306374, 510);
                    }
                    c7639sQ3.r(false);
                }
                InterfaceC6123mk1 interfaceC6123mk10 = (InterfaceC6123mk1) obj5;
                String str4 = (String) interfaceC6123mk10.getValue();
                c7639sQ3.b0(1816438958);
                if (str4 != null) {
                    AbstractC4857i13.a(c7639sQ3, d.f(c2527Yh2, 8));
                    C4506gi.a.a();
                    DA2.b(str4, null, C4506gi.c().k, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f), c7639sQ3, 0, 0, 65530);
                }
                c7639sQ3.r(false);
                AbstractC4857i13.a(c7639sQ3, d.f(c2527Yh2, 8));
                C3118bX1 c3118bX1B2 = AbstractC2850aX1.b(AbstractC8255ui.a, C8289uq0.Y, c7639sQ3, 48);
                int i8 = c7639sQ3.P;
                AB1 ab1N4 = c7639sQ3.n();
                InterfaceC3170bi1 interfaceC3170bi1C4 = AbstractC3172bi3.c(c7639sQ3, c2527Yh2);
                InterfaceC5228jQ.g.getClass();
                C4643hD0 c4643hD2 = C4962iQ.b;
                if (!(c7639sQ3.a instanceof InterfaceC5041ii)) {
                    AbstractC2904ai3.m();
                    throw null;
                }
                c7639sQ3.f0();
                if (c7639sQ3.O) {
                    c7639sQ3.m(c4643hD2);
                } else {
                    c7639sQ3.o0();
                }
                Ve3.g(c7639sQ3, C4962iQ.f, c3118bX1B2);
                Ve3.g(c7639sQ3, C4962iQ.e, ab1N4);
                MP mp6 = C4962iQ.g;
                if (c7639sQ3.O || !AbstractC2894ag3.b(c7639sQ3.Q(), Integer.valueOf(i8))) {
                    AbstractC6494o8.n(i8, c7639sQ3, i8, mp6);
                }
                Ve3.g(c7639sQ3, C4962iQ.d, interfaceC3170bi1C4);
                c7639sQ3.b0(1652044481);
                Object objQ5 = c7639sQ3.Q();
                InterfaceC6123mk1 interfaceC6123mk11 = (InterfaceC6123mk1) obj4;
                if (objQ5 == c6536oI) {
                    objQ5 = new GD1(interfaceC6123mk9, interfaceC6123mk11, interfaceC6123mk10, (InterfaceC6123mk1) obj3, 1);
                    c7639sQ3.l0(objQ5);
                }
                c7639sQ3.r(false);
                AbstractC6905pf3.c((InterfaceC0035Ai0) objQ5, null, false, null, null, null, null, null, null, AbstractC9243yP.a, c7639sQ3, 805306374, 510);
                c7639sQ3.b0(1652055333);
                Object objQ6 = c7639sQ3.Q();
                if (objQ6 == c6536oI) {
                    objQ6 = new GD1(interfaceC6123mk9, interfaceC6123mk11, interfaceC6123mk10, interfaceC6123mk8, 2);
                    c7639sQ3.l0(objQ6);
                }
                c7639sQ3.r(false);
                AbstractC6905pf3.c((InterfaceC0035Ai0) objQ6, null, false, null, null, null, null, null, null, AbstractC9243yP.b, c7639sQ3, 805306374, 510);
                c7639sQ3.r(true);
                return ug2;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HV0(C3639dU c3639dU, InterfaceC6123mk1 interfaceC6123mk1, Context context, C7955tb2 c7955tb2, C4410gM c4410gM, C3671db2 c3671db2, InterfaceC0035Ai0 interfaceC0035Ai0, InterfaceC6123mk1 interfaceC6123mk2, C8322uy1 c8322uy1) {
        super(2);
        this.S = c3639dU;
        this.Q = interfaceC6123mk1;
        this.V = context;
        this.W = c7955tb2;
        this.T = c4410gM;
        this.U = c3671db2;
        this.X = interfaceC0035Ai0;
        this.R = interfaceC6123mk2;
        this.Y = c8322uy1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HV0(C3671db2 c3671db2, InterfaceC6123mk1 interfaceC6123mk1, C8322uy1 c8322uy1, InterfaceC6123mk1 interfaceC6123mk2, Context context, C3639dU c3639dU, InterfaceC6123mk1 interfaceC6123mk3, C7955tb2 c7955tb2, InterfaceC6123mk1 interfaceC6123mk4) {
        super(2);
        this.V = c3671db2;
        this.Q = interfaceC6123mk1;
        this.W = c8322uy1;
        this.R = interfaceC6123mk2;
        this.X = context;
        this.S = c3639dU;
        this.T = interfaceC6123mk3;
        this.Y = c7955tb2;
        this.U = interfaceC6123mk4;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HV0(C2628Zg2 c2628Zg2, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3, C3639dU c3639dU, C6887pc0 c6887pc0, InterfaceC6123mk1 interfaceC6123mk4, InterfaceC6123mk1 interfaceC6123mk5, InterfaceC6123mk1 interfaceC6123mk6) {
        super(2);
        this.V = c2628Zg2;
        this.Q = interfaceC6123mk1;
        this.R = interfaceC6123mk2;
        this.T = interfaceC6123mk3;
        this.S = c3639dU;
        this.W = c6887pc0;
        this.U = interfaceC6123mk4;
        this.X = interfaceC6123mk5;
        this.Y = interfaceC6123mk6;
    }
}
