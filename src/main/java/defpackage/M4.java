package defpackage;

import android.content.Context;
import androidx.compose.foundation.layout.a;
import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;

/* JADX INFO: loaded from: classes.dex */
public final class M4 extends HH0 implements InterfaceC0659Gi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ InterfaceC6123mk1 Q;
    public final /* synthetic */ Context R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ M4(int i, InterfaceC6123mk1 interfaceC6123mk1, Context context) {
        super(3);
        this.P = i;
        this.Q = interfaceC6123mk1;
        this.R = context;
    }

    @Override // defpackage.InterfaceC0659Gi0
    public final Object i(Object obj, Object obj2, Object obj3) {
        switch (this.P) {
            case 0:
                C7639sQ c7639sQ = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ.F()) {
                    c7639sQ.V();
                } else {
                    String strI = AbstractC5952m63.i(R.string.settings_core_adv_wake_screen_label, c7639sQ);
                    String strI2 = AbstractC5952m63.i(R.string.settings_core_adv_wake_screen_label_sub, c7639sQ);
                    InterfaceC6123mk1 interfaceC6123mk1 = this.Q;
                    AbstractC2904ai3.k(strI, ((Boolean) interfaceC6123mk1.getValue()).booleanValue(), new J3(4, interfaceC6123mk1, this.R), strI2, null, false, "screen_lock.wake_screen", c7639sQ, 1572864, 48);
                }
                return UG2.a;
            case 1:
                C7639sQ c7639sQ2 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ2.F()) {
                    c7639sQ2.V();
                } else {
                    String strI3 = AbstractC5952m63.i(R.string.settings_core_hub_battery_title, c7639sQ2);
                    String strI4 = AbstractC5952m63.i(R.string.settings_core_battery_master_sub, c7639sQ2);
                    InterfaceC6123mk1 interfaceC6123mk2 = this.Q;
                    AbstractC2904ai3.k(strI3, ((C0582Fp) interfaceC6123mk2.getValue()).a, new J3(6, interfaceC6123mk2, this.R), strI4, null, false, "battery.saver", c7639sQ2, 1572864, 48);
                }
                return UG2.a;
            case 2:
                C7639sQ c7639sQ3 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ3.F()) {
                    c7639sQ3.V();
                } else {
                    String strI5 = AbstractC5952m63.i(R.string.settings_core_battery_wake_label, c7639sQ3);
                    String strI6 = AbstractC5952m63.i(R.string.settings_core_battery_wake_sub, c7639sQ3);
                    InterfaceC6123mk1 interfaceC6123mk3 = this.Q;
                    boolean z = ((C0582Fp) interfaceC6123mk3.getValue()).b;
                    boolean z2 = ((C0582Fp) interfaceC6123mk3.getValue()).a;
                    Context context = this.R;
                    AbstractC2904ai3.k(strI5, z, new J3(7, interfaceC6123mk3, context), strI6, null, z2, "battery.wake", c7639sQ3, 1572864, 16);
                    C2527Yh1 c2527Yh1 = C2527Yh1.b;
                    float f = 10;
                    AbstractC2904ai3.k(AbstractC7896tN0.h(c2527Yh1, f, c7639sQ3, R.string.settings_core_battery_screen_label, c7639sQ3), ((C0582Fp) interfaceC6123mk3.getValue()).c, new J3(8, interfaceC6123mk3, context), AbstractC5952m63.i(R.string.settings_core_battery_screen_sub, c7639sQ3), null, ((C0582Fp) interfaceC6123mk3.getValue()).a, "battery.screen", c7639sQ3, 1572864, 16);
                    AbstractC2904ai3.k(AbstractC7896tN0.h(c2527Yh1, f, c7639sQ3, R.string.settings_core_battery_guardian_label, c7639sQ3), ((C0582Fp) interfaceC6123mk3.getValue()).d, new J3(9, interfaceC6123mk3, context), AbstractC5952m63.i(R.string.settings_core_battery_guardian_sub, c7639sQ3), null, ((C0582Fp) interfaceC6123mk3.getValue()).a, "battery.guardian", c7639sQ3, 1572864, 16);
                    AbstractC2904ai3.k(AbstractC7896tN0.h(c2527Yh1, f, c7639sQ3, R.string.settings_core_battery_character_label, c7639sQ3), ((C0582Fp) interfaceC6123mk3.getValue()).e, new J3(10, interfaceC6123mk3, context), AbstractC5952m63.i(R.string.settings_core_battery_character_sub, c7639sQ3), null, ((C0582Fp) interfaceC6123mk3.getValue()).a, "battery.character", c7639sQ3, 1572864, 16);
                }
                return UG2.a;
            case 3:
                C7639sQ c7639sQ4 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ4.F()) {
                    c7639sQ4.V();
                } else {
                    String strI7 = AbstractC5952m63.i(R.string.toolsui_mkt_ask_write, c7639sQ4);
                    ZA2 za2N = C6536oI.N();
                    C4506gi.a.a();
                    DA2.b(strI7, null, C4506gi.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2N, c7639sQ4, 0, 0, 65530);
                    C2527Yh1 c2527Yh2 = C2527Yh1.b;
                    float f2 = AbstractC7156qc1.b;
                    AbstractC4857i13.a(c7639sQ4, d.f(c2527Yh2, f2));
                    InterfaceC6123mk1 interfaceC6123mk4 = this.Q;
                    String str = (String) interfaceC6123mk4.getValue();
                    C1041Jz2 c1041Jz2N = AbstractC2904ai3.n(c7639sQ4);
                    InterfaceC3170bi1 interfaceC3170bi1D = d.d(c2527Yh2, 1.0f);
                    c7639sQ4.b0(-2049569134);
                    Object objQ = c7639sQ4.Q();
                    if (objQ == C6300nQ.a) {
                        objQ = new C1770Ra0(interfaceC6123mk4, 27);
                        c7639sQ4.l0(objQ);
                    }
                    c7639sQ4.r(false);
                    IH.i(str, (InterfaceC0139Bi0) objQ, interfaceC3170bi1D, false, false, null, OO.a, null, null, null, null, null, null, false, null, null, null, true, 0, 0, null, c1041Jz2N, c7639sQ4, 1573296, 12582912, 0, 1966008);
                    String string = AbstractC5868ln2.s0((String) AbstractC6494o8.s(c2527Yh2, f2, c7639sQ4, interfaceC6123mk4)).toString();
                    InterfaceC3170bi1 interfaceC3170bi1B = AbstractC9058xh3.b(c2527Yh2, AbstractC9058xh3.c(0, c7639sQ4, 0, 1));
                    C7184qi c7184qiG = AbstractC8255ui.g(f2);
                    C1309Mp c1309Mp = C8289uq0.X;
                    C3118bX1 c3118bX1B = AbstractC2850aX1.b(c7184qiG, c1309Mp, c7639sQ4, 6);
                    int i = c7639sQ4.P;
                    AB1 ab1N = c7639sQ4.n();
                    InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ4, interfaceC3170bi1B);
                    InterfaceC5228jQ.g.getClass();
                    C4643hD0 c4643hD0 = C4962iQ.b;
                    boolean z3 = c7639sQ4.a instanceof InterfaceC5041ii;
                    if (!z3) {
                        AbstractC2904ai3.m();
                        throw null;
                    }
                    c7639sQ4.f0();
                    if (c7639sQ4.O) {
                        c7639sQ4.m(c4643hD0);
                    } else {
                        c7639sQ4.o0();
                    }
                    MP mp = C4962iQ.f;
                    Ve3.g(c7639sQ4, mp, c3118bX1B);
                    MP mp2 = C4962iQ.e;
                    Ve3.g(c7639sQ4, mp2, ab1N);
                    MP mp3 = C4962iQ.g;
                    if (c7639sQ4.O || !AbstractC2894ag3.b(c7639sQ4.Q(), Integer.valueOf(i))) {
                        AbstractC6494o8.n(i, c7639sQ4, i, mp3);
                    }
                    MP mp4 = C4962iQ.d;
                    Ve3.g(c7639sQ4, mp4, interfaceC3170bi1C);
                    String strI8 = AbstractC5952m63.i(R.string.toolsui_mkt_kind_post, c7639sQ4);
                    boolean z4 = string.length() > 0;
                    Context context2 = this.R;
                    AbstractC3248c11.c(strI8, new BF0(3, context2, string), null, null, z4, 0L, c7639sQ4, 0, 44);
                    AbstractC3248c11.c(AbstractC5952m63.i(R.string.toolsui_mkt_kind_reel, c7639sQ4), new BF0(4, context2, string), null, null, string.length() > 0, 0L, c7639sQ4, 0, 44);
                    AbstractC3248c11.c(AbstractC5952m63.i(R.string.toolsui_mkt_kind_carousel, c7639sQ4), new BF0(5, context2, string), null, null, string.length() > 0, 0L, c7639sQ4, 0, 44);
                    c7639sQ4.r(true);
                    AbstractC4857i13.a(c7639sQ4, d.f(c2527Yh2, AbstractC7156qc1.c));
                    InterfaceC3170bi1 interfaceC3170bi1B2 = AbstractC9058xh3.b(c2527Yh2, AbstractC9058xh3.c(0, c7639sQ4, 0, 1));
                    C3118bX1 c3118bX1B2 = AbstractC2850aX1.b(AbstractC8255ui.g(f2), c1309Mp, c7639sQ4, 6);
                    int i2 = c7639sQ4.P;
                    AB1 ab1N2 = c7639sQ4.n();
                    InterfaceC3170bi1 interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ4, interfaceC3170bi1B2);
                    if (!z3) {
                        AbstractC2904ai3.m();
                        throw null;
                    }
                    c7639sQ4.f0();
                    if (c7639sQ4.O) {
                        c7639sQ4.m(c4643hD0);
                    } else {
                        c7639sQ4.o0();
                    }
                    Ve3.g(c7639sQ4, mp, c3118bX1B2);
                    Ve3.g(c7639sQ4, mp2, ab1N2);
                    if (c7639sQ4.O || !AbstractC2894ag3.b(c7639sQ4.Q(), Integer.valueOf(i2))) {
                        AbstractC6494o8.n(i2, c7639sQ4, i2, mp3);
                    }
                    Ve3.g(c7639sQ4, mp4, interfaceC3170bi1C2);
                    AbstractC3248c11.c(AbstractC5952m63.i(R.string.toolsui_mkt_cal7, c7639sQ4), new DV0(context2, 1), null, null, false, 0L, c7639sQ4, 0, 60);
                    AbstractC3248c11.c(AbstractC5952m63.i(R.string.toolsui_mkt_cal30, c7639sQ4), new DV0(context2, 2), null, null, false, 0L, c7639sQ4, 0, 60);
                    AbstractC3248c11.c(AbstractC5952m63.i(R.string.toolsui_mkt_plan, c7639sQ4), new BF0(6, context2, string), null, null, false, 0L, c7639sQ4, 0, 60);
                    c7639sQ4.r(true);
                }
                return UG2.a;
            case 4:
                C7639sQ c7639sQ5 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ5.F()) {
                    c7639sQ5.V();
                } else {
                    String strI9 = AbstractC5952m63.i(R.string.toolsui_mkt_personal_label, c7639sQ5);
                    String strI10 = AbstractC5952m63.i(R.string.toolsui_mkt_personal_sub, c7639sQ5);
                    InterfaceC6123mk1 interfaceC6123mk5 = this.Q;
                    AbstractC2904ai3.k(strI9, ((Boolean) interfaceC6123mk5.getValue()).booleanValue(), new J3(13, interfaceC6123mk5, this.R), strI10, null, false, "", c7639sQ5, 1572864, 48);
                }
                return UG2.a;
            case 5:
                C7639sQ c7639sQ6 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ6.F()) {
                    c7639sQ6.V();
                } else {
                    String strI11 = AbstractC5952m63.i(R.string.toolsui_mkt_competitors, c7639sQ6);
                    ZA2 za2N2 = C6536oI.N();
                    C4506gi c4506gi = C4506gi.a;
                    c4506gi.a();
                    DA2.b(strI11, null, C4506gi.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2N2, c7639sQ6, 0, 0, 65530);
                    C2527Yh1 c2527Yh3 = C2527Yh1.b;
                    float f3 = AbstractC7156qc1.b;
                    AbstractC4857i13.a(c7639sQ6, d.f(c2527Yh3, f3));
                    InterfaceC6123mk1 interfaceC6123mk6 = this.Q;
                    String str2 = (String) interfaceC6123mk6.getValue();
                    C1041Jz2 c1041Jz2N2 = AbstractC2904ai3.n(c7639sQ6);
                    InterfaceC3170bi1 interfaceC3170bi1D2 = d.d(c2527Yh3, 1.0f);
                    c7639sQ6.b0(-1052857768);
                    boolean zG = c7639sQ6.g(interfaceC6123mk6);
                    Object objQ2 = c7639sQ6.Q();
                    if (zG || objQ2 == C6300nQ.a) {
                        objQ2 = new C4187fX0(interfaceC6123mk6, 2);
                        c7639sQ6.l0(objQ2);
                    }
                    c7639sQ6.r(false);
                    IH.i(str2, (InterfaceC0139Bi0) objQ2, interfaceC3170bi1D2, false, false, null, OO.p, null, null, null, null, null, null, false, null, null, null, false, 0, 0, null, c1041Jz2N2, c7639sQ6, 1573248, 0, 0, 2097080);
                    AbstractC3248c11.c(AbstractC7896tN0.h(c2527Yh3, f3, c7639sQ6, R.string.toolsui_mkt_compare, c7639sQ6), new C1833Rq(10, interfaceC6123mk6, this.R), null, null, !AbstractC8011tn2.o((String) interfaceC6123mk6.getValue()), 0L, c7639sQ6, 0, 44);
                    String strI12 = AbstractC5952m63.i(R.string.toolsui_mkt_rivals_note, c7639sQ6);
                    ZA2 za2B0 = C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f);
                    c4506gi.a();
                    DA2.b(strI12, a.q(c2527Yh3, 0.0f, f3, 0.0f, 0.0f, 13), C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B0, c7639sQ6, 48, 0, 65528);
                }
                return UG2.a;
            case 6:
                C7639sQ c7639sQ7 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ7.F()) {
                    c7639sQ7.V();
                } else {
                    String strI13 = AbstractC5952m63.i(R.string.toolsui_mkt_trends_label, c7639sQ7);
                    Context context3 = this.R;
                    String strF = AbstractC0094Ax.f(context3, "maya_marketing", 0, "trends_time", "7:30");
                    String strJ = AbstractC5952m63.j(R.string.toolsui_mkt_trends_sub, new Object[]{strF != null ? strF : "7:30"}, c7639sQ7);
                    InterfaceC6123mk1 interfaceC6123mk7 = this.Q;
                    AbstractC2904ai3.k(strI13, ((Boolean) interfaceC6123mk7.getValue()).booleanValue(), new J3(14, interfaceC6123mk7, context3), strJ, null, false, "", c7639sQ7, 1572864, 48);
                    AbstractC3248c11.c(AbstractC7896tN0.h(C2527Yh1.b, AbstractC7156qc1.b, c7639sQ7, R.string.toolsui_mkt_find_ideas, c7639sQ7), new DV0(context3, 3), null, null, false, 0L, c7639sQ7, 0, 60);
                }
                return UG2.a;
            case 7:
                C7639sQ c7639sQ8 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ8.F()) {
                    c7639sQ8.V();
                } else {
                    String strI14 = AbstractC5952m63.i(R.string.toolsui_num_weekly, c7639sQ8);
                    String strI15 = AbstractC5952m63.i(R.string.toolsui_num_weekly_sub, c7639sQ8);
                    InterfaceC6123mk1 interfaceC6123mk8 = this.Q;
                    AbstractC2904ai3.k(strI14, ((Boolean) interfaceC6123mk8.getValue()).booleanValue(), new J3(15, interfaceC6123mk8, this.R), strI15, null, false, "", c7639sQ8, 1572864, 48);
                }
                return UG2.a;
            default:
                C7639sQ c7639sQ9 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ9.F()) {
                    c7639sQ9.V();
                } else {
                    String strI16 = AbstractC5952m63.i(R.string.toolsui_num_tuning, c7639sQ9);
                    ZA2 za2P = C6536oI.P();
                    C4506gi c4506gi2 = C4506gi.a;
                    c4506gi2.a();
                    DA2.b(strI16, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2P, c7639sQ9, 0, 0, 65530);
                    C2527Yh1 c2527Yh4 = C2527Yh1.b;
                    String strH = AbstractC7896tN0.h(c2527Yh4, AbstractC7156qc1.a, c7639sQ9, R.string.toolsui_num_tuning_note, c7639sQ9);
                    ZA2 za2B1 = C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f);
                    c4506gi2.a();
                    DA2.b(strH, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B1, c7639sQ9, 0, 0, 65530);
                    String strH2 = AbstractC7896tN0.h(c2527Yh4, AbstractC7156qc1.b, c7639sQ9, R.string.toolsui_num_hot_at, c7639sQ9);
                    InterfaceC6123mk1 interfaceC6123mk9 = this.Q;
                    String strJ2 = AbstractC5952m63.j(R.string.toolsui_num_points, new Object[]{String.valueOf(((AX0) interfaceC6123mk9.getValue()).a)}, c7639sQ9);
                    Context context4 = this.R;
                    AbstractC7482rp1.d(strH2, strJ2, new J3(16, interfaceC6123mk9, context4), c7639sQ9, 0);
                    AbstractC7482rp1.d(AbstractC5952m63.i(R.string.toolsui_num_alert_drop, c7639sQ9), AbstractC0094Ax.e(((AX0) interfaceC6123mk9.getValue()).b, "%"), new J3(17, interfaceC6123mk9, context4), c7639sQ9, 0);
                    AbstractC7482rp1.d(AbstractC5952m63.i(R.string.toolsui_num_alert_cpl, c7639sQ9), AbstractC0094Ax.e(((AX0) interfaceC6123mk9.getValue()).c, "%"), new J3(18, interfaceC6123mk9, context4), c7639sQ9, 0);
                    if (!AbstractC2894ag3.b((AX0) interfaceC6123mk9.getValue(), BX0.a)) {
                        AbstractC6905pf3.c(new C1833Rq(14, interfaceC6123mk9, context4), null, false, null, null, null, null, null, null, AbstractC3084bP.a, c7639sQ9, 805306368, 510);
                    }
                }
                return UG2.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public M4(Context context, InterfaceC6123mk1 interfaceC6123mk1) {
        super(3);
        this.P = 6;
        this.R = context;
        this.Q = interfaceC6123mk1;
    }
}
