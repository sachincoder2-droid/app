package defpackage;

import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;

/* JADX INFO: loaded from: classes.dex */
public final class VO extends HH0 implements InterfaceC0555Fi0 {
    public static final VO Q = new VO(2, 0);
    public static final VO R = new VO(2, 1);
    public static final VO S = new VO(2, 2);
    public static final VO T = new VO(2, 3);
    public static final VO U = new VO(2, 4);
    public static final VO V = new VO(2, 5);
    public static final VO W = new VO(2, 6);
    public static final VO X = new VO(2, 7);
    public static final VO Y = new VO(2, 8);
    public static final VO Z = new VO(2, 9);
    public static final VO a0 = new VO(2, 10);
    public static final VO b0 = new VO(2, 11);
    public static final VO c0 = new VO(2, 12);
    public static final VO d0 = new VO(2, 13);
    public static final VO e0 = new VO(2, 14);
    public static final VO f0 = new VO(2, 15);
    public static final VO g0 = new VO(2, 16);
    public static final VO h0 = new VO(2, 17);
    public static final VO i0 = new VO(2, 18);
    public static final VO j0 = new VO(2, 19);
    public static final VO k0 = new VO(2, 20);
    public static final VO l0 = new VO(2, 21);
    public static final VO m0 = new VO(2, 22);
    public static final VO n0 = new VO(2, 23);
    public static final VO o0 = new VO(2, 24);
    public static final VO p0 = new VO(2, 25);
    public static final VO q0 = new VO(2, 26);
    public static final VO r0 = new VO(2, 27);
    public static final VO s0 = new VO(2, 28);
    public static final VO t0 = new VO(2, 29);
    public final /* synthetic */ int P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ VO(int i, int i2) {
        super(i);
        this.P = i2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        switch (this.P) {
            case 0:
                C7639sQ c7639sQ = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c7639sQ.F()) {
                    c7639sQ.V();
                } else {
                    C8024tr.a.a(null, 0.0f, 0.0f, null, 0L, c7639sQ, 196608, 31);
                }
                break;
            case 1:
                C7639sQ c7639sQ2 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c7639sQ2.F()) {
                    c7639sQ2.V();
                }
                break;
            case 2:
                C7639sQ c7639sQ3 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ3.F()) {
                    c7639sQ3.V();
                } else {
                    DA2.b(AbstractC5952m63.i(R.string.toolsui_num_source_req, c7639sQ3), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ3, 0, 0, 131070);
                }
                break;
            case 3:
                C7639sQ c7639sQ4 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ4.F()) {
                    c7639sQ4.V();
                } else {
                    DA2.b(AbstractC5952m63.i(R.string.toolsui_num_channel, c7639sQ4), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ4, 0, 0, 131070);
                }
                break;
            case 4:
                C7639sQ c7639sQ5 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ5.F()) {
                    c7639sQ5.V();
                } else {
                    DA2.b(AbstractC5952m63.i(R.string.toolsui_pc_email, c7639sQ5), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ5, 0, 0, 131070);
                }
                break;
            case 5:
                C7639sQ c7639sQ6 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ6.F()) {
                    c7639sQ6.V();
                } else {
                    DA2.b(AbstractC5952m63.i(R.string.toolsui_pc_password, c7639sQ6), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ6, 0, 0, 131070);
                }
                break;
            case 6:
                C7639sQ c7639sQ7 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ7.F()) {
                    c7639sQ7.V();
                } else {
                    DA2.b(AbstractC5952m63.i(R.string.toolsui_pc_code6, c7639sQ7), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ7, 0, 0, 131070);
                }
                break;
            case 7:
                C7639sQ c7639sQ8 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ8.F()) {
                    c7639sQ8.V();
                } else {
                    DA2.b(AbstractC5952m63.i(R.string.toolsui_common_new_password, c7639sQ8), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ8, 0, 0, 131070);
                }
                break;
            case 8:
                C7639sQ c7639sQ9 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ9.F()) {
                    c7639sQ9.V();
                } else {
                    DA2.b(AbstractC5952m63.i(R.string.toolsui_pc_ask_hint, c7639sQ9), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ9, 0, 0, 131070);
                }
                break;
            case 9:
                C7639sQ c7639sQ10 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ10.F()) {
                    c7639sQ10.V();
                } else {
                    MD1.j(6, c7639sQ10, "0");
                }
                break;
            case 10:
                C7639sQ c7639sQ11 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ11.F()) {
                    c7639sQ11.V();
                } else {
                    DA2.b(AbstractC5952m63.i(R.string.toolsui_play_report_note, c7639sQ11), null, C0247Cj0.j, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, AbstractC0143Bj0.J, c7639sQ11, 0, 1572864, 65530);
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
                    C8024tr.a.a(null, 0.0f, 0.0f, null, C0247Cj0.h, c7639sQ13, 196608, 15);
                }
                break;
            case TYPE_UINT32_VALUE:
                C7639sQ c7639sQ14 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ14.F()) {
                    c7639sQ14.V();
                } else {
                    DA2.b(AbstractC5952m63.i(R.string.settings_safety_applock_rec_code, c7639sQ14), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ14, 0, 0, 131070);
                }
                break;
            case TYPE_ENUM_VALUE:
                C7639sQ c7639sQ15 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ15.F()) {
                    c7639sQ15.V();
                } else {
                    DA2.b(AbstractC5952m63.i(R.string.settings_safety_applock_rec_new_account_password, c7639sQ15), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ15, 0, 0, 131070);
                }
                break;
            case TYPE_SFIXED32_VALUE:
                C7639sQ c7639sQ16 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ16.F()) {
                    c7639sQ16.V();
                } else {
                    DA2.b(AbstractC5952m63.i(R.string.settings_safety_applock_rec_email, c7639sQ16), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ16, 0, 0, 131070);
                }
                break;
            case 16:
                C7639sQ c7639sQ17 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ17.F()) {
                    c7639sQ17.V();
                } else {
                    DA2.b(AbstractC5952m63.i(R.string.settings_safety_applock_rec_password, c7639sQ17), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ17, 0, 0, 131070);
                }
                break;
            case TYPE_SINT32_VALUE:
                C7639sQ c7639sQ18 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ18.F()) {
                    c7639sQ18.V();
                } else {
                    DA2.b(AbstractC5952m63.i(R.string.settings_safety_applock_rec_email, c7639sQ18), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ18, 0, 0, 131070);
                }
                break;
            case TYPE_SINT64_VALUE:
                C7639sQ c7639sQ19 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c7639sQ19.F()) {
                    c7639sQ19.V();
                }
                break;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                C7639sQ c7639sQ20 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c7639sQ20.F()) {
                    c7639sQ20.V();
                }
                break;
            case 20:
                C7639sQ c7639sQ21 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c7639sQ21.F()) {
                    c7639sQ21.V();
                }
                break;
            case 21:
                C7639sQ c7639sQ22 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c7639sQ22.F()) {
                    c7639sQ22.V();
                }
                break;
            case 22:
                C7639sQ c7639sQ23 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ23.F()) {
                    c7639sQ23.V();
                } else {
                    DA2.b(AbstractC5952m63.i(R.string.settings_safety_screenlock_pin_placeholder, c7639sQ23), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ23, 0, 0, 131070);
                }
                break;
            case 23:
                C7639sQ c7639sQ24 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ24.F()) {
                    c7639sQ24.V();
                } else {
                    AbstractC3760dw0.a(AbstractC6726p03.v(), AbstractC5952m63.i(R.string.settings_core_search_clear, c7639sQ24), d.l(C2527Yh1.b, 20), 0L, c7639sQ24, 384, 8);
                }
                break;
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                C7639sQ c7639sQ25 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ25.F()) {
                    c7639sQ25.V();
                } else {
                    DA2.b(AbstractC5952m63.i(R.string.settings_core_search_hint, c7639sQ25), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, null, c7639sQ25, 0, 3072, 122878);
                }
                break;
            case 25:
                C7639sQ c7639sQ26 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ26.F()) {
                    c7639sQ26.V();
                } else {
                    AbstractC3760dw0.a(Dh3.b(), null, d.l(C2527Yh1.b, 20), 0L, c7639sQ26, 432, 8);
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
                    DA2.b(AbstractC5952m63.i(R.string.settings_core_personal_name_reserved, c7639sQ28), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ28, 0, 0, 131070);
                }
                break;
            case 28:
                C7639sQ c7639sQ29 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ29.F()) {
                    c7639sQ29.V();
                } else {
                    DA2.b("{name} abhi drive kar rahe hain, isliye call nahi utha paye. Free hote hi call back karenge. - Maya (auto reply)", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ29, 6, 0, 131070);
                }
                break;
            default:
                C7639sQ c7639sQ30 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ30.F()) {
                    c7639sQ30.V();
                } else {
                    DA2.b(AbstractC5952m63.i(R.string.settings_core_personal_name_hint, c7639sQ30), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ30, 0, 0, 131070);
                }
                break;
        }
        return UG2.a;
    }
}
