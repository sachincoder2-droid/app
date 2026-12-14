package defpackage;

import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;

/* JADX INFO: renamed from: uO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8167uO extends HH0 implements InterfaceC0659Gi0 {
    public static final C8167uO Q = new C8167uO(3, 0);
    public static final C8167uO R = new C8167uO(3, 1);
    public static final C8167uO S = new C8167uO(3, 2);
    public static final C8167uO T = new C8167uO(3, 3);
    public static final C8167uO U = new C8167uO(3, 4);
    public static final C8167uO V = new C8167uO(3, 5);
    public static final C8167uO W = new C8167uO(3, 6);
    public static final C8167uO X = new C8167uO(3, 7);
    public static final C8167uO Y = new C8167uO(3, 8);
    public static final C8167uO Z = new C8167uO(3, 9);
    public static final C8167uO a0 = new C8167uO(3, 10);
    public static final C8167uO b0 = new C8167uO(3, 11);
    public static final C8167uO c0 = new C8167uO(3, 12);
    public static final C8167uO d0 = new C8167uO(3, 13);
    public static final C8167uO e0 = new C8167uO(3, 14);
    public static final C8167uO f0 = new C8167uO(3, 15);
    public static final C8167uO g0 = new C8167uO(3, 16);
    public static final C8167uO h0 = new C8167uO(3, 17);
    public static final C8167uO i0 = new C8167uO(3, 18);
    public static final C8167uO j0 = new C8167uO(3, 19);
    public static final C8167uO k0 = new C8167uO(3, 20);
    public static final C8167uO l0 = new C8167uO(3, 21);
    public static final C8167uO m0 = new C8167uO(3, 22);
    public static final C8167uO n0 = new C8167uO(3, 23);
    public static final C8167uO o0 = new C8167uO(3, 24);
    public static final C8167uO p0 = new C8167uO(3, 25);
    public static final C8167uO q0 = new C8167uO(3, 26);
    public static final C8167uO r0 = new C8167uO(3, 27);
    public static final C8167uO s0 = new C8167uO(3, 28);
    public static final C8167uO t0 = new C8167uO(3, 29);
    public final /* synthetic */ int P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C8167uO(int i, int i2) {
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
                    DA2.b(AbstractC5952m63.i(R.string.settings_safety_common_next, c7639sQ), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ, 0, 0, 131070);
                }
                break;
            case 1:
                C7639sQ c7639sQ2 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ2.F()) {
                    c7639sQ2.V();
                } else {
                    String strI = AbstractC5952m63.i(R.string.settings_safety_common_cancel, c7639sQ2);
                    C4506gi.a.a();
                    DA2.b(strI, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ2, 0, 0, 131066);
                }
                break;
            case 2:
                C7639sQ c7639sQ3 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ3.F()) {
                    c7639sQ3.V();
                } else {
                    String strI2 = AbstractC5952m63.i(R.string.settings_safety_capture_open_phone_settings, c7639sQ3);
                    C4506gi.a.a();
                    DA2.b(strI2, null, C4506gi.c().k, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ3, 0, 0, 131066);
                }
                break;
            case 3:
                C7639sQ c7639sQ4 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ4.F()) {
                    c7639sQ4.V();
                } else {
                    DA2.b(AbstractC5952m63.i(R.string.settings_safety_capture_flip, c7639sQ4), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ4, 0, 0, 131070);
                }
                break;
            case 4:
                C7639sQ c7639sQ5 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ5.F()) {
                    c7639sQ5.V();
                } else {
                    DA2.b(AbstractC5952m63.i(R.string.settings_safety_lock_try_again, c7639sQ5), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ5, 0, 0, 131070);
                }
                break;
            case 5:
                C7639sQ c7639sQ6 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ6.F()) {
                    c7639sQ6.V();
                } else {
                    DA2.b(AbstractC5952m63.i(R.string.settings_safety_common_done, c7639sQ6), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ6, 0, 0, 131070);
                }
                break;
            case 6:
                C7639sQ c7639sQ7 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ7.F()) {
                    c7639sQ7.V();
                } else {
                    DA2.b(AbstractC5952m63.i(R.string.settings_safety_common_cancel, c7639sQ7), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ7, 0, 0, 131070);
                }
                break;
            case 7:
                C7639sQ c7639sQ8 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ8.F()) {
                    c7639sQ8.V();
                } else {
                    String strI3 = AbstractC5952m63.i(R.string.settings_safety_common_cancel, c7639sQ8);
                    C4506gi.a.a();
                    DA2.b(strI3, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ8, 0, 0, 131066);
                }
                break;
            case 8:
                C7639sQ c7639sQ9 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ9.F()) {
                    c7639sQ9.V();
                } else {
                    String strI4 = AbstractC5952m63.i(R.string.settings_safety_common_retry, c7639sQ9);
                    C4506gi.a.a();
                    DA2.b(strI4, null, C4506gi.c().k, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ9, 0, 0, 131066);
                }
                break;
            case 9:
                C7639sQ c7639sQ10 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ10.F()) {
                    c7639sQ10.V();
                } else {
                    String strI5 = AbstractC5952m63.i(R.string.settings_safety_common_cancel, c7639sQ10);
                    C4506gi.a.a();
                    DA2.b(strI5, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ10, 0, 0, 131066);
                }
                break;
            case 10:
                C7639sQ c7639sQ11 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ11.F()) {
                    c7639sQ11.V();
                } else {
                    String strI6 = AbstractC5952m63.i(R.string.settings_safety_common_allow, c7639sQ11);
                    C4506gi.a.a();
                    DA2.b(strI6, null, C4506gi.c().k, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ11, 0, 0, 131066);
                }
                break;
            case 11:
                C7639sQ c7639sQ12 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ12.F()) {
                    c7639sQ12.V();
                } else {
                    DA2.b(AbstractC5952m63.i(R.string.settings_safety_ffeat_watch_start, c7639sQ12), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ12, 0, 0, 131070);
                }
                break;
            case 12:
                C7639sQ c7639sQ13 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ13.F()) {
                    c7639sQ13.V();
                } else {
                    DA2.b(AbstractC5952m63.i(R.string.settings_safety_ffeat_gallery_allow, c7639sQ13), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ13, 0, 0, 131070);
                }
                break;
            case TYPE_UINT32_VALUE:
                C7639sQ c7639sQ14 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ14.F()) {
                    c7639sQ14.V();
                } else {
                    String strI7 = AbstractC5952m63.i(R.string.settings_safety_common_stop, c7639sQ14);
                    C4506gi.a.a();
                    DA2.b(strI7, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ14, 0, 0, 131066);
                }
                break;
            case TYPE_ENUM_VALUE:
                C7639sQ c7639sQ15 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ15.F()) {
                    c7639sQ15.V();
                } else {
                    DA2.b(AbstractC5952m63.i(R.string.settings_safety_lock_try_again, c7639sQ15), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ15, 0, 0, 131070);
                }
                break;
            case TYPE_SFIXED32_VALUE:
                C7639sQ c7639sQ16 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ16.F()) {
                    c7639sQ16.V();
                } else {
                    DA2.b(AbstractC5952m63.i(R.string.settings_safety_lock_use_pin, c7639sQ16), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ16, 0, 0, 131070);
                }
                break;
            case 16:
                C7639sQ c7639sQ17 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ17.F()) {
                    c7639sQ17.V();
                } else {
                    DA2.b(AbstractC5952m63.i(R.string.settings_safety_lock_open_anyway, c7639sQ17), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ17, 0, 0, 131070);
                }
                break;
            case TYPE_SINT32_VALUE:
                C7639sQ c7639sQ18 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ18.F()) {
                    c7639sQ18.V();
                } else {
                    String strI8 = AbstractC5952m63.i(R.string.settings_safety_common_cancel, c7639sQ18);
                    C4506gi.a.a();
                    DA2.b(strI8, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ18, 0, 0, 131066);
                }
                break;
            case TYPE_SINT64_VALUE:
                C7639sQ c7639sQ19 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ19.F()) {
                    c7639sQ19.V();
                } else {
                    String strI9 = AbstractC5952m63.i(R.string.settings_safety_flset_open_a11y, c7639sQ19);
                    C4506gi.a.a();
                    DA2.b(strI9, null, C4506gi.c().k, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ19, 0, 0, 131066);
                }
                break;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                C7639sQ c7639sQ20 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ20.F()) {
                    c7639sQ20.V();
                } else {
                    DA2.b(AbstractC5952m63.i(R.string.settings_safety_common_cancel, c7639sQ20), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ20, 0, 0, 131070);
                }
                break;
            case 20:
                C7639sQ c7639sQ21 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ21.F()) {
                    c7639sQ21.V();
                } else {
                    C6986pz0 c6986pz0L = AbstractC6726p03.l();
                    C2527Yh1 c2527Yh1 = C2527Yh1.b;
                    AbstractC3760dw0.a(c6986pz0L, null, d.l(c2527Yh1, 18), 0L, c7639sQ21, 432, 8);
                    DA2.b(NK.f(c2527Yh1, 6, c7639sQ21, R.string.settings_safety_faces_live_test, c7639sQ21), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ21, 0, 0, 131070);
                }
                break;
            case 21:
                C7639sQ c7639sQ22 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ22.F()) {
                    c7639sQ22.V();
                } else {
                    String strI10 = AbstractC5952m63.i(R.string.settings_safety_common_remove, c7639sQ22);
                    C4506gi.a.a();
                    DA2.b(strI10, null, C4506gi.c().o, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ22, 0, 0, 131066);
                }
                break;
            case 22:
                C7639sQ c7639sQ23 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ23.F()) {
                    c7639sQ23.V();
                } else {
                    DA2.b(AbstractC5952m63.i(R.string.settings_safety_common_cancel, c7639sQ23), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ23, 0, 0, 131070);
                }
                break;
            case 23:
                C7639sQ c7639sQ24 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ24.F()) {
                    c7639sQ24.V();
                } else {
                    String strI11 = AbstractC5952m63.i(R.string.settings_safety_common_delete, c7639sQ24);
                    C4506gi.a.a();
                    DA2.b(strI11, null, C4506gi.c().o, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ24, 0, 0, 131066);
                }
                break;
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                C7639sQ c7639sQ25 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ25.F()) {
                    c7639sQ25.V();
                } else {
                    DA2.b(AbstractC5952m63.i(R.string.settings_safety_common_cancel, c7639sQ25), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ25, 0, 0, 131070);
                }
                break;
            case 25:
                C7639sQ c7639sQ26 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ26.F()) {
                    c7639sQ26.V();
                } else {
                    DA2.b(AbstractC5952m63.i(R.string.settings_safety_common_next, c7639sQ26), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ26, 0, 0, 131070);
                }
                break;
            case 26:
                C7639sQ c7639sQ27 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ27.F()) {
                    c7639sQ27.V();
                } else {
                    String strI12 = AbstractC5952m63.i(R.string.settings_safety_common_cancel, c7639sQ27);
                    C4506gi.a.a();
                    DA2.b(strI12, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ27, 0, 0, 131066);
                }
                break;
            case 27:
                C7639sQ c7639sQ28 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ28.F()) {
                    c7639sQ28.V();
                } else {
                    DA2.b(AbstractC5952m63.i(R.string.settings_safety_common_cancel, c7639sQ28), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ28, 0, 0, 131070);
                }
                break;
            case 28:
                C7639sQ c7639sQ29 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ29.F()) {
                    c7639sQ29.V();
                } else {
                    String strI13 = AbstractC5952m63.i(R.string.settings_safety_common_retry, c7639sQ29);
                    C4506gi.a.a();
                    DA2.b(strI13, null, C4506gi.c().k, 0L, null, C1794Rg0.V, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ29, 196608, 0, 131034);
                }
                break;
            default:
                C7639sQ c7639sQ30 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ30.F()) {
                    c7639sQ30.V();
                } else {
                    String strI14 = AbstractC5952m63.i(R.string.settings_safety_faces_model_download_now, c7639sQ30);
                    C4506gi.a.a();
                    DA2.b(strI14, null, C4506gi.c().k, 0L, null, C1794Rg0.V, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ30, 196608, 0, 131034);
                }
                break;
        }
        return UG2.a;
    }
}
