package defpackage;

import android.content.Context;
import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: renamed from: t1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7798t1 extends HH0 implements InterfaceC0659Gi0 {
    public final /* synthetic */ int P = 2;
    public final /* synthetic */ InterfaceC6123mk1 Q;
    public final /* synthetic */ InterfaceC6123mk1 R;
    public final /* synthetic */ Object S;
    public final /* synthetic */ Object T;
    public final /* synthetic */ Object U;
    public final /* synthetic */ Object V;
    public final /* synthetic */ Object W;
    public final /* synthetic */ Object X;
    public final /* synthetic */ Object Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7798t1(C3639dU c3639dU, C3644dV0 c3644dV0, VV0 vv0, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3, InterfaceC6123mk1 interfaceC6123mk4, InterfaceC6123mk1 interfaceC6123mk5, InterfaceC6123mk1 interfaceC6123mk6) {
        super(3);
        this.S = c3639dU;
        this.W = c3644dV0;
        this.T = vv0;
        this.Q = interfaceC6123mk1;
        this.X = interfaceC6123mk2;
        this.Y = interfaceC6123mk3;
        this.R = interfaceC6123mk4;
        this.U = interfaceC6123mk5;
        this.V = interfaceC6123mk6;
    }

    @Override // defpackage.InterfaceC0659Gi0
    public final Object i(Object obj, Object obj2, Object obj3) {
        InterfaceC6123mk1 interfaceC6123mk1;
        InterfaceC6123mk1 interfaceC6123mk2;
        String str;
        String str2;
        boolean z;
        String str3;
        boolean z2;
        C6536oI c6536oI = C6300nQ.a;
        InterfaceC6123mk1 interfaceC6123mk3 = this.R;
        C2527Yh1 c2527Yh1 = C2527Yh1.b;
        InterfaceC6123mk1 interfaceC6123mk4 = this.Q;
        UG2 ug2 = UG2.a;
        Object obj4 = this.Y;
        Object obj5 = this.S;
        Object obj6 = this.W;
        Object obj7 = this.X;
        Object obj8 = this.V;
        Object obj9 = this.T;
        Object obj10 = this.U;
        switch (this.P) {
            case 0:
                C7639sQ c7639sQ = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ.F()) {
                    c7639sQ.V();
                } else {
                    AbstractC4088f83.i((EnumC6721p) interfaceC6123mk4.getValue(), (EnumC4043f) interfaceC6123mk3.getValue(), c7639sQ, 0);
                    int iOrdinal = ((EnumC6721p) AbstractC6494o8.s(c2527Yh1, AbstractC7156qc1.d, c7639sQ, interfaceC6123mk4)).ordinal();
                    WU wu = (WU) obj5;
                    InterfaceC6123mk1 interfaceC6123mk5 = (InterfaceC6123mk1) obj10;
                    if (iOrdinal == 0) {
                        c7639sQ.b0(523738889);
                        AbstractC3248c11.a(AbstractC5952m63.i(R.string.a11y_btn_turn_off_payment, c7639sQ), new C6191n1((Context) obj9, (InterfaceC6123mk1) obj8, (C3639dU) wu, (InterfaceC6123mk1) obj10, (C8322uy1) obj7, 0), d.d(c2527Yh1, 1.0f), AbstractC6726p03.g0(), !AbstractC4088f83.c(interfaceC6123mk5), 0L, c7639sQ, 384, 32);
                        AbstractC2904ai3.a(AbstractC7896tN0.h(c2527Yh1, AbstractC7156qc1.c, c7639sQ, R.string.a11y_payment_note, c7639sQ), null, null, c7639sQ, 0, 6);
                        c7639sQ.r(false);
                    } else if (iOrdinal != 1) {
                        InterfaceC6123mk1 interfaceC6123mk6 = (InterfaceC6123mk1) obj6;
                        if (iOrdinal == 2) {
                            c7639sQ.b0(525481461);
                            AbstractC3248c11.a(AbstractC5952m63.i(((Boolean) interfaceC6123mk6.getValue()).booleanValue() ? R.string.a11y_btn_fix_now : R.string.a11y_btn_open_switch, c7639sQ), new C6727p1((Context) obj9, (InterfaceC6123mk1) obj6, (InterfaceC6123mk1) obj8, (C3639dU) wu, (InterfaceC6123mk1) obj10, (C8322uy1) obj7, 0), d.d(c2527Yh1, 1.0f), AbstractC6726p03.i0(), !AbstractC4088f83.c(interfaceC6123mk5), 0L, c7639sQ, 384, 32);
                            if (!((Boolean) interfaceC6123mk6.getValue()).booleanValue()) {
                                AbstractC2904ai3.a(AbstractC7896tN0.h(c2527Yh1, AbstractC7156qc1.c, c7639sQ, R.string.a11y_stopped_steps, c7639sQ), null, EnumC4567gx.P, c7639sQ, 384, 2);
                            }
                            c7639sQ.r(false);
                        } else if (iOrdinal != 3) {
                            c7639sQ.b0(526638722);
                            c7639sQ.r(false);
                        } else {
                            c7639sQ.b0(524617894);
                            AbstractC3248c11.a(AbstractC5952m63.i(R.string.a11y_btn_turn_on, c7639sQ), new C6191n1((Context) obj9, (InterfaceC6123mk1) obj8, (C3639dU) wu, (InterfaceC6123mk1) obj10, (C8322uy1) obj7, 1), d.d(c2527Yh1, 1.0f), AbstractC6726p03.g0(), !AbstractC4088f83.c(interfaceC6123mk5), 0L, c7639sQ, 384, 32);
                            if (!((Boolean) interfaceC6123mk6.getValue()).booleanValue()) {
                                AbstractC2904ai3.a(AbstractC7896tN0.h(c2527Yh1, AbstractC7156qc1.c, c7639sQ, R.string.a11y_turn_on_steps, c7639sQ), null, null, c7639sQ, 0, 6);
                            }
                            c7639sQ.r(false);
                        }
                    } else {
                        c7639sQ.b0(-1922676298);
                        AbstractC2904ai3.a(AbstractC5952m63.i(R.string.a11y_connecting_note, c7639sQ), null, null, c7639sQ, 0, 6);
                        c7639sQ.r(false);
                    }
                    Integer num = (Integer) ((InterfaceC6123mk1) obj8).getValue();
                    c7639sQ.b0(-1922673623);
                    if (num != null) {
                        AbstractC2904ai3.a(AbstractC7896tN0.h(c2527Yh1, AbstractC7156qc1.c, c7639sQ, num.intValue(), c7639sQ), null, null, c7639sQ, 0, 6);
                    }
                    int i = 0;
                    c7639sQ.r(false);
                    float f = AbstractC7156qc1.f;
                    AbstractC2904ai3.g(AbstractC7896tN0.h(c2527Yh1, f, c7639sQ, R.string.a11y_group_keeps_stopping, c7639sQ), null, ZF2.m(-891400322, c7639sQ, new C6995q1((Context) obj9, i)), c7639sQ, 384);
                    AbstractC2904ai3.g(AbstractC7896tN0.h(c2527Yh1, f, c7639sQ, R.string.a11y_group_one_tap, c7639sQ), null, ZF2.m(1909792757, c7639sQ, new C7530s1((Context) obj9, (InterfaceC6123mk1) obj6, (InterfaceC6268nI) obj4, (InterfaceC6123mk1) obj8, (InterfaceC6123mk1) obj10, (C3639dU) wu, (C8322uy1) obj7)), c7639sQ, 384);
                    AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, f));
                }
                return ug2;
            case 1:
                C7639sQ c7639sQ2 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ2.F()) {
                    c7639sQ2.V();
                } else if (((Boolean) interfaceC6123mk4.getValue()).booleanValue()) {
                    WU wu2 = (WU) obj5;
                    C3639dU c3639dU = (C3639dU) wu2;
                    Context context = (Context) obj9;
                    AbstractC2904ai3.j(AbstractC3409cc3.c(), AbstractC5952m63.i(R.string.settings_core_adv_onscreen_title, c7639sQ2), null, AbstractC5952m63.i(R.string.settings_core_adv_onscreen_sub, c7639sQ2), 0L, null, false, "behaviour.onscreen", ZF2.m(-2126542904, c7639sQ2, new C8880x3(this.R, c3639dU, context, (InterfaceC6123mk1) obj10, 1)), c7639sQ2, 113246208, 116);
                    float f2 = 16;
                    AbstractC4857i13.a(c7639sQ2, d.f(c2527Yh1, f2));
                    AbstractC2904ai3.j(Hf3.a(), AbstractC5952m63.i(R.string.settings_core_adv_audio_title, c7639sQ2), null, AbstractC5952m63.i(R.string.settings_core_adv_audio_sub, c7639sQ2), 0L, null, false, "behaviour.audio", ZF2.m(-1497362511, c7639sQ2, new C6206n4((InterfaceC6123mk1) obj8, (C3639dU) wu2, (InterfaceC6123mk1) obj6, (Context) obj9, (InterfaceC6123mk1) obj7)), c7639sQ2, 113246208, 116);
                    AbstractC4857i13.a(c7639sQ2, d.f(c2527Yh1, f2));
                    InterfaceC6123mk1 interfaceC6123mk1B = T03.b(C8806wl1.d, c7639sQ2);
                    A03.e(c7639sQ2, new C6474o4(context, null), ug2);
                    AbstractC2904ai3.j(Hf3.a(), AbstractC5952m63.i(R.string.settings_core_adv_name_only_title, c7639sQ2), null, AbstractC5952m63.i(R.string.settings_core_adv_name_only_sub, c7639sQ2), 0L, null, false, "behaviour.name_only", ZF2.m(2113374480, c7639sQ2, new C7010q4(0, interfaceC6123mk1B, context)), c7639sQ2, 113246208, 116);
                    AbstractC4857i13.a(c7639sQ2, d.f(c2527Yh1, f2));
                    AbstractC2904ai3.j(AbstractC6726p03.g0(), AbstractC5952m63.i(R.string.settings_core_adv_startup_title, c7639sQ2), null, AbstractC5952m63.i(R.string.settings_core_adv_startup_sub, c7639sQ2), 0L, null, false, "behaviour.start_on_boot", ZF2.m(1429144175, c7639sQ2, new C7545s4(0, c3639dU, (InterfaceC6123mk1) obj4, context)), c7639sQ2, 113246208, 116);
                    AbstractC4857i13.a(c7639sQ2, d.f(c2527Yh1, f2));
                    AbstractC2904ai3.j(AbstractC6726p03.x0(), AbstractC5952m63.i(R.string.toolsui_term_settings_title, c7639sQ2), null, AbstractC5952m63.i(R.string.toolsui_term_settings_sub, c7639sQ2), 0L, null, false, "behaviour.terminal", ZF2.m(744913870, c7639sQ2, new C8880x3(T03.b(AbstractC8319ux2.d, c7639sQ2), T03.b(AbstractC8319ux2.c, c7639sQ2), c3639dU, context, 2)), c7639sQ2, 113246208, 116);
                    AbstractC4857i13.a(c7639sQ2, d.f(c2527Yh1, f2));
                    c7639sQ2.b0(1391627699);
                    Object objQ = c7639sQ2.Q();
                    H53 h53 = H53.Y;
                    if (objQ == c6536oI) {
                        objQ = T03.h(Boolean.TRUE, h53);
                        c7639sQ2.l0(objQ);
                    }
                    InterfaceC6123mk1 interfaceC6123mk7 = (InterfaceC6123mk1) objQ;
                    Object objI = AbstractC9355yo2.i(1391629748, c7639sQ2, false);
                    if (objI == c6536oI) {
                        objI = T03.h(Boolean.FALSE, h53);
                        c7639sQ2.l0(objI);
                    }
                    InterfaceC6123mk1 interfaceC6123mk8 = (InterfaceC6123mk1) objI;
                    c7639sQ2.r(false);
                    A03.e(c7639sQ2, new C8349v4(null, interfaceC6123mk7, interfaceC6123mk8, context), ug2);
                    AbstractC2904ai3.j(AbstractC6726p03.o0(), AbstractC5952m63.i(R.string.settings_core_tap_receive_title, c7639sQ2), null, AbstractC5952m63.i(R.string.settings_core_tap_receive_sub, c7639sQ2), 0L, null, false, "behaviour.tap_receive", ZF2.m(60683565, c7639sQ2, new C8060u(interfaceC6123mk7, interfaceC6123mk8, context)), c7639sQ2, 113246208, 116);
                    AbstractC4857i13.a(c7639sQ2, d.f(c2527Yh1, 24));
                    return ug2;
                }
                return ug2;
            case 2:
                AbstractC5030if3.f((WU) obj5, null, 0, new KV0((C3644dV0) obj6, (String) obj, (VV0) obj9, ((Number) obj2).doubleValue(), ((Number) obj3).doubleValue(), this.Q, (InterfaceC6123mk1) ((InterfaceC2232Vl2) obj7), (InterfaceC6123mk1) ((InterfaceC2232Vl2) obj4), this.R, (InterfaceC6123mk1) obj10, (InterfaceC6123mk1) obj8, null), 3);
                return ug2;
            case 3:
                C7639sQ c7639sQ3 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ3.F()) {
                    c7639sQ3.V();
                } else {
                    List list = C6533oH0.a;
                    C5911ly1 c5911ly1 = (C5911ly1) obj10;
                    String upperCase = C6533oH0.a(((Number) c5911ly1.O).longValue(), ((Number) c5911ly1.P).longValue()).toUpperCase(Locale.ROOT);
                    ZA2 za2P = C6536oI.P();
                    C4506gi.a.a();
                    DA2.b(upperCase, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2P, c7639sQ3, 0, 0, 65530);
                    AbstractC4857i13.a(c7639sQ3, d.f(c2527Yh1, AbstractC7156qc1.b));
                    c7639sQ3.b0(-1892406130);
                    C7604sH0 c7604sH0 = (C7604sH0) obj8;
                    if (!c7604sH0.i.isEmpty()) {
                        c7639sQ3.b0(-1892403159);
                        List list2 = c7604sH0.i;
                        List listL0 = AbstractC6552oM.l0(list2, 3);
                        ArrayList arrayList = new ArrayList(AbstractC7088qM.r(listL0, 10));
                        Iterator it = listL0.iterator();
                        while (it.hasNext()) {
                            C6801pH0 c6801pH0 = (C6801pH0) it.next();
                            String strI = AbstractC5952m63.i(AbstractC7482rp1.e(c6801pH0.c), c7639sQ3);
                            List list3 = C6533oH0.a;
                            arrayList.add(strI + " (" + C6533oH0.a(c6801pH0.f, c6801pH0.g) + ")");
                            it = it;
                            interfaceC6123mk4 = interfaceC6123mk4;
                            interfaceC6123mk3 = interfaceC6123mk3;
                        }
                        interfaceC6123mk1 = interfaceC6123mk3;
                        interfaceC6123mk2 = interfaceC6123mk4;
                        c7639sQ3.r(false);
                        String strH = AbstractC5952m63.h(R.plurals.toolsui_num_straddling, list2.size(), new Object[]{String.valueOf(list2.size()), AbstractC6552oM.Q(arrayList, "; ", null, null, null, 62)}, c7639sQ3);
                        ZA2 za2B0 = C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f);
                        C4506gi.a.a();
                        DA2.b(strH, null, C4506gi.c().m, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B0, c7639sQ3, 0, 0, 65530);
                        AbstractC4857i13.a(c7639sQ3, d.f(c2527Yh1, AbstractC7156qc1.b));
                    } else {
                        interfaceC6123mk1 = interfaceC6123mk3;
                        interfaceC6123mk2 = interfaceC6123mk4;
                    }
                    c7639sQ3.r(false);
                    Map map = c7604sH0.c;
                    boolean zIsEmpty = map.isEmpty();
                    C8140uH0 c8140uH0 = C8140uH0.a;
                    if (zIsEmpty) {
                        c7639sQ3.b0(1465558166);
                        String strI2 = AbstractC5952m63.i(R.string.toolsui_num_nothing, c7639sQ3);
                        ZA2 za2B1 = C6536oI.b0(14.0f, 20.0f, C1794Rg0.S, 0.0f);
                        C4506gi.a.a();
                        DA2.b(strI2, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B1, c7639sQ3, 0, 0, 65530);
                        c7639sQ3.r(false);
                    } else {
                        c7639sQ3.b0(1465731022);
                        c7639sQ3.b0(-1892380669);
                        Iterator it2 = EnumC8408vH0.b0.iterator();
                        while (it2.hasNext()) {
                            EnumC8408vH0 enumC8408vH0 = (EnumC8408vH0) it2.next();
                            Double d = (Double) map.get(enumC8408vH0);
                            c7639sQ3.b0(-1892379133);
                            if (d == null) {
                                it2 = it2;
                                z = false;
                            } else {
                                double dDoubleValue = d.doubleValue();
                                Double dC = C8140uH0.c(Double.valueOf(dDoubleValue), (Double) ((C7604sH0) obj7).c.get(enumC8408vH0));
                                String strI3 = AbstractC5952m63.i(AbstractC7482rp1.e(enumC8408vH0), c7639sQ3);
                                String strD = enumC8408vH0.Q ? C8140uH0.d(Double.valueOf(dDoubleValue)) : C8140uH0.e(Double.valueOf(dDoubleValue));
                                if (dC != null) {
                                    double dDoubleValue2 = dC.doubleValue();
                                    if (dDoubleValue2 >= 0.0d) {
                                        str3 = "+";
                                        str = "";
                                    } else {
                                        str3 = "";
                                        str = str3;
                                    }
                                    String strJ = AbstractC1258Mc0.j("  (", str3, String.format(Locale.ENGLISH, "%.0f", Arrays.copyOf(new Object[]{Double.valueOf(dDoubleValue2)}, 1)), "%)");
                                    if (strJ != null) {
                                        str2 = strJ;
                                    }
                                    z = false;
                                    AbstractC7482rp1.c(strI3, strD + str2, c7639sQ3, 0);
                                } else {
                                    it2 = it2;
                                    str = "";
                                }
                                str2 = str;
                                z = false;
                                AbstractC7482rp1.c(strI3, strD + str2, c7639sQ3, 0);
                            }
                            c7639sQ3.r(z);
                            it2 = it2;
                        }
                        c7639sQ3.r(false);
                        String strI4 = AbstractC5952m63.i(R.string.toolsui_num_cpl, c7639sQ3);
                        String strD2 = C8140uH0.d(c7604sH0.d);
                        String str4 = (String) obj6;
                        if (AbstractC2894ag3.b(strD2, "data nahi")) {
                            strD2 = str4;
                        }
                        AbstractC7482rp1.c(strI4, strD2, c7639sQ3, 0);
                        String strI5 = AbstractC5952m63.i(R.string.toolsui_num_cpa, c7639sQ3);
                        String strD3 = C8140uH0.d(c7604sH0.e);
                        if (AbstractC2894ag3.b(strD3, "data nahi")) {
                            strD3 = str4;
                        }
                        AbstractC7482rp1.c(strI5, strD3, c7639sQ3, 0);
                        String strI6 = AbstractC5952m63.i(R.string.toolsui_num_conv_rate, c7639sQ3);
                        Double d2 = c7604sH0.f;
                        if (d2 != null) {
                            String strConcat = String.format(Locale.ENGLISH, "%.1f", Arrays.copyOf(new Object[]{Double.valueOf(d2.doubleValue() * ((double) 100))}, 1)).concat("%");
                            if (strConcat != null) {
                                str4 = strConcat;
                            }
                        }
                        AbstractC7482rp1.c(strI6, str4, c7639sQ3, 0);
                        AbstractC4857i13.a(c7639sQ3, d.f(c2527Yh1, AbstractC7156qc1.b));
                        String strQ = AbstractC6552oM.Q(c7604sH0.h, ", ", null, null, null, 62);
                        if (AbstractC8011tn2.o(strQ)) {
                            strQ = "—";
                        }
                        String strJ2 = AbstractC5952m63.j(R.string.toolsui_common_source_line, new Object[]{strQ}, c7639sQ3);
                        ZA2 za2B2 = C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f);
                        C4506gi.a.a();
                        DA2.b(strJ2, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B2, c7639sQ3, 0, 0, 65530);
                        c7639sQ3.r(false);
                    }
                    c7639sQ3.b0(-1892343463);
                    Map map2 = (Map) ((Map) ((InterfaceC2232Vl2) obj4).getValue()).get(Long.valueOf(((C5625ku) obj5).a));
                    if (map2 == null) {
                        map2 = R50.O;
                    }
                    for (Map.Entry entry : map2.entrySet()) {
                        EnumC8408vH0 enumC8408vH1 = (EnumC8408vH0) entry.getKey();
                        String strG = c8140uH0.g((Double) map.get(enumC8408vH1), Double.valueOf(((Number) entry.getValue()).doubleValue()));
                        c7639sQ3.b0(-1892340931);
                        if (strG == null) {
                            z2 = false;
                        } else {
                            z2 = false;
                            AbstractC7482rp1.c(AbstractC5952m63.j(R.string.toolsui_num_goal, new Object[]{AbstractC5952m63.i(AbstractC7482rp1.e(enumC8408vH1), c7639sQ3)}, c7639sQ3), strG, c7639sQ3, 0);
                        }
                        c7639sQ3.r(z2);
                    }
                    c7639sQ3.r(false);
                    AbstractC4857i13.a(c7639sQ3, d.f(c2527Yh1, AbstractC7156qc1.c));
                    InterfaceC3170bi1 interfaceC3170bi1B = AbstractC9058xh3.b(c2527Yh1, AbstractC9058xh3.c(0, c7639sQ3, 0, 1));
                    Ki3 ki3 = AbstractC8255ui.a;
                    C3118bX1 c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.g(AbstractC7156qc1.b), C8289uq0.X, c7639sQ3, 6);
                    int i2 = c7639sQ3.P;
                    AB1 ab1N = c7639sQ3.n();
                    InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ3, interfaceC3170bi1B);
                    InterfaceC5228jQ.g.getClass();
                    C4643hD0 c4643hD0 = C4962iQ.b;
                    if (!(c7639sQ3.a instanceof InterfaceC5041ii)) {
                        AbstractC2904ai3.m();
                        throw null;
                    }
                    c7639sQ3.f0();
                    if (c7639sQ3.O) {
                        c7639sQ3.m(c4643hD0);
                    } else {
                        c7639sQ3.o0();
                    }
                    Ve3.g(c7639sQ3, C4962iQ.f, c3118bX1B);
                    Ve3.g(c7639sQ3, C4962iQ.e, ab1N);
                    MP mp = C4962iQ.g;
                    if (c7639sQ3.O || !AbstractC2894ag3.b(c7639sQ3.Q(), Integer.valueOf(i2))) {
                        AbstractC6494o8.n(i2, c7639sQ3, i2, mp);
                    }
                    Ve3.g(c7639sQ3, C4962iQ.d, interfaceC3170bi1C);
                    String strI7 = AbstractC5952m63.i(R.string.toolsui_num_add, c7639sQ3);
                    c7639sQ3.b0(-296922412);
                    Object objQ2 = c7639sQ3.Q();
                    if (objQ2 == c6536oI) {
                        objQ2 = new O91(interfaceC6123mk2, 7);
                        c7639sQ3.l0(objQ2);
                    }
                    c7639sQ3.r(false);
                    AbstractC3248c11.a(strI7, (InterfaceC0035Ai0) objQ2, null, null, false, 0L, c7639sQ3, 48, 60);
                    AbstractC3248c11.c(AbstractC5952m63.i(R.string.toolsui_num_ask_read, c7639sQ3), new C1833Rq(13, interfaceC6123mk1, (Context) obj9), null, null, !map.isEmpty(), 0L, c7639sQ3, 0, 44);
                    c7639sQ3.r(true);
                }
                return ug2;
            default:
                C7639sQ c7639sQ4 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ4.F()) {
                    c7639sQ4.V();
                    return ug2;
                }
                String strI8 = AbstractC5952m63.i(((List) interfaceC6123mk4.getValue()) != null ? R.string.settings_safety_screenlock_draw_confirm : ((List) interfaceC6123mk3.getValue()).isEmpty() ^ true ? R.string.settings_safety_screenlock_draw_replace : R.string.settings_safety_screenlock_draw_first, c7639sQ4);
                ZA2 za2B3 = C6536oI.b0(14.0f, 20.0f, C1794Rg0.S, 0.0f);
                C4506gi.a.a();
                DA2.b(strI8, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B3, c7639sQ4, 0, 0, 65530);
                float f3 = AbstractC7156qc1.c;
                AbstractC4857i13.a(c7639sQ4, d.f(c2527Yh1, f3));
                AbstractC7718sh3.f(((Number) ((InterfaceC6123mk1) obj10).getValue()).intValue(), d.d(c2527Yh1, 1.0f), new C2209Vg(this.Q, (InterfaceC6123mk1) obj8, (InterfaceC6123mk1) obj6, this.R, (InterfaceC6123mk1) obj5, (InterfaceC6123mk1) obj7, (InterfaceC6123mk1) obj10, (Context) obj9), c7639sQ4, 48);
                if (!(!((List) interfaceC6123mk3.getValue()).isEmpty()) && ((List) interfaceC6123mk4.getValue()) == null) {
                    return ug2;
                }
                AbstractC3248c11.c(AbstractC5952m63.i(((List) AbstractC6494o8.s(c2527Yh1, f3, c7639sQ4, interfaceC6123mk4)) != null ? R.string.settings_safety_screenlock_start_over : R.string.settings_safety_screenlock_clear_pattern, c7639sQ4), new C3430ch(this.Q, (InterfaceC6123mk1) obj8, this.R, (InterfaceC6123mk1) obj4, (InterfaceC6123mk1) obj7, (InterfaceC6123mk1) obj6, (InterfaceC6123mk1) obj10, (Context) obj9), d.d(c2527Yh1, 1.0f), null, false, 0L, c7639sQ4, 384, 56);
                return ug2;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7798t1(InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, C3639dU c3639dU, Context context, InterfaceC6123mk1 interfaceC6123mk3, InterfaceC6123mk1 interfaceC6123mk4, InterfaceC6123mk1 interfaceC6123mk5, InterfaceC6123mk1 interfaceC6123mk6, InterfaceC6123mk1 interfaceC6123mk7) {
        super(3);
        this.Q = interfaceC6123mk1;
        this.R = interfaceC6123mk2;
        this.S = c3639dU;
        this.T = context;
        this.U = interfaceC6123mk3;
        this.V = interfaceC6123mk4;
        this.W = interfaceC6123mk5;
        this.X = interfaceC6123mk6;
        this.Y = interfaceC6123mk7;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7798t1(InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3, Context context, InterfaceC6123mk1 interfaceC6123mk4, C3639dU c3639dU, C8322uy1 c8322uy1, InterfaceC6123mk1 interfaceC6123mk5, InterfaceC6268nI interfaceC6268nI) {
        super(3);
        this.Q = interfaceC6123mk1;
        this.R = interfaceC6123mk2;
        this.U = interfaceC6123mk3;
        this.T = context;
        this.V = interfaceC6123mk4;
        this.S = c3639dU;
        this.X = c8322uy1;
        this.W = interfaceC6123mk5;
        this.Y = interfaceC6268nI;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7798t1(InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3, Context context, InterfaceC6123mk1 interfaceC6123mk4, InterfaceC6123mk1 interfaceC6123mk5, InterfaceC6123mk1 interfaceC6123mk6, InterfaceC6123mk1 interfaceC6123mk7, InterfaceC6123mk1 interfaceC6123mk8) {
        super(3);
        this.Q = interfaceC6123mk1;
        this.R = interfaceC6123mk2;
        this.U = interfaceC6123mk3;
        this.T = context;
        this.V = interfaceC6123mk4;
        this.W = interfaceC6123mk5;
        this.S = interfaceC6123mk6;
        this.X = interfaceC6123mk7;
        this.Y = interfaceC6123mk8;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7798t1(C5911ly1 c5911ly1, C7604sH0 c7604sH0, String str, C5625ku c5625ku, C7604sH0 c7604sH1, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, Context context, InterfaceC6123mk1 interfaceC6123mk3) {
        super(3);
        this.U = c5911ly1;
        this.V = c7604sH0;
        this.W = str;
        this.S = c5625ku;
        this.X = c7604sH1;
        this.Y = interfaceC6123mk1;
        this.Q = interfaceC6123mk2;
        this.T = context;
        this.R = interfaceC6123mk3;
    }
}
