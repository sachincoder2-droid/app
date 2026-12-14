package defpackage;

import android.os.Build;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;
import com.google.crypto.tink.subtle.Base64;

/* JADX INFO: renamed from: z3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9416z3 extends HH0 implements InterfaceC0659Gi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ InterfaceC0035Ai0 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C9416z3(int i, InterfaceC0035Ai0 interfaceC0035Ai0) {
        super(3);
        this.P = i;
        this.Q = interfaceC0035Ai0;
    }

    @Override // defpackage.InterfaceC0659Gi0
    public final Object i(Object obj, Object obj2, Object obj3) {
        switch (this.P) {
            case 0:
                C7639sQ c7639sQ = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ.F()) {
                    c7639sQ.V();
                } else {
                    AbstractC2904ai3.i(AbstractC3429cg3.a(), AbstractC5952m63.i(R.string.settings_core_advanced_events_title, c7639sQ), this.Q, null, AbstractC5952m63.i(R.string.settings_core_advanced_events_sub, c7639sQ), null, 0L, false, "page.events", c7639sQ, 113246208, 104);
                }
                return UG2.a;
            case 1:
                C7639sQ c7639sQ2 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ2.F()) {
                    c7639sQ2.V();
                } else {
                    String strI = AbstractC5952m63.i(R.string.settings_safety_applock_intro, c7639sQ2);
                    ZA2 za2B0 = C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f);
                    C4506gi c4506gi = C4506gi.a;
                    c4506gi.a();
                    DA2.b(strI, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B0, c7639sQ2, 0, 0, 65530);
                    C2527Yh1 c2527Yh1 = C2527Yh1.b;
                    float f = 10;
                    String strH = AbstractC7896tN0.h(c2527Yh1, f, c7639sQ2, R.string.settings_safety_applock_covers, c7639sQ2);
                    ZA2 za2B1 = C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f);
                    c4506gi.a();
                    DA2.b(strH, null, C4506gi.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B1, c7639sQ2, 0, 0, 65530);
                    AbstractC2904ai3.a(AbstractC7896tN0.h(c2527Yh1, f, c7639sQ2, R.string.settings_safety_applock_voice_not_yet, c7639sQ2), null, EnumC4567gx.P, c7639sQ2, 384, 2);
                    AbstractC4857i13.a(c7639sQ2, d.f(c2527Yh1, 14));
                    IH.c(this.Q, d.d(c2527Yh1, 1.0f), false, null, null, null, null, null, null, TN.b, c7639sQ2, 805306416, 508);
                }
                return UG2.a;
            case 2:
                C7639sQ c7639sQ3 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ3.F()) {
                    c7639sQ3.V();
                } else {
                    AbstractC2904ai3.j(AbstractC3707di3.d(), AbstractC5952m63.i(R.string.settings_safety_applock_title, c7639sQ3), null, AbstractC5952m63.i(R.string.settings_safety_applock_hub_sub, c7639sQ3), 0L, null, false, "page.app_lock", ZF2.m(-2111188671, c7639sQ3, new C9416z3(1, this.Q)), c7639sQ3, 113246208, 116);
                }
                return UG2.a;
            case 3:
                C7639sQ c7639sQ4 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ4.F()) {
                    c7639sQ4.V();
                } else {
                    String strI2 = AbstractC5952m63.i(R.string.settings_safety_applock_done_protected, c7639sQ4);
                    ZA2 za2B2 = C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f);
                    C4506gi c4506gi2 = C4506gi.a;
                    c4506gi2.a();
                    DA2.b(strI2, null, C4506gi.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B2, c7639sQ4, 0, 0, 65530);
                    C2527Yh1 c2527Yh2 = C2527Yh1.b;
                    float f2 = 10;
                    String strH2 = AbstractC7896tN0.h(c2527Yh2, f2, c7639sQ4, R.string.settings_safety_applock_done_not, c7639sQ4);
                    ZA2 za2B3 = C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f);
                    c4506gi2.a();
                    DA2.b(strH2, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B3, c7639sQ4, 0, 0, 65530);
                    AbstractC2904ai3.a(AbstractC7896tN0.h(c2527Yh2, f2, c7639sQ4, R.string.settings_safety_applock_voice_not_yet, c7639sQ4), null, EnumC4567gx.P, c7639sQ4, 384, 2);
                    c7639sQ4.b0(-280376806);
                    if (Build.VERSION.SDK_INT < 33) {
                        AbstractC2904ai3.a(AbstractC7896tN0.h(c2527Yh2, f2, c7639sQ4, R.string.settings_safety_applock_old_android_shots, c7639sQ4), null, EnumC4567gx.O, c7639sQ4, 384, 2);
                    }
                    c7639sQ4.r(false);
                    AbstractC4857i13.a(c7639sQ4, d.f(c2527Yh2, 14));
                    IH.c(this.Q, d.d(c2527Yh2, 1.0f), false, null, null, null, null, null, null, TN.c, c7639sQ4, 805306416, 508);
                }
                return UG2.a;
            case 4:
                C7639sQ c7639sQ5 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ5.F()) {
                    c7639sQ5.V();
                } else {
                    AbstractC4857i13.a(c7639sQ5, d.f(C2527Yh1.b, 8));
                    AbstractC2904ai3.j(AbstractC6726p03.n(), AbstractC5952m63.i(R.string.settings_safety_applock_done_title, c7639sQ5), null, null, 0L, null, false, "", ZF2.m(-1915361640, c7639sQ5, new C9416z3(3, this.Q)), c7639sQ5, 113246208, 124);
                }
                return UG2.a;
            case 5:
                C7639sQ c7639sQ6 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ6.F()) {
                    c7639sQ6.V();
                } else {
                    String strI3 = AbstractC5952m63.i(R.string.settings_safety_applock_intro, c7639sQ6);
                    ZA2 za2B4 = C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f);
                    C4506gi.a.a();
                    DA2.b(strI3, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B4, c7639sQ6, 0, 0, 65530);
                    C2527Yh1 c2527Yh3 = C2527Yh1.b;
                    AbstractC2904ai3.a(AbstractC7896tN0.h(c2527Yh3, 10, c7639sQ6, R.string.settings_safety_applock_paid_only, c7639sQ6), null, EnumC4567gx.P, c7639sQ6, 384, 2);
                    AbstractC4857i13.a(c7639sQ6, d.f(c2527Yh3, 12));
                    IH.c(this.Q, d.d(c2527Yh3, 1.0f), false, null, null, null, null, null, null, TN.a, c7639sQ6, 805306416, 508);
                }
                return UG2.a;
            case 6:
                C7639sQ c7639sQ7 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ7.F()) {
                    c7639sQ7.V();
                } else {
                    AbstractC2904ai3.j(AbstractC3707di3.d(), AbstractC5952m63.i(R.string.settings_safety_applock_title, c7639sQ7), null, AbstractC5952m63.i(R.string.settings_safety_applock_hub_sub, c7639sQ7), 0L, null, false, "page.app_lock", ZF2.m(1318474220, c7639sQ7, new C9416z3(5, (XZ0) this.Q)), c7639sQ7, 113246208, 116);
                }
                return UG2.a;
            case 7:
                C7639sQ c7639sQ8 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ8.F()) {
                    c7639sQ8.V();
                } else {
                    AbstractC8492vb3.b((TZ0) this.Q, null, c7639sQ8, 0);
                }
                return UG2.a;
            case 8:
                C7639sQ c7639sQ9 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ9.F()) {
                    c7639sQ9.V();
                } else {
                    AbstractC7956tb3.h(AbstractC5952m63.i(R.string.toolsui_ludo_no_game, c7639sQ9), null, false, true, AbstractC0143Bj0.a0, null, c7639sQ9, 27648, 38);
                    AbstractC7956tb3.q(AbstractC5952m63.i(R.string.toolsui_ludo_new_game, c7639sQ9), this.Q, null, null, false, c7639sQ9, 0, 28);
                }
                return UG2.a;
            case 9:
                C7639sQ c7639sQ10 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ10.F()) {
                    c7639sQ10.V();
                } else {
                    String strI4 = AbstractC5952m63.i(R.string.settings_safety_messages_paid_note, c7639sQ10);
                    ZA2 za2B5 = C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f);
                    C4506gi.a.a();
                    DA2.b(strI4, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B5, c7639sQ10, 0, 0, 65530);
                    C2527Yh1 c2527Yh4 = C2527Yh1.b;
                    AbstractC3248c11.c(AbstractC7896tN0.h(c2527Yh4, AbstractC7156qc1.c, c7639sQ10, R.string.settings_safety_messages_see_plans, c7639sQ10), this.Q, d.d(c2527Yh4, 1.0f), null, false, 0L, c7639sQ10, 384, 56);
                }
                return UG2.a;
            case 10:
                C7639sQ c7639sQ11 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ11.F()) {
                    c7639sQ11.V();
                } else {
                    AbstractC2904ai3.i(AbstractC6726p03.d0(), AbstractC5952m63.i(R.string.settings_core_hub_personal_title, c7639sQ11), this.Q, null, AbstractC5952m63.i(R.string.settings_core_hub_personal_sub, c7639sQ11), null, 0L, false, "page.personal", c7639sQ11, 113246208, 104);
                }
                return UG2.a;
            case 11:
                C7639sQ c7639sQ12 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ12.F()) {
                    c7639sQ12.V();
                } else {
                    AbstractC2904ai3.i(AbstractC3707di3.d(), AbstractC5952m63.i(R.string.settings_safety_applock_title, c7639sQ12), this.Q, null, AbstractC5952m63.i(R.string.settings_safety_applock_hub_sub, c7639sQ12), null, 0L, false, "page.app_lock", c7639sQ12, 113246208, 104);
                }
                return UG2.a;
            case 12:
                C7639sQ c7639sQ13 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ13.F()) {
                    c7639sQ13.V();
                } else {
                    AbstractC2904ai3.i(AbstractC6726p03.i(), AbstractC5952m63.i(R.string.settings_core_hub_backup_title, c7639sQ13), this.Q, null, AbstractC5952m63.i(R.string.settings_core_hub_backup_sub, c7639sQ13), null, 0L, false, "page.backup", c7639sQ13, 113246208, 104);
                }
                return UG2.a;
            case TYPE_UINT32_VALUE:
                C7639sQ c7639sQ14 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ14.F()) {
                    c7639sQ14.V();
                } else {
                    C1309Mp c1309Mp = C8289uq0.Y;
                    C2527Yh1 c2527Yh5 = C2527Yh1.b;
                    C3118bX1 c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.a, c1309Mp, c7639sQ14, 48);
                    int i = c7639sQ14.P;
                    AB1 ab1N = c7639sQ14.n();
                    InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ14, c2527Yh5);
                    InterfaceC5228jQ.g.getClass();
                    C4643hD0 c4643hD0 = C4962iQ.b;
                    boolean z = c7639sQ14.a instanceof InterfaceC5041ii;
                    if (!z) {
                        AbstractC2904ai3.m();
                        throw null;
                    }
                    c7639sQ14.f0();
                    if (c7639sQ14.O) {
                        c7639sQ14.m(c4643hD0);
                    } else {
                        c7639sQ14.o0();
                    }
                    MP mp = C4962iQ.f;
                    Ve3.g(c7639sQ14, mp, c3118bX1B);
                    MP mp2 = C4962iQ.e;
                    Ve3.g(c7639sQ14, mp2, ab1N);
                    MP mp3 = C4962iQ.g;
                    if (c7639sQ14.O || !AbstractC2894ag3.b(c7639sQ14.Q(), Integer.valueOf(i))) {
                        AbstractC6494o8.n(i, c7639sQ14, i, mp3);
                    }
                    MP mp4 = C4962iQ.d;
                    Ve3.g(c7639sQ14, mp4, interfaceC3170bi1C);
                    if (1.0f <= 0.0d) {
                        throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                    }
                    LayoutWeightElement layoutWeightElement = new LayoutWeightElement(AbstractC9316yf3.e(1.0f, Float.MAX_VALUE), true);
                    InterfaceC2611Zc1 interfaceC2611Zc1E = AbstractC1837Rr.e(C8289uq0.O, false);
                    int i2 = c7639sQ14.P;
                    AB1 ab1N2 = c7639sQ14.n();
                    InterfaceC3170bi1 interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ14, layoutWeightElement);
                    if (!z) {
                        AbstractC2904ai3.m();
                        throw null;
                    }
                    c7639sQ14.f0();
                    if (c7639sQ14.O) {
                        c7639sQ14.m(c4643hD0);
                    } else {
                        c7639sQ14.o0();
                    }
                    Ve3.g(c7639sQ14, mp, interfaceC2611Zc1E);
                    Ve3.g(c7639sQ14, mp2, ab1N2);
                    if (c7639sQ14.O || !AbstractC2894ag3.b(c7639sQ14.Q(), Integer.valueOf(i2))) {
                        AbstractC6494o8.n(i2, c7639sQ14, i2, mp3);
                    }
                    Ve3.g(c7639sQ14, mp4, interfaceC3170bi1C2);
                    AbstractC5693l82.f(0, c7639sQ14, AbstractC5952m63.i(R.string.settings_core_search_recent, c7639sQ14));
                    c7639sQ14.r(true);
                    AbstractC6905pf3.c(this.Q, null, false, null, null, null, null, null, null, AbstractC7100qP.g, c7639sQ14, 805306368, 510);
                    c7639sQ14.r(true);
                }
                return UG2.a;
            case TYPE_ENUM_VALUE:
                C7639sQ c7639sQ15 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ15.F()) {
                    c7639sQ15.V();
                } else {
                    String strI5 = AbstractC5952m63.i(R.string.settings_core_maya_secret_body, c7639sQ15);
                    ZA2 za2B6 = C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f);
                    C4506gi.a.a();
                    DA2.b(strI5, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B6, c7639sQ15, 0, 0, 65530);
                    C2527Yh1 c2527Yh6 = C2527Yh1.b;
                    AbstractC4857i13.a(c7639sQ15, d.f(c2527Yh6, 10));
                    IH.g(this.Q, d.d(c2527Yh6, 1.0f), false, null, null, null, null, null, null, AbstractC7635sP.i, c7639sQ15, 805306416, 508);
                }
                return UG2.a;
            case TYPE_SFIXED32_VALUE:
                C7639sQ c7639sQ16 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ16.F()) {
                    c7639sQ16.V();
                } else {
                    AbstractC9647zu2.c(AbstractC5952m63.i(R.string.system_tapsend_close, c7639sQ16), this.Q, c7639sQ16, 0);
                }
                return UG2.a;
            case 16:
                C7639sQ c7639sQ17 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ17.F()) {
                    c7639sQ17.V();
                } else {
                    AbstractC9647zu2.d(AbstractC5952m63.i(R.string.system_tapsend_cancel, c7639sQ17), this.Q, c7639sQ17, 0);
                }
                return UG2.a;
            case TYPE_SINT32_VALUE:
                C7639sQ c7639sQ18 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ18.F()) {
                    c7639sQ18.V();
                } else {
                    AbstractC9647zu2.d(AbstractC5952m63.i(R.string.system_tapsend_cancel, c7639sQ18), this.Q, c7639sQ18, 0);
                }
                return UG2.a;
            case TYPE_SINT64_VALUE:
                C7639sQ c7639sQ19 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ19.F()) {
                    c7639sQ19.V();
                } else {
                    AbstractC9647zu2.c(AbstractC5952m63.i(R.string.system_tapsend_close, c7639sQ19), this.Q, c7639sQ19, 0);
                }
                return UG2.a;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                C7639sQ c7639sQ20 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ20.F()) {
                    c7639sQ20.V();
                } else {
                    AbstractC9647zu2.c(AbstractC5952m63.i(R.string.system_tapsend_close, c7639sQ20), this.Q, c7639sQ20, 0);
                }
                return UG2.a;
            case 20:
                C7639sQ c7639sQ21 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ21.F()) {
                    c7639sQ21.V();
                } else {
                    AbstractC9647zu2.d(AbstractC5952m63.i(R.string.system_tapsend_cancel, c7639sQ21), this.Q, c7639sQ21, 0);
                }
                return UG2.a;
            case 21:
                C7639sQ c7639sQ22 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ22.F()) {
                    c7639sQ22.V();
                } else {
                    AbstractC9647zu2.d(AbstractC5952m63.i(R.string.system_tapsend_cancel, c7639sQ22), this.Q, c7639sQ22, 0);
                }
                return UG2.a;
            case 22:
                C7639sQ c7639sQ23 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ23.F()) {
                    c7639sQ23.V();
                } else {
                    AbstractC9647zu2.d(AbstractC5952m63.i(R.string.system_tapsend_cancel, c7639sQ23), this.Q, c7639sQ23, 0);
                }
                return UG2.a;
            case 23:
                C7639sQ c7639sQ24 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ24.F()) {
                    c7639sQ24.V();
                } else {
                    AbstractC9647zu2.d(AbstractC5952m63.i(R.string.system_tapsend_cancel, c7639sQ24), this.Q, c7639sQ24, 0);
                }
                return UG2.a;
            default:
                C7639sQ c7639sQ25 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ25.F()) {
                    c7639sQ25.V();
                } else {
                    AbstractC9647zu2.d(AbstractC5952m63.i(R.string.system_tapsend_cancel, c7639sQ25), this.Q, c7639sQ25, 0);
                }
                return UG2.a;
        }
    }
}
