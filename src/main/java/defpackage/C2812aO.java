package defpackage;

import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;

/* JADX INFO: renamed from: aO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2812aO extends HH0 implements InterfaceC0555Fi0 {
    public static final C2812aO Q = new C2812aO(2, 0);
    public static final C2812aO R = new C2812aO(2, 1);
    public static final C2812aO S = new C2812aO(2, 2);
    public static final C2812aO T = new C2812aO(2, 3);
    public static final C2812aO U = new C2812aO(2, 4);
    public static final C2812aO V = new C2812aO(2, 5);
    public static final C2812aO W = new C2812aO(2, 6);
    public static final C2812aO X = new C2812aO(2, 7);
    public static final C2812aO Y = new C2812aO(2, 8);
    public static final C2812aO Z = new C2812aO(2, 9);
    public static final C2812aO a0 = new C2812aO(2, 10);
    public static final C2812aO b0 = new C2812aO(2, 11);
    public static final C2812aO c0 = new C2812aO(2, 12);
    public static final C2812aO d0 = new C2812aO(2, 13);
    public static final C2812aO e0 = new C2812aO(2, 14);
    public static final C2812aO f0 = new C2812aO(2, 15);
    public static final C2812aO g0 = new C2812aO(2, 16);
    public static final C2812aO h0 = new C2812aO(2, 17);
    public static final C2812aO i0 = new C2812aO(2, 18);
    public static final C2812aO j0 = new C2812aO(2, 19);
    public static final C2812aO k0 = new C2812aO(2, 20);
    public static final C2812aO l0 = new C2812aO(2, 21);
    public static final C2812aO m0 = new C2812aO(2, 22);
    public static final C2812aO n0 = new C2812aO(2, 23);
    public static final C2812aO o0 = new C2812aO(2, 24);
    public static final C2812aO p0 = new C2812aO(2, 25);
    public static final C2812aO q0 = new C2812aO(2, 26);
    public static final C2812aO r0 = new C2812aO(2, 27);
    public static final C2812aO s0 = new C2812aO(2, 28);
    public static final C2812aO t0 = new C2812aO(2, 29);
    public final /* synthetic */ int P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C2812aO(int i, int i2) {
        super(i);
        this.P = i2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        switch (this.P) {
            case 0:
                C7639sQ c7639sQ = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ.F()) {
                    c7639sQ.V();
                } else {
                    DA2.b(AbstractC5952m63.i(R.string.toolsui_home_current_pw, c7639sQ), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ, 0, 0, 131070);
                }
                break;
            case 1:
                C7639sQ c7639sQ2 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ2.F()) {
                    c7639sQ2.V();
                } else {
                    DA2.b(AbstractC5952m63.i(R.string.toolsui_common_new_password, c7639sQ2), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ2, 0, 0, 131070);
                }
                break;
            case 2:
                C7639sQ c7639sQ3 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ3.F()) {
                    c7639sQ3.V();
                } else {
                    DA2.b(AbstractC5952m63.i(R.string.toolsui_home_new_pw_again, c7639sQ3), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ3, 0, 0, 131070);
                }
                break;
            case 3:
                C7639sQ c7639sQ4 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ4.F()) {
                    c7639sQ4.V();
                } else {
                    DA2.b(AbstractC5952m63.i(R.string.toolsui_home_box_pw, c7639sQ4), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ4, 0, 0, 131070);
                }
                break;
            case 4:
                C7639sQ c7639sQ5 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ5.F()) {
                    c7639sQ5.V();
                } else {
                    String strI = AbstractC5952m63.i(R.string.toolsui_home_add_with_id, c7639sQ5);
                    C4506gi.a.a();
                    DA2.b(strI, null, C4506gi.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ5, 0, 0, 131066);
                }
                break;
            case 5:
                C7639sQ c7639sQ6 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ6.F()) {
                    c7639sQ6.V();
                } else {
                    DA2.b(AbstractC5952m63.i(R.string.toolsui_home_box_id, c7639sQ6), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ6, 0, 0, 131070);
                }
                break;
            case 6:
                C7639sQ c7639sQ7 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ7.F()) {
                    c7639sQ7.V();
                } else {
                    C4506gi.a.a();
                    DA2.b("70:4B:CA:6D:B1:5C", null, C8427vM.b(0.5f, C4506gi.c().q), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ7, 6, 0, 131066);
                }
                break;
            case 7:
                C7639sQ c7639sQ8 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ8.F()) {
                    c7639sQ8.V();
                } else {
                    DA2.b(AbstractC5952m63.i(R.string.toolsui_home_box_pw, c7639sQ8), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ8, 0, 0, 131070);
                }
                break;
            case 8:
                C7639sQ c7639sQ9 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ9.F()) {
                    c7639sQ9.V();
                } else {
                    DA2.b(AbstractC5952m63.i(R.string.toolsui_browser_address_hint, c7639sQ9), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ9, 0, 0, 131070);
                }
                break;
            case 9:
                C7639sQ c7639sQ10 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ10.F()) {
                    c7639sQ10.V();
                } else {
                    DA2.b(AbstractC5952m63.i(R.string.toolsui_browser_settings, c7639sQ10), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ10, 0, 0, 131070);
                }
                break;
            case 10:
                C7639sQ c7639sQ11 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ11.F()) {
                    c7639sQ11.V();
                } else {
                    DA2.b(AbstractC5952m63.i(R.string.toolsui_browser_clear_cookies_confirm, c7639sQ11), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ11, 0, 0, 131070);
                }
                break;
            case 11:
                C7639sQ c7639sQ12 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ12.F()) {
                    c7639sQ12.V();
                } else {
                    AbstractC4738ha3.b(48, c7639sQ12, null, true);
                }
                break;
            case 12:
                C7639sQ c7639sQ13 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ13.F()) {
                    c7639sQ13.V();
                } else {
                    DA2.b(AbstractC5952m63.i(R.string.shell_chat_clear_title, c7639sQ13), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ13, 0, 0, 131070);
                }
                break;
            case TYPE_UINT32_VALUE:
                C7639sQ c7639sQ14 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ14.F()) {
                    c7639sQ14.V();
                } else {
                    DA2.b(AbstractC5952m63.i(R.string.shell_chat_clear_body, c7639sQ14), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ14, 0, 0, 131070);
                }
                break;
            case TYPE_ENUM_VALUE:
                C7639sQ c7639sQ15 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ15.F()) {
                    c7639sQ15.V();
                } else {
                    AbstractC4738ha3.b(48, c7639sQ15, null, true);
                }
                break;
            case TYPE_SFIXED32_VALUE:
                C7639sQ c7639sQ16 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ16.F()) {
                    c7639sQ16.V();
                } else {
                    DA2.b(AbstractC5952m63.i(R.string.toolsui_code_tab_lists, c7639sQ16), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.L(), c7639sQ16, 0, 0, 65534);
                }
                break;
            case 16:
                C7639sQ c7639sQ17 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ17.F()) {
                    c7639sQ17.V();
                } else {
                    DA2.b(AbstractC5952m63.i(R.string.toolsui_code_delete_q, c7639sQ17), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ17, 0, 0, 131070);
                }
                break;
            case TYPE_SINT32_VALUE:
                C7639sQ c7639sQ18 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ18.F()) {
                    c7639sQ18.V();
                } else {
                    C6986pz0 c6986pz0A = P53.a();
                    String strI2 = AbstractC5952m63.i(R.string.toolsui_code_rename_project, c7639sQ18);
                    C4506gi.a.a();
                    AbstractC3760dw0.a(c6986pz0A, strI2, d.l(C2527Yh1.b, 18), C4506gi.c().p, c7639sQ18, 384, 0);
                }
                break;
            case TYPE_SINT64_VALUE:
                C7639sQ c7639sQ19 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ19.F()) {
                    c7639sQ19.V();
                } else {
                    C6986pz0 c6986pz0O0 = AbstractC6726p03.o0();
                    String strI3 = AbstractC5952m63.i(R.string.toolsui_code_share_project, c7639sQ19);
                    C4506gi.a.a();
                    AbstractC3760dw0.a(c6986pz0O0, strI3, d.l(C2527Yh1.b, 18), C4506gi.c().p, c7639sQ19, 384, 0);
                }
                break;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                C7639sQ c7639sQ20 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ20.F()) {
                    c7639sQ20.V();
                } else {
                    C6986pz0 c6986pz0B = AbstractC6726p03.B();
                    String strI4 = AbstractC5952m63.i(R.string.toolsui_code_delete_project, c7639sQ20);
                    C4506gi.a.a();
                    AbstractC3760dw0.a(c6986pz0B, strI4, d.l(C2527Yh1.b, 18), C4506gi.c().k, c7639sQ20, 384, 0);
                }
                break;
            case 20:
                C7639sQ c7639sQ21 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ21.F()) {
                    c7639sQ21.V();
                } else {
                    DA2.b(AbstractC5952m63.i(R.string.toolsui_code_tab_chat, c7639sQ21), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.L(), c7639sQ21, 0, 0, 65534);
                }
                break;
            case 21:
                C7639sQ c7639sQ22 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ22.F()) {
                    c7639sQ22.V();
                } else {
                    DA2.b(AbstractC5952m63.i(R.string.toolsui_code_tab_online, c7639sQ22), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.L(), c7639sQ22, 0, 0, 65534);
                }
                break;
            case 22:
                C7639sQ c7639sQ23 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ23.F()) {
                    c7639sQ23.V();
                } else {
                    C6986pz0 c6986pz0B2 = AbstractC6726p03.B();
                    String strI5 = AbstractC5952m63.i(R.string.toolsui_code_forget_this, c7639sQ23);
                    C4506gi.a.a();
                    AbstractC3760dw0.a(c6986pz0B2, strI5, d.l(C2527Yh1.b, 16), C4506gi.c().k, c7639sQ23, 384, 0);
                }
                break;
            case 23:
                C7639sQ c7639sQ24 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ24.F()) {
                    c7639sQ24.V();
                } else {
                    DA2.b(AbstractC5952m63.i(R.string.toolsui_code_rename, c7639sQ24), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ24, 0, 0, 131070);
                }
                break;
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                C7639sQ c7639sQ25 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c7639sQ25.F()) {
                    c7639sQ25.V();
                }
                break;
            case 25:
                C7639sQ c7639sQ26 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c7639sQ26.F()) {
                    c7639sQ26.V();
                }
                break;
            case 26:
                C7639sQ c7639sQ27 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ27.F()) {
                    c7639sQ27.V();
                } else {
                    DA2.b(AbstractC5952m63.i(R.string.shell_conn_search, c7639sQ27), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.b0(16.0f, 24.0f, C1794Rg0.S, 0.0f), c7639sQ27, 0, 0, 65534);
                }
                break;
            case 27:
                C7639sQ c7639sQ28 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ28.F()) {
                    c7639sQ28.V();
                } else {
                    C6986pz0 c6986pz0B3 = Dh3.b();
                    C4506gi.a.a();
                    AbstractC3760dw0.a(c6986pz0B3, null, null, C4506gi.c().q, c7639sQ28, 48, 4);
                }
                break;
            case 28:
                C7639sQ c7639sQ29 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ29.F()) {
                    c7639sQ29.V();
                } else {
                    DA2.b(AbstractC5952m63.i(R.string.shell_conn_paste_token, c7639sQ29), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.b0(16.0f, 24.0f, C1794Rg0.S, 0.0f), c7639sQ29, 0, 0, 65534);
                }
                break;
            default:
                C7639sQ c7639sQ30 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ30.F()) {
                    c7639sQ30.V();
                } else {
                    DA2.b(AbstractC5952m63.i(R.string.settings_safety_contacts_search_placeholder, c7639sQ30), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ30, 0, 0, 131070);
                }
                break;
        }
        return UG2.a;
    }
}
