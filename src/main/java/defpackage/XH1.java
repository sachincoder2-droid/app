package defpackage;

import androidx.compose.foundation.layout.a;
import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;
import com.google.crypto.tink.shaded.protobuf.Reader;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class XH1 extends HH0 implements InterfaceC0659Gi0 {
    public final /* synthetic */ FW1 P;
    public final /* synthetic */ boolean Q;
    public final /* synthetic */ boolean R;
    public final /* synthetic */ WU S;
    public final /* synthetic */ C5730lH1 T;
    public final /* synthetic */ InterfaceC6123mk1 U;
    public final /* synthetic */ Map V;
    public final /* synthetic */ List W;
    public final /* synthetic */ String X;
    public final /* synthetic */ String Y;
    public final /* synthetic */ String Z;
    public final /* synthetic */ InterfaceC6123mk1 a0;
    public final /* synthetic */ InterfaceC6123mk1 b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XH1(FW1 fw1, boolean z, boolean z2, C3639dU c3639dU, C5730lH1 c5730lH1, InterfaceC6123mk1 interfaceC6123mk1, Map map, List list, String str, String str2, String str3, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3) {
        super(3);
        this.P = fw1;
        this.Q = z;
        this.R = z2;
        this.S = c3639dU;
        this.T = c5730lH1;
        this.U = interfaceC6123mk1;
        this.V = map;
        this.W = list;
        this.X = str;
        this.Y = str2;
        this.Z = str3;
        this.a0 = interfaceC6123mk2;
        this.b0 = interfaceC6123mk3;
    }

    @Override // defpackage.InterfaceC0659Gi0
    public final Object i(Object obj, Object obj2, Object obj3) throws Throwable {
        Map map;
        boolean z;
        Throwable th;
        int i;
        boolean z2;
        FW1 fw1;
        C7639sQ c7639sQ;
        int i2;
        C5730lH1 c5730lH1;
        boolean z3;
        String strP;
        boolean z4;
        Throwable th2;
        C7639sQ c7639sQ2 = (C7639sQ) obj2;
        if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ2.F()) {
            c7639sQ2.V();
        } else {
            C2527Yh1 c2527Yh1 = C2527Yh1.b;
            InterfaceC3170bi1 interfaceC3170bi1Q = a.q(AbstractC9058xh3.d(Dg3.i(Dg3.h(c2527Yh1)), AbstractC9058xh3.c(0, c7639sQ2, 0, 1)), 0.0f, 0.0f, 0.0f, AbstractC7156qc1.b, 7);
            C6536oI c6536oI = AbstractC8255ui.c;
            C1206Lp c1206Lp = C8289uq0.a0;
            MM mmA = KM.a(c6536oI, c1206Lp, c7639sQ2, 0);
            int i3 = c7639sQ2.P;
            AB1 ab1N = c7639sQ2.n();
            InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ2, interfaceC3170bi1Q);
            InterfaceC5228jQ.g.getClass();
            C4643hD0 c4643hD0 = C4962iQ.b;
            boolean z5 = c7639sQ2.a instanceof InterfaceC5041ii;
            if (!z5) {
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
            if (c7639sQ2.O || !AbstractC2894ag3.b(c7639sQ2.Q(), Integer.valueOf(i3))) {
                AbstractC6494o8.n(i3, c7639sQ2, i3, mp);
            }
            Ve3.g(c7639sQ2, C4962iQ.d, interfaceC3170bi1C);
            float f = 16;
            DA2.b(AbstractC5952m63.i(R.string.toolsui_proom_chat_title, c7639sQ2), a.o(c2527Yh1, f, 0.0f, 2), C0247Cj0.i, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, AbstractC0143Bj0.t, c7639sQ2, 48, 1572864, 65528);
            float f2 = 10;
            AbstractC4857i13.a(c7639sQ2, d.f(c2527Yh1, f2));
            List list = XD.a;
            FW1 fw2 = this.P;
            boolean z6 = this.Q;
            boolean z7 = fw2 != null && (fw2.b() || !z6);
            C3639dU c3639dU = (C3639dU) this.S;
            C5730lH1 c5730lH2 = this.T;
            InterfaceC6123mk1 interfaceC6123mk1 = this.U;
            AbstractC2874ac3.b(new PP0(c3639dU, c5730lH2, fw2, interfaceC6123mk1, 1), z7, c7639sQ2, 0, 0);
            List list2 = XD.b;
            ArrayList arrayList = new ArrayList();
            Iterator it = list2.iterator();
            while (true) {
                boolean zHasNext = it.hasNext();
                map = this.V;
                if (!zHasNext) {
                    break;
                }
                String str = (String) it.next();
                String str2 = (String) map.get(str);
                C5911ly1 c5911ly1 = str2 != null ? new C5911ly1(str, str2) : null;
                if (c5911ly1 != null) {
                    arrayList.add(c5911ly1);
                }
            }
            c7639sQ2.b0(-1857887693);
            if (z7) {
                ArrayList arrayList2 = new ArrayList(AbstractC7088qM.r(arrayList, 10));
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    arrayList2.add((String) ((C5911ly1) it2.next()).P);
                }
                AbstractC7420rb3.f(arrayList2, new Q2(arrayList, c3639dU, c5730lH2, fw2, interfaceC6123mk1, 12), null, c7639sQ2, 8);
            }
            c7639sQ2.r(false);
            InterfaceC3170bi1 interfaceC3170bi1D = AbstractC9058xh3.d(d.f(d.d(c2527Yh1, 1.0f), 200), AbstractC9058xh3.c(Reader.READ_DONE, c7639sQ2, 6, 0));
            float f3 = 12;
            float f4 = 8;
            InterfaceC3170bi1 interfaceC3170bi1N = a.n(interfaceC3170bi1D, f3, f4);
            Ki3 ki3 = AbstractC8255ui.a;
            C1206Lp c1206Lp2 = c1206Lp;
            MM mmA2 = KM.a(new C7184qi(f4, false, new C7987ti(C8289uq0.Z, 0)), c1206Lp2, c7639sQ2, 6);
            int i4 = c7639sQ2.P;
            AB1 ab1N2 = c7639sQ2.n();
            InterfaceC3170bi1 interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ2, interfaceC3170bi1N);
            InterfaceC5228jQ.g.getClass();
            float f5 = f4;
            C4643hD0 c4643hD1 = C4962iQ.b;
            if (!z5) {
                AbstractC2904ai3.m();
                throw null;
            }
            c7639sQ2.f0();
            float f6 = f3;
            if (c7639sQ2.O) {
                c7639sQ2.m(c4643hD1);
            } else {
                c7639sQ2.o0();
            }
            Ve3.g(c7639sQ2, C4962iQ.f, mmA2);
            Ve3.g(c7639sQ2, C4962iQ.e, ab1N2);
            MP mp2 = C4962iQ.g;
            if (c7639sQ2.O || !AbstractC2894ag3.b(c7639sQ2.Q(), Integer.valueOf(i4))) {
                AbstractC6494o8.n(i4, c7639sQ2, i4, mp2);
            }
            Ve3.g(c7639sQ2, C4962iQ.d, interfaceC3170bi1C2);
            c7639sQ2.b0(293163675);
            List<C7130qW1> list3 = this.W;
            if (list3.isEmpty()) {
                String strI = AbstractC5952m63.i(R.string.toolsui_proom_chat_empty, c7639sQ2);
                z = false;
                th = null;
                i = 2;
                AbstractC7420rb3.g(0, 2, c7639sQ2, null, strI);
            } else {
                z = false;
                th = null;
                i = 2;
            }
            c7639sQ2.r(z);
            c7639sQ2.b0(293168291);
            for (C7130qW1 c7130qW1 : list3) {
                String strT = AbstractC6086mc3.t(c7130qW1, map);
                if (strT == null) {
                    th2 = th;
                } else {
                    th2 = null;
                    AbstractC7420rb3.a(strT, AbstractC6622oc3.f(c7130qW1.e, c7639sQ2), AbstractC6086mc3.s(c7130qW1, this.X, this.Y), null, c7639sQ2, 0);
                }
                f2 = f2;
                c5730lH2 = c5730lH2;
                f5 = f5;
                th = th2;
                f6 = f6;
                c1206Lp2 = c1206Lp2;
            }
            Throwable th3 = th;
            float f7 = f5;
            float f8 = f6;
            C5730lH1 c5730lH3 = c5730lH2;
            float f9 = f2;
            c7639sQ2.r(false);
            c7639sQ2.r(true);
            InterfaceC3170bi1 interfaceC3170bi1O = a.o(c2527Yh1, f8, 0.0f, i);
            MM mmA3 = KM.a(AbstractC8255ui.g(f7), c1206Lp2, c7639sQ2, 6);
            int i5 = c7639sQ2.P;
            AB1 ab1N3 = c7639sQ2.n();
            InterfaceC3170bi1 interfaceC3170bi1C3 = AbstractC3172bi3.c(c7639sQ2, interfaceC3170bi1O);
            InterfaceC5228jQ.g.getClass();
            C4643hD0 c4643hD2 = C4962iQ.b;
            if (!z5) {
                AbstractC2904ai3.m();
                throw th3;
            }
            c7639sQ2.f0();
            if (c7639sQ2.O) {
                c7639sQ2.m(c4643hD2);
            } else {
                c7639sQ2.o0();
            }
            MP mp3 = C4962iQ.f;
            Ve3.g(c7639sQ2, mp3, mmA3);
            MP mp4 = C4962iQ.e;
            Ve3.g(c7639sQ2, mp4, ab1N3);
            MP mp5 = C4962iQ.g;
            if (c7639sQ2.O || !AbstractC2894ag3.b(c7639sQ2.Q(), Integer.valueOf(i5))) {
                AbstractC6494o8.n(i5, c7639sQ2, i5, mp5);
            }
            MP mp6 = C4962iQ.d;
            Ve3.g(c7639sQ2, mp6, interfaceC3170bi1C3);
            List list4 = XD.a;
            InterfaceC6123mk1 interfaceC6123mk2 = this.a0;
            String str3 = (String) interfaceC6123mk2.getValue();
            if (AbstractC8011tn2.o(str3)) {
                str3 = "x";
            }
            boolean z8 = this.R;
            int iC = AbstractC0094Ax.C(XD.a(str3, fw2, z8, z6));
            boolean z9 = z6;
            if (iC != 5) {
                String str4 = this.Z;
                if (iC != 6) {
                    if (iC == 7) {
                        z2 = z8;
                        c7639sQ2.b0(293253539);
                        AbstractC9564zb3.d(AbstractC5952m63.j(R.string.toolsui_proom_chat_asked, new Object[]{str4}, c7639sQ2), null, false, c7639sQ2, 0, 6);
                        c7639sQ2.r(false);
                    } else if (iC != 8) {
                        if (iC != 10) {
                            c7639sQ2.b0(293274441);
                            c7639sQ2.r(false);
                            z2 = z8;
                        } else {
                            c7639sQ2.b0(293271494);
                            AbstractC9564zb3.d(AbstractC5952m63.i(R.string.toolsui_plobby_chat_random_group, c7639sQ2), null, false, c7639sQ2, 0, 6);
                            c7639sQ2.r(false);
                            z2 = z8;
                        }
                        fw1 = fw2;
                        c7639sQ = c7639sQ2;
                        i2 = 6;
                        c5730lH1 = c5730lH3;
                        z9 = z9;
                        z3 = true;
                    } else {
                        c7639sQ2.b0(293258214);
                        z2 = z8;
                        AbstractC9564zb3.d(AbstractC5952m63.j(R.string.toolsui_proom_chat_declined, new Object[]{str4}, c7639sQ2), null, false, c7639sQ2, 0, 6);
                        c7639sQ2.r(false);
                    }
                    fw1 = fw2;
                    c7639sQ = c7639sQ2;
                    i2 = 6;
                    c5730lH1 = c5730lH3;
                    z9 = z9;
                    z3 = true;
                } else {
                    z2 = z8;
                    c7639sQ2.b0(498818018);
                    if (fw2.n == 3) {
                        c7639sQ2.b0(498862751);
                        interfaceC6123mk1 = interfaceC6123mk1;
                        c5730lH1 = c5730lH3;
                        fw1 = fw2;
                        DA2.b(AbstractC5952m63.j(R.string.toolsui_proom_chat_them_ask, new Object[]{str4}, c7639sQ2), null, C0247Cj0.i, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, AbstractC0143Bj0.J, c7639sQ2, 0, 1572864, 65530);
                        c7639sQ = c7639sQ2;
                        i2 = 6;
                        C3118bX1 c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.g(f7), C8289uq0.X, c7639sQ, 6);
                        int i6 = c7639sQ.P;
                        AB1 ab1N4 = c7639sQ.n();
                        InterfaceC3170bi1 interfaceC3170bi1C4 = AbstractC3172bi3.c(c7639sQ, c2527Yh1);
                        if (!z5) {
                            AbstractC2904ai3.m();
                            throw th3;
                        }
                        c7639sQ.f0();
                        if (c7639sQ.O) {
                            c7639sQ.m(c4643hD2);
                        } else {
                            c7639sQ.o0();
                        }
                        Ve3.g(c7639sQ, mp3, c3118bX1B);
                        Ve3.g(c7639sQ, mp4, ab1N4);
                        if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i6))) {
                            AbstractC6494o8.n(i6, c7639sQ, i6, mp5);
                        }
                        Ve3.g(c7639sQ, mp6, interfaceC3170bi1C4);
                        Bb3.f(AbstractC5952m63.i(R.string.toolsui_proom_chat_accept, c7639sQ), new TH1(c3639dU, c5730lH1, fw1, interfaceC6123mk1, 0), AbstractC4532go0.l, null, false, false, new C2175Ux1(f, f9, f, f9), c7639sQ, 1573248, 56);
                        Bb3.f(AbstractC5952m63.i(R.string.toolsui_proom_chat_decline, c7639sQ), new TH1(c3639dU, c5730lH1, fw1, interfaceC6123mk1, 1), AbstractC4532go0.m, null, false, false, new C2175Ux1(f, f9, f, f9), c7639sQ, 1573248, 56);
                        c7639sQ.r(true);
                        c7639sQ.r(false);
                        z3 = true;
                        z4 = false;
                    } else {
                        interfaceC6123mk1 = interfaceC6123mk1;
                        fw1 = fw2;
                        c7639sQ = c7639sQ2;
                        i2 = 6;
                        c5730lH1 = c5730lH3;
                        c7639sQ.b0(500179073);
                        AbstractC9564zb3.d(AbstractC5952m63.j(R.string.toolsui_proom_chat_request_note, new Object[]{str4}, c7639sQ), null, false, c7639sQ, 0, 6);
                        z3 = true;
                        Bb3.f(AbstractC5952m63.i(R.string.toolsui_proom_chat_request, c7639sQ), new TH1(c3639dU, c5730lH1, fw1, interfaceC6123mk1, 2), AbstractC4532go0.m, null, false, false, new C2175Ux1(f, f9, f, f9), c7639sQ, 1573248, 56);
                        z4 = false;
                        c7639sQ.r(false);
                    }
                    c7639sQ.r(z4);
                }
            } else {
                z2 = z8;
                interfaceC6123mk2 = interfaceC6123mk2;
                interfaceC6123mk1 = interfaceC6123mk1;
                fw1 = fw2;
                c7639sQ = c7639sQ2;
                i2 = 6;
                c5730lH1 = c5730lH3;
                z9 = z9;
                z3 = true;
                c7639sQ.b0(293262956);
                AbstractC9564zb3.d(AbstractC5952m63.i(R.string.toolsui_play_err_blocked, c7639sQ), null, true, c7639sQ, 384, 2);
                c7639sQ.r(false);
            }
            c7639sQ.b0(293275825);
            if (((String) interfaceC6123mk2.getValue()).length() > 500) {
                AbstractC9564zb3.d(AbstractC5952m63.i(R.string.toolsui_play_chat_too_long, c7639sQ), null, true, c7639sQ, 384, 2);
            }
            c7639sQ.r(false);
            SF1 sf1 = (SF1) interfaceC6123mk1.getValue();
            c7639sQ.b0(293281207);
            if (sf1 != null) {
                if ((sf1 instanceof OF1) && AbstractC2894ag3.b(((OF1) sf1).a, "rate_limited")) {
                    strP = AbstractC7896tN0.g(c7639sQ, -841958060, R.string.toolsui_proom_chat_rate, c7639sQ, false);
                } else {
                    c7639sQ.b0(-841956368);
                    strP = AbstractC6622oc3.p(sf1, c7639sQ);
                    c7639sQ.r(false);
                }
                AbstractC9564zb3.d(strP, null, true, c7639sQ, 384, 2);
            }
            c7639sQ.r(false);
            c7639sQ.r(z3);
            String str5 = (String) interfaceC6123mk2.getValue();
            if (AbstractC8011tn2.o(str5)) {
                str5 = "x";
            }
            int iA = XD.a(str5, fw1, z2, z9);
            boolean z10 = (iA == 7 || iA == 8 || iA == 9 || iA == i2 || iA == 11) ? false : z3;
            c7639sQ.b0(-1857727676);
            if (z10) {
                InterfaceC6123mk1 interfaceC6123mk3 = interfaceC6123mk2;
                String str6 = (String) AbstractC6494o8.s(c2527Yh1, f7, c7639sQ, interfaceC6123mk3);
                c7639sQ.b0(-1857722228);
                Object objQ = c7639sQ.Q();
                if (objQ == C6300nQ.a) {
                    objQ = new C4187fX0(interfaceC6123mk3, 20);
                    c7639sQ.l0(objQ);
                }
                InterfaceC0139Bi0 interfaceC0139Bi0 = (InterfaceC0139Bi0) objQ;
                c7639sQ.r(false);
                String strI2 = AbstractC5952m63.i(R.string.toolsui_proom_chat_hint, c7639sQ);
                InterfaceC6123mk1 interfaceC6123mk4 = this.b0;
                AbstractC7420rb3.c(str6, interfaceC0139Bi0, strI2, new C6727p1(c3639dU, interfaceC6123mk3, interfaceC6123mk4, c5730lH1, fw1, interfaceC6123mk1), null, (!((Boolean) interfaceC6123mk4.getValue()).booleanValue() && (AbstractC8011tn2.o((String) interfaceC6123mk3.getValue()) ^ z3) && iA == z3) ? z3 : false, null, false, c7639sQ, 48, 208);
            }
            c7639sQ.r(false);
            c7639sQ.r(z3);
        }
        return UG2.a;
    }
}
