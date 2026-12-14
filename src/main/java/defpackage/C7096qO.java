package defpackage;

import com.getmaya.android.R;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;

/* JADX INFO: renamed from: qO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7096qO extends HH0 implements InterfaceC0555Fi0 {
    public static final C7096qO Q = new C7096qO(2, 0);
    public static final C7096qO R = new C7096qO(2, 1);
    public static final C7096qO S = new C7096qO(2, 2);
    public static final C7096qO T = new C7096qO(2, 3);
    public static final C7096qO U = new C7096qO(2, 4);
    public static final C7096qO V = new C7096qO(2, 5);
    public static final C7096qO W = new C7096qO(2, 6);
    public static final C7096qO X = new C7096qO(2, 7);
    public static final C7096qO Y = new C7096qO(2, 8);
    public static final C7096qO Z = new C7096qO(2, 9);
    public static final C7096qO a0 = new C7096qO(2, 10);
    public static final C7096qO b0 = new C7096qO(2, 11);
    public static final C7096qO c0 = new C7096qO(2, 12);
    public static final C7096qO d0 = new C7096qO(2, 13);
    public static final C7096qO e0 = new C7096qO(2, 14);
    public static final C7096qO f0 = new C7096qO(2, 15);
    public static final C7096qO g0 = new C7096qO(2, 16);
    public static final C7096qO h0 = new C7096qO(2, 17);
    public static final C7096qO i0 = new C7096qO(2, 18);
    public static final C7096qO j0 = new C7096qO(2, 19);
    public static final C7096qO k0 = new C7096qO(2, 20);
    public static final C7096qO l0 = new C7096qO(2, 21);
    public static final C7096qO m0 = new C7096qO(2, 22);
    public static final C7096qO n0 = new C7096qO(2, 23);
    public static final C7096qO o0 = new C7096qO(2, 24);
    public static final C7096qO p0 = new C7096qO(2, 25);
    public static final C7096qO q0 = new C7096qO(2, 26);
    public static final C7096qO r0 = new C7096qO(2, 27);
    public static final C7096qO s0 = new C7096qO(2, 28);
    public static final C7096qO t0 = new C7096qO(2, 29);
    public final /* synthetic */ int P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C7096qO(int i, int i2) {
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
                    C6986pz0 c6986pz0A = P53.a();
                    String strI = AbstractC5952m63.i(R.string.settings_safety_common_edit, c7639sQ);
                    C4506gi.a.a();
                    AbstractC3760dw0.a(c6986pz0A, strI, null, C4506gi.c().q, c7639sQ, 0, 4);
                }
                break;
            case 1:
                C7639sQ c7639sQ2 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ2.F()) {
                    c7639sQ2.V();
                } else {
                    C6986pz0 c6986pz0O0 = AbstractC6726p03.o0();
                    String strI2 = AbstractC5952m63.i(R.string.settings_safety_docs_share, c7639sQ2);
                    C4506gi.a.a();
                    AbstractC3760dw0.a(c6986pz0O0, strI2, null, C4506gi.c().q, c7639sQ2, 0, 4);
                }
                break;
            case 2:
                C7639sQ c7639sQ3 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ3.F()) {
                    c7639sQ3.V();
                } else {
                    C6986pz0 c6986pz0B = AbstractC6726p03.B();
                    String strI3 = AbstractC5952m63.i(R.string.settings_safety_common_delete, c7639sQ3);
                    C4506gi.a.a();
                    AbstractC3760dw0.a(c6986pz0B, strI3, null, C4506gi.c().k, c7639sQ3, 0, 4);
                }
                break;
            case 3:
                C7639sQ c7639sQ4 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ4.F()) {
                    c7639sQ4.V();
                } else {
                    DA2.b(AbstractC5952m63.i(R.string.settings_safety_docs_rename_title, c7639sQ4), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ4, 0, 0, 131070);
                }
                break;
            case 4:
                C7639sQ c7639sQ5 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ5.F()) {
                    c7639sQ5.V();
                } else {
                    DA2.b(AbstractC5952m63.i(R.string.settings_safety_docs_delete_title, c7639sQ5), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ5, 0, 0, 131070);
                }
                break;
            case 5:
                C7639sQ c7639sQ6 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ6.F()) {
                    c7639sQ6.V();
                } else {
                    DA2.b(AbstractC5952m63.i(R.string.settings_safety_email_address_placeholder, c7639sQ6), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ6, 0, 0, 131070);
                }
                break;
            case 6:
                C7639sQ c7639sQ7 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ7.F()) {
                    c7639sQ7.V();
                } else {
                    DA2.b(AbstractC5952m63.i(R.string.settings_safety_email_password_placeholder, c7639sQ7), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ7, 0, 0, 131070);
                }
                break;
            case 7:
                C7639sQ c7639sQ8 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ8.F()) {
                    c7639sQ8.V();
                } else {
                    DA2.b(AbstractC5952m63.i(R.string.settings_safety_email_signature_placeholder, c7639sQ8), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ8, 0, 0, 131070);
                }
                break;
            case 8:
                C7639sQ c7639sQ9 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ9.F()) {
                    c7639sQ9.V();
                } else {
                    DA2.b(AbstractC5952m63.i(R.string.settings_safety_attempts_clear_title, c7639sQ9), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ9, 0, 0, 131070);
                }
                break;
            case 9:
                C7639sQ c7639sQ10 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ10.F()) {
                    c7639sQ10.V();
                } else {
                    DA2.b(AbstractC5952m63.i(R.string.settings_safety_attempts_clear_body, c7639sQ10), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ10, 0, 0, 131070);
                }
                break;
            case 10:
                C7639sQ c7639sQ11 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ11.F()) {
                    c7639sQ11.V();
                } else {
                    C6986pz0 c6986pz0B2 = AbstractC6726p03.B();
                    String strI4 = AbstractC5952m63.i(R.string.settings_safety_common_delete, c7639sQ11);
                    C4506gi.a.a();
                    AbstractC3760dw0.a(c6986pz0B2, strI4, null, C4506gi.c().q, c7639sQ11, 0, 4);
                }
                break;
            case 11:
                C7639sQ c7639sQ12 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ12.F()) {
                    c7639sQ12.V();
                } else {
                    DA2.b(AbstractC5952m63.i(R.string.settings_safety_flset_picker_title, c7639sQ12), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ12, 0, 0, 131070);
                }
                break;
            case 12:
                C7639sQ c7639sQ13 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ13.F()) {
                    c7639sQ13.V();
                } else {
                    DA2.b(AbstractC5952m63.i(R.string.settings_safety_common_search, c7639sQ13), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ13, 0, 0, 131070);
                }
                break;
            case TYPE_UINT32_VALUE:
                C7639sQ c7639sQ14 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ14.F()) {
                    c7639sQ14.V();
                } else {
                    DA2.b(AbstractC5952m63.i(R.string.settings_safety_faces_consent_body, c7639sQ14), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ14, 0, 0, 131070);
                }
                break;
            case TYPE_ENUM_VALUE:
                C7639sQ c7639sQ15 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ15.F()) {
                    c7639sQ15.V();
                } else {
                    DA2.b(AbstractC5952m63.i(R.string.settings_safety_faces_wipe_title, c7639sQ15), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ15, 0, 0, 131070);
                }
                break;
            case TYPE_SFIXED32_VALUE:
                C7639sQ c7639sQ16 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ16.F()) {
                    c7639sQ16.V();
                } else {
                    DA2.b(AbstractC5952m63.i(R.string.settings_safety_faces_wipe_body, c7639sQ16), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ16, 0, 0, 131070);
                }
                break;
            case 16:
                C7639sQ c7639sQ17 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ17.F()) {
                    c7639sQ17.V();
                } else {
                    C6986pz0 c6986pz0I0 = AbstractC6726p03.i0();
                    String strI5 = AbstractC5952m63.i(R.string.settings_safety_faces_rescan, c7639sQ17);
                    C4506gi.a.a();
                    AbstractC3760dw0.a(c6986pz0I0, strI5, null, C4506gi.c().q, c7639sQ17, 0, 4);
                }
                break;
            case TYPE_SINT32_VALUE:
                C7639sQ c7639sQ18 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ18.F()) {
                    c7639sQ18.V();
                } else {
                    C6986pz0 c6986pz0B3 = AbstractC6726p03.B();
                    String strI6 = AbstractC5952m63.i(R.string.settings_safety_common_remove, c7639sQ18);
                    C4506gi.a.a();
                    AbstractC3760dw0.a(c6986pz0B3, strI6, null, C4506gi.c().q, c7639sQ18, 0, 4);
                }
                break;
            case TYPE_SINT64_VALUE:
                C7639sQ c7639sQ19 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ19.F()) {
                    c7639sQ19.V();
                } else {
                    DA2.b(AbstractC5952m63.i(R.string.settings_safety_faces_add_person, c7639sQ19), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ19, 0, 0, 131070);
                }
                break;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                C7639sQ c7639sQ20 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ20.F()) {
                    c7639sQ20.V();
                } else {
                    DA2.b(AbstractC5952m63.i(R.string.settings_safety_faces_name, c7639sQ20), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ20, 0, 0, 131070);
                }
                break;
            case 20:
                C7639sQ c7639sQ21 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ21.F()) {
                    c7639sQ21.V();
                } else {
                    DA2.b(AbstractC5952m63.i(R.string.settings_safety_faces_consent_title, c7639sQ21), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ21, 0, 0, 131070);
                }
                break;
            case 21:
                C7639sQ c7639sQ22 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ22.F()) {
                    c7639sQ22.V();
                } else {
                    DA2.b(AbstractC5952m63.i(R.string.toolsui_play_remove, c7639sQ22), null, C0247Cj0.i, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, AbstractC0143Bj0.G, c7639sQ22, 0, 1572864, 65530);
                }
                break;
            case 22:
                C7639sQ c7639sQ23 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ23.F()) {
                    c7639sQ23.V();
                } else {
                    DA2.b(AbstractC5952m63.i(R.string.toolsui_play_block, c7639sQ23), null, C0247Cj0.z, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, AbstractC0143Bj0.G, c7639sQ23, 0, 1572864, 65530);
                }
                break;
            case 23:
                C7639sQ c7639sQ24 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ24.F()) {
                    c7639sQ24.V();
                } else {
                    DA2.b("Download the voice pack now?", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ24, 6, 0, 131070);
                }
                break;
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                C7639sQ c7639sQ25 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ25.F()) {
                    c7639sQ25.V();
                } else {
                    DA2.b(AbstractC5952m63.i(R.string.settings_voice_images_name_hint, c7639sQ25), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ25, 0, 0, 131070);
                }
                break;
            case 25:
                C7639sQ c7639sQ26 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ26.F()) {
                    c7639sQ26.V();
                } else {
                    DA2.b(AbstractC5952m63.i(R.string.settings_voice_common_base_url_hint, c7639sQ26), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ26, 0, 0, 131070);
                }
                break;
            case 26:
                C7639sQ c7639sQ27 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ27.F()) {
                    c7639sQ27.V();
                } else {
                    DA2.b(AbstractC5952m63.i(R.string.shell_setup_key_placeholder, c7639sQ27), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ27, 0, 0, 131070);
                }
                break;
            case 27:
                C7639sQ c7639sQ28 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ28.F()) {
                    c7639sQ28.V();
                } else {
                    DA2.b(AbstractC5952m63.i(R.string.toolsui_leads_add_note, c7639sQ28), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ28, 0, 0, 131070);
                }
                break;
            case 28:
                C7639sQ c7639sQ29 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ29.F()) {
                    c7639sQ29.V();
                } else {
                    DA2.b(AbstractC5952m63.i(R.string.toolsui_leads_new, c7639sQ29), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ29, 0, 0, 131070);
                }
                break;
            default:
                C7639sQ c7639sQ30 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ30.F()) {
                    c7639sQ30.V();
                } else {
                    C4506gi.a.a();
                    DA2.b("MAYAA-XXXX-XXXX-XXXX", null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ30, 6, 0, 131066);
                }
                break;
        }
        return UG2.a;
    }
}
