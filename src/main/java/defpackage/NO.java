package defpackage;

import androidx.compose.foundation.layout.a;
import com.getmaya.android.R;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;

/* JADX INFO: loaded from: classes.dex */
public final class NO extends HH0 implements InterfaceC0659Gi0 {
    public static final NO Q = new NO(3, 0);
    public static final NO R = new NO(3, 1);
    public static final NO S = new NO(3, 2);
    public static final NO T = new NO(3, 3);
    public static final NO U = new NO(3, 4);
    public static final NO V = new NO(3, 5);
    public static final NO W = new NO(3, 6);
    public static final NO X = new NO(3, 7);
    public static final NO Y = new NO(3, 8);
    public static final NO Z = new NO(3, 9);
    public static final NO a0 = new NO(3, 10);
    public static final NO b0 = new NO(3, 11);
    public static final NO c0 = new NO(3, 12);
    public static final NO d0 = new NO(3, 13);
    public static final NO e0 = new NO(3, 14);
    public static final NO f0 = new NO(3, 15);
    public static final NO g0 = new NO(3, 16);
    public static final NO h0 = new NO(3, 17);
    public static final NO i0 = new NO(3, 18);
    public static final NO j0 = new NO(3, 19);
    public static final NO k0 = new NO(3, 20);
    public static final NO l0 = new NO(3, 21);
    public static final NO m0 = new NO(3, 22);
    public static final NO n0 = new NO(3, 23);
    public static final NO o0 = new NO(3, 24);
    public static final NO p0 = new NO(3, 25);
    public static final NO q0 = new NO(3, 26);
    public static final NO r0 = new NO(3, 27);
    public static final NO s0 = new NO(3, 28);
    public static final NO t0 = new NO(3, 29);
    public final /* synthetic */ int P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ NO(int i, int i2) {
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
                    DA2.b(AbstractC5952m63.i(R.string.toolsui_mkt_write_this, c7639sQ), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ, 0, 0, 131070);
                }
                return UG2.a;
            case 1:
                C7639sQ c7639sQ2 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ2.F()) {
                    c7639sQ2.V();
                } else {
                    String strI = AbstractC5952m63.i(R.string.toolsui_common_remove, c7639sQ2);
                    C4506gi.a.a();
                    DA2.b(strI, null, C4506gi.c().o, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ2, 0, 0, 131066);
                }
                return UG2.a;
            case 2:
                C7639sQ c7639sQ3 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ3.F()) {
                    c7639sQ3.V();
                } else {
                    DA2.b(AbstractC5952m63.i(R.string.toolsui_common_copy, c7639sQ3), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ3, 0, 0, 131070);
                }
                return UG2.a;
            case 3:
                C7639sQ c7639sQ4 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ4.F()) {
                    c7639sQ4.V();
                } else {
                    String strI2 = AbstractC5952m63.i(R.string.toolsui_mkt_use, c7639sQ4);
                    ZA2 za2L = C6536oI.L();
                    C4506gi.a.a();
                    DA2.b(strI2, null, C4506gi.c().k, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2L, c7639sQ4, 0, 0, 65530);
                }
                return UG2.a;
            case 4:
                C7639sQ c7639sQ5 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ5.F()) {
                    c7639sQ5.V();
                } else {
                    DA2.b(AbstractC5952m63.i(R.string.toolsui_common_share, c7639sQ5), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ5, 0, 0, 131070);
                }
                return UG2.a;
            case 5:
                C7639sQ c7639sQ6 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ6.F()) {
                    c7639sQ6.V();
                } else {
                    DA2.b(AbstractC5952m63.i(R.string.toolsui_mkt_ask_write_it, c7639sQ6), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ6, 0, 0, 131070);
                }
                return UG2.a;
            case 6:
                C7639sQ c7639sQ7 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ7.F()) {
                    c7639sQ7.V();
                } else {
                    DA2.b(AbstractC5952m63.i(R.string.toolsui_mkt_schedule, c7639sQ7), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ7, 0, 0, 131070);
                }
                return UG2.a;
            case 7:
                C7639sQ c7639sQ8 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ8.F()) {
                    c7639sQ8.V();
                } else {
                    DA2.b(AbstractC5952m63.i(R.string.toolsui_mkt_mark_published, c7639sQ8), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ8, 0, 0, 131070);
                }
                return UG2.a;
            case 8:
                C7639sQ c7639sQ9 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ9.F()) {
                    c7639sQ9.V();
                } else {
                    DA2.b(AbstractC5952m63.i(R.string.toolsui_mkt_mark_published, c7639sQ9), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ9, 0, 0, 131070);
                }
                return UG2.a;
            case 9:
                C7639sQ c7639sQ10 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ10.F()) {
                    c7639sQ10.V();
                } else {
                    DA2.b(AbstractC5952m63.i(R.string.toolsui_mkt_back_to_draft, c7639sQ10), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ10, 0, 0, 131070);
                }
                return UG2.a;
            case 10:
                C7639sQ c7639sQ11 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ11.F()) {
                    c7639sQ11.V();
                } else {
                    String strI3 = AbstractC5952m63.i(R.string.toolsui_common_delete, c7639sQ11);
                    C4506gi.a.a();
                    DA2.b(strI3, null, C4506gi.c().o, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ11, 0, 0, 131066);
                }
                return UG2.a;
            case 11:
                C7639sQ c7639sQ12 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ12.F()) {
                    c7639sQ12.V();
                } else {
                    DA2.b(AbstractC5952m63.i(R.string.toolsui_common_close, c7639sQ12), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ12, 0, 0, 131070);
                }
                return UG2.a;
            case 12:
                C7639sQ c7639sQ13 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ13.F()) {
                    c7639sQ13.V();
                } else {
                    String strI4 = AbstractC5952m63.i(R.string.toolsui_common_delete, c7639sQ13);
                    ZA2 za2L2 = C6536oI.L();
                    C4506gi.a.a();
                    DA2.b(strI4, null, C4506gi.c().o, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2L2, c7639sQ13, 0, 0, 65530);
                }
                return UG2.a;
            case TYPE_UINT32_VALUE:
                C7639sQ c7639sQ14 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ14.F()) {
                    c7639sQ14.V();
                } else {
                    String strI5 = AbstractC5952m63.i(R.string.toolsui_common_delete, c7639sQ14);
                    C4506gi.a.a();
                    DA2.b(strI5, null, C4506gi.c().o, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ14, 0, 0, 131066);
                }
                return UG2.a;
            case TYPE_ENUM_VALUE:
                C7639sQ c7639sQ15 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ15.F()) {
                    c7639sQ15.V();
                } else {
                    DA2.b(AbstractC5952m63.i(R.string.toolsui_common_cancel, c7639sQ15), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ15, 0, 0, 131070);
                }
                return UG2.a;
            case TYPE_SFIXED32_VALUE:
                C7639sQ c7639sQ16 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ16.F()) {
                    c7639sQ16.V();
                } else {
                    DA2.b(AbstractC5952m63.i(R.string.toolsui_mkt_create, c7639sQ16), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ16, 0, 0, 131070);
                }
                return UG2.a;
            case 16:
                C7639sQ c7639sQ17 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ17.F()) {
                    c7639sQ17.V();
                } else {
                    DA2.b(AbstractC5952m63.i(R.string.toolsui_common_cancel, c7639sQ17), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ17, 0, 0, 131070);
                }
                return UG2.a;
            case TYPE_SINT32_VALUE:
                C7639sQ c7639sQ18 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ18.F()) {
                    c7639sQ18.V();
                } else {
                    String strI6 = AbstractC5952m63.i(R.string.shell_app_forget_yes, c7639sQ18);
                    C4506gi.a.a();
                    DA2.b(strI6, null, C4506gi.c().o, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ18, 0, 0, 131066);
                }
                return UG2.a;
            case TYPE_SINT64_VALUE:
                C7639sQ c7639sQ19 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ19.F()) {
                    c7639sQ19.V();
                } else {
                    DA2.b(AbstractC5952m63.i(R.string.shell_app_forget_keep, c7639sQ19), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ19, 0, 0, 131070);
                }
                return UG2.a;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                C7639sQ c7639sQ20 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ20.F()) {
                    c7639sQ20.V();
                } else {
                    String strI7 = AbstractC5952m63.i(R.string.shell_common_activate, c7639sQ20);
                    C4506gi.a.a();
                    DA2.b(strI7, null, C4506gi.c().k, 0L, null, C1794Rg0.V, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ20, 196608, 0, 131034);
                }
                return UG2.a;
            case 20:
                C7639sQ c7639sQ21 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ21.F()) {
                    c7639sQ21.V();
                } else {
                    DA2.b(AbstractC5952m63.i(R.string.shell_common_activate_license, c7639sQ21), null, 0L, 0L, null, C1794Rg0.V, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ21, 196608, 0, 131038);
                }
                return UG2.a;
            case 21:
                C7639sQ c7639sQ22 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ22.F()) {
                    c7639sQ22.V();
                } else {
                    DA2.b(AbstractC5952m63.i(R.string.shell_common_try_again, c7639sQ22), null, 0L, 0L, null, C1794Rg0.V, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ22, 196608, 0, 131038);
                }
                return UG2.a;
            case 22:
                C7639sQ c7639sQ23 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ23.F()) {
                    c7639sQ23.V();
                } else {
                    String strI8 = AbstractC5952m63.i(R.string.shell_common_contact_support, c7639sQ23);
                    C4506gi.a.a();
                    DA2.b(strI8, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f), c7639sQ23, 0, 0, 65530);
                }
                return UG2.a;
            case 23:
                C7639sQ c7639sQ24 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ24.F()) {
                    c7639sQ24.V();
                } else {
                    DA2.b(AbstractC5952m63.i(R.string.shell_common_install, c7639sQ24), null, 0L, 0L, null, C1794Rg0.V, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ24, 196608, 0, 131038);
                }
                return UG2.a;
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                C7639sQ c7639sQ25 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ25.F()) {
                    c7639sQ25.V();
                } else {
                    String strI9 = AbstractC5952m63.i(R.string.shell_common_later, c7639sQ25);
                    C4506gi.a.a();
                    DA2.b(strI9, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ25, 0, 0, 131066);
                }
                return UG2.a;
            case 25:
                C7639sQ c7639sQ26 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ26.F()) {
                    c7639sQ26.V();
                } else {
                    DA2.b(AbstractC5952m63.i(R.string.shell_common_retry, c7639sQ26), null, 0L, 0L, null, C1794Rg0.V, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ26, 196608, 0, 131038);
                }
                return UG2.a;
            case 26:
                C7639sQ c7639sQ27 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ27.F()) {
                    c7639sQ27.V();
                } else {
                    String strH = AbstractC1329Mu.h(" + ", AbstractC5952m63.i(R.string.toolsui_home_add_bt, c7639sQ27));
                    C4506gi.a.a();
                    DA2.b(strH, null, C4506gi.c().l, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ27, 0, 0, 131066);
                }
                return UG2.a;
            case 27:
                C7639sQ c7639sQ28 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ28.F()) {
                    c7639sQ28.V();
                } else {
                    C2527Yh1 c2527Yh1 = C2527Yh1.b;
                    InterfaceC3170bi1 interfaceC3170bi1M = a.m(c2527Yh1, 20);
                    MM mmA = KM.a(AbstractC8255ui.c, C8289uq0.a0, c7639sQ28, 0);
                    int i = c7639sQ28.P;
                    AB1 ab1N = c7639sQ28.n();
                    InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ28, interfaceC3170bi1M);
                    InterfaceC5228jQ.g.getClass();
                    C4643hD0 c4643hD0 = C4962iQ.b;
                    if (!(c7639sQ28.a instanceof InterfaceC5041ii)) {
                        AbstractC2904ai3.m();
                        throw null;
                    }
                    c7639sQ28.f0();
                    if (c7639sQ28.O) {
                        c7639sQ28.m(c4643hD0);
                    } else {
                        c7639sQ28.o0();
                    }
                    Ve3.g(c7639sQ28, C4962iQ.f, mmA);
                    Ve3.g(c7639sQ28, C4962iQ.e, ab1N);
                    MP mp = C4962iQ.g;
                    if (c7639sQ28.O || !AbstractC2894ag3.b(c7639sQ28.Q(), Integer.valueOf(i))) {
                        AbstractC6494o8.n(i, c7639sQ28, i, mp);
                    }
                    Ve3.g(c7639sQ28, C4962iQ.d, interfaceC3170bi1C);
                    String strI10 = AbstractC5952m63.i(R.string.toolsui_home_empty, c7639sQ28);
                    C4506gi c4506gi = C4506gi.a;
                    c4506gi.a();
                    DA2.b(strI10, null, C4506gi.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.L(), c7639sQ28, 0, 0, 65530);
                    String strH2 = AbstractC7896tN0.h(c2527Yh1, 4, c7639sQ28, R.string.toolsui_home_empty_body, c7639sQ28);
                    c4506gi.a();
                    DA2.b(strH2, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f), c7639sQ28, 0, 0, 65530);
                    c7639sQ28.r(true);
                }
                return UG2.a;
            case 28:
                C7639sQ c7639sQ29 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ29.F()) {
                    c7639sQ29.V();
                } else {
                    String strI11 = AbstractC5952m63.i(R.string.toolsui_common_save, c7639sQ29);
                    C4506gi.a.a();
                    DA2.b(strI11, null, C4506gi.c().k, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ29, 0, 0, 131066);
                }
                return UG2.a;
            default:
                C7639sQ c7639sQ30 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ30.F()) {
                    c7639sQ30.V();
                } else {
                    String strI12 = AbstractC5952m63.i(R.string.toolsui_common_cancel, c7639sQ30);
                    C4506gi.a.a();
                    DA2.b(strI12, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ30, 0, 0, 131066);
                }
                return UG2.a;
        }
    }
}
