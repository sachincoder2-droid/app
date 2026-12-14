package defpackage;

import androidx.compose.foundation.a;
import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;

/* JADX INFO: loaded from: classes.dex */
public final class KO extends HH0 implements InterfaceC0555Fi0 {
    public static final KO Q = new KO(2, 0);
    public static final KO R = new KO(2, 1);
    public static final KO S = new KO(2, 2);
    public static final KO T = new KO(2, 3);
    public static final KO U = new KO(2, 4);
    public static final KO V = new KO(2, 5);
    public static final KO W = new KO(2, 6);
    public static final KO X = new KO(2, 7);
    public static final KO Y = new KO(2, 8);
    public static final KO Z = new KO(2, 9);
    public static final KO a0 = new KO(2, 10);
    public static final KO b0 = new KO(2, 11);
    public static final KO c0 = new KO(2, 12);
    public static final KO d0 = new KO(2, 13);
    public static final KO e0 = new KO(2, 14);
    public static final KO f0 = new KO(2, 15);
    public static final KO g0 = new KO(2, 16);
    public static final KO h0 = new KO(2, 17);
    public static final KO i0 = new KO(2, 18);
    public static final KO j0 = new KO(2, 19);
    public static final KO k0 = new KO(2, 20);
    public static final KO l0 = new KO(2, 21);
    public static final KO m0 = new KO(2, 22);
    public static final KO n0 = new KO(2, 23);
    public static final KO o0 = new KO(2, 24);
    public static final KO p0 = new KO(2, 25);
    public static final KO q0 = new KO(2, 26);
    public static final KO r0 = new KO(2, 27);
    public static final KO s0 = new KO(2, 28);
    public static final KO t0 = new KO(2, 29);
    public final /* synthetic */ int P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ KO(int i, int i2) {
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
                    AbstractC4738ha3.b(48, c7639sQ, null, true);
                }
                break;
            case 1:
                C7639sQ c7639sQ2 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ2.F()) {
                    c7639sQ2.V();
                } else {
                    C6986pz0 c6986pz0I0 = AbstractC6726p03.i0();
                    String strI = AbstractC5952m63.i(R.string.toolsui_market_refresh, c7639sQ2);
                    C4506gi.a.a();
                    AbstractC3760dw0.a(c6986pz0I0, strI, d.l(C2527Yh1.b, 16), C4506gi.c().q, c7639sQ2, 384, 0);
                }
                break;
            case 2:
                C7639sQ c7639sQ3 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ3.F()) {
                    c7639sQ3.V();
                } else {
                    C6986pz0 c6986pz0V = AbstractC6726p03.v();
                    String strI2 = AbstractC5952m63.i(R.string.toolsui_market_cancel_alert, c7639sQ3);
                    C4506gi.a.a();
                    AbstractC3760dw0.a(c6986pz0V, strI2, d.l(C2527Yh1.b, 16), C4506gi.c().q, c7639sQ3, 384, 0);
                }
                break;
            case 3:
                C7639sQ c7639sQ4 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ4.F()) {
                    c7639sQ4.V();
                } else {
                    C6986pz0 c6986pz0V2 = AbstractC6726p03.v();
                    String strI3 = AbstractC5952m63.i(R.string.toolsui_market_remove_position, c7639sQ4);
                    C4506gi.a.a();
                    AbstractC3760dw0.a(c6986pz0V2, strI3, d.l(C2527Yh1.b, 14), C4506gi.c().q, c7639sQ4, 384, 0);
                }
                break;
            case 4:
                C7639sQ c7639sQ5 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ5.F()) {
                    c7639sQ5.V();
                } else {
                    DA2.b(AbstractC5952m63.i(R.string.toolsui_mkt_topic, c7639sQ5), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ5, 0, 0, 131070);
                }
                break;
            case 5:
                C7639sQ c7639sQ6 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ6.F()) {
                    c7639sQ6.V();
                } else {
                    DA2.b(AbstractC5952m63.i(R.string.toolsui_mkt_business_name, c7639sQ6), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ6, 0, 0, 131070);
                }
                break;
            case 6:
                C7639sQ c7639sQ7 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ7.F()) {
                    c7639sQ7.V();
                } else {
                    DA2.b(AbstractC5952m63.i(R.string.toolsui_mkt_edit_business, c7639sQ7), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ7, 0, 0, 131070);
                }
                break;
            case 7:
                C7639sQ c7639sQ8 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ8.F()) {
                    c7639sQ8.V();
                } else {
                    DA2.b(AbstractC5952m63.i(R.string.toolsui_mkt_filter_all, c7639sQ8), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ8, 0, 0, 131070);
                }
                break;
            case 8:
                C7639sQ c7639sQ9 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ9.F()) {
                    c7639sQ9.V();
                } else {
                    DA2.b(AbstractC5952m63.i(R.string.toolsui_mkt_page_address, c7639sQ9), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ9, 0, 0, 131070);
                }
                break;
            case 9:
                C7639sQ c7639sQ10 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ10.F()) {
                    c7639sQ10.V();
                } else {
                    DA2.b(AbstractC5952m63.i(R.string.toolsui_mkt_rivals_label, c7639sQ10), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ10, 0, 0, 131070);
                }
                break;
            case 10:
                C7639sQ c7639sQ11 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ11.F()) {
                    c7639sQ11.V();
                } else {
                    DA2.b(AbstractC5952m63.i(R.string.toolsui_mkt_delete_body, c7639sQ11), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ11, 0, 0, 131070);
                }
                break;
            case 11:
                C7639sQ c7639sQ12 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ12.F()) {
                    c7639sQ12.V();
                } else {
                    DA2.b(AbstractC5952m63.i(R.string.toolsui_mkt_new_business, c7639sQ12), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ12, 0, 0, 131070);
                }
                break;
            case 12:
                C7639sQ c7639sQ13 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ13.F()) {
                    c7639sQ13.V();
                } else {
                    AbstractC6905pf3.c(C2921an.o0, null, false, null, null, null, null, null, null, PO.b, c7639sQ13, 805306374, 510);
                }
                break;
            case TYPE_UINT32_VALUE:
                C7639sQ c7639sQ14 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ14.F()) {
                    c7639sQ14.V();
                } else {
                    InterfaceC3170bi1 interfaceC3170bi1L = d.l(C2527Yh1.b, 8);
                    C4506gi.a.a();
                    AbstractC1837Rr.a(a.b(interfaceC3170bi1L, C4506gi.c().m, RW1.a), c7639sQ14, 0);
                }
                break;
            case TYPE_ENUM_VALUE:
                C7639sQ c7639sQ15 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ15.F()) {
                    c7639sQ15.V();
                } else {
                    C6986pz0 c6986pz0B = AbstractC6726p03.b("update");
                    C4506gi.a.a();
                    AbstractC3760dw0.a(c6986pz0B, null, null, C4506gi.c().k, c7639sQ15, 48, 4);
                }
                break;
            case TYPE_SFIXED32_VALUE:
                C7639sQ c7639sQ16 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ16.F()) {
                    c7639sQ16.V();
                } else {
                    DA2.b(AbstractC5952m63.i(R.string.shell_app_update_ready_body, c7639sQ16), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f), c7639sQ16, 0, 0, 65534);
                }
                break;
            case 16:
                C7639sQ c7639sQ17 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ17.F()) {
                    c7639sQ17.V();
                } else {
                    DA2.b(AbstractC5952m63.i(R.string.shell_app_forget_title, c7639sQ17), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ17, 0, 0, 131070);
                }
                break;
            case TYPE_SINT32_VALUE:
                C7639sQ c7639sQ18 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ18.F()) {
                    c7639sQ18.V();
                } else {
                    C6986pz0 c6986pz0V3 = AbstractC6726p03.V();
                    String strI4 = AbstractC5952m63.i(R.string.shell_common_menu, c7639sQ18);
                    C4506gi.a.a();
                    AbstractC3760dw0.a(c6986pz0V3, strI4, null, C4506gi.c().p, c7639sQ18, 0, 4);
                }
                break;
            case TYPE_SINT64_VALUE:
                C7639sQ c7639sQ19 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ19.F()) {
                    c7639sQ19.V();
                } else {
                    C6986pz0 c6986pz0H = AbstractC6726p03.h();
                    String strI5 = AbstractC5952m63.i(R.string.shell_common_back, c7639sQ19);
                    C4506gi.a.a();
                    AbstractC3760dw0.a(c6986pz0H, strI5, null, C4506gi.c().p, c7639sQ19, 0, 4);
                }
                break;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                C7639sQ c7639sQ20 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ20.F()) {
                    c7639sQ20.V();
                } else {
                    String strI6 = AbstractC5952m63.i(R.string.toolsui_home_edit_device, c7639sQ20);
                    C4506gi.a.a();
                    DA2.b(strI6, null, C4506gi.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ20, 0, 0, 131066);
                }
                break;
            case 20:
                C7639sQ c7639sQ21 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ21.F()) {
                    c7639sQ21.V();
                } else {
                    DA2.b(AbstractC5952m63.i(R.string.toolsui_home_name_hint, c7639sQ21), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ21, 0, 0, 131070);
                }
                break;
            case 21:
                C7639sQ c7639sQ22 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ22.F()) {
                    c7639sQ22.V();
                } else {
                    DA2.b(AbstractC5952m63.i(R.string.toolsui_home_room_hint, c7639sQ22), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ22, 0, 0, 131070);
                }
                break;
            case 22:
                C7639sQ c7639sQ23 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ23.F()) {
                    c7639sQ23.V();
                } else {
                    DA2.b(AbstractC5952m63.i(R.string.toolsui_home_label, c7639sQ23), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ23, 0, 0, 131070);
                }
                break;
            case 23:
                C7639sQ c7639sQ24 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ24.F()) {
                    c7639sQ24.V();
                } else {
                    C6986pz0 c6986pz0G = AbstractC6726p03.g();
                    String strI7 = AbstractC5952m63.i(R.string.shell_comp_input_attach, c7639sQ24);
                    C4506gi.a.a();
                    AbstractC3760dw0.a(c6986pz0G, strI7, d.l(C2527Yh1.b, 20), C4506gi.c().q, c7639sQ24, 384, 0);
                }
                break;
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                C7639sQ c7639sQ25 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ25.F()) {
                    c7639sQ25.V();
                } else {
                    DA2.b(AbstractC5952m63.i(R.string.shell_rules_delete_title, c7639sQ25), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ25, 0, 0, 131070);
                }
                break;
            case 25:
                C7639sQ c7639sQ26 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ26.F()) {
                    c7639sQ26.V();
                } else {
                    DA2.b(AbstractC5952m63.i(R.string.shell_rules_placeholder, c7639sQ26), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ26, 0, 0, 131070);
                }
                break;
            case 26:
                C7639sQ c7639sQ27 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ27.F()) {
                    c7639sQ27.V();
                }
                break;
            case 27:
                C7639sQ c7639sQ28 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ28.F()) {
                    c7639sQ28.V();
                } else {
                    DA2.b(AbstractC5952m63.i(R.string.settings_safety_messages_announce_title, c7639sQ28), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ28, 0, 0, 131070);
                }
                break;
            case 28:
                C7639sQ c7639sQ29 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ29.F()) {
                    c7639sQ29.V();
                } else {
                    DA2.b(AbstractC5952m63.i(R.string.settings_safety_messages_search_apps, c7639sQ29), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ29, 0, 0, 131070);
                }
                break;
            default:
                C7639sQ c7639sQ30 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c7639sQ30.F()) {
                    c7639sQ30.V();
                } else {
                    C8024tr.a.a(null, 0.0f, 0.0f, null, 0L, c7639sQ30, 196608, 31);
                }
                break;
        }
        return UG2.a;
    }
}
