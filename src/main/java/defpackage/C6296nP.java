package defpackage;

import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;

/* JADX INFO: renamed from: nP, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6296nP extends HH0 implements InterfaceC0659Gi0 {
    public static final C6296nP Q = new C6296nP(3, 0);
    public static final C6296nP R = new C6296nP(3, 1);
    public static final C6296nP S = new C6296nP(3, 2);
    public static final C6296nP T = new C6296nP(3, 3);
    public static final C6296nP U = new C6296nP(3, 4);
    public static final C6296nP V = new C6296nP(3, 5);
    public static final C6296nP W = new C6296nP(3, 6);
    public static final C6296nP X = new C6296nP(3, 7);
    public static final C6296nP Y = new C6296nP(3, 8);
    public static final C6296nP Z = new C6296nP(3, 9);
    public static final C6296nP a0 = new C6296nP(3, 10);
    public static final C6296nP b0 = new C6296nP(3, 11);
    public static final C6296nP c0 = new C6296nP(3, 12);
    public static final C6296nP d0 = new C6296nP(3, 13);
    public static final C6296nP e0 = new C6296nP(3, 14);
    public static final C6296nP f0 = new C6296nP(3, 15);
    public static final C6296nP g0 = new C6296nP(3, 16);
    public static final C6296nP h0 = new C6296nP(3, 17);
    public static final C6296nP i0 = new C6296nP(3, 18);
    public static final C6296nP j0 = new C6296nP(3, 19);
    public static final C6296nP k0 = new C6296nP(3, 20);
    public static final C6296nP l0 = new C6296nP(3, 21);
    public static final C6296nP m0 = new C6296nP(3, 22);
    public static final C6296nP n0 = new C6296nP(3, 23);
    public static final C6296nP o0 = new C6296nP(3, 24);
    public static final C6296nP p0 = new C6296nP(3, 25);
    public static final C6296nP q0 = new C6296nP(3, 26);
    public static final C6296nP r0 = new C6296nP(3, 27);
    public static final C6296nP s0 = new C6296nP(3, 28);
    public static final C6296nP t0 = new C6296nP(3, 29);
    public final /* synthetic */ int P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C6296nP(int i, int i2) {
        super(i);
        this.P = i2;
    }

    @Override // defpackage.InterfaceC0659Gi0
    public final Object i(Object obj, Object obj2, Object obj3) {
        long jA;
        long jA2;
        switch (this.P) {
            case 0:
                C7639sQ c7639sQ = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ.F()) {
                    c7639sQ.V();
                } else {
                    AbstractC2904ai3.a(AbstractC5952m63.i(R.string.settings_core_secret_levels_body, c7639sQ), null, null, c7639sQ, 0, 6);
                    AbstractC2904ai3.a(AbstractC7896tN0.h(C2527Yh1.b, 10, c7639sQ, R.string.settings_core_secret_minors, c7639sQ), null, EnumC4567gx.P, c7639sQ, 384, 2);
                }
                break;
            case 1:
                C7639sQ c7639sQ2 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ2.F()) {
                    c7639sQ2.V();
                } else {
                    DA2.b(AbstractC5952m63.i(R.string.toolsui_selfie_click_now, c7639sQ2), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ2, 0, 0, 131070);
                }
                break;
            case 2:
                C7639sQ c7639sQ3 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ3.F()) {
                    c7639sQ3.V();
                } else {
                    String strI = AbstractC5952m63.i(R.string.toolsui_common_cancel, c7639sQ3);
                    C4506gi.a.a();
                    DA2.b(strI, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ3, 0, 0, 131066);
                }
                break;
            case 3:
                C7639sQ c7639sQ4 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ4.F()) {
                    c7639sQ4.V();
                } else {
                    String strI2 = AbstractC5952m63.i(R.string.settings_safety_common_retry, c7639sQ4);
                    C4506gi.a.a();
                    DA2.b(strI2, null, C4506gi.c().k, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ4, 0, 0, 131066);
                }
                break;
            case 4:
                C7639sQ c7639sQ5 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ5.F()) {
                    c7639sQ5.V();
                } else {
                    String strI3 = AbstractC5952m63.i(R.string.toolsui_common_cancel, c7639sQ5);
                    C4506gi.a.a();
                    DA2.b(strI3, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ5, 0, 0, 131066);
                }
                break;
            case 5:
                C7639sQ c7639sQ6 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ6.F()) {
                    c7639sQ6.V();
                } else {
                    DA2.b(AbstractC5952m63.i(R.string.toolsui_common_close, c7639sQ6), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ6, 0, 0, 131070);
                }
                break;
            case 6:
                C7639sQ c7639sQ7 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ7.F()) {
                    c7639sQ7.V();
                } else {
                    DA2.b(AbstractC5952m63.i(R.string.toolsui_selfie_done, c7639sQ7), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ7, 0, 0, 131070);
                }
                break;
            case 7:
                C7639sQ c7639sQ8 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ8.F()) {
                    c7639sQ8.V();
                } else {
                    DA2.b(AbstractC5952m63.i(R.string.toolsui_selfie_retry, c7639sQ8), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ8, 0, 0, 131070);
                }
                break;
            case 8:
                C7639sQ c7639sQ9 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ9.F()) {
                    c7639sQ9.V();
                } else {
                    DA2.b(AbstractC5952m63.i(R.string.toolsui_common_close, c7639sQ9), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ9, 0, 0, 131070);
                }
                break;
            case 9:
                C7639sQ c7639sQ10 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ10.F()) {
                    c7639sQ10.V();
                } else {
                    DA2.b(AbstractC5952m63.i(R.string.settings_safety_capture_allow_camera, c7639sQ10), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ10, 0, 0, 131070);
                }
                break;
            case 10:
                C7639sQ c7639sQ11 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ11.F()) {
                    c7639sQ11.V();
                } else {
                    String strI4 = AbstractC5952m63.i(R.string.settings_safety_capture_open_phone_settings, c7639sQ11);
                    C4506gi.a.a();
                    DA2.b(strI4, null, C4506gi.c().k, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ11, 0, 0, 131066);
                }
                break;
            case 11:
                C7639sQ c7639sQ12 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ12.F()) {
                    c7639sQ12.V();
                } else {
                    String strI5 = AbstractC5952m63.i(R.string.toolsui_common_cancel, c7639sQ12);
                    C4506gi.a.a();
                    DA2.b(strI5, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ12, 0, 0, 131066);
                }
                break;
            case 12:
                C7639sQ c7639sQ13 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ13.F()) {
                    c7639sQ13.V();
                } else {
                    String strI6 = AbstractC5952m63.i(R.string.settings_safety_common_retry, c7639sQ13);
                    C4506gi.a.a();
                    DA2.b(strI6, null, C4506gi.c().k, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ13, 0, 0, 131066);
                }
                break;
            case TYPE_UINT32_VALUE:
                C7639sQ c7639sQ14 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ14.F()) {
                    c7639sQ14.V();
                } else {
                    DA2.b(AbstractC5952m63.i(R.string.settings_core_search_retry, c7639sQ14), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ14, 0, 0, 131070);
                }
                break;
            case TYPE_ENUM_VALUE:
                C7639sQ c7639sQ15 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ15.F()) {
                    c7639sQ15.V();
                } else {
                    String strI7 = AbstractC5952m63.i(R.string.settings_core_search_ask_footer, c7639sQ15);
                    ZA2 za2G = AbstractC6647oh3.g() ? C8289uq0.G(13.0f, C1794Rg0.V, 0.0f) : C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f);
                    if (AbstractC6647oh3.g()) {
                        jA = AbstractC8407vH.a();
                    } else {
                        C4506gi.a.a();
                        jA = C4506gi.c().k;
                    }
                    DA2.b(strI7, null, jA, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2G, c7639sQ15, 0, 0, 65530);
                }
                break;
            case TYPE_SFIXED32_VALUE:
                C7639sQ c7639sQ16 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ16.F()) {
                    c7639sQ16.V();
                } else {
                    String strI8 = AbstractC5952m63.i(R.string.settings_core_search_clear_recent, c7639sQ16);
                    if (AbstractC6647oh3.g()) {
                        jA2 = AbstractC8407vH.a();
                    } else {
                        C4506gi.a.a();
                        jA2 = C4506gi.c().k;
                    }
                    DA2.b(strI8, null, jA2, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ16, 0, 0, 131066);
                }
                break;
            case 16:
                C7639sQ c7639sQ17 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ17.F()) {
                    c7639sQ17.V();
                } else {
                    C6986pz0 c6986pz0W = AbstractC6726p03.W();
                    C2527Yh1 c2527Yh1 = C2527Yh1.b;
                    AbstractC3760dw0.a(c6986pz0W, null, d.l(c2527Yh1, 18), 0L, c7639sQ17, 432, 8);
                    DA2.b(NK.f(c2527Yh1, 8, c7639sQ17, R.string.settings_core_search_ask_maya, c7639sQ17), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ17, 0, 0, 131070);
                }
                break;
            case TYPE_SINT32_VALUE:
                C7639sQ c7639sQ18 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ18.F()) {
                    c7639sQ18.V();
                } else {
                    String strI9 = AbstractC5952m63.i(R.string.settings_core_personal_key_get, c7639sQ18);
                    C4506gi.a.a();
                    DA2.b(strI9, null, C4506gi.c().l, 0L, null, C1794Rg0.T, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ18, 196608, 0, 131034);
                }
                break;
            case TYPE_SINT64_VALUE:
                C7639sQ c7639sQ19 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ19.F()) {
                    c7639sQ19.V();
                } else {
                    String strI10 = AbstractC5952m63.i(R.string.settings_core_personal_key_guide, c7639sQ19);
                    C4506gi.a.a();
                    DA2.b(strI10, null, C4506gi.c().l, 0L, null, C1794Rg0.T, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ19, 196608, 0, 131034);
                }
                break;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                C7639sQ c7639sQ20 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ20.F()) {
                    c7639sQ20.V();
                } else {
                    DA2.b(AbstractC5952m63.i(R.string.settings_core_maya_secret_open, c7639sQ20), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ20, 0, 0, 131070);
                }
                break;
            case 20:
                C7639sQ c7639sQ21 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ21.F()) {
                    c7639sQ21.V();
                } else {
                    DA2.b(AbstractC5952m63.i(R.string.toolsui_common_open, c7639sQ21), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ21, 0, 0, 131070);
                }
                break;
            case 21:
                C7639sQ c7639sQ22 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ22.F()) {
                    c7639sQ22.V();
                } else {
                    DA2.b(AbstractC5952m63.i(R.string.toolsui_sites_publish, c7639sQ22), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ22, 0, 0, 131070);
                }
                break;
            case 22:
                C7639sQ c7639sQ23 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ23.F()) {
                    c7639sQ23.V();
                } else {
                    DA2.b(AbstractC5952m63.i(R.string.toolsui_common_cancel, c7639sQ23), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ23, 0, 0, 131070);
                }
                break;
            case 23:
                C7639sQ c7639sQ24 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ24.F()) {
                    c7639sQ24.V();
                } else {
                    DA2.b(AbstractC5952m63.i(R.string.toolsui_common_cancel, c7639sQ24), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ24, 0, 0, 131070);
                }
                break;
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                C7639sQ c7639sQ25 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ25.F()) {
                    c7639sQ25.V();
                } else {
                    DA2.b(AbstractC5952m63.i(R.string.toolsui_sites_add_time, c7639sQ25), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ25, 0, 0, 131070);
                }
                break;
            case 25:
                C7639sQ c7639sQ26 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ26.F()) {
                    c7639sQ26.V();
                } else {
                    DA2.b(AbstractC5952m63.i(R.string.toolsui_common_open, c7639sQ26), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ26, 0, 0, 131070);
                }
                break;
            case 26:
                C7639sQ c7639sQ27 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ27.F()) {
                    c7639sQ27.V();
                } else {
                    DA2.b(AbstractC5952m63.i(R.string.toolsui_sites_entries_btn, c7639sQ27), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ27, 0, 0, 131070);
                }
                break;
            case 27:
                C7639sQ c7639sQ28 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ28.F()) {
                    c7639sQ28.V();
                } else {
                    DA2.b(AbstractC5952m63.i(R.string.toolsui_sites_copy_link, c7639sQ28), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ28, 0, 0, 131070);
                }
                break;
            case 28:
                C7639sQ c7639sQ29 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ29.F()) {
                    c7639sQ29.V();
                } else {
                    DA2.b(AbstractC5952m63.i(R.string.toolsui_common_close, c7639sQ29), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ29, 0, 0, 131070);
                }
                break;
            default:
                C7639sQ c7639sQ30 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ30.F()) {
                    c7639sQ30.V();
                } else {
                    DA2.b(AbstractC5952m63.i(R.string.toolsui_common_back, c7639sQ30), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ30, 0, 0, 131070);
                }
                break;
        }
        return UG2.a;
    }
}
