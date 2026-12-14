package defpackage;

import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.d;
import androidx.compose.ui.draw.a;
import com.getmaya.android.R;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;

/* JADX INFO: loaded from: classes.dex */
public final class F1 extends HH0 implements InterfaceC0659Gi0 {
    public static final F1 Q = new F1(3, 0);
    public static final F1 R = new F1(3, 1);
    public static final F1 S = new F1(3, 2);
    public static final F1 T = new F1(3, 3);
    public static final F1 U = new F1(3, 4);
    public static final F1 V = new F1(3, 5);
    public static final F1 W = new F1(3, 6);
    public static final F1 X = new F1(3, 7);
    public static final F1 Y = new F1(3, 8);
    public static final F1 Z = new F1(3, 9);
    public static final F1 a0 = new F1(3, 10);
    public static final F1 b0 = new F1(3, 11);
    public static final F1 c0 = new F1(3, 12);
    public static final F1 d0 = new F1(3, 13);
    public static final F1 e0 = new F1(3, 14);
    public static final F1 f0 = new F1(3, 15);
    public static final F1 g0 = new F1(3, 16);
    public static final F1 h0 = new F1(3, 17);
    public static final F1 i0 = new F1(3, 18);
    public static final F1 j0 = new F1(3, 19);
    public static final F1 k0 = new F1(3, 20);
    public static final F1 l0 = new F1(3, 21);
    public static final F1 m0 = new F1(3, 22);
    public static final F1 n0 = new F1(3, 23);
    public static final F1 o0 = new F1(3, 24);
    public static final F1 p0 = new F1(3, 25);
    public static final F1 q0 = new F1(3, 26);
    public static final F1 r0 = new F1(3, 27);
    public static final F1 s0 = new F1(3, 28);
    public static final F1 t0 = new F1(3, 29);
    public final /* synthetic */ int P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ F1(int i, int i2) {
        super(i);
        this.P = i2;
    }

    @Override // defpackage.InterfaceC0659Gi0
    public final Object i(Object obj, Object obj2, Object obj3) {
        switch (this.P) {
            case 0:
                InterfaceC3145bd1 interfaceC3145bd1 = (InterfaceC3145bd1) obj;
                long j = ((C5772lS) obj3).a;
                int iV = interfaceC3145bd1.V(H1.a);
                int i = iV * 2;
                AbstractC4380gE1 abstractC4380gE1B = ((InterfaceC2299Wc1) obj2).b(AbstractC5848li3.o(j, i, 0));
                return interfaceC3145bd1.q(abstractC4380gE1B.O - i, abstractC4380gE1B.P, R50.O, new E1(iV, 0, abstractC4380gE1B));
            case 1:
                InterfaceC3170bi1 interfaceC3170bi1 = (InterfaceC3170bi1) obj;
                C7639sQ c7639sQ = (C7639sQ) obj2;
                ((Number) obj3).intValue();
                c7639sQ.b0(-2126899193);
                long j2 = ((UA2) c7639sQ.l(VA2.a)).a;
                C2527Yh1 c2527Yh1 = C2527Yh1.b;
                boolean zF = c7639sQ.f(j2);
                Object objQ = c7639sQ.Q();
                if (zF || objQ == C6300nQ.a) {
                    objQ = new C1873Sa(0, j2);
                    c7639sQ.l0(objQ);
                }
                InterfaceC3170bi1 interfaceC3170bi1K = interfaceC3170bi1.k(a.b(c2527Yh1, (InterfaceC0139Bi0) objQ));
                c7639sQ.r(false);
                return interfaceC3170bi1K;
            case 2:
                C7639sQ c7639sQ2 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ2.F()) {
                    c7639sQ2.V();
                } else {
                    String strI = AbstractC5952m63.i(R.string.shell_common_contact_support, c7639sQ2);
                    C4506gi.a.a();
                    DA2.b(strI, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ2, 0, 0, 131066);
                }
                return UG2.a;
            case 3:
                C7639sQ c7639sQ3 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ3.F()) {
                    c7639sQ3.V();
                } else {
                    C1309Mp c1309Mp = C8289uq0.Y;
                    C2527Yh1 c2527Yh2 = C2527Yh1.b;
                    C3118bX1 c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.a, c1309Mp, c7639sQ3, 48);
                    int i2 = c7639sQ3.P;
                    AB1 ab1N = c7639sQ3.n();
                    InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ3, c2527Yh2);
                    InterfaceC5228jQ.g.getClass();
                    C4643hD0 c4643hD0 = C4962iQ.b;
                    if (!(c7639sQ3.a instanceof InterfaceC5041ii)) {
                        AbstractC2904ai3.m();
                        throw null;
                    }
                    c7639sQ3.f0();
                    if (c7639sQ3.O) {
                        c7639sQ3.m(c4643hD0);
                    } else {
                        c7639sQ3.o0();
                    }
                    Ve3.g(c7639sQ3, C4962iQ.f, c3118bX1B);
                    Ve3.g(c7639sQ3, C4962iQ.e, ab1N);
                    MP mp = C4962iQ.g;
                    if (c7639sQ3.O || !AbstractC2894ag3.b(c7639sQ3.Q(), Integer.valueOf(i2))) {
                        AbstractC6494o8.n(i2, c7639sQ3, i2, mp);
                    }
                    Ve3.g(c7639sQ3, C4962iQ.d, interfaceC3170bi1C);
                    C6986pz0 c6986pz0C = Mf3.c();
                    C4506gi c4506gi = C4506gi.a;
                    c4506gi.a();
                    float f = 18;
                    AbstractC3760dw0.a(c6986pz0C, null, d.l(c2527Yh2, f), C4506gi.c().m, c7639sQ3, 432, 0);
                    String strF = NK.f(c2527Yh2, AbstractC7156qc1.b, c7639sQ3, R.string.a11y_banner_stopped, c7639sQ3);
                    ZA2 za2B0 = C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f);
                    c4506gi.a();
                    long j3 = C4506gi.c().p;
                    if (1.0f <= 0.0d) {
                        throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                    }
                    DA2.b(strF, new LayoutWeightElement(AbstractC9316yf3.e(1.0f, Float.MAX_VALUE), true), j3, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B0, c7639sQ3, 0, 0, 65528);
                    C6986pz0 c6986pz0T = AbstractC6726p03.t();
                    c4506gi.a();
                    AbstractC3760dw0.a(c6986pz0T, null, d.l(c2527Yh2, f), C4506gi.c().q, c7639sQ3, 432, 0);
                    c7639sQ3.r(true);
                }
                return UG2.a;
            case 4:
                C7639sQ c7639sQ4 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ4.F()) {
                    c7639sQ4.V();
                } else {
                    DA2.b(AbstractC5952m63.i(R.string.settings_core_ok, c7639sQ4), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ4, 0, 0, 131070);
                }
                return UG2.a;
            case 5:
                C7639sQ c7639sQ5 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ5.F()) {
                    c7639sQ5.V();
                } else {
                    DA2.b(AbstractC5952m63.i(R.string.settings_core_continue, c7639sQ5), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ5, 0, 0, 131070);
                }
                return UG2.a;
            case 6:
                C7639sQ c7639sQ6 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ6.F()) {
                    c7639sQ6.V();
                } else {
                    DA2.b(AbstractC5952m63.i(R.string.settings_core_cancel, c7639sQ6), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ6, 0, 0, 131070);
                }
                return UG2.a;
            case 7:
                C7639sQ c7639sQ7 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ7.F()) {
                    c7639sQ7.V();
                } else {
                    DA2.b(AbstractC5952m63.i(R.string.settings_core_adult_turn_on, c7639sQ7), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ7, 0, 0, 131070);
                }
                return UG2.a;
            case 8:
                C7639sQ c7639sQ8 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ8.F()) {
                    c7639sQ8.V();
                } else {
                    DA2.b(AbstractC5952m63.i(R.string.settings_core_cancel, c7639sQ8), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ8, 0, 0, 131070);
                }
                return UG2.a;
            case 9:
                C7639sQ c7639sQ9 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ9.F()) {
                    c7639sQ9.V();
                } else {
                    DA2.b(AbstractC5952m63.i(R.string.settings_core_adult_agree, c7639sQ9), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ9, 0, 0, 131070);
                }
                return UG2.a;
            case 10:
                C7639sQ c7639sQ10 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ10.F()) {
                    c7639sQ10.V();
                } else {
                    DA2.b(AbstractC5952m63.i(R.string.settings_core_cancel, c7639sQ10), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ10, 0, 0, 131070);
                }
                return UG2.a;
            case 11:
                C7639sQ c7639sQ11 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ11.F()) {
                    c7639sQ11.V();
                } else {
                    DA2.b(AbstractC5952m63.i(R.string.settings_core_adult_confirm, c7639sQ11), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ11, 0, 0, 131070);
                }
                return UG2.a;
            case 12:
                C7639sQ c7639sQ12 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ12.F()) {
                    c7639sQ12.V();
                } else {
                    DA2.b(AbstractC5952m63.i(R.string.settings_core_cancel, c7639sQ12), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ12, 0, 0, 131070);
                }
                return UG2.a;
            case TYPE_UINT32_VALUE:
                C7639sQ c7639sQ13 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ13.F()) {
                    c7639sQ13.V();
                } else {
                    Bf3.c(0, c7639sQ13);
                    AbstractC4857i13.a(c7639sQ13, d.f(C2527Yh1.b, 24));
                }
                return UG2.a;
            case TYPE_ENUM_VALUE:
                C7639sQ c7639sQ14 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ14.F()) {
                    c7639sQ14.V();
                } else {
                    DA2.b(AbstractC5952m63.i(R.string.settings_safety_applock_card_yes, c7639sQ14), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ14, 0, 0, 131070);
                }
                return UG2.a;
            case TYPE_SFIXED32_VALUE:
                C7639sQ c7639sQ15 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ15.F()) {
                    c7639sQ15.V();
                } else {
                    String strI2 = AbstractC5952m63.i(R.string.settings_safety_applock_card_later, c7639sQ15);
                    C4506gi.a.a();
                    DA2.b(strI2, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ15, 0, 0, 131066);
                }
                return UG2.a;
            case 16:
                C7639sQ c7639sQ16 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ16.F()) {
                    c7639sQ16.V();
                } else {
                    DA2.b(AbstractC5952m63.i(R.string.settings_safety_applock_open, c7639sQ16), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ16, 0, 0, 131070);
                }
                return UG2.a;
            case TYPE_SINT32_VALUE:
                C7639sQ c7639sQ17 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ17.F()) {
                    c7639sQ17.V();
                } else {
                    DA2.b(AbstractC5952m63.i(R.string.settings_safety_applock_open, c7639sQ17), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ17, 0, 0, 131070);
                }
                return UG2.a;
            case TYPE_SINT64_VALUE:
                C7639sQ c7639sQ18 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ18.F()) {
                    c7639sQ18.V();
                } else {
                    String strI3 = AbstractC5952m63.i(R.string.settings_safety_applock_forgot, c7639sQ18);
                    C4506gi.a.a();
                    DA2.b(strI3, null, C4506gi.c().k, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ18, 0, 0, 131066);
                }
                return UG2.a;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                C7639sQ c7639sQ19 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ19.F()) {
                    c7639sQ19.V();
                } else {
                    String strI4 = AbstractC5952m63.i(R.string.settings_safety_common_cancel, c7639sQ19);
                    C4506gi.a.a();
                    DA2.b(strI4, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ19, 0, 0, 131066);
                }
                return UG2.a;
            case 20:
                C7639sQ c7639sQ20 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ20.F()) {
                    c7639sQ20.V();
                } else {
                    DA2.b(AbstractC5952m63.i(R.string.settings_safety_applock_use_maya_pin, c7639sQ20), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ20, 0, 0, 131070);
                }
                return UG2.a;
            case 21:
                C7639sQ c7639sQ21 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ21.F()) {
                    c7639sQ21.V();
                } else {
                    DA2.b(AbstractC5952m63.i(R.string.settings_safety_applock_upgrade, c7639sQ21), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ21, 0, 0, 131070);
                }
                return UG2.a;
            case 22:
                C7639sQ c7639sQ22 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ22.F()) {
                    c7639sQ22.V();
                } else {
                    DA2.b(AbstractC5952m63.i(R.string.settings_safety_applock_turn_on, c7639sQ22), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ22, 0, 0, 131070);
                }
                return UG2.a;
            case 23:
                C7639sQ c7639sQ23 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ23.F()) {
                    c7639sQ23.V();
                } else {
                    DA2.b(AbstractC5952m63.i(R.string.settings_safety_applock_start, c7639sQ23), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ23, 0, 0, 131070);
                }
                return UG2.a;
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                C7639sQ c7639sQ24 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ24.F()) {
                    c7639sQ24.V();
                } else {
                    DA2.b(AbstractC5952m63.i(R.string.settings_safety_applock_ok, c7639sQ24), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ24, 0, 0, 131070);
                }
                return UG2.a;
            case 25:
                C7639sQ c7639sQ25 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ25.F()) {
                    c7639sQ25.V();
                } else {
                    DA2.b(AbstractC5952m63.i(R.string.settings_safety_common_cancel, c7639sQ25), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ25, 0, 0, 131070);
                }
                return UG2.a;
            case 26:
                C7639sQ c7639sQ26 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ26.F()) {
                    c7639sQ26.V();
                } else {
                    DA2.b(AbstractC5952m63.i(R.string.settings_safety_applock_lock_now, c7639sQ26), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ26, 0, 0, 131070);
                }
                return UG2.a;
            case 27:
                C7639sQ c7639sQ27 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ27.F()) {
                    c7639sQ27.V();
                } else {
                    DA2.b(AbstractC5952m63.i(R.string.settings_safety_applock_change_pin, c7639sQ27), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ27, 0, 0, 131070);
                }
                return UG2.a;
            case 28:
                C7639sQ c7639sQ28 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ28.F()) {
                    c7639sQ28.V();
                } else {
                    String strI5 = AbstractC5952m63.i(R.string.settings_safety_applock_done_protected, c7639sQ28);
                    ZA2 za2B1 = C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f);
                    C4506gi c4506gi2 = C4506gi.a;
                    c4506gi2.a();
                    DA2.b(strI5, null, C4506gi.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B1, c7639sQ28, 0, 0, 65530);
                    String strH = AbstractC7896tN0.h(C2527Yh1.b, 8, c7639sQ28, R.string.settings_safety_applock_done_not, c7639sQ28);
                    ZA2 za2B2 = C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f);
                    c4506gi2.a();
                    DA2.b(strH, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B2, c7639sQ28, 0, 0, 65530);
                }
                return UG2.a;
            default:
                C7639sQ c7639sQ29 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ29.F()) {
                    c7639sQ29.V();
                } else {
                    DA2.b(AbstractC5952m63.i(R.string.settings_safety_applock_allow_mic, c7639sQ29), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ29, 0, 0, 131070);
                }
                return UG2.a;
        }
    }
}
