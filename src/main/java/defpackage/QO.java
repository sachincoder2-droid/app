package defpackage;

import androidx.compose.foundation.layout.a;
import com.getmaya.android.R;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;

/* JADX INFO: loaded from: classes.dex */
public final class QO extends HH0 implements InterfaceC0659Gi0 {
    public static final QO Q = new QO(3, 0);
    public static final QO R = new QO(3, 1);
    public static final QO S = new QO(3, 2);
    public static final QO T = new QO(3, 3);
    public static final QO U = new QO(3, 4);
    public static final QO V = new QO(3, 5);
    public static final QO W = new QO(3, 6);
    public static final QO X = new QO(3, 7);
    public static final QO Y = new QO(3, 8);
    public static final QO Z = new QO(3, 9);
    public static final QO a0 = new QO(3, 10);
    public static final QO b0 = new QO(3, 11);
    public static final QO c0 = new QO(3, 12);
    public static final QO d0 = new QO(3, 13);
    public static final QO e0 = new QO(3, 14);
    public static final QO f0 = new QO(3, 15);
    public static final QO g0 = new QO(3, 16);
    public static final QO h0 = new QO(3, 17);
    public static final QO i0 = new QO(3, 18);
    public static final QO j0 = new QO(3, 19);
    public static final QO k0 = new QO(3, 20);
    public static final QO l0 = new QO(3, 21);
    public static final QO m0 = new QO(3, 22);
    public static final QO n0 = new QO(3, 23);
    public static final QO o0 = new QO(3, 24);
    public static final QO p0 = new QO(3, 25);
    public static final QO q0 = new QO(3, 26);
    public static final QO r0 = new QO(3, 27);
    public static final QO s0 = new QO(3, 28);
    public static final QO t0 = new QO(3, 29);
    public final /* synthetic */ int P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ QO(int i, int i2) {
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
                    String strI = AbstractC5952m63.i(R.string.toolsui_common_save, c7639sQ);
                    C4506gi.a.a();
                    DA2.b(strI, null, C4506gi.c().k, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ, 0, 0, 131066);
                }
                break;
            case 1:
                C7639sQ c7639sQ2 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ2.F()) {
                    c7639sQ2.V();
                } else {
                    String strI2 = AbstractC5952m63.i(R.string.toolsui_common_cancel, c7639sQ2);
                    C4506gi.a.a();
                    DA2.b(strI2, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ2, 0, 0, 131066);
                }
                break;
            case 2:
                C7639sQ c7639sQ3 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ3.F()) {
                    c7639sQ3.V();
                } else {
                    String strI3 = AbstractC5952m63.i(R.string.toolsui_common_save, c7639sQ3);
                    C4506gi.a.a();
                    DA2.b(strI3, null, C4506gi.c().k, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ3, 0, 0, 131066);
                }
                break;
            case 3:
                C7639sQ c7639sQ4 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ4.F()) {
                    c7639sQ4.V();
                } else {
                    String strH = AbstractC1329Mu.h(" + ", AbstractC5952m63.i(R.string.toolsui_home_add_id, c7639sQ4));
                    C4506gi.a.a();
                    DA2.b(strH, null, C4506gi.c().l, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ4, 0, 0, 131066);
                }
                break;
            case 4:
                C7639sQ c7639sQ5 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ5.F()) {
                    c7639sQ5.V();
                } else {
                    String strI4 = AbstractC5952m63.i(R.string.toolsui_common_cancel, c7639sQ5);
                    C4506gi.a.a();
                    DA2.b(strI4, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ5, 0, 0, 131066);
                }
                break;
            case 5:
                C7639sQ c7639sQ6 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ6.F()) {
                    c7639sQ6.V();
                } else {
                    DA2.b(AbstractC5952m63.i(R.string.toolsui_common_add, c7639sQ6), null, C8427vM.d, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ6, 384, 0, 131066);
                }
                break;
            case 6:
                C7639sQ c7639sQ7 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ7.F()) {
                    c7639sQ7.V();
                } else {
                    String strI5 = AbstractC5952m63.i(R.string.toolsui_common_edit, c7639sQ7);
                    C4506gi.a.a();
                    DA2.b(strI5, null, C4506gi.c().l, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ7, 0, 0, 131066);
                }
                break;
            case 7:
                C7639sQ c7639sQ8 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ8.F()) {
                    c7639sQ8.V();
                } else {
                    String strI6 = AbstractC5952m63.i(R.string.toolsui_home_channels, c7639sQ8);
                    C4506gi.a.a();
                    DA2.b(strI6, null, C4506gi.c().k, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, null, c7639sQ8, 0, 3456, 118778);
                }
                break;
            case 8:
                C7639sQ c7639sQ9 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ9.F()) {
                    c7639sQ9.V();
                } else {
                    String strI7 = AbstractC5952m63.i(R.string.toolsui_home_identify, c7639sQ9);
                    C4506gi.a.a();
                    DA2.b(strI7, null, C4506gi.c().l, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, null, c7639sQ9, 0, 3456, 118778);
                }
                break;
            case 9:
                C7639sQ c7639sQ10 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ10.F()) {
                    c7639sQ10.V();
                } else {
                    String strI8 = AbstractC5952m63.i(R.string.toolsui_home_forget, c7639sQ10);
                    C4506gi.a.a();
                    DA2.b(strI8, null, C4506gi.c().o, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, null, c7639sQ10, 0, 3456, 118778);
                }
                break;
            case 10:
                C7639sQ c7639sQ11 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ11.F()) {
                    c7639sQ11.V();
                } else {
                    String strI9 = AbstractC5952m63.i(R.string.toolsui_common_share, c7639sQ11);
                    C4506gi.a.a();
                    DA2.b(strI9, null, C4506gi.c().l, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, null, c7639sQ11, 0, 3456, 118778);
                }
                break;
            case 11:
                C7639sQ c7639sQ12 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ12.F()) {
                    c7639sQ12.V();
                } else {
                    String strI10 = AbstractC5952m63.i(R.string.toolsui_home_label, c7639sQ12);
                    C4506gi.a.a();
                    DA2.b(strI10, null, C4506gi.c().l, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f), c7639sQ12, 0, 0, 65530);
                }
                break;
            case 12:
                C7639sQ c7639sQ13 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ13.F()) {
                    c7639sQ13.V();
                } else {
                    String strI11 = AbstractC5952m63.i(R.string.shell_rules_intro, c7639sQ13);
                    C4506gi.a.a();
                    DA2.b(strI11, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, Xa3.m(19), 0, false, 0, 0, null, C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f), c7639sQ13, 0, 6, 64506);
                }
                break;
            case TYPE_UINT32_VALUE:
                C7639sQ c7639sQ14 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ14.F()) {
                    c7639sQ14.V();
                } else {
                    DA2.b(AbstractC5952m63.i(R.string.shell_rules_add, c7639sQ14), null, 0L, 0L, null, C1794Rg0.U, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ14, 196608, 0, 131038);
                }
                break;
            case TYPE_ENUM_VALUE:
                C7639sQ c7639sQ15 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ15.F()) {
                    c7639sQ15.V();
                } else {
                    String strI12 = AbstractC5952m63.i(R.string.shell_rules_empty, c7639sQ15);
                    C4506gi.a.a();
                    DA2.b(strI12, a.q(C2527Yh1.b, 0.0f, 8, 0.0f, 0.0f, 13), C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.b0(14.0f, 20.0f, C1794Rg0.S, 0.0f), c7639sQ15, 48, 0, 65528);
                }
                break;
            case TYPE_SFIXED32_VALUE:
                C7639sQ c7639sQ16 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ16.F()) {
                    c7639sQ16.V();
                } else {
                    String strI13 = AbstractC5952m63.i(R.string.shell_rules_footer, c7639sQ16);
                    C4506gi.a.a();
                    DA2.b(strI13, a.q(C2527Yh1.b, 0.0f, 4, 0.0f, 0.0f, 13), C4506gi.c().q, 0L, null, null, null, 0L, null, null, Xa3.m(17), 0, false, 0, 0, null, C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f), c7639sQ16, 48, 6, 64504);
                }
                break;
            case 16:
                C7639sQ c7639sQ17 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ17.F()) {
                    c7639sQ17.V();
                } else {
                    String strI14 = AbstractC5952m63.i(R.string.shell_common_delete, c7639sQ17);
                    C4506gi.a.a();
                    DA2.b(strI14, null, C4506gi.c().o, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ17, 0, 0, 131066);
                }
                break;
            case TYPE_SINT32_VALUE:
                C7639sQ c7639sQ18 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ18.F()) {
                    c7639sQ18.V();
                } else {
                    DA2.b(AbstractC5952m63.i(R.string.shell_common_cancel, c7639sQ18), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ18, 0, 0, 131070);
                }
                break;
            case TYPE_SINT64_VALUE:
                C7639sQ c7639sQ19 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ19.F()) {
                    c7639sQ19.V();
                } else {
                    DA2.b(AbstractC5952m63.i(R.string.shell_common_cancel, c7639sQ19), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ19, 0, 0, 131070);
                }
                break;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                C7639sQ c7639sQ20 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ20.F()) {
                    c7639sQ20.V();
                } else {
                    DA2.b(AbstractC5952m63.i(R.string.settings_safety_common_done, c7639sQ20), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ20, 0, 0, 131070);
                }
                break;
            case 20:
                C7639sQ c7639sQ21 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ21.F()) {
                    c7639sQ21.V();
                } else {
                    String strI15 = AbstractC5952m63.i(R.string.toolsui_images_refresh, c7639sQ21);
                    C4506gi.a.a();
                    DA2.b(strI15, null, C4506gi.c().k, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ21, 0, 0, 131066);
                }
                break;
            case 21:
                C7639sQ c7639sQ22 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ22.F()) {
                    c7639sQ22.V();
                } else {
                    A03.d(AbstractC5952m63.i(R.string.toolsui_images_loading, c7639sQ22), null, null, c7639sQ22, 0);
                }
                break;
            case 22:
                C7639sQ c7639sQ23 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ23.F()) {
                    c7639sQ23.V();
                } else {
                    A03.d(AbstractC5952m63.i(R.string.toolsui_images_empty, c7639sQ23), null, null, c7639sQ23, 0);
                }
                break;
            case 23:
                C7639sQ c7639sQ24 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ24.F()) {
                    c7639sQ24.V();
                } else {
                    DA2.b(AbstractC5952m63.i(R.string.toolsui_images_download, c7639sQ24), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, null, c7639sQ24, 0, 3072, 122878);
                }
                break;
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                C7639sQ c7639sQ25 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ25.F()) {
                    c7639sQ25.V();
                } else {
                    DA2.b(AbstractC5952m63.i(R.string.toolsui_images_share, c7639sQ25), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, null, c7639sQ25, 0, 3072, 122878);
                }
                break;
            case 25:
                C7639sQ c7639sQ26 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ26.F()) {
                    c7639sQ26.V();
                } else {
                    DA2.b(AbstractC5952m63.i(R.string.toolsui_images_close, c7639sQ26), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, null, c7639sQ26, 0, 3072, 122878);
                }
                break;
            case 26:
                C7639sQ c7639sQ27 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ27.F()) {
                    c7639sQ27.V();
                } else {
                    String strI16 = AbstractC5952m63.i(R.string.shell_notices_clear_all, c7639sQ27);
                    ZA2 za2P = C6536oI.P();
                    C4506gi.a.a();
                    DA2.b(strI16, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2P, c7639sQ27, 0, 0, 65530);
                }
                break;
            case 27:
                C7639sQ c7639sQ28 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ28.F()) {
                    c7639sQ28.V();
                } else {
                    DA2.b(AbstractC5952m63.i(R.string.toolsui_num_reset, c7639sQ28), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ28, 0, 0, 131070);
                }
                break;
            case 28:
                C7639sQ c7639sQ29 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ29.F()) {
                    c7639sQ29.V();
                } else {
                    String strI17 = AbstractC5952m63.i(R.string.toolsui_common_remove, c7639sQ29);
                    C4506gi.a.a();
                    DA2.b(strI17, null, C4506gi.c().o, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ29, 0, 0, 131066);
                }
                break;
            default:
                C7639sQ c7639sQ30 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ30.F()) {
                    c7639sQ30.V();
                } else {
                    ZA2 za2L = C6536oI.L();
                    C4506gi.a.a();
                    DA2.b("-", null, C4506gi.c().k, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2L, c7639sQ30, 6, 0, 65530);
                }
                break;
        }
        return UG2.a;
    }
}
