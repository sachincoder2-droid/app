package defpackage;

import android.content.Context;
import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;
import java.io.Serializable;
import java.text.DateFormat;
import java.util.Date;

/* JADX INFO: renamed from: kG, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5456kG extends HH0 implements InterfaceC0659Gi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ boolean Q;
    public final /* synthetic */ boolean R;
    public final /* synthetic */ Object S;
    public final /* synthetic */ Object T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5456kG(InterfaceC6123mk1 interfaceC6123mk1, Context context, boolean z, boolean z2) {
        super(3);
        this.P = 1;
        this.S = interfaceC6123mk1;
        this.T = context;
        this.Q = z;
        this.R = z2;
    }

    @Override // defpackage.InterfaceC0659Gi0
    public final Object i(Object obj, Object obj2, Object obj3) {
        long j;
        int i;
        C2527Yh1 c2527Yh1 = C2527Yh1.b;
        boolean z = this.R;
        boolean z2 = this.Q;
        UG2 ug2 = UG2.a;
        Object obj4 = this.T;
        Object obj5 = this.S;
        switch (this.P) {
            case 0:
                InterfaceC3385cX1 interfaceC3385cX1 = (InterfaceC3385cX1) obj;
                C7639sQ c7639sQ = (C7639sQ) obj2;
                int iIntValue = ((Number) obj3).intValue();
                if ((iIntValue & 14) == 0) {
                    iIntValue |= c7639sQ.g(interfaceC3385cX1) ? 4 : 2;
                }
                if ((iIntValue & 91) == 18 && c7639sQ.F()) {
                    c7639sQ.V();
                } else {
                    C6986pz0 c6986pz0S = AbstractC6726p03.s();
                    if (z2) {
                        j = C0247Cj0.j;
                    } else {
                        j = z ? C0247Cj0.n : C0247Cj0.k;
                    }
                    AbstractC3760dw0.a(c6986pz0S, null, null, j, c7639sQ, 48, 4);
                    AbstractC4857i13.a(c7639sQ, d.p(c2527Yh1, 12));
                    InterfaceC3170bi1 interfaceC3170bi1A = interfaceC3385cX1.a(true);
                    MM mmA = KM.a(AbstractC8255ui.c, C8289uq0.a0, c7639sQ, 0);
                    int i2 = c7639sQ.P;
                    AB1 ab1N = c7639sQ.n();
                    InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1A);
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
                    if (z2) {
                        i = R.string.toolsui_chess_end_draw;
                    } else {
                        i = z ? R.string.toolsui_chess_end_win : R.string.toolsui_chess_end_loss;
                    }
                    DA2.b(AbstractC5952m63.i(i, c7639sQ), null, C0247Cj0.i, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, (ZA2) c7639sQ.l(DA2.a), c7639sQ, 0, 0, 65530);
                    C1159Ld0 c1159Ld0 = (C1159Ld0) obj5;
                    DA2.b(AbstractC5952m63.j(R.string.toolsui_chess_game_row, new Object[]{((DateFormat) obj4).format(new Date(c1159Ld0.g)), String.valueOf((c1159Ld0.c.size() + 1) / 2), String.valueOf(c1159Ld0.i)}, c7639sQ), null, C0247Cj0.j, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, AbstractC0143Bj0.M, c7639sQ, 0, 1572864, 65530);
                    c7639sQ.r(true);
                    int i3 = c1159Ld0.k - c1159Ld0.j;
                    DA2.b((i3 >= 0 ? "+" : "") + i3, null, i3 >= 0 ? C0247Cj0.A : C0247Cj0.z, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, AbstractC0143Bj0.N, c7639sQ, 0, 1572864, 65530);
                    AbstractC4857i13.a(c7639sQ, d.p(c2527Yh1, 8));
                    AbstractC3760dw0.a(AbstractC6726p03.p(), null, d.l(c2527Yh1, 20), C0247Cj0.q, c7639sQ, 432, 0);
                }
                return ug2;
            case 1:
                C7639sQ c7639sQ2 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ2.F()) {
                    c7639sQ2.V();
                } else {
                    String strI = AbstractC5952m63.i(R.string.toolsui_market_ask_analysis, c7639sQ2);
                    ZA2 za2N = C6536oI.N();
                    C4506gi c4506gi = C4506gi.a;
                    c4506gi.a();
                    DA2.b(strI, null, C4506gi.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2N, c7639sQ2, 0, 0, 65530);
                    String strH = AbstractC7896tN0.h(c2527Yh1, AbstractC7156qc1.a, c7639sQ2, R.string.toolsui_market_ask_note, c7639sQ2);
                    ZA2 za2B0 = C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f);
                    c4506gi.a();
                    DA2.b(strH, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B0, c7639sQ2, 0, 0, 65530);
                    float f = AbstractC7156qc1.c;
                    AbstractC4857i13.a(c7639sQ2, d.f(c2527Yh1, f));
                    InterfaceC6123mk1 interfaceC6123mk1 = (InterfaceC6123mk1) obj5;
                    String str = (String) interfaceC6123mk1.getValue();
                    c7639sQ2.b0(1614783556);
                    Object objQ = c7639sQ2.Q();
                    if (objQ == C6300nQ.a) {
                        objQ = new C1770Ra0(interfaceC6123mk1, 19);
                        c7639sQ2.l0(objQ);
                    }
                    c7639sQ2.r(false);
                    Context context = (Context) obj4;
                    C1833Rq c1833Rq = new C1833Rq(8, interfaceC6123mk1, context);
                    c4506gi.a();
                    AbstractC7529s03.c(str, (InterfaceC0139Bi0) objQ, c1833Rq, C4506gi.c().k, false, null, AbstractC5952m63.i(R.string.toolsui_market_which_stock, c7639sQ2), false, 0, false, 0L, 0L, c7639sQ2, 48, 0, 4016);
                    AbstractC4857i13.a(c7639sQ2, d.f(c2527Yh1, f));
                    Ki3 ki3 = AbstractC8255ui.a;
                    C3118bX1 c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.g(AbstractC7156qc1.b), C8289uq0.X, c7639sQ2, 6);
                    int i4 = c7639sQ2.P;
                    AB1 ab1N2 = c7639sQ2.n();
                    InterfaceC3170bi1 interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ2, c2527Yh1);
                    InterfaceC5228jQ.g.getClass();
                    C4643hD0 c4643hD1 = C4962iQ.b;
                    if (!(c7639sQ2.a instanceof InterfaceC5041ii)) {
                        AbstractC2904ai3.m();
                        throw null;
                    }
                    c7639sQ2.f0();
                    if (c7639sQ2.O) {
                        c7639sQ2.m(c4643hD1);
                    } else {
                        c7639sQ2.o0();
                    }
                    Ve3.g(c7639sQ2, C4962iQ.f, c3118bX1B);
                    Ve3.g(c7639sQ2, C4962iQ.e, ab1N2);
                    MP mp2 = C4962iQ.g;
                    if (c7639sQ2.O || !AbstractC2894ag3.b(c7639sQ2.Q(), Integer.valueOf(i4))) {
                        AbstractC6494o8.n(i4, c7639sQ2, i4, mp2);
                    }
                    Ve3.g(c7639sQ2, C4962iQ.d, interfaceC3170bi1C2);
                    AbstractC3248c11.c(AbstractC5952m63.i(R.string.toolsui_market_scan_watchlist, c7639sQ2), new E0(context, 29), null, null, this.Q, 0L, c7639sQ2, 0, 44);
                    AbstractC3248c11.c(AbstractC5952m63.i(R.string.toolsui_market_review_portfolio, c7639sQ2), new DV0(context, 0), null, null, this.R, 0L, c7639sQ2, 0, 44);
                    c7639sQ2.r(true);
                }
                return ug2;
            default:
                C7639sQ c7639sQ3 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ3.F()) {
                    c7639sQ3.V();
                } else {
                    c7639sQ3.b0(1764218917);
                    if (z2 && z) {
                        AbstractC9647zu2.c(AbstractC5952m63.i(R.string.system_tapsend_quick_share, c7639sQ3), (InterfaceC0035Ai0) obj5, c7639sQ3, 0);
                    }
                    c7639sQ3.r(false);
                    AbstractC9647zu2.d(AbstractC5952m63.i(R.string.system_tapsend_cancel, c7639sQ3), (InterfaceC0035Ai0) obj4, c7639sQ3, 0);
                }
                return ug2;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C5456kG(boolean z, boolean z2, Object obj, Serializable serializable, int i) {
        super(3);
        this.P = i;
        this.Q = z;
        this.R = z2;
        this.S = obj;
        this.T = serializable;
    }
}
