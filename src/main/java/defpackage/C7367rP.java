package defpackage;

import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;

/* JADX INFO: renamed from: rP, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7367rP extends HH0 implements InterfaceC0555Fi0 {
    public static final C7367rP Q = new C7367rP(2, 0);
    public static final C7367rP R = new C7367rP(2, 1);
    public static final C7367rP S = new C7367rP(2, 2);
    public static final C7367rP T = new C7367rP(2, 3);
    public static final C7367rP U = new C7367rP(2, 4);
    public static final C7367rP V = new C7367rP(2, 5);
    public static final C7367rP W = new C7367rP(2, 6);
    public static final C7367rP X = new C7367rP(2, 7);
    public static final C7367rP Y = new C7367rP(2, 8);
    public static final C7367rP Z = new C7367rP(2, 9);
    public static final C7367rP a0 = new C7367rP(2, 10);
    public static final C7367rP b0 = new C7367rP(2, 11);
    public static final C7367rP c0 = new C7367rP(2, 12);
    public static final C7367rP d0 = new C7367rP(2, 13);
    public static final C7367rP e0 = new C7367rP(2, 14);
    public static final C7367rP f0 = new C7367rP(2, 15);
    public static final C7367rP g0 = new C7367rP(2, 16);
    public static final C7367rP h0 = new C7367rP(2, 17);
    public static final C7367rP i0 = new C7367rP(2, 18);
    public static final C7367rP j0 = new C7367rP(2, 19);
    public static final C7367rP k0 = new C7367rP(2, 20);
    public static final C7367rP l0 = new C7367rP(2, 21);
    public static final C7367rP m0 = new C7367rP(2, 22);
    public static final C7367rP n0 = new C7367rP(2, 23);
    public static final C7367rP o0 = new C7367rP(2, 24);
    public static final C7367rP p0 = new C7367rP(2, 25);
    public static final C7367rP q0 = new C7367rP(2, 26);
    public static final C7367rP r0 = new C7367rP(2, 27);
    public static final C7367rP s0 = new C7367rP(2, 28);
    public static final C7367rP t0 = new C7367rP(2, 29);
    public final /* synthetic */ int P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C7367rP(int i, int i2) {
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
                    DA2.b(AbstractC5952m63.i(R.string.settings_core_personal_phone_hint, c7639sQ), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ, 0, 0, 131070);
                }
                break;
            case 1:
                C7639sQ c7639sQ2 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ2.F()) {
                    c7639sQ2.V();
                } else {
                    DA2.b(AbstractC5952m63.i(R.string.settings_core_personal_music_song_hint, c7639sQ2), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ2, 0, 0, 131070);
                }
                break;
            case 2:
                C7639sQ c7639sQ3 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ3.F()) {
                    c7639sQ3.V();
                } else {
                    DA2.b("@yourchannel", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ3, 6, 0, 131070);
                }
                break;
            case 3:
                C7639sQ c7639sQ4 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ4.F()) {
                    c7639sQ4.V();
                } else {
                    DA2.b(AbstractC5952m63.i(R.string.settings_core_maya_name_hint, c7639sQ4), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ4, 0, 0, 131070);
                }
                break;
            case 4:
                C7639sQ c7639sQ5 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ5.F()) {
                    c7639sQ5.V();
                } else {
                    DA2.b(AbstractC5952m63.i(R.string.toolsui_sites_address, c7639sQ5), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ5, 0, 0, 131070);
                }
                break;
            case 5:
                C7639sQ c7639sQ6 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ6.F()) {
                    c7639sQ6.V();
                } else {
                    DA2.b(AbstractC5952m63.i(R.string.toolsui_sites_offline_q, c7639sQ6), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ6, 0, 0, 131070);
                }
                break;
            case 6:
                C7639sQ c7639sQ7 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ7.F()) {
                    c7639sQ7.V();
                } else {
                    C6986pz0 c6986pz0Z = AbstractC6726p03.z();
                    String strI = AbstractC5952m63.i(R.string.toolsui_sites_copy_link, c7639sQ7);
                    C4506gi.a.a();
                    AbstractC3760dw0.a(c6986pz0Z, strI, d.l(C2527Yh1.b, 18), C4506gi.c().p, c7639sQ7, 384, 0);
                }
                break;
            case 7:
                C7639sQ c7639sQ8 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ8.F()) {
                    c7639sQ8.V();
                } else {
                    C6986pz0 c6986pz0O0 = AbstractC6726p03.o0();
                    String strI2 = AbstractC5952m63.i(R.string.toolsui_sites_share_link, c7639sQ8);
                    C4506gi.a.a();
                    AbstractC3760dw0.a(c6986pz0O0, strI2, d.l(C2527Yh1.b, 18), C4506gi.c().p, c7639sQ8, 384, 0);
                }
                break;
            case 8:
                C7639sQ c7639sQ9 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ9.F()) {
                    c7639sQ9.V();
                } else {
                    C6986pz0 c6986pz0B = AbstractC6726p03.B();
                    String strI3 = AbstractC5952m63.i(R.string.toolsui_sites_take_offline, c7639sQ9);
                    C4506gi.a.a();
                    AbstractC3760dw0.a(c6986pz0B, strI3, d.l(C2527Yh1.b, 18), C4506gi.c().k, c7639sQ9, 384, 0);
                }
                break;
            case 9:
                C7639sQ c7639sQ10 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ10.F()) {
                    c7639sQ10.V();
                } else {
                    DA2.b(AbstractC5952m63.i(R.string.toolsui_sites_delete_entries_q, c7639sQ10), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ10, 0, 0, 131070);
                }
                break;
            case 10:
                C7639sQ c7639sQ11 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ11.F()) {
                    c7639sQ11.V();
                } else {
                    String strI4 = AbstractC5952m63.i(R.string.toolsui_sites_checking_plan, c7639sQ11);
                    C4506gi.a.a();
                    DA2.b(strI4, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f), c7639sQ11, 0, 0, 65530);
                }
                break;
            case 11:
                C7639sQ c7639sQ12 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ12.F()) {
                    c7639sQ12.V();
                } else {
                    String strI5 = AbstractC5952m63.i(R.string.toolsui_sites_licence_needed, c7639sQ12);
                    C4506gi c4506gi = C4506gi.a;
                    c4506gi.a();
                    DA2.b(strI5, null, C4506gi.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.L(), c7639sQ12, 0, 0, 65530);
                    String strH = AbstractC7896tN0.h(C2527Yh1.b, 4, c7639sQ12, R.string.toolsui_sites_licence_body, c7639sQ12);
                    c4506gi.a();
                    DA2.b(strH, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f), c7639sQ12, 0, 0, 65530);
                }
                break;
            case 12:
                C7639sQ c7639sQ13 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ13.F()) {
                    c7639sQ13.V();
                } else {
                    AbstractC4738ha3.b(48, c7639sQ13, null, true);
                }
                break;
            case TYPE_UINT32_VALUE:
                C7639sQ c7639sQ14 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ14.F()) {
                    c7639sQ14.V();
                } else {
                    DA2.b(AbstractC5952m63.i(R.string.settings_safety_social_handle_placeholder, c7639sQ14), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ14, 0, 0, 131070);
                }
                break;
            case TYPE_ENUM_VALUE:
                C7639sQ c7639sQ15 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ15.F()) {
                    c7639sQ15.V();
                } else {
                    DA2.b(AbstractC5952m63.i(R.string.settings_safety_social_tone_placeholder, c7639sQ15), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ15, 0, 0, 131070);
                }
                break;
            case TYPE_SFIXED32_VALUE:
                C7639sQ c7639sQ16 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ16.F()) {
                    c7639sQ16.V();
                } else {
                    DA2.b("08:00", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ16, 6, 0, 131070);
                }
                break;
            case 16:
                C7639sQ c7639sQ17 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ17.F()) {
                    c7639sQ17.V();
                } else {
                    DA2.b(AbstractC5952m63.i(R.string.settings_safety_sos_priority_label, c7639sQ17), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ17, 0, 0, 131070);
                }
                break;
            case TYPE_SINT32_VALUE:
                C7639sQ c7639sQ18 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ18.F()) {
                    c7639sQ18.V();
                } else {
                    DA2.b(AbstractC5952m63.i(R.string.settings_safety_sos_name_placeholder, c7639sQ18), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ18, 0, 0, 131070);
                }
                break;
            case TYPE_SINT64_VALUE:
                C7639sQ c7639sQ19 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ19.F()) {
                    c7639sQ19.V();
                } else {
                    DA2.b(AbstractC5952m63.i(R.string.settings_safety_sos_phone_placeholder, c7639sQ19), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ19, 0, 0, 131070);
                }
                break;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                C7639sQ c7639sQ20 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ20.F()) {
                    c7639sQ20.V();
                } else {
                    DA2.b(AbstractC5952m63.i(R.string.settings_voice_subagents_delete_title, c7639sQ20), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ20, 0, 0, 131070);
                }
                break;
            case 20:
                C7639sQ c7639sQ21 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ21.F()) {
                    c7639sQ21.V();
                } else {
                    C6986pz0 c6986pz0A = P53.a();
                    String strI6 = AbstractC5952m63.i(R.string.settings_voice_subagents_edit_provider, c7639sQ21);
                    C4506gi.a.a();
                    AbstractC3760dw0.a(c6986pz0A, strI6, d.l(C2527Yh1.b, 18), C4506gi.c().p, c7639sQ21, 384, 0);
                }
                break;
            case 21:
                C7639sQ c7639sQ22 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ22.F()) {
                    c7639sQ22.V();
                } else {
                    C6986pz0 c6986pz0B2 = AbstractC6726p03.B();
                    String strI7 = AbstractC5952m63.i(R.string.settings_voice_subagents_delete_provider, c7639sQ22);
                    C4506gi.a.a();
                    AbstractC3760dw0.a(c6986pz0B2, strI7, d.l(C2527Yh1.b, 18), C4506gi.c().k, c7639sQ22, 384, 0);
                }
                break;
            case 22:
                C7639sQ c7639sQ23 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ23.F()) {
                    c7639sQ23.V();
                } else {
                    DA2.b(AbstractC5952m63.i(R.string.settings_voice_subagents_tag_hint, c7639sQ23), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ23, 0, 0, 131070);
                }
                break;
            case 23:
                C7639sQ c7639sQ24 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ24.F()) {
                    c7639sQ24.V();
                } else {
                    DA2.b(AbstractC5952m63.i(R.string.settings_voice_common_base_url_hint, c7639sQ24), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ24, 0, 0, 131070);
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
                } else {
                    AbstractC5927m13.a(0.0f, 0, 7, 0L, c7639sQ26, null);
                }
                break;
            case 26:
                C7639sQ c7639sQ27 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c7639sQ27.F()) {
                    c7639sQ27.V();
                } else {
                    AbstractC5927m13.a(0.0f, 0, 7, 0L, c7639sQ27, null);
                }
                break;
            case 27:
                C7639sQ c7639sQ28 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c7639sQ28.F()) {
                    c7639sQ28.V();
                } else {
                    AbstractC5927m13.a(0.0f, 0, 7, 0L, c7639sQ28, null);
                }
                break;
            case 28:
                C7639sQ c7639sQ29 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ29.F()) {
                    c7639sQ29.V();
                } else {
                    String strI8 = AbstractC5952m63.i(R.string.shell_agents_pick_auto, c7639sQ29);
                    ZA2 za2G = C8289uq0.G(16.0f, C1794Rg0.X, 0.0f);
                    C4506gi.a.a();
                    DA2.b(strI8, null, C4506gi.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2G, c7639sQ29, 0, 0, 65530);
                }
                break;
            default:
                C7639sQ c7639sQ30 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ30.F()) {
                    c7639sQ30.V();
                } else {
                    DA2.b("https://api.example.com/v1", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ30, 6, 0, 131070);
                }
                break;
        }
        return UG2.a;
    }
}
