package defpackage;

import android.content.Context;
import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;

/* JADX INFO: loaded from: classes.dex */
public final class UB extends HH0 implements InterfaceC0659Gi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ Object Q;
    public final /* synthetic */ int R;
    public final /* synthetic */ Object S;
    public final /* synthetic */ Object T;
    public final /* synthetic */ Object U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UB(int i, C0835Ia0 c0835Ia0, Context context, C8322uy1 c8322uy1, Context context2) {
        super(3);
        this.P = 2;
        this.R = i;
        this.Q = c0835Ia0;
        this.S = context;
        this.U = c8322uy1;
        this.T = context2;
    }

    @Override // defpackage.InterfaceC0659Gi0
    public final Object i(Object obj, Object obj2, Object obj3) {
        String str;
        int i = 5;
        UG2 ug2 = UG2.a;
        Object obj4 = this.T;
        Object obj5 = this.U;
        Object obj6 = this.Q;
        int i2 = this.R;
        Object obj7 = this.S;
        switch (this.P) {
            case 0:
                C7639sQ c7639sQ = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ.F()) {
                    c7639sQ.V();
                } else {
                    AbstractC7956tb3.h((String) obj6, null, false, true, AbstractC0143Bj0.t, null, c7639sQ, 27648, 38);
                    C3834eC c3834eC = (C3834eC) obj5;
                    AbstractC7956tb3.h(AbstractC8785wg3.c(c3834eC.f, i2, (String) obj7, c7639sQ), null, false, false, null, c3834eC.f.e(i2) ? new C8427vM(C0247Cj0.q) : null, c7639sQ, 0, 30);
                    InterfaceC2232Vl2 interfaceC2232Vl2 = (InterfaceC2232Vl2) obj4;
                    if (((C7847tB) interfaceC2232Vl2.getValue()).c != null && ((C7847tB) interfaceC2232Vl2.getValue()).d == c3834eC.g.size()) {
                        AbstractC7956tb3.h(AbstractC5952m63.j(R.string.toolsui_carrom_suggest_shown, new Object[]{"Maya"}, c7639sQ), null, false, false, null, new C8427vM(C0247Cj0.A), c7639sQ, 0, 30);
                    }
                }
                return ug2;
            case 1:
                C7639sQ c7639sQ2 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ2.F()) {
                    c7639sQ2.V();
                } else {
                    AbstractC7956tb3.h((String) obj6, null, false, true, AbstractC0143Bj0.t, null, c7639sQ2, 27648, 38);
                    C8387vC c8387vC = (C8387vC) obj5;
                    String str2 = (String) obj7;
                    AbstractC7956tb3.h(AbstractC8785wg3.c(c8387vC, i2, str2, c7639sQ2), null, false, false, null, c8387vC.e(i2) ? new C8427vM(C0247Cj0.q) : null, c7639sQ2, 0, 30);
                    if (((MA) ((InterfaceC2232Vl2) obj4).getValue()).g != null) {
                        AbstractC7956tb3.h(AbstractC5952m63.j(R.string.toolsui_carrom_suggest_shown, new Object[]{str2}, c7639sQ2), null, false, false, null, new C8427vM(C0247Cj0.A), c7639sQ2, 0, 30);
                    }
                }
                return ug2;
            default:
                C7639sQ c7639sQ3 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ3.F()) {
                    c7639sQ3.V();
                } else {
                    String strI = AbstractC5952m63.i(R.string.settings_safety_ffeat_watch_intro, c7639sQ3);
                    ZA2 za2B0 = C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f);
                    C4506gi c4506gi = C4506gi.a;
                    c4506gi.a();
                    DA2.b(strI, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B0, c7639sQ3, 0, 0, 65530);
                    C2527Yh1 c2527Yh1 = C2527Yh1.b;
                    AbstractC4857i13.a(c7639sQ3, d.f(c2527Yh1, 10));
                    C2175Ux1 c2175Ux1 = AbstractC0186Bu.a;
                    c4506gi.a();
                    IH.c(new E0((Context) obj7, 20), d.d(c2527Yh1, 1.0f), false, RW1.b(14), AbstractC0186Bu.a(C4506gi.c().k, 0L, 0L, 0L, c7639sQ3, 14), null, null, null, null, AbstractC8703wO.b, c7639sQ3, 805306416, 484);
                    AbstractC2904ai3.f(null, c7639sQ3, 0);
                    C0835Ia0 c0835Ia0 = (C0835Ia0) obj6;
                    if (i2 >= 0) {
                        String string = c0835Ia0.a.getString("watch_lens", "back");
                        if (string == null) {
                            string = "back";
                        }
                        str = string;
                    } else {
                        str = "back";
                    }
                    MM mmA = KM.a(AbstractC8255ui.g(8), C8289uq0.a0, c7639sQ3, 6);
                    int i3 = c7639sQ3.P;
                    AB1 ab1N = c7639sQ3.n();
                    InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ3, c2527Yh1);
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
                    Ve3.g(c7639sQ3, C4962iQ.f, mmA);
                    Ve3.g(c7639sQ3, C4962iQ.e, ab1N);
                    MP mp = C4962iQ.g;
                    if (c7639sQ3.O || !AbstractC2894ag3.b(c7639sQ3.Q(), Integer.valueOf(i3))) {
                        AbstractC6494o8.n(i3, c7639sQ3, i3, mp);
                    }
                    Ve3.g(c7639sQ3, C4962iQ.d, interfaceC3170bi1C);
                    C8322uy1 c8322uy1 = (C8322uy1) obj5;
                    AbstractC2904ai3.e(AbstractC5952m63.i(R.string.settings_safety_ffeat_watch_back, c7639sQ3), AbstractC5952m63.i(R.string.settings_safety_ffeat_watch_back_sub, c7639sQ3), str.equals("back"), new X90(c0835Ia0, c8322uy1, i), null, false, null, null, false, null, "face_lock.watchman", c7639sQ3, 0, 6, 1008);
                    AbstractC2904ai3.e(AbstractC5952m63.i(R.string.settings_safety_ffeat_watch_front, c7639sQ3), AbstractC5952m63.i(R.string.settings_safety_ffeat_watch_front_sub, c7639sQ3), str.equals("front"), new X90(c0835Ia0, c8322uy1, 6), null, false, null, null, false, null, "face_lock.watchman", c7639sQ3, 0, 6, 1008);
                    c7639sQ3.r(true);
                    AbstractC2904ai3.f(null, c7639sQ3, 0);
                    c7639sQ3.b0(775141398);
                    Object objQ = c7639sQ3.Q();
                    if (objQ == C6300nQ.a) {
                        objQ = Boolean.valueOf(C9519zR.e.o((Context) obj4).b("telegram") != null);
                        c7639sQ3.l0(objQ);
                    }
                    boolean zBooleanValue = ((Boolean) objQ).booleanValue();
                    c7639sQ3.r(false);
                    AbstractC2904ai3.k(AbstractC5952m63.i(R.string.settings_safety_ffeat_watch_tg, c7639sQ3), i2 >= 0 && c0835Ia0.a.getBoolean("watch_telegram", true), new C2861aa0(c0835Ia0, c8322uy1, 4), AbstractC5952m63.i(zBooleanValue ? R.string.settings_safety_ffeat_watch_tg_sub : R.string.settings_safety_ffeat_watch_tg_link, c7639sQ3), null, zBooleanValue, "face_lock.watch_telegram", c7639sQ3, 1769472, 16);
                    AbstractC2904ai3.f(null, c7639sQ3, 0);
                    AbstractC2904ai3.k(AbstractC5952m63.i(R.string.settings_safety_ffeat_watch_known, c7639sQ3), i2 >= 0 && c0835Ia0.a.getBoolean("watch_known", false), new C2861aa0(c0835Ia0, c8322uy1, i), AbstractC5952m63.i(R.string.settings_safety_ffeat_watch_known_sub, c7639sQ3), null, false, "face_lock.watch_known", c7639sQ3, 1572864, 48);
                    AbstractC2904ai3.f(null, c7639sQ3, 0);
                    AbstractC2904ai3.k(AbstractC5952m63.i(R.string.settings_safety_ffeat_watch_stranger_say, c7639sQ3), i2 >= 0 && c0835Ia0.a.getBoolean("watch_say_stranger", true), new C2861aa0(c0835Ia0, c8322uy1, 6), AbstractC5952m63.i(R.string.settings_safety_ffeat_watch_stranger_say_sub, c7639sQ3), null, false, "face_lock.watch_stranger", c7639sQ3, 1572864, 48);
                }
                return ug2;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ UB(String str, Object obj, int i, String str2, InterfaceC6123mk1 interfaceC6123mk1, int i2) {
        super(3);
        this.P = i2;
        this.Q = str;
        this.U = obj;
        this.R = i;
        this.S = str2;
        this.T = interfaceC6123mk1;
    }
}
