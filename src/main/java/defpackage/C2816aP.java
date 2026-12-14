package defpackage;

import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;

/* JADX INFO: renamed from: aP, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2816aP extends HH0 implements InterfaceC0659Gi0 {
    public static final C2816aP Q = new C2816aP(3, 0);
    public static final C2816aP R = new C2816aP(3, 1);
    public static final C2816aP S = new C2816aP(3, 2);
    public static final C2816aP T = new C2816aP(3, 3);
    public static final C2816aP U = new C2816aP(3, 4);
    public static final C2816aP V = new C2816aP(3, 5);
    public static final C2816aP W = new C2816aP(3, 6);
    public static final C2816aP X = new C2816aP(3, 7);
    public static final C2816aP Y = new C2816aP(3, 8);
    public static final C2816aP Z = new C2816aP(3, 9);
    public static final C2816aP a0 = new C2816aP(3, 10);
    public static final C2816aP b0 = new C2816aP(3, 11);
    public static final C2816aP c0 = new C2816aP(3, 12);
    public static final C2816aP d0 = new C2816aP(3, 13);
    public static final C2816aP e0 = new C2816aP(3, 14);
    public static final C2816aP f0 = new C2816aP(3, 15);
    public static final C2816aP g0 = new C2816aP(3, 16);
    public static final C2816aP h0 = new C2816aP(3, 17);
    public static final C2816aP i0 = new C2816aP(3, 18);
    public static final C2816aP j0 = new C2816aP(3, 19);
    public static final C2816aP k0 = new C2816aP(3, 20);
    public static final C2816aP l0 = new C2816aP(3, 21);
    public static final C2816aP m0 = new C2816aP(3, 22);
    public static final C2816aP n0 = new C2816aP(3, 23);
    public static final C2816aP o0 = new C2816aP(3, 24);
    public static final C2816aP p0 = new C2816aP(3, 25);
    public static final C2816aP q0 = new C2816aP(3, 26);
    public static final C2816aP r0 = new C2816aP(3, 27);
    public static final C2816aP s0 = new C2816aP(3, 28);
    public static final C2816aP t0 = new C2816aP(3, 29);
    public final /* synthetic */ int P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C2816aP(int i, int i2) {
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
                    ZA2 za2L = C6536oI.L();
                    C4506gi.a.a();
                    DA2.b("+", null, C4506gi.c().k, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2L, c7639sQ, 6, 0, 65530);
                }
                break;
            case 1:
                C7639sQ c7639sQ2 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ2.F()) {
                    c7639sQ2.V();
                } else {
                    DA2.b(AbstractC5952m63.i(R.string.toolsui_common_save, c7639sQ2), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ2, 0, 0, 131070);
                }
                break;
            case 2:
                C7639sQ c7639sQ3 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ3.F()) {
                    c7639sQ3.V();
                } else {
                    DA2.b(AbstractC5952m63.i(R.string.toolsui_common_cancel, c7639sQ3), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ3, 0, 0, 131070);
                }
                break;
            case 3:
                C7639sQ c7639sQ4 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ4.F()) {
                    c7639sQ4.V();
                } else {
                    String strI = AbstractC5952m63.i(R.string.toolsui_pc_forgot_pw, c7639sQ4);
                    C4506gi.a.a();
                    DA2.b(strI, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f), c7639sQ4, 0, 0, 65530);
                }
                break;
            case 4:
                C7639sQ c7639sQ5 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ5.F()) {
                    c7639sQ5.V();
                } else {
                    DA2.b(AbstractC5952m63.i(R.string.toolsui_pc_end_call, c7639sQ5), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ5, 0, 0, 131070);
                }
                break;
            case 5:
                C7639sQ c7639sQ6 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ6.F()) {
                    c7639sQ6.V();
                } else {
                    DA2.b(AbstractC5952m63.i(R.string.toolsui_pc_ask, c7639sQ6), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ6, 0, 0, 131070);
                }
                break;
            case 6:
                C7639sQ c7639sQ7 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ7.F()) {
                    c7639sQ7.V();
                } else {
                    DA2.b(AbstractC5952m63.i(R.string.toolsui_pc_unlink, c7639sQ7), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ7, 0, 0, 131070);
                }
                break;
            case 7:
                C7639sQ c7639sQ8 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ8.F()) {
                    c7639sQ8.V();
                } else {
                    DA2.b(AbstractC5952m63.i(R.string.settings_safety_ffeat_gallery_allow, c7639sQ8), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ8, 0, 0, 131070);
                }
                break;
            case 8:
                C7639sQ c7639sQ9 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ9.F()) {
                    c7639sQ9.V();
                } else {
                    String strI2 = AbstractC5952m63.i(R.string.settings_safety_common_stop, c7639sQ9);
                    C4506gi.a.a();
                    DA2.b(strI2, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ9, 0, 0, 131066);
                }
                break;
            case 9:
                C7639sQ c7639sQ10 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ10.F()) {
                    c7639sQ10.V();
                } else {
                    String strI3 = AbstractC5952m63.i(R.string.settings_safety_common_stop, c7639sQ10);
                    C4506gi.a.a();
                    DA2.b(strI3, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ10, 0, 0, 131066);
                }
                break;
            case 10:
                C7639sQ c7639sQ11 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ11.F()) {
                    c7639sQ11.V();
                } else {
                    String strI4 = AbstractC5952m63.i(R.string.settings_safety_photos_check_now, c7639sQ11);
                    C4506gi.a.a();
                    DA2.b(strI4, null, C4506gi.c().k, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ11, 0, 0, 131066);
                }
                break;
            case 11:
                C7639sQ c7639sQ12 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ12.F()) {
                    c7639sQ12.V();
                } else {
                    DA2.b(AbstractC5952m63.i(R.string.settings_safety_applock_next, c7639sQ12), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ12, 0, 0, 131070);
                }
                break;
            case 12:
                C7639sQ c7639sQ13 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ13.F()) {
                    c7639sQ13.V();
                } else {
                    DA2.b(AbstractC5952m63.i(R.string.settings_safety_applock_next, c7639sQ13), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ13, 0, 0, 131070);
                }
                break;
            case TYPE_UINT32_VALUE:
                C7639sQ c7639sQ14 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ14.F()) {
                    c7639sQ14.V();
                } else {
                    AbstractC7420rb3.g(0, 2, c7639sQ14, null, AbstractC5952m63.i(R.string.toolsui_play_chat_empty, c7639sQ14));
                }
                break;
            case TYPE_ENUM_VALUE:
                C7639sQ c7639sQ15 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ15.F()) {
                    c7639sQ15.V();
                } else {
                    AbstractC7956tb3.h(AbstractC5952m63.i(R.string.toolsui_play_room_none, c7639sQ15), null, false, true, AbstractC0143Bj0.a0, null, c7639sQ15, 27648, 38);
                }
                break;
            case TYPE_SFIXED32_VALUE:
                C7639sQ c7639sQ16 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ16.F()) {
                    c7639sQ16.V();
                } else {
                    String strI5 = AbstractC5952m63.i(R.string.settings_core_privacy_title, c7639sQ16);
                    C4506gi c4506gi = C4506gi.a;
                    c4506gi.a();
                    DA2.b(strI5, null, C4506gi.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.S(), c7639sQ16, 0, 0, 65530);
                    C2527Yh1 c2527Yh1 = C2527Yh1.b;
                    String strH = AbstractC7896tN0.h(c2527Yh1, 4, c7639sQ16, R.string.settings_core_privacy_updated, c7639sQ16);
                    c4506gi.a();
                    DA2.b(strH, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f), c7639sQ16, 0, 0, 65530);
                    Ye3.c(AbstractC7896tN0.h(c2527Yh1, 16, c7639sQ16, R.string.settings_core_privacy_device_title, c7639sQ16), AbstractC5952m63.i(R.string.settings_core_privacy_device_body, c7639sQ16), c7639sQ16, 0);
                    Ye3.c(AbstractC5952m63.i(R.string.settings_core_privacy_key_title, c7639sQ16), AbstractC5952m63.i(R.string.settings_core_privacy_key_body, c7639sQ16), c7639sQ16, 0);
                    Ye3.c(AbstractC5952m63.i(R.string.settings_core_privacy_voice_title, c7639sQ16), AbstractC5952m63.i(R.string.settings_core_privacy_voice_body, c7639sQ16), c7639sQ16, 0);
                    Ye3.c(AbstractC5952m63.i(R.string.settings_core_privacy_notif_title, c7639sQ16), AbstractC5952m63.i(R.string.settings_core_privacy_notif_body, c7639sQ16), c7639sQ16, 0);
                    Ye3.c(AbstractC5952m63.i(R.string.settings_core_privacy_market_title, c7639sQ16), AbstractC5952m63.i(R.string.settings_core_privacy_market_body, c7639sQ16), c7639sQ16, 0);
                    Ye3.c(AbstractC5952m63.i(R.string.settings_core_privacy_analytics_title, c7639sQ16), AbstractC5952m63.i(R.string.settings_core_privacy_analytics_body, c7639sQ16), c7639sQ16, 0);
                    Ye3.c(AbstractC5952m63.i(R.string.settings_core_privacy_control_title, c7639sQ16), AbstractC5952m63.i(R.string.settings_core_privacy_control_body, c7639sQ16), c7639sQ16, 0);
                    String strH2 = AbstractC7896tN0.h(c2527Yh1, 12, c7639sQ16, R.string.settings_core_privacy_questions, c7639sQ16);
                    c4506gi.a();
                    DA2.b(strH2, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f), c7639sQ16, 0, 0, 65530);
                    AbstractC4857i13.a(c7639sQ16, d.f(c2527Yh1, 24));
                }
                break;
            case 16:
                C7639sQ c7639sQ17 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ17.F()) {
                    c7639sQ17.V();
                } else {
                    DA2.b(AbstractC5952m63.i(R.string.toolsui_pc_allow_camera, c7639sQ17), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ17, 0, 0, 131070);
                }
                break;
            case TYPE_SINT32_VALUE:
                C7639sQ c7639sQ18 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ18.F()) {
                    c7639sQ18.V();
                } else {
                    DA2.b(AbstractC5952m63.i(R.string.toolsui_pc_scan_again, c7639sQ18), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ18, 0, 0, 131070);
                }
                break;
            case TYPE_SINT64_VALUE:
                C7639sQ c7639sQ19 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ19.F()) {
                    c7639sQ19.V();
                } else {
                    DA2.b(AbstractC5952m63.i(R.string.toolsui_common_back, c7639sQ19), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ19, 0, 0, 131070);
                }
                break;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                C7639sQ c7639sQ20 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ20.F()) {
                    c7639sQ20.V();
                } else {
                    DA2.b(AbstractC5952m63.i(R.string.settings_safety_applock_rec_finger, c7639sQ20), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ20, 0, 0, 131070);
                }
                break;
            case 20:
                C7639sQ c7639sQ21 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ21.F()) {
                    c7639sQ21.V();
                } else {
                    DA2.b(AbstractC5952m63.i(R.string.settings_safety_applock_rec_check, c7639sQ21), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ21, 0, 0, 131070);
                }
                break;
            case 21:
                C7639sQ c7639sQ22 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ22.F()) {
                    c7639sQ22.V();
                } else {
                    String strI6 = AbstractC5952m63.i(R.string.settings_safety_applock_back, c7639sQ22);
                    C4506gi.a.a();
                    DA2.b(strI6, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ22, 0, 0, 131066);
                }
                break;
            case 22:
                C7639sQ c7639sQ23 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ23.F()) {
                    c7639sQ23.V();
                } else {
                    DA2.b(AbstractC5952m63.i(R.string.settings_safety_applock_rec_licence, c7639sQ23), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ23, 0, 0, 131070);
                }
                break;
            case 23:
                C7639sQ c7639sQ24 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ24.F()) {
                    c7639sQ24.V();
                } else {
                    DA2.b(AbstractC5952m63.i(R.string.settings_safety_applock_rec_account, c7639sQ24), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ24, 0, 0, 131070);
                }
                break;
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                C7639sQ c7639sQ25 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ25.F()) {
                    c7639sQ25.V();
                } else {
                    DA2.b(AbstractC5952m63.i(R.string.settings_safety_applock_rec_check, c7639sQ25), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ25, 0, 0, 131070);
                }
                break;
            case 25:
                C7639sQ c7639sQ26 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ26.F()) {
                    c7639sQ26.V();
                } else {
                    String strI7 = AbstractC5952m63.i(R.string.settings_safety_applock_rec_code_link, c7639sQ26);
                    C4506gi.a.a();
                    DA2.b(strI7, null, C4506gi.c().k, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ26, 0, 0, 131066);
                }
                break;
            case 26:
                C7639sQ c7639sQ27 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ27.F()) {
                    c7639sQ27.V();
                } else {
                    DA2.b(AbstractC5952m63.i(R.string.settings_safety_applock_rec_send_code, c7639sQ27), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ27, 0, 0, 131070);
                }
                break;
            case 27:
                C7639sQ c7639sQ28 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ28.F()) {
                    c7639sQ28.V();
                } else {
                    DA2.b(AbstractC5952m63.i(R.string.system_ring_fsi_button, c7639sQ28), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ28, 0, 0, 131070);
                }
                break;
            case 28:
                C7639sQ c7639sQ29 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ29.F()) {
                    c7639sQ29.V();
                } else {
                    String strI8 = AbstractC5952m63.i(R.string.system_ring_fsi_dismiss, c7639sQ29);
                    C4506gi.a.a();
                    DA2.b(strI8, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ29, 0, 0, 131066);
                }
                break;
            default:
                C7639sQ c7639sQ30 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ30.F()) {
                    c7639sQ30.V();
                } else {
                    DA2.b(AbstractC5952m63.i(R.string.settings_core_secret_withdraw, c7639sQ30), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ30, 0, 0, 131070);
                }
                break;
        }
        return UG2.a;
    }
}
