package defpackage;

import android.net.wifi.p2p.WifiP2pManager;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.a;
import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class TP extends HH0 implements InterfaceC0659Gi0 {
    public static final TP Q = new TP(3, 0);
    public static final TP R = new TP(3, 1);
    public static final TP S = new TP(3, 2);
    public static final TP T = new TP(3, 3);
    public static final TP U = new TP(3, 4);
    public static final TP V = new TP(3, 5);
    public static final TP W = new TP(3, 6);
    public static final TP X = new TP(3, 7);
    public static final TP Y = new TP(3, 8);
    public static final TP Z = new TP(3, 9);
    public static final TP a0 = new TP(3, 10);
    public static final TP b0 = new TP(3, 11);
    public static final TP c0 = new TP(3, 12);
    public static final TP d0 = new TP(3, 13);
    public static final TP e0 = new TP(3, 14);
    public static final TP f0 = new TP(3, 15);
    public static final TP g0 = new TP(3, 16);
    public static final TP h0 = new TP(3, 17);
    public static final TP i0 = new TP(3, 18);
    public static final TP j0 = new TP(3, 19);
    public static final TP k0 = new TP(3, 20);
    public static final TP l0 = new TP(3, 21);
    public static final TP m0 = new TP(3, 22);
    public static final TP n0 = new TP(3, 23);
    public static final TP o0 = new TP(3, 24);
    public static final TP p0 = new TP(3, 25);
    public static final TP q0 = new TP(3, 26);
    public final /* synthetic */ int P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ TP(int i, int i2) {
        super(i);
        this.P = i2;
    }

    @Override // defpackage.InterfaceC0659Gi0
    public final Object i(Object obj, Object obj2, Object obj3) {
        Object rf2;
        C6536oI c6536oI = C6300nQ.a;
        C2527Yh1 c2527Yh1 = C2527Yh1.b;
        UG2 ug2 = UG2.a;
        switch (this.P) {
            case 0:
                C7639sQ c7639sQ = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ.F()) {
                    c7639sQ.V();
                } else {
                    String strI = AbstractC5952m63.i(R.string.shell_common_delete, c7639sQ);
                    C4506gi.a.a();
                    DA2.b(strI, null, C4506gi.c().o, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ, 0, 0, 131066);
                }
                return ug2;
            case 1:
                C7639sQ c7639sQ2 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ2.F()) {
                    c7639sQ2.V();
                } else {
                    DA2.b(AbstractC5952m63.i(R.string.shell_common_cancel, c7639sQ2), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ2, 0, 0, 131070);
                }
                return ug2;
            case 2:
                C7639sQ c7639sQ3 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ3.F()) {
                    c7639sQ3.V();
                } else {
                    DA2.b(AbstractC5952m63.i(R.string.shell_common_cancel, c7639sQ3), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ3, 0, 0, 131070);
                }
                return ug2;
            case 3:
                C7639sQ c7639sQ4 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ4.F()) {
                    c7639sQ4.V();
                } else {
                    String strI2 = AbstractC5952m63.i(R.string.shell_common_delete, c7639sQ4);
                    C4506gi.a.a();
                    DA2.b(strI2, null, C4506gi.c().o, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ4, 0, 0, 131066);
                }
                return ug2;
            case 4:
                C7639sQ c7639sQ5 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ5.F()) {
                    c7639sQ5.V();
                } else {
                    DA2.b(AbstractC5952m63.i(R.string.shell_common_cancel, c7639sQ5), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ5, 0, 0, 131070);
                }
                return ug2;
            case 5:
                C7639sQ c7639sQ6 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ6.F()) {
                    c7639sQ6.V();
                } else {
                    C3118bX1 c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.a, C8289uq0.Y, c7639sQ6, 48);
                    int i = c7639sQ6.P;
                    AB1 ab1N = c7639sQ6.n();
                    InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ6, c2527Yh1);
                    InterfaceC5228jQ.g.getClass();
                    C4643hD0 c4643hD0 = C4962iQ.b;
                    boolean z = c7639sQ6.a instanceof InterfaceC5041ii;
                    if (!z) {
                        AbstractC2904ai3.m();
                        throw null;
                    }
                    c7639sQ6.f0();
                    if (c7639sQ6.O) {
                        c7639sQ6.m(c4643hD0);
                    } else {
                        c7639sQ6.o0();
                    }
                    MP mp = C4962iQ.f;
                    Ve3.g(c7639sQ6, mp, c3118bX1B);
                    MP mp2 = C4962iQ.e;
                    Ve3.g(c7639sQ6, mp2, ab1N);
                    MP mp3 = C4962iQ.g;
                    if (c7639sQ6.O || !AbstractC2894ag3.b(c7639sQ6.Q(), Integer.valueOf(i))) {
                        AbstractC6494o8.n(i, c7639sQ6, i, mp3);
                    }
                    MP mp4 = C4962iQ.d;
                    Ve3.g(c7639sQ6, mp4, interfaceC3170bi1C);
                    C6986pz0 c6986pz0I = AbstractC6726p03.i();
                    C4506gi c4506gi = C4506gi.a;
                    c4506gi.a();
                    float f = 20;
                    AbstractC3760dw0.a(c6986pz0I, null, d.l(c2527Yh1, f), C4506gi.c().q, c7639sQ6, 432, 0);
                    AbstractC4857i13.a(c7639sQ6, d.p(c2527Yh1, 12));
                    if (1.0f <= 0.0d) {
                        throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                    }
                    LayoutWeightElement layoutWeightElement = new LayoutWeightElement(AbstractC9316yf3.e(1.0f, Float.MAX_VALUE), true);
                    MM mmA = KM.a(AbstractC8255ui.c, C8289uq0.a0, c7639sQ6, 0);
                    int i2 = c7639sQ6.P;
                    AB1 ab1N2 = c7639sQ6.n();
                    InterfaceC3170bi1 interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ6, layoutWeightElement);
                    if (!z) {
                        AbstractC2904ai3.m();
                        throw null;
                    }
                    c7639sQ6.f0();
                    if (c7639sQ6.O) {
                        c7639sQ6.m(c4643hD0);
                    } else {
                        c7639sQ6.o0();
                    }
                    Ve3.g(c7639sQ6, mp, mmA);
                    Ve3.g(c7639sQ6, mp2, ab1N2);
                    if (c7639sQ6.O || !AbstractC2894ag3.b(c7639sQ6.Q(), Integer.valueOf(i2))) {
                        AbstractC6494o8.n(i2, c7639sQ6, i2, mp3);
                    }
                    Ve3.g(c7639sQ6, mp4, interfaceC3170bi1C2);
                    String strI3 = AbstractC5952m63.i(R.string.shell_yaad_backup_title, c7639sQ6);
                    c4506gi.a();
                    DA2.b(strI3, null, C4506gi.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.L(), c7639sQ6, 0, 0, 65530);
                    String strI4 = AbstractC5952m63.i(R.string.shell_yaad_backup_sub, c7639sQ6);
                    c4506gi.a();
                    DA2.b(strI4, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f), c7639sQ6, 0, 0, 65530);
                    c7639sQ6.r(true);
                    C6986pz0 c6986pz0T = AbstractC6726p03.t();
                    c4506gi.a();
                    AbstractC3760dw0.a(c6986pz0T, null, d.l(c2527Yh1, f), C4506gi.c().q, c7639sQ6, 432, 0);
                    c7639sQ6.r(true);
                }
                return ug2;
            case 6:
                C7639sQ c7639sQ7 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ7.F()) {
                    c7639sQ7.V();
                } else {
                    String strI5 = AbstractC5952m63.i(R.string.shell_yaad_card_empty, c7639sQ7);
                    C4506gi.a.a();
                    DA2.b(strI5, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f), c7639sQ7, 0, 0, 65530);
                }
                return ug2;
            case 7:
                C7639sQ c7639sQ8 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ8.F()) {
                    c7639sQ8.V();
                } else {
                    AbstractC7534s13.f(AbstractC7896tN0.h(c2527Yh1, 4, c7639sQ8, R.string.shell_yaad_docs_title, c7639sQ8), null, c7639sQ8, 0);
                }
                return ug2;
            case 8:
                C7639sQ c7639sQ9 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ9.F()) {
                    c7639sQ9.V();
                } else {
                    AbstractC4857i13.a(c7639sQ9, d.f(c2527Yh1, 4));
                }
                return ug2;
            case 9:
                C7639sQ c7639sQ10 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ10.F()) {
                    c7639sQ10.V();
                } else {
                    String strI6 = AbstractC5952m63.i(R.string.shell_yaad_trained_tasks, c7639sQ10);
                    C4506gi.a.a();
                    DA2.b(strI6, a.q(C2527Yh1.b, 0.0f, 0.0f, 0.0f, 4, 7), C4506gi.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.S(), c7639sQ10, 48, 0, 65528);
                }
                return ug2;
            case 10:
                C7639sQ c7639sQ11 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ11.F()) {
                    c7639sQ11.V();
                } else {
                    AbstractC4857i13.a(c7639sQ11, d.f(c2527Yh1, 4));
                }
                return ug2;
            case 11:
                C7639sQ c7639sQ12 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ12.F()) {
                    c7639sQ12.V();
                } else {
                    String strI7 = AbstractC5952m63.i(R.string.shell_yaad_remembers, c7639sQ12);
                    C4506gi.a.a();
                    DA2.b(strI7, a.q(C2527Yh1.b, 0.0f, 0.0f, 0.0f, 4, 7), C4506gi.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.S(), c7639sQ12, 48, 0, 65528);
                }
                return ug2;
            case 12:
                C7639sQ c7639sQ13 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ13.F()) {
                    c7639sQ13.V();
                } else {
                    AbstractC3518d13.a(0, c7639sQ13);
                }
                return ug2;
            case TYPE_UINT32_VALUE:
                C7639sQ c7639sQ14 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ14.F()) {
                    c7639sQ14.V();
                } else {
                    DA2.b(AbstractC5952m63.i(R.string.shell_common_cancel, c7639sQ14), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ14, 0, 0, 131070);
                }
                return ug2;
            case TYPE_ENUM_VALUE:
                ((Number) obj2).intValue();
                return Integer.valueOf(((InterfaceC2299Wc1) obj).Z(((Number) obj3).intValue()));
            case TYPE_SFIXED32_VALUE:
                ((Number) obj2).intValue();
                return Integer.valueOf(((InterfaceC2299Wc1) obj).a0(((Number) obj3).intValue()));
            case 16:
                ((Number) obj2).intValue();
                return Integer.valueOf(((InterfaceC2299Wc1) obj).X(((Number) obj3).intValue()));
            case TYPE_SINT32_VALUE:
                ((WifiP2pManager) obj).removeGroup((WifiP2pManager.Channel) obj2, (WifiP2pManager.ActionListener) obj3);
                return ug2;
            case TYPE_SINT64_VALUE:
                ((WifiP2pManager) obj).cancelConnect((WifiP2pManager.Channel) obj2, (WifiP2pManager.ActionListener) obj3);
                return ug2;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                ((WifiP2pManager) obj).cancelConnect((WifiP2pManager.Channel) obj2, (WifiP2pManager.ActionListener) obj3);
                return ug2;
            case 20:
                ((WifiP2pManager) obj).removeGroup((WifiP2pManager.Channel) obj2, (WifiP2pManager.ActionListener) obj3);
                return ug2;
            case 21:
                ((WifiP2pManager) obj).removeGroup((WifiP2pManager.Channel) obj2, (WifiP2pManager.ActionListener) obj3);
                return ug2;
            case 22:
                ((WifiP2pManager) obj).cancelConnect((WifiP2pManager.Channel) obj2, (WifiP2pManager.ActionListener) obj3);
                return ug2;
            case 23:
                InterfaceC3145bd1 interfaceC3145bd1 = (InterfaceC3145bd1) obj;
                long j = ((C5772lS) obj3).a;
                int iV = interfaceC3145bd1.V(AbstractC3341cM1.a);
                int i3 = 2 * iV;
                AbstractC4380gE1 abstractC4380gE1B = ((InterfaceC2299Wc1) obj2).b(AbstractC5848li3.o(j, 0, i3));
                return interfaceC3145bd1.q(abstractC4380gE1B.O, abstractC4380gE1B.P - i3, R50.O, new E1(iV, 1, abstractC4380gE1B));
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                return null;
            case 25:
                InterfaceC2990b30 interfaceC2990b30 = (InterfaceC2990b30) obj;
                interfaceC2990b30.G(((C8427vM) obj3).a, interfaceC2990b30.C(C0637Gc2.c) / 2.0f, (120 & 4) != 0 ? interfaceC2990b30.b0() : ((C1935Sp1) obj2).a, 1.0f, (120 & 16) != 0 ? C6892pd0.a : null, null, 3);
                return ug2;
            case 26:
                KE2 ke2 = (KE2) obj;
                C7639sQ c7639sQ15 = (C7639sQ) obj2;
                ((Number) obj3).intValue();
                c7639sQ15.b0(-1154662212);
                WA0 wa0 = WA0.O;
                WA0 wa1 = WA0.P;
                if (ke2.b(wa0, wa1)) {
                    rf2 = Ea3.h(67, 0, AbstractC6207n40.d, 2);
                } else {
                    rf2 = (ke2.b(wa1, wa0) || ke2.b(WA0.Q, wa1)) ? new RF2(83, 67, AbstractC6207n40.d) : Ea3.f(0.0f, 0.0f, null, 7);
                }
                c7639sQ15.r(false);
                return rf2;
            case 27:
                C7639sQ c7639sQ16 = (C7639sQ) obj2;
                ((Number) obj3).intValue();
                c7639sQ16.b0(359872873);
                WeakHashMap weakHashMap = C7930tV2.v;
                C7930tV2 c7930tV2O = UF0.o(c7639sQ16);
                boolean zG = c7639sQ16.g(c7930tV2O);
                Object objQ = c7639sQ16.Q();
                if (zG || objQ == c6536oI) {
                    objQ = new C3029bB0(c7930tV2O.c);
                    c7639sQ16.l0(objQ);
                }
                C3029bB0 c3029bB0 = (C3029bB0) objQ;
                c7639sQ16.r(false);
                return c3029bB0;
            case 28:
                C7639sQ c7639sQ17 = (C7639sQ) obj2;
                ((Number) obj3).intValue();
                c7639sQ17.b0(359872873);
                WeakHashMap weakHashMap2 = C7930tV2.v;
                C7930tV2 c7930tV2O2 = UF0.o(c7639sQ17);
                boolean zG2 = c7639sQ17.g(c7930tV2O2);
                Object objQ2 = c7639sQ17.Q();
                if (zG2 || objQ2 == c6536oI) {
                    objQ2 = new C3029bB0(c7930tV2O2.e);
                    c7639sQ17.l0(objQ2);
                }
                C3029bB0 c3029bB1 = (C3029bB0) objQ2;
                c7639sQ17.r(false);
                return c3029bB1;
            default:
                C7639sQ c7639sQ18 = (C7639sQ) obj2;
                ((Number) obj3).intValue();
                c7639sQ18.b0(359872873);
                WeakHashMap weakHashMap3 = C7930tV2.v;
                C7930tV2 c7930tV2O3 = UF0.o(c7639sQ18);
                boolean zG3 = c7639sQ18.g(c7930tV2O3);
                Object objQ3 = c7639sQ18.Q();
                if (zG3 || objQ3 == c6536oI) {
                    objQ3 = new C3029bB0(c7930tV2O3.k);
                    c7639sQ18.l0(objQ3);
                }
                C3029bB0 c3029bB2 = (C3029bB0) objQ3;
                c7639sQ18.r(false);
                return c3029bB2;
        }
    }
}
