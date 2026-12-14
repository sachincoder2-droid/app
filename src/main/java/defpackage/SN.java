package defpackage;

import androidx.compose.foundation.layout.a;
import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class SN extends HH0 implements InterfaceC0659Gi0 {
    public static final SN Q = new SN(3, 0);
    public static final SN R = new SN(3, 1);
    public static final SN S = new SN(3, 2);
    public static final SN T = new SN(3, 3);
    public static final SN U = new SN(3, 4);
    public static final SN V = new SN(3, 5);
    public static final SN W = new SN(3, 6);
    public static final SN X = new SN(3, 7);
    public static final SN Y = new SN(3, 8);
    public static final SN Z = new SN(3, 9);
    public static final SN a0 = new SN(3, 10);
    public static final SN b0 = new SN(3, 11);
    public static final SN c0 = new SN(3, 12);
    public static final SN d0 = new SN(3, 13);
    public static final SN e0 = new SN(3, 14);
    public static final SN f0 = new SN(3, 15);
    public static final SN g0 = new SN(3, 16);
    public static final SN h0 = new SN(3, 17);
    public static final SN i0 = new SN(3, 18);
    public static final SN j0 = new SN(3, 19);
    public static final SN k0 = new SN(3, 20);
    public static final SN l0 = new SN(3, 21);
    public static final SN m0 = new SN(3, 22);
    public static final SN n0 = new SN(3, 23);
    public static final SN o0 = new SN(3, 24);
    public static final SN p0 = new SN(3, 25);
    public static final SN q0 = new SN(3, 26);
    public static final SN r0 = new SN(3, 27);
    public static final SN s0 = new SN(3, 28);
    public static final SN t0 = new SN(3, 29);
    public final /* synthetic */ int P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ SN(int i, int i2) {
        super(i);
        this.P = i2;
    }

    @Override // defpackage.InterfaceC0659Gi0
    public final Object i(Object obj, Object obj2, Object obj3) {
        switch (this.P) {
            case 0:
                C7639sQ c7639sQ = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ.F()) {
                    c7639sQ.V();
                } else {
                    DA2.b(AbstractC5952m63.i(R.string.settings_safety_applock_next, c7639sQ), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ, 0, 0, 131070);
                }
                return UG2.a;
            case 1:
                C7639sQ c7639sQ2 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ2.F()) {
                    c7639sQ2.V();
                } else {
                    String strI = AbstractC5952m63.i(R.string.shell_assistant_nudge_skip, c7639sQ2);
                    ZA2 za2B0 = C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f);
                    C4506gi.a.a();
                    DA2.b(strI, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B0, c7639sQ2, 0, 0, 65530);
                }
                return UG2.a;
            case 2:
                C7639sQ c7639sQ3 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ3.F()) {
                    c7639sQ3.V();
                } else {
                    DA2.b(AbstractC5952m63.i(R.string.settings_safety_autoreply_turn_on, c7639sQ3), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ3, 0, 0, 131070);
                }
                return UG2.a;
            case 3:
                C7639sQ c7639sQ4 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ4.F()) {
                    c7639sQ4.V();
                } else {
                    DA2.b(AbstractC5952m63.i(R.string.settings_safety_common_cancel, c7639sQ4), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ4, 0, 0, 131070);
                }
                return UG2.a;
            case 4:
                C7639sQ c7639sQ5 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ5.F()) {
                    c7639sQ5.V();
                } else {
                    String strI2 = AbstractC5952m63.i(R.string.settings_voice_awareness_dump, c7639sQ5);
                    C4506gi.a.a();
                    DA2.b(strI2, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f), c7639sQ5, 0, 0, 65530);
                }
                return UG2.a;
            case 5:
                C7639sQ c7639sQ6 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ6.F()) {
                    c7639sQ6.V();
                } else {
                    String strI3 = AbstractC5952m63.i(R.string.settings_safety_backup_share, c7639sQ6);
                    C4506gi.a.a();
                    DA2.b(strI3, null, C4506gi.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ6, 0, 0, 131066);
                }
                return UG2.a;
            case 6:
                C7639sQ c7639sQ7 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ7.F()) {
                    c7639sQ7.V();
                } else {
                    Iterator it = AbstractC6820pM.i(AbstractC5952m63.i(R.string.settings_core_battery_line_guardian, c7639sQ7), AbstractC5952m63.i(R.string.settings_core_battery_line_screen, c7639sQ7), AbstractC5952m63.i(R.string.settings_core_battery_line_orb, c7639sQ7), AbstractC5952m63.i(R.string.settings_core_battery_line_wake, c7639sQ7)).iterator();
                    while (it.hasNext()) {
                        String strH = AbstractC1329Mu.h("•  ", (String) it.next());
                        ZA2 za2B1 = C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f);
                        C4506gi.a.a();
                        DA2.b(strH, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B1, c7639sQ7, 0, 0, 65530);
                        AbstractC4857i13.a(c7639sQ7, d.f(C2527Yh1.b, 6));
                    }
                }
                return UG2.a;
            case 7:
                C7639sQ c7639sQ8 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ8.F()) {
                    c7639sQ8.V();
                } else {
                    String strI4 = AbstractC5952m63.i(R.string.toolsui_home_open_settings, c7639sQ8);
                    C4506gi.a.a();
                    DA2.b(strI4, null, C4506gi.c().k, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ8, 0, 0, 131066);
                }
                return UG2.a;
            case 8:
                C7639sQ c7639sQ9 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ9.F()) {
                    c7639sQ9.V();
                } else {
                    String strI5 = AbstractC5952m63.i(R.string.toolsui_home_allow, c7639sQ9);
                    C4506gi.a.a();
                    DA2.b(strI5, null, C4506gi.c().k, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ9, 0, 0, 131066);
                }
                return UG2.a;
            case 9:
                C7639sQ c7639sQ10 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ10.F()) {
                    c7639sQ10.V();
                } else {
                    String strI6 = AbstractC5952m63.i(R.string.toolsui_home_turn_on, c7639sQ10);
                    C4506gi.a.a();
                    DA2.b(strI6, null, C4506gi.c().k, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ10, 0, 0, 131066);
                }
                return UG2.a;
            case 10:
                C7639sQ c7639sQ11 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ11.F()) {
                    c7639sQ11.V();
                } else {
                    String strI7 = AbstractC5952m63.i(R.string.toolsui_home_search_again, c7639sQ11);
                    C4506gi.a.a();
                    DA2.b(strI7, null, C4506gi.c().k, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ11, 0, 0, 131066);
                }
                return UG2.a;
            case 11:
                C7639sQ c7639sQ12 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ12.F()) {
                    c7639sQ12.V();
                } else {
                    String strI8 = AbstractC5952m63.i(R.string.toolsui_common_back, c7639sQ12);
                    C4506gi.a.a();
                    DA2.b(strI8, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ12, 0, 0, 131066);
                }
                return UG2.a;
            case 12:
                C7639sQ c7639sQ13 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ13.F()) {
                    c7639sQ13.V();
                } else {
                    String strI9 = AbstractC5952m63.i(R.string.toolsui_common_close, c7639sQ13);
                    C4506gi.a.a();
                    DA2.b(strI9, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ13, 0, 0, 131066);
                }
                return UG2.a;
            case TYPE_UINT32_VALUE:
                C7639sQ c7639sQ14 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ14.F()) {
                    c7639sQ14.V();
                } else {
                    String strI10 = AbstractC5952m63.i(R.string.toolsui_common_ok, c7639sQ14);
                    C4506gi.a.a();
                    DA2.b(strI10, null, C4506gi.c().k, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ14, 0, 0, 131066);
                }
                return UG2.a;
            case TYPE_ENUM_VALUE:
                C7639sQ c7639sQ15 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ15.F()) {
                    c7639sQ15.V();
                } else {
                    String strI11 = AbstractC5952m63.i(R.string.toolsui_common_save, c7639sQ15);
                    C4506gi.a.a();
                    DA2.b(strI11, null, C4506gi.c().k, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ15, 0, 0, 131066);
                }
                return UG2.a;
            case TYPE_SFIXED32_VALUE:
                C7639sQ c7639sQ16 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ16.F()) {
                    c7639sQ16.V();
                } else {
                    String strI12 = AbstractC5952m63.i(R.string.toolsui_common_cancel, c7639sQ16);
                    C4506gi.a.a();
                    DA2.b(strI12, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ16, 0, 0, 131066);
                }
                return UG2.a;
            case 16:
                C7639sQ c7639sQ17 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ17.F()) {
                    c7639sQ17.V();
                } else {
                    String strI13 = AbstractC5952m63.i(R.string.toolsui_home_set_pw, c7639sQ17);
                    C4506gi.a.a();
                    DA2.b(strI13, null, C4506gi.c().k, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ17, 0, 0, 131066);
                }
                return UG2.a;
            case TYPE_SINT32_VALUE:
                C7639sQ c7639sQ18 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ18.F()) {
                    c7639sQ18.V();
                } else {
                    String strI14 = AbstractC5952m63.i(R.string.toolsui_home_send_id, c7639sQ18);
                    C4506gi.a.a();
                    DA2.b(strI14, null, C4506gi.c().k, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ18, 0, 0, 131066);
                }
                return UG2.a;
            case TYPE_SINT64_VALUE:
                C7639sQ c7639sQ19 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ19.F()) {
                    c7639sQ19.V();
                } else {
                    String strI15 = AbstractC5952m63.i(R.string.toolsui_common_close, c7639sQ19);
                    C4506gi.a.a();
                    DA2.b(strI15, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ19, 0, 0, 131066);
                }
                return UG2.a;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                C7639sQ c7639sQ20 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ20.F()) {
                    c7639sQ20.V();
                } else {
                    String strI16 = AbstractC5952m63.i(R.string.toolsui_home_copy_id, c7639sQ20);
                    C4506gi.a.a();
                    DA2.b(strI16, null, C4506gi.c().l, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ20, 0, 0, 131066);
                }
                return UG2.a;
            case 20:
                C7639sQ c7639sQ21 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ21.F()) {
                    c7639sQ21.V();
                } else {
                    String strI17 = AbstractC5952m63.i(R.string.toolsui_common_cancel, c7639sQ21);
                    C4506gi.a.a();
                    DA2.b(strI17, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ21, 0, 0, 131066);
                }
                return UG2.a;
            case 21:
                C7639sQ c7639sQ22 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ22.F()) {
                    c7639sQ22.V();
                } else {
                    String strI18 = AbstractC5952m63.i(R.string.toolsui_common_add, c7639sQ22);
                    C4506gi.a.a();
                    DA2.b(strI18, null, C4506gi.c().k, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ22, 0, 0, 131066);
                }
                return UG2.a;
            case 22:
                C7639sQ c7639sQ23 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ23.F()) {
                    c7639sQ23.V();
                } else {
                    String strI19 = AbstractC5952m63.i(R.string.toolsui_common_cancel, c7639sQ23);
                    C4506gi.a.a();
                    DA2.b(strI19, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ23, 0, 0, 131066);
                }
                return UG2.a;
            case 23:
                C7639sQ c7639sQ24 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ24.F()) {
                    c7639sQ24.V();
                } else {
                    DA2.b(AbstractC5952m63.i(R.string.toolsui_browser_edit_cancel, c7639sQ24), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ24, 0, 0, 131070);
                }
                return UG2.a;
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                C7639sQ c7639sQ25 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ25.F()) {
                    c7639sQ25.V();
                } else {
                    String strI20 = AbstractC5952m63.i(R.string.toolsui_browser_yes_clear, c7639sQ25);
                    C4506gi.a.a();
                    DA2.b(strI20, null, C4506gi.c().o, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ25, 0, 0, 131066);
                }
                return UG2.a;
            case 25:
                C7639sQ c7639sQ26 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ26.F()) {
                    c7639sQ26.V();
                } else {
                    DA2.b(AbstractC5952m63.i(R.string.toolsui_browser_edit_cancel, c7639sQ26), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ26, 0, 0, 131070);
                }
                return UG2.a;
            case 26:
                C7639sQ c7639sQ27 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ27.F()) {
                    c7639sQ27.V();
                }
                return UG2.a;
            case 27:
                C7639sQ c7639sQ28 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ28.F()) {
                    c7639sQ28.V();
                } else {
                    C2527Yh1 c2527Yh1 = C2527Yh1.b;
                    InterfaceC3170bi1 interfaceC3170bi1Q = a.q(d.d(c2527Yh1, 1.0f), 0.0f, 40, 0.0f, 0.0f, 13);
                    InterfaceC2611Zc1 interfaceC2611Zc1E = AbstractC1837Rr.e(C8289uq0.S, false);
                    int i = c7639sQ28.P;
                    AB1 ab1N = c7639sQ28.n();
                    InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ28, interfaceC3170bi1Q);
                    InterfaceC5228jQ.g.getClass();
                    C4643hD0 c4643hD0 = C4962iQ.b;
                    boolean z = c7639sQ28.a instanceof InterfaceC5041ii;
                    if (!z) {
                        AbstractC2904ai3.m();
                        throw null;
                    }
                    c7639sQ28.f0();
                    if (c7639sQ28.O) {
                        c7639sQ28.m(c4643hD0);
                    } else {
                        c7639sQ28.o0();
                    }
                    MP mp = C4962iQ.f;
                    Ve3.g(c7639sQ28, mp, interfaceC2611Zc1E);
                    MP mp2 = C4962iQ.e;
                    Ve3.g(c7639sQ28, mp2, ab1N);
                    MP mp3 = C4962iQ.g;
                    if (c7639sQ28.O || !AbstractC2894ag3.b(c7639sQ28.Q(), Integer.valueOf(i))) {
                        AbstractC6494o8.n(i, c7639sQ28, i, mp3);
                    }
                    MP mp4 = C4962iQ.d;
                    Ve3.g(c7639sQ28, mp4, interfaceC3170bi1C);
                    MM mmA = KM.a(AbstractC8255ui.c, C8289uq0.b0, c7639sQ28, 48);
                    int i2 = c7639sQ28.P;
                    AB1 ab1N2 = c7639sQ28.n();
                    InterfaceC3170bi1 interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ28, c2527Yh1);
                    if (!z) {
                        AbstractC2904ai3.m();
                        throw null;
                    }
                    c7639sQ28.f0();
                    if (c7639sQ28.O) {
                        c7639sQ28.m(c4643hD0);
                    } else {
                        c7639sQ28.o0();
                    }
                    Ve3.g(c7639sQ28, mp, mmA);
                    Ve3.g(c7639sQ28, mp2, ab1N2);
                    if (c7639sQ28.O || !AbstractC2894ag3.b(c7639sQ28.Q(), Integer.valueOf(i2))) {
                        AbstractC6494o8.n(i2, c7639sQ28, i2, mp3);
                    }
                    Ve3.g(c7639sQ28, mp4, interfaceC3170bi1C2);
                    C6986pz0 c6986pz0M = AbstractC6726p03.m();
                    C4506gi c4506gi = C4506gi.a;
                    c4506gi.a();
                    AbstractC3760dw0.a(c6986pz0M, null, d.l(c2527Yh1, 28), C4506gi.c().r, c7639sQ28, 432, 0);
                    String strH2 = AbstractC7896tN0.h(c2527Yh1, AbstractC7156qc1.c, c7639sQ28, R.string.shell_chat_empty, c7639sQ28);
                    ZA2 za2B2 = C6536oI.b0(14.0f, 20.0f, C1794Rg0.S, 0.0f);
                    c4506gi.a();
                    DA2.b(strH2, null, C4506gi.c().q, 0L, null, null, null, 0L, null, new C9131xz2(3), 0L, 0, false, 0, 0, null, za2B2, c7639sQ28, 0, 0, 65018);
                    c7639sQ28.r(true);
                    c7639sQ28.r(true);
                }
                return UG2.a;
            case 28:
                C7639sQ c7639sQ29 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ29.F()) {
                    c7639sQ29.V();
                } else {
                    String strI21 = AbstractC5952m63.i(R.string.shell_chat_clear_confirm, c7639sQ29);
                    C4506gi.a.a();
                    DA2.b(strI21, null, C4506gi.c().o, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ29, 0, 0, 131066);
                }
                return UG2.a;
            default:
                C7639sQ c7639sQ30 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ30.F()) {
                    c7639sQ30.V();
                } else {
                    DA2.b(AbstractC5952m63.i(R.string.shell_common_cancel, c7639sQ30), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ30, 0, 0, 131070);
                }
                return UG2.a;
        }
    }
}
