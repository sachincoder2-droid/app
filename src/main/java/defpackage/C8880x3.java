package defpackage;

import android.content.Context;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.a;
import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: x3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8880x3 extends HH0 implements InterfaceC0659Gi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ Object Q;
    public final /* synthetic */ Object R;
    public final /* synthetic */ Object S;
    public final /* synthetic */ Object T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8880x3(C8177uQ1 c8177uQ1, C3557d92 c3557d92, C6742p4 c6742p4, InterfaceC6268nI interfaceC6268nI) {
        super(3);
        this.P = 26;
        this.R = c8177uQ1;
        this.Q = c3557d92;
        this.S = c6742p4;
        this.T = interfaceC6268nI;
    }

    private final Object c(Object obj, Object obj2, Object obj3) {
        C7639sQ c7639sQ = (C7639sQ) obj2;
        if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            C5042ii0 c5042ii0 = (C5042ii0) this.Q;
            String str = c5042ii0.a;
            String str2 = c5042ii0.b;
            boolean zO = AbstractC8011tn2.o(str2);
            String str3 = c5042ii0.a;
            V93.g(str, zO ? str3 : str2, AbstractC5952m63.j(R.string.toolsui_play_request_in, new Object[]{str3}, c7639sQ), C0247Cj0.q, 0L, c7639sQ, 0);
            C7184qi c7184qiG = AbstractC8255ui.g(8);
            C2527Yh1 c2527Yh1 = C2527Yh1.b;
            C3118bX1 c3118bX1B = AbstractC2850aX1.b(c7184qiG, C8289uq0.X, c7639sQ, 6);
            int i = c7639sQ.P;
            AB1 ab1N = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, c2527Yh1);
            InterfaceC5228jQ.g.getClass();
            C4643hD0 c4643hD0 = C4962iQ.b;
            if (!(c7639sQ.a instanceof InterfaceC5041ii)) {
                AbstractC2904ai3.m();
                throw null;
            }
            c7639sQ.f0();
            if (c7639sQ.O) {
                c7639sQ.m(c4643hD0);
            } else {
                c7639sQ.o0();
            }
            Ve3.g(c7639sQ, C4962iQ.f, c3118bX1B);
            Ve3.g(c7639sQ, C4962iQ.e, ab1N);
            MP mp = C4962iQ.g;
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i))) {
                AbstractC6494o8.n(i, c7639sQ, i, mp);
            }
            Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
            String strI = AbstractC5952m63.i(R.string.toolsui_play_accept, c7639sQ);
            C3639dU c3639dU = (C3639dU) ((WU) this.S);
            C5730lH1 c5730lH1 = (C5730lH1) this.R;
            InterfaceC6123mk1 interfaceC6123mk1 = (InterfaceC6123mk1) this.T;
            V93.b(strI, new C6649oi0(c5042ii0, c5730lH1, c3639dU, interfaceC6123mk1, 0), AbstractC4532go0.l, false, c7639sQ, 384);
            V93.b(AbstractC5952m63.i(R.string.toolsui_play_decline, c7639sQ), new C6649oi0(c5042ii0, c5730lH1, c3639dU, interfaceC6123mk1, 1), AbstractC4532go0.m, false, c7639sQ, 384);
            c7639sQ.r(true);
            V93.e(interfaceC6123mk1, "req:" + str3, c7639sQ);
        }
        return UG2.a;
    }

    private final Object e(Object obj, Object obj2, Object obj3) {
        C7639sQ c7639sQ = (C7639sQ) obj2;
        if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            C1309Mp c1309Mp = C8289uq0.Y;
            C2527Yh1 c2527Yh1 = C2527Yh1.b;
            C3118bX1 c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.a, c1309Mp, c7639sQ, 48);
            int i = c7639sQ.P;
            AB1 ab1N = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, c2527Yh1);
            InterfaceC5228jQ.g.getClass();
            C4643hD0 c4643hD0 = C4962iQ.b;
            if (!(c7639sQ.a instanceof InterfaceC5041ii)) {
                AbstractC2904ai3.m();
                throw null;
            }
            c7639sQ.f0();
            if (c7639sQ.O) {
                c7639sQ.m(c4643hD0);
            } else {
                c7639sQ.o0();
            }
            Ve3.g(c7639sQ, C4962iQ.f, c3118bX1B);
            Ve3.g(c7639sQ, C4962iQ.e, ab1N);
            MP mp = C4962iQ.g;
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i))) {
                AbstractC6494o8.n(i, c7639sQ, i, mp);
            }
            Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
            XI1 xi1 = (XI1) this.Q;
            String str = xi1.b;
            boolean zO = AbstractC8011tn2.o(str);
            String str2 = xi1.a;
            if (zO) {
                str = str2;
            }
            ZA2 za2 = AbstractC0143Bj0.G;
            long j = C0247Cj0.i;
            if (1.0f <= 0.0d) {
                throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
            }
            DA2.b(str, new LayoutWeightElement(AbstractC9316yf3.e(1.0f, Float.MAX_VALUE), true), j, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2, c7639sQ, 0, 1572864, 65528);
            String strI = AbstractC5952m63.i(R.string.toolsui_play_unblock, c7639sQ);
            C3639dU c3639dU = (C3639dU) ((WU) this.S);
            C5730lH1 c5730lH1 = (C5730lH1) this.R;
            InterfaceC6123mk1 interfaceC6123mk1 = (InterfaceC6123mk1) this.T;
            V93.b(strI, new C8637w8(xi1, c5730lH1, c3639dU, interfaceC6123mk1, 15), AbstractC4532go0.m, false, c7639sQ, 384);
            c7639sQ.r(true);
            V93.e(interfaceC6123mk1, "unblock:" + str2, c7639sQ);
        }
        return UG2.a;
    }

    private final Object f(Object obj, Object obj2, Object obj3) {
        String upperCase;
        C4643hD0 c4643hD0;
        C4643hD0 c4643hD1;
        MP mp;
        C7639sQ c7639sQ = (C7639sQ) obj2;
        if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            XI1 xi1 = ((C5998mH1) ((InterfaceC2232Vl2) this.Q).getValue()).a;
            C1309Mp c1309Mp = C8289uq0.Y;
            C7184qi c7184qiG = AbstractC8255ui.g(12);
            C2527Yh1 c2527Yh1 = C2527Yh1.b;
            C3118bX1 c3118bX1B = AbstractC2850aX1.b(c7184qiG, c1309Mp, c7639sQ, 54);
            int i = c7639sQ.P;
            AB1 ab1N = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, c2527Yh1);
            InterfaceC5228jQ.g.getClass();
            C4643hD0 c4643hD2 = C4962iQ.b;
            boolean z = c7639sQ.a instanceof InterfaceC5041ii;
            if (!z) {
                AbstractC2904ai3.m();
                throw null;
            }
            c7639sQ.f0();
            if (c7639sQ.O) {
                c7639sQ.m(c4643hD2);
            } else {
                c7639sQ.o0();
            }
            MP mp2 = C4962iQ.f;
            Ve3.g(c7639sQ, mp2, c3118bX1B);
            MP mp3 = C4962iQ.e;
            Ve3.g(c7639sQ, mp3, ab1N);
            MP mp4 = C4962iQ.g;
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i))) {
                AbstractC6494o8.n(i, c7639sQ, i, mp4);
            }
            MP mp5 = C4962iQ.d;
            Ve3.g(c7639sQ, mp5, interfaceC3170bi1C);
            String str = xi1 != null ? xi1.b : null;
            if (str == null) {
                str = "";
            }
            int iCharCount = 0;
            while (true) {
                if (iCharCount >= str.length()) {
                    upperCase = "?";
                    break;
                }
                int iCodePointAt = str.codePointAt(iCharCount);
                if (Character.isLetterOrDigit(iCodePointAt)) {
                    upperCase = new String(Character.toChars(iCodePointAt)).toUpperCase(Locale.ROOT);
                    break;
                }
                iCharCount += Character.charCount(iCodePointAt);
            }
            AbstractC6349nb3.a(upperCase, C0247Cj0.u, C0247Cj0.q, EnumC2550Yn0.R, null, null, c7639sQ, 3072, 48);
            if (1.0f <= 0.0d) {
                throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
            }
            LayoutWeightElement layoutWeightElement = new LayoutWeightElement(AbstractC9316yf3.e(1.0f, Float.MAX_VALUE), true);
            MM mmA = KM.a(AbstractC8255ui.c, C8289uq0.a0, c7639sQ, 0);
            int i2 = c7639sQ.P;
            AB1 ab1N2 = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ, layoutWeightElement);
            if (!z) {
                AbstractC2904ai3.m();
                throw null;
            }
            c7639sQ.f0();
            if (c7639sQ.O) {
                c4643hD0 = c4643hD2;
                c7639sQ.m(c4643hD0);
            } else {
                c4643hD0 = c4643hD2;
                c7639sQ.o0();
            }
            Ve3.g(c7639sQ, mp2, mmA);
            Ve3.g(c7639sQ, mp3, ab1N2);
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i2))) {
                AbstractC6494o8.n(i2, c7639sQ, i2, mp4);
            }
            Ve3.g(c7639sQ, mp5, interfaceC3170bi1C2);
            String strI = AbstractC5952m63.i(R.string.toolsui_play_my_id, c7639sQ);
            ZA2 za2 = AbstractC0143Bj0.M;
            long j = C0247Cj0.j;
            C4643hD0 c4643hD3 = c4643hD0;
            DA2.b(strI, null, j, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2, c7639sQ, 0, 1572864, 65530);
            String strI2 = xi1 != null ? xi1.a : null;
            c7639sQ.b0(-335425477);
            if (strI2 == null) {
                strI2 = AbstractC5952m63.i(R.string.toolsui_play_my_id_pending, c7639sQ);
            }
            c7639sQ.r(false);
            DA2.b(strI2, null, C0247Cj0.n, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, AbstractC0143Bj0.n, c7639sQ, 0, 1572864, 65530);
            c7639sQ.r(true);
            c7639sQ.r(true);
            InterfaceC6268nI interfaceC6268nI = (InterfaceC6268nI) c7639sQ.l(CQ.d);
            if (xi1 != null) {
                c7639sQ.b0(325383695);
                C3118bX1 c3118bX1B2 = AbstractC2850aX1.b(AbstractC8255ui.g(8), C8289uq0.X, c7639sQ, 6);
                int i3 = c7639sQ.P;
                AB1 ab1N3 = c7639sQ.n();
                InterfaceC3170bi1 interfaceC3170bi1C3 = AbstractC3172bi3.c(c7639sQ, c2527Yh1);
                if (!z) {
                    AbstractC2904ai3.m();
                    throw null;
                }
                c7639sQ.f0();
                if (c7639sQ.O) {
                    c4643hD1 = c4643hD3;
                    c7639sQ.m(c4643hD1);
                } else {
                    c4643hD1 = c4643hD3;
                    c7639sQ.o0();
                }
                Ve3.g(c7639sQ, mp2, c3118bX1B2);
                Ve3.g(c7639sQ, mp3, ab1N3);
                if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i3))) {
                    mp = mp4;
                    AbstractC6494o8.n(i3, c7639sQ, i3, mp);
                } else {
                    mp = mp4;
                }
                Ve3.g(c7639sQ, mp5, interfaceC3170bi1C3);
                String strI3 = AbstractC5952m63.i(R.string.toolsui_play_copy, c7639sQ);
                C1458Oa0 c1458Oa0 = new C1458Oa0(4, interfaceC6268nI, xi1);
                C4264fo0 c4264fo0 = AbstractC4532go0.m;
                V93.b(strI3, c1458Oa0, c4264fo0, false, c7639sQ, 384);
                String strJ = AbstractC5952m63.j(R.string.toolsui_play_share_text, new Object[]{xi1.a}, c7639sQ);
                String strI4 = AbstractC5952m63.i(R.string.toolsui_play_share, c7639sQ);
                V93.b(strI4, new C4595h3(strJ, (Context) this.R, strI4, 20), c4264fo0, false, c7639sQ, 384);
                c7639sQ.r(true);
                MP mp6 = mp;
                C4643hD0 c4643hD4 = c4643hD1;
                DA2.b(AbstractC5952m63.i(R.string.toolsui_play_my_name, c7639sQ), null, j, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2, c7639sQ, 0, 1572864, 65530);
                C3118bX1 c3118bX1B3 = AbstractC2850aX1.b(AbstractC8255ui.a, c1309Mp, c7639sQ, 48);
                int i4 = c7639sQ.P;
                AB1 ab1N4 = c7639sQ.n();
                InterfaceC3170bi1 interfaceC3170bi1C4 = AbstractC3172bi3.c(c7639sQ, c2527Yh1);
                if (!z) {
                    AbstractC2904ai3.m();
                    throw null;
                }
                c7639sQ.f0();
                if (c7639sQ.O) {
                    c7639sQ.m(c4643hD4);
                } else {
                    c7639sQ.o0();
                }
                Ve3.g(c7639sQ, mp2, c3118bX1B3);
                Ve3.g(c7639sQ, mp3, ab1N4);
                if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i4))) {
                    AbstractC6494o8.n(i4, c7639sQ, i4, mp6);
                }
                Ve3.g(c7639sQ, mp5, interfaceC3170bi1C4);
                c7639sQ.b0(59194296);
                String strI5 = xi1.b;
                if (AbstractC8011tn2.o(strI5)) {
                    strI5 = AbstractC5952m63.i(R.string.toolsui_play_no_name, c7639sQ);
                }
                c7639sQ.r(false);
                ZA2 za3 = AbstractC0143Bj0.t;
                long j2 = C0247Cj0.i;
                if (1.0f <= 0.0d) {
                    throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                }
                DA2.b(strI5, new LayoutWeightElement(AbstractC9316yf3.e(1.0f, Float.MAX_VALUE), true), j2, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, za3, c7639sQ, 0, 1575984, 55288);
                String strI6 = AbstractC5952m63.i(R.string.toolsui_play_edit_name, c7639sQ);
                c7639sQ.b0(59204181);
                Object objQ = c7639sQ.Q();
                if (objQ == C6300nQ.a) {
                    objQ = new C1151Lb0((InterfaceC6123mk1) this.S, 8);
                    c7639sQ.l0(objQ);
                }
                c7639sQ.r(false);
                V93.b(strI6, (InterfaceC0035Ai0) objQ, c4264fo0, false, c7639sQ, 432);
                c7639sQ.r(true);
                V93.e((InterfaceC6123mk1) this.T, "name", c7639sQ);
                c7639sQ.r(false);
            } else {
                c7639sQ.b0(326732970);
                AbstractC9564zb3.d(AbstractC5952m63.i(R.string.toolsui_play_my_id_wait, c7639sQ), null, false, c7639sQ, 0, 6);
                c7639sQ.r(false);
            }
        }
        return UG2.a;
    }

    private final Object h(Object obj, Object obj2, Object obj3) {
        C7639sQ c7639sQ = (C7639sQ) obj2;
        if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            String strI = AbstractC5952m63.i(R.string.toolsui_market_record, c7639sQ);
            ZA2 za2N = C6536oI.N();
            C4506gi c4506gi = C4506gi.a;
            c4506gi.a();
            DA2.b(strI, null, C4506gi.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2N, c7639sQ, 0, 0, 65530);
            C2527Yh1 c2527Yh1 = C2527Yh1.b;
            String strH = AbstractC7896tN0.h(c2527Yh1, AbstractC7156qc1.a, c7639sQ, R.string.toolsui_market_record_note, c7639sQ);
            ZA2 za2B0 = C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f);
            c4506gi.a();
            DA2.b(strH, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B0, c7639sQ, 0, 0, 65530);
            float f = AbstractC7156qc1.c;
            AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, f));
            InterfaceC6123mk1 interfaceC6123mk1 = (InterfaceC6123mk1) this.R;
            String str = (String) interfaceC6123mk1.getValue();
            String strI2 = AbstractC5952m63.i(R.string.toolsui_market_company, c7639sQ);
            InterfaceC3170bi1 interfaceC3170bi1D = d.d(c2527Yh1, 1.0f);
            c7639sQ.b0(145649179);
            Object objQ = c7639sQ.Q();
            C6536oI c6536oI = C6300nQ.a;
            if (objQ == c6536oI) {
                objQ = new C1770Ra0(interfaceC6123mk1, 21);
                c7639sQ.l0(objQ);
            }
            c7639sQ.r(false);
            AbstractC9264yU0.e(str, (InterfaceC0139Bi0) objQ, strI2, interfaceC3170bi1D, false, c7639sQ, 27696, 0);
            float f2 = AbstractC7156qc1.b;
            AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, f2));
            C3118bX1 c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.g(f2), C8289uq0.X, c7639sQ, 6);
            int i = c7639sQ.P;
            AB1 ab1N = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, c2527Yh1);
            InterfaceC5228jQ.g.getClass();
            C4643hD0 c4643hD0 = C4962iQ.b;
            if (!(c7639sQ.a instanceof InterfaceC5041ii)) {
                AbstractC2904ai3.m();
                throw null;
            }
            c7639sQ.f0();
            if (c7639sQ.O) {
                c7639sQ.m(c4643hD0);
            } else {
                c7639sQ.o0();
            }
            Ve3.g(c7639sQ, C4962iQ.f, c3118bX1B);
            Ve3.g(c7639sQ, C4962iQ.e, ab1N);
            MP mp = C4962iQ.g;
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i))) {
                AbstractC6494o8.n(i, c7639sQ, i, mp);
            }
            Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
            InterfaceC6123mk1 interfaceC6123mk2 = (InterfaceC6123mk1) this.S;
            String str2 = (String) interfaceC6123mk2.getValue();
            c7639sQ.b0(956624279);
            Object objQ2 = c7639sQ.Q();
            if (objQ2 == c6536oI) {
                objQ2 = new C1770Ra0(interfaceC6123mk2, 22);
                c7639sQ.l0(objQ2);
            }
            InterfaceC0139Bi0 interfaceC0139Bi0 = (InterfaceC0139Bi0) objQ2;
            c7639sQ.r(false);
            String strI3 = AbstractC5952m63.i(R.string.toolsui_market_quantity, c7639sQ);
            if (1.0f <= 0.0d) {
                throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
            }
            AbstractC9264yU0.e(str2, interfaceC0139Bi0, strI3, new LayoutWeightElement(AbstractC9316yf3.e(1.0f, Float.MAX_VALUE), true), false, c7639sQ, 48, 16);
            InterfaceC6123mk1 interfaceC6123mk3 = (InterfaceC6123mk1) this.T;
            String str3 = (String) interfaceC6123mk3.getValue();
            c7639sQ.b0(956631929);
            Object objQ3 = c7639sQ.Q();
            if (objQ3 == c6536oI) {
                objQ3 = new C1770Ra0(interfaceC6123mk3, 23);
                c7639sQ.l0(objQ3);
            }
            InterfaceC0139Bi0 interfaceC0139Bi1 = (InterfaceC0139Bi0) objQ3;
            c7639sQ.r(false);
            String strI4 = AbstractC5952m63.i(R.string.toolsui_market_buy_price, c7639sQ);
            if (1.0f <= 0.0d) {
                throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
            }
            boolean z = true;
            AbstractC9264yU0.e(str3, interfaceC0139Bi1, strI4, new LayoutWeightElement(AbstractC9316yf3.e(1.0f, Float.MAX_VALUE), true), false, c7639sQ, 48, 16);
            c7639sQ.r(true);
            AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, f));
            String strI5 = AbstractC5952m63.i(R.string.toolsui_market_add_position, c7639sQ);
            if (!(!AbstractC8011tn2.o((String) interfaceC6123mk1.getValue())) || AbstractC7475rn2.i((String) interfaceC6123mk2.getValue()) == null || AbstractC7475rn2.i((String) interfaceC6123mk3.getValue()) == null) {
                z = false;
            }
            InterfaceC3170bi1 interfaceC3170bi1D2 = d.d(c2527Yh1, 1.0f);
            c7639sQ.b0(145683978);
            InterfaceC0659Gi0 interfaceC0659Gi0 = (InterfaceC0659Gi0) this.Q;
            boolean zG = c7639sQ.g(interfaceC0659Gi0);
            Object objQ4 = c7639sQ.Q();
            if (zG || objQ4 == c6536oI) {
                C8637w8 c8637w8 = new C8637w8(interfaceC0659Gi0, interfaceC6123mk2, interfaceC6123mk3, interfaceC6123mk1, 22);
                c7639sQ.l0(c8637w8);
                objQ4 = c8637w8;
            }
            c7639sQ.r(false);
            AbstractC3248c11.a(strI5, (InterfaceC0035Ai0) objQ4, interfaceC3170bi1D2, null, z, 0L, c7639sQ, 384, 40);
        }
        return UG2.a;
    }

    private final Object l(Object obj, Object obj2, Object obj3) {
        C7639sQ c7639sQ;
        C7639sQ c7639sQ2 = (C7639sQ) obj2;
        if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ2.F()) {
            c7639sQ2.V();
        } else {
            C1309Mp c1309Mp = C8289uq0.Y;
            C2527Yh1 c2527Yh1 = C2527Yh1.b;
            C3118bX1 c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.a, c1309Mp, c7639sQ2, 48);
            int i = c7639sQ2.P;
            AB1 ab1N = c7639sQ2.n();
            InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ2, c2527Yh1);
            InterfaceC5228jQ.g.getClass();
            C4643hD0 c4643hD0 = C4962iQ.b;
            boolean z = c7639sQ2.a instanceof InterfaceC5041ii;
            if (!z) {
                AbstractC2904ai3.m();
                throw null;
            }
            c7639sQ2.f0();
            if (c7639sQ2.O) {
                c7639sQ2.m(c4643hD0);
            } else {
                c7639sQ2.o0();
            }
            MP mp = C4962iQ.f;
            Ve3.g(c7639sQ2, mp, c3118bX1B);
            MP mp2 = C4962iQ.e;
            Ve3.g(c7639sQ2, mp2, ab1N);
            MP mp3 = C4962iQ.g;
            if (c7639sQ2.O || !AbstractC2894ag3.b(c7639sQ2.Q(), Integer.valueOf(i))) {
                AbstractC6494o8.n(i, c7639sQ2, i, mp3);
            }
            MP mp4 = C4962iQ.d;
            Ve3.g(c7639sQ2, mp4, interfaceC3170bi1C);
            if (1.0f <= 0.0d) {
                throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
            }
            LayoutWeightElement layoutWeightElement = new LayoutWeightElement(AbstractC9316yf3.e(1.0f, Float.MAX_VALUE), true);
            MM mmA = KM.a(AbstractC8255ui.c, C8289uq0.a0, c7639sQ2, 0);
            int i2 = c7639sQ2.P;
            AB1 ab1N2 = c7639sQ2.n();
            InterfaceC3170bi1 interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ2, layoutWeightElement);
            if (!z) {
                AbstractC2904ai3.m();
                throw null;
            }
            c7639sQ2.f0();
            if (c7639sQ2.O) {
                c7639sQ2.m(c4643hD0);
            } else {
                c7639sQ2.o0();
            }
            Ve3.g(c7639sQ2, mp, mmA);
            Ve3.g(c7639sQ2, mp2, ab1N2);
            if (c7639sQ2.O || !AbstractC2894ag3.b(c7639sQ2.Q(), Integer.valueOf(i2))) {
                AbstractC6494o8.n(i2, c7639sQ2, i2, mp3);
            }
            Ve3.g(c7639sQ2, mp4, interfaceC3170bi1C2);
            C5625ku c5625ku = (C5625ku) this.Q;
            String str = c5625ku.b;
            ZA2 za2B0 = C6536oI.b0(16.0f, 24.0f, C1794Rg0.S, 0.0f);
            C4506gi.a.a();
            DA2.b(str, null, C4506gi.c().p, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, za2B0, c7639sQ2, 0, 3120, 55290);
            c7639sQ2.b0(-760219859);
            String str2 = c5625ku.c;
            boolean z2 = !AbstractC8011tn2.o(str2);
            String str3 = c5625ku.d;
            if (z2 || (!AbstractC8011tn2.o(str3))) {
                List listI = AbstractC6820pM.i(str2, str3);
                ArrayList arrayList = new ArrayList();
                for (Object obj4 : listI) {
                    if (!AbstractC8011tn2.o((String) obj4)) {
                        arrayList.add(obj4);
                    }
                }
                String strQ = AbstractC6552oM.Q(arrayList, " · ", null, null, null, 62);
                ZA2 za2B1 = C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f);
                C4506gi.a.a();
                DA2.b(strQ, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B1, c7639sQ2, 0, 0, 65530);
                c7639sQ = c7639sQ2;
            } else {
                c7639sQ = c7639sQ2;
            }
            c7639sQ.r(false);
            c7639sQ.r(true);
            C7639sQ c7639sQ3 = c7639sQ;
            AbstractC6905pf3.c(new C4595h3((C3639dU) ((WU) this.R), (C9644zu) this.S, c5625ku, 29), null, false, null, null, null, null, null, null, OO.b, c7639sQ3, 805306368, 510);
            AbstractC6905pf3.c(new PW0(c5625ku, (InterfaceC6123mk1) this.T, 1), null, false, null, null, null, null, null, null, OO.c, c7639sQ3, 805306368, 510);
            c7639sQ.r(true);
        }
        return UG2.a;
    }

    /* JADX WARN: Code duplicated, block: B:157:0x0319  */
    /* JADX WARN: Code duplicated, block: B:164:0x0343  */
    /* JADX WARN: Code duplicated, block: B:170:0x0367  */
    /* JADX WARN: Code duplicated, block: B:54:0x00fe  */
    private final Object m(Object obj, Object obj2, Object obj3) {
        List<C9474zF2> listQ0;
        Y2 y2;
        C4682hN c4682hN;
        Object nu1;
        Object nu2;
        C8359v6 c8359v6;
        Object nu3;
        boolean z = false;
        z = false;
        String str = (String) obj;
        long jLongValue = ((Number) obj2).longValue();
        long jLongValue2 = ((Number) obj3).longValue();
        if (!((C3937eb1) this.Q).h0(str)) {
            if ((((C8890x5) this.R) != null && ((C3816e8) this.S).f) || ((C3937eb1) this.Q).v || ((C3937eb1) this.Q).d0.r().equals("callee")) {
                H7 h7 = (H7) this.T;
                InterfaceC0035Ai0 interfaceC0035Ai0 = h7.D0;
                if (interfaceC0035Ai0 != null) {
                    if (!h7.t0 && !AbstractC8011tn2.o(str)) {
                        try {
                            nu3 = (String) interfaceC0035Ai0.a();
                        } catch (Throwable th) {
                            nu3 = new NU1(th);
                        }
                        String str2 = (String) (nu3 instanceof NU1 ? null : nu3);
                        h7.r.k("DUET line chars=" + str.length() + " by=" + (str2 != null ? "peer" : "owner"));
                        if (str2 == null) {
                            str2 = "Boss";
                        }
                        H7.P0(h7, AbstractC1258Mc0.j("[", str2, "]: ", str), true, null, true, null, true, false, null, 212);
                    }
                } else if (!h7.C0) {
                    C8890x5 c8890x5 = h7.E;
                    if (c8890x5 == null || h7.t0 || AbstractC8011tn2.o(str)) {
                        H7.P0(h7, str, true, null, false, null, false, false, null, 252);
                    } else {
                        if (((InterfaceC2721a3) c8890x5.d) == null) {
                            c4682hN = null;
                        } else {
                            synchronized (h7.G) {
                                listQ0 = AbstractC6552oM.q0(h7.G);
                            }
                            h7.n0(new C9474zF2(false, str));
                            if (C4059f3.b != null) {
                                C3791e3 c3791e3 = C4059f3.b;
                                if (c3791e3 == null || (y2 = (Y2) c3791e3.d) == null) {
                                    y2 = new Y2();
                                }
                                Y2 y3 = y2;
                                C4682hN c4682hNA = Th3.a();
                                ArrayList arrayList = new ArrayList(AbstractC7088qM.r(listQ0, 10));
                                for (C9474zF2 c9474zF2 : listQ0) {
                                    arrayList.add(new C9474zF2(c9474zF2.a, B83.e(c9474zF2.b, (List) c8890x5.b)));
                                }
                                String strE = B83.e(str, (List) c8890x5.b);
                                Z6 z6 = new Z6(h7, y3, str, c4682hNA, 0);
                                if (C4059f3.b != null && !AbstractC8011tn2.o(strE)) {
                                    AtomicInteger atomicInteger = C4059f3.d;
                                    if (atomicInteger.incrementAndGet() > 8) {
                                        atomicInteger.decrementAndGet();
                                    } else {
                                        C4059f3.e.execute(new RunnableC3524d3(z6, arrayList, strE, false ? 1 : 0));
                                    }
                                }
                                c4682hN = c4682hNA;
                            } else {
                                c4682hN = null;
                            }
                        }
                        Set set = AbstractC4779hj.a;
                        boolean zA = AbstractC4779hj.a(str, (List) c8890x5.b);
                        if (!C8806wl1.b.b) {
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            try {
                                nu1 = Long.valueOf(((Number) ((InterfaceC0035Ai0) c8890x5.e).a()).longValue());
                            } catch (Throwable th2) {
                                nu1 = new NU1(th2);
                            }
                            boolean z2 = nu1 instanceof NU1;
                            Object obj4 = nu1;
                            if (z2) {
                                obj4 = 0L;
                            }
                            long jLongValue3 = ((Number) obj4).longValue();
                            boolean z3 = jLongValue3 > 0 && jCurrentTimeMillis < jLongValue3 && jLongValue3 - jCurrentTimeMillis <= 1800000;
                            Set set2 = AbstractC4779hj.a;
                            String strE2 = AbstractC6079mb1.e(" ", AbstractC6392nk2.m(AbstractC6392nk2.i(str)), " ");
                            char c = (zA && AbstractC4779hj.f.a(strE2)) ? (char) 2 : ((AbstractC4779hj.b.a(strE2) || AbstractC5868ln2.x(strE2, " your name ", false)) && (AbstractC4779hj.c.a(strE2) || AbstractC4779hj.e.a(strE2) || AbstractC5868ln2.x(strE2, " quiet ", false)) && AbstractC4779hj.d.a(strE2)) ? (char) 1 : (char) 0;
                            if (c == 1) {
                                try {
                                    ((InterfaceC0139Bi0) c8890x5.f).k(Long.valueOf(jCurrentTimeMillis + 1800000));
                                } catch (Throwable unused) {
                                }
                                try {
                                    C9238yN2 c9238yN2 = C9238yN2.a;
                                    if (C9238yN2.F() && C9238yN2.y()) {
                                        z = true;
                                    }
                                    nu2 = Boolean.valueOf(z);
                                } catch (Throwable th3) {
                                    nu2 = new NU1(th3);
                                }
                                Boolean bool = Boolean.TRUE;
                                boolean z4 = nu2 instanceof NU1;
                                Object obj5 = nu2;
                                if (z4) {
                                    obj5 = bool;
                                }
                                boolean zBooleanValue = ((Boolean) obj5).booleanValue();
                                InterfaceC0139Bi0 interfaceC0139Bi0 = h7.r;
                                int length = str.length();
                                StringBuilder sbD = AbstractC2868ab2.d("ATTEND name_only on min=30 was_on=", " can_tell=", " chars=", z3, zBooleanValue);
                                sbD.append(length);
                                interfaceC0139Bi0.k(sbD.toString());
                                Set set3 = AbstractC4779hj.a;
                                H7.P0(h7, str, true, null, true, null, true, false, AbstractC4779hj.d(h7.F, true, zBooleanValue), 84);
                            } else if (c == 2 && z3) {
                                try {
                                    ((InterfaceC0139Bi0) c8890x5.f).k(0L);
                                } catch (Throwable unused2) {
                                }
                                h7.r.k("ATTEND name_only off by=user chars=" + str.length());
                                Set set4 = AbstractC4779hj.a;
                                H7.P0(h7, str, true, null, true, null, true, false, AbstractC4779hj.d(h7.F, false, true), 84);
                            } else if (z3 && !zA && !h7.O0(str)) {
                                synchronized (h7.C) {
                                    h7.W("attendAside", str);
                                    C8359v6 c8359v7 = h7.Y;
                                    if (c8359v7 == null) {
                                        c8359v6 = null;
                                    } else {
                                        if (!AbstractC8606w13.d(c8359v7.a, str)) {
                                            c8359v7 = null;
                                        }
                                        if (c8359v7 != null) {
                                            h7.Y = null;
                                            c8359v6 = c8359v7;
                                        } else {
                                            c8359v6 = null;
                                        }
                                    }
                                }
                                if (c8359v6 != null) {
                                    h7.f0(c8359v6, "aside", "");
                                }
                                h7.r.k("ATTEND silent by=name_only chars=" + str.length() + " - no request");
                            } else if (c4682hN != null) {
                                h7.C0(c8890x5, str, jLongValue, jLongValue2, zA, null);
                            } else {
                                h7.C0(c8890x5, str, jLongValue, jLongValue2, zA, null);
                            }
                        } else if (c4682hN != null || zA || h7.O0(str)) {
                            h7.C0(c8890x5, str, jLongValue, jLongValue2, zA, null);
                        } else {
                            AbstractC5030if3.f(h7.B, null, 0, new C9436z7(h7, c8890x5, str, jLongValue, jLongValue2, c4682hN, null), 3);
                        }
                    }
                } else if (!h7.t0 && !AbstractC8011tn2.o(str)) {
                    H7.P0(h7, str, true, null, true, null, true, false, null, 212);
                }
            } else {
                ((H7) this.T).i(str);
            }
        }
        return UG2.a;
    }

    private final Object n(Object obj, Object obj2, Object obj3) {
        InterfaceC6123mk1 interfaceC6123mk1;
        I80 i80 = (I80) obj;
        C7639sQ c7639sQ = (C7639sQ) obj2;
        int iIntValue = ((Number) obj3).intValue();
        if ((iIntValue & 14) == 0) {
            iIntValue |= c7639sQ.g(i80) ? 4 : 2;
        }
        int i = iIntValue;
        if ((i & 91) == 18 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            C1041Jz2 c1041Jz2N = AbstractC2904ai3.n(c7639sQ);
            InterfaceC3170bi1 interfaceC3170bi1B = i80.b(d.d(C2527Yh1.b, 1.0f));
            C5395k22 c5395k22 = C5395k22.f0;
            InterfaceC6123mk1 interfaceC6123mk2 = (InterfaceC6123mk1) this.R;
            IH.i((String) this.Q, c5395k22, interfaceC3170bi1B, false, true, null, null, null, null, ZF2.m(97716094, c7639sQ, new C7808t3(interfaceC6123mk2, 26)), null, null, null, false, null, null, null, false, 0, 0, null, c1041Jz2N, c7639sQ, 805330992, 0, 0, 2096616);
            boolean zBooleanValue = ((Boolean) interfaceC6123mk2.getValue()).booleanValue();
            c7639sQ.b0(510070339);
            Object objQ = c7639sQ.Q();
            if (objQ == C6300nQ.a) {
                interfaceC6123mk1 = interfaceC6123mk2;
                objQ = new O91(interfaceC6123mk1, 25);
                c7639sQ.l0(objQ);
            } else {
                interfaceC6123mk1 = interfaceC6123mk2;
            }
            c7639sQ.r(false);
            i80.a(zBooleanValue, (InterfaceC0035Ai0) objQ, null, null, false, null, 0L, 0.0f, 0.0f, null, ZF2.m(-899743425, c7639sQ, new C0858Ig((List) this.S, this.T, interfaceC6123mk1, 21, false)), c7639sQ, 48, 6 | ((i << 3) & 112));
        }
        return UG2.a;
    }

    private final Object o(Object obj, Object obj2, Object obj3) {
        C7639sQ c7639sQ = (C7639sQ) obj2;
        if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            AbstractC2904ai3.a(AbstractC5952m63.i(R.string.settings_core_optional_maps_note, c7639sQ), null, EnumC4567gx.O, c7639sQ, 384, 2);
            C2527Yh1 c2527Yh1 = C2527Yh1.b;
            float f = 10;
            AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, f));
            InterfaceC6123mk1 interfaceC6123mk1 = (InterfaceC6123mk1) this.Q;
            String str = (String) interfaceC6123mk1.getValue();
            c7639sQ.b0(234859081);
            Object objQ = c7639sQ.Q();
            C6536oI c6536oI = C6300nQ.a;
            InterfaceC6123mk1 interfaceC6123mk2 = (InterfaceC6123mk1) this.R;
            if (objQ == c6536oI) {
                objQ = new C6201n3(interfaceC6123mk1, interfaceC6123mk2, 14);
                c7639sQ.l0(objQ);
            }
            InterfaceC0139Bi0 interfaceC0139Bi0 = (InterfaceC0139Bi0) objQ;
            c7639sQ.r(false);
            String strI = AbstractC5952m63.i(R.string.settings_core_optional_maps_hint, c7639sQ);
            InterfaceC6123mk1 interfaceC6123mk3 = (InterfaceC6123mk1) this.S;
            boolean zBooleanValue = ((Boolean) interfaceC6123mk3.getValue()).booleanValue();
            c7639sQ.b0(234865278);
            Object objQ2 = c7639sQ.Q();
            if (objQ2 == c6536oI) {
                objQ2 = new O91(interfaceC6123mk3, 28);
                c7639sQ.l0(objQ2);
            }
            c7639sQ.r(false);
            AbstractC4510gi3.e(str, interfaceC0139Bi0, strI, zBooleanValue, (InterfaceC0035Ai0) objQ2, c7639sQ, 24624);
            AbstractC4510gi3.d(((Boolean) AbstractC6494o8.s(c2527Yh1, f, c7639sQ, interfaceC6123mk2)).booleanValue(), false, null, new C8908x82(0, interfaceC6123mk1, interfaceC6123mk2, (S72) this.T), c7639sQ, 0, 6);
        }
        return UG2.a;
    }

    private final Object p(Object obj, Object obj2, Object obj3) {
        int i;
        String strQ;
        C7639sQ c7639sQ = (C7639sQ) obj2;
        if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            c7639sQ.b0(-722659712);
            if (((C2624Zf2) this.R).d) {
                AbstractC6622oc3.c(AbstractC5952m63.i(R.string.toolsui_proom_rules_end, c7639sQ), false, c7639sQ, 0, 2);
            }
            c7639sQ.r(false);
            C2893ag2 c2893ag2 = (C2893ag2) this.S;
            if (!c2893ag2.b() && ((i = c2893ag2.c) <= 2 || c2893ag2.r.isEmpty())) {
                ZB0 zb0O = AbstractC9316yf3.o(0, i);
                ArrayList arrayList = new ArrayList();
                YB0 it = zb0O.iterator();
                while (it.Q) {
                    Object next = it.next();
                    int iIntValue = ((Number) next).intValue();
                    Integer num = c2893ag2.d;
                    if (num == null || iIntValue != num.intValue()) {
                        arrayList.add(next);
                    }
                }
                boolean z = i > 2;
                Set set = c2893ag2.t;
                String strQ2 = (String) this.T;
                if (z) {
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj4 : arrayList) {
                        if (!set.contains(Integer.valueOf(((Number) obj4).intValue()))) {
                            arrayList2.add(obj4);
                        }
                    }
                    strQ = AbstractC6552oM.Q(arrayList2, ", ", null, null, new C1272Mf2(c2893ag2, 1), 30);
                } else {
                    strQ = strQ2;
                }
                if (i > 2) {
                    ArrayList arrayList3 = new ArrayList();
                    for (Object obj5 : arrayList) {
                        if (set.contains(Integer.valueOf(((Number) obj5).intValue()))) {
                            arrayList3.add(obj5);
                        }
                    }
                    strQ2 = AbstractC6552oM.Q(arrayList3, ", ", null, null, new C1272Mf2(c2893ag2, 0), 30);
                }
                if (c2893ag2.p != null) {
                    c7639sQ.b0(-926994869);
                    c7639sQ.r(false);
                } else if (c2893ag2.n) {
                    c7639sQ.b0(-722638495);
                    AbstractC6622oc3.c(AbstractC5952m63.j(R.string.toolsui_proom_rematch_waiting, new Object[]{strQ}, c7639sQ), false, c7639sQ, 0, 2);
                    c7639sQ.r(false);
                } else {
                    c7639sQ.b0(-926851370);
                    c7639sQ.b0(-722634546);
                    if (c2893ag2.o) {
                        AbstractC6622oc3.c(AbstractC5952m63.j(R.string.toolsui_proom_rematch_them, new Object[]{strQ2}, c7639sQ), false, c7639sQ, 0, 2);
                    }
                    c7639sQ.r(false);
                    AbstractC7956tb3.q(AbstractC5952m63.i(R.string.toolsui_proom_rematch, c7639sQ), (InterfaceC0035Ai0) this.Q, null, AbstractC6726p03.k0(), false, c7639sQ, 0, 20);
                    c7639sQ.r(false);
                }
            }
        }
        return UG2.a;
    }

    private final Object r(Object obj, Object obj2, Object obj3) {
        String strG;
        C7639sQ c7639sQ = (C7639sQ) obj2;
        if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            String strI = AbstractC5952m63.i(R.string.settings_safety_social_autopost_callout, c7639sQ);
            InterfaceC6123mk1 interfaceC6123mk1 = (InterfaceC6123mk1) this.Q;
            boolean zBooleanValue = ((Boolean) interfaceC6123mk1.getValue()).booleanValue();
            EnumC4567gx enumC4567gx = EnumC4567gx.P;
            AbstractC2904ai3.a(strI, null, zBooleanValue ? enumC4567gx : EnumC4567gx.O, c7639sQ, 0, 2);
            C2527Yh1 c2527Yh1 = C2527Yh1.b;
            String strH = AbstractC7896tN0.h(c2527Yh1, 10, c7639sQ, R.string.settings_safety_social_autopost_toggle, c7639sQ);
            boolean zBooleanValue2 = ((Boolean) interfaceC6123mk1.getValue()).booleanValue();
            C3438ci2 c3438ci2 = new C3438ci2(2, interfaceC6123mk1, (C2528Yh2) this.R);
            if (((Boolean) interfaceC6123mk1.getValue()).booleanValue()) {
                c7639sQ.b0(987206525);
                strG = AbstractC5952m63.j(R.string.settings_safety_social_autopost_on, new Object[]{AbstractC2894ag3.b((String) ((InterfaceC6123mk1) this.S).getValue(), "FACEBOOK") ? "Facebook" : "Instagram"}, c7639sQ);
                c7639sQ.r(false);
            } else {
                strG = AbstractC7896tN0.g(c7639sQ, 987215535, R.string.settings_safety_social_autopost_off, c7639sQ, false);
            }
            AbstractC2904ai3.k(strH, zBooleanValue2, c3438ci2, strG, null, false, "social.autopost", c7639sQ, 1572864, 48);
            if (((Boolean) interfaceC6123mk1.getValue()).booleanValue() && !((Boolean) ((InterfaceC6123mk1) this.T).getValue()).booleanValue()) {
                AbstractC2904ai3.a(AbstractC7896tN0.h(c2527Yh1, 8, c7639sQ, R.string.settings_safety_social_autopost_no_unlock, c7639sQ), null, enumC4567gx, c7639sQ, 384, 2);
            }
        }
        return UG2.a;
    }

    private final Object s(Object obj, Object obj2, Object obj3) {
        C7639sQ c7639sQ = (C7639sQ) obj2;
        if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            AbstractC9647zu2.b(AbstractC5952m63.i(R.string.system_tapsend_title, c7639sQ), AbstractC5952m63.i(R.string.system_tapsend_send_subtitle, c7639sQ), c7639sQ, 0);
            S92 s92 = S92.a;
            Y92 y92 = (Y92) this.T;
            if (AbstractC2894ag3.b(y92, s92) ? true : AbstractC2894ag3.b(y92, T92.a)) {
                c7639sQ.b0(451970872);
                AbstractC9647zu2.e(AbstractC6726p03.o0(), AbstractC5952m63.i(R.string.system_tapsend_share_copying, c7639sQ), null, Float.valueOf(-1.0f), 0L, null, c7639sQ, 3072, 52);
                AbstractC9647zu2.a(ZF2.m(626161899, c7639sQ, new C9416z3(24, (C7775sv2) ((InterfaceC0035Ai0) this.S))), c7639sQ, 6);
                c7639sQ.r(false);
            } else {
                c7639sQ.b0(568777028);
                I2.a(y92, (C7775sv2) ((InterfaceC0035Ai0) this.Q), (C7775sv2) ((InterfaceC0035Ai0) this.R), c7639sQ, 0);
                c7639sQ.r(false);
            }
        }
        return UG2.a;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: ConstructorVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r12v9 ??, still in use, count: 1, list:
          (r12v9 ?? I:java.lang.Object) from 0x00ca: INVOKE (r11v1 ?? I:sQ), (r12v9 ?? I:java.lang.Object) VIRTUAL call: sQ.l0(java.lang.Object):void A[MD:(java.lang.Object):void (m)]
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
        	at java.base/java.util.ArrayList.forEach(Unknown Source)
        	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
        	at jadx.core.utils.InsnRemover.perform(InsnRemover.java:75)
        	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:59)
        	at jadx.core.dex.visitors.ConstructorVisitor.visit(ConstructorVisitor.java:42)
        */
    private final java.lang.Object t(
    /*  JADX ERROR: JadxRuntimeException in pass: ConstructorVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r12v9 ??, still in use, count: 1, list:
          (r12v9 ?? I:java.lang.Object) from 0x00ca: INVOKE (r11v1 ?? I:sQ), (r12v9 ?? I:java.lang.Object) VIRTUAL call: sQ.l0(java.lang.Object):void A[MD:(java.lang.Object):void (m)]
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
        	at java.base/java.util.ArrayList.forEach(Unknown Source)
        	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
        	at jadx.core.utils.InsnRemover.perform(InsnRemover.java:75)
        	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:59)
        */
    /*  JADX ERROR: Method generation error
        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r10v0 ??
        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
        	at jadx.core.codegen.MethodGen.addMethodArguments(MethodGen.java:215)
        	at jadx.core.codegen.MethodGen.addDefinition(MethodGen.java:150)
        	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:415)
        	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
        	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$2(ClassGen.java:299)
        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(Unknown Source)
        	at java.base/java.util.ArrayList.forEach(Unknown Source)
        	at java.base/java.util.stream.SortedOps$RefSortingSink.end(Unknown Source)
        	at java.base/java.util.stream.Sink$ChainedReference.end(Unknown Source)
        	at java.base/java.util.stream.ReferencePipeline$7$1FlatMap.end(Unknown Source)
        	at java.base/java.util.stream.AbstractPipeline.copyInto(Unknown Source)
        	at java.base/java.util.stream.AbstractPipeline.wrapAndCopyInto(Unknown Source)
        	at java.base/java.util.stream.ForEachOps$ForEachOp.evaluateSequential(Unknown Source)
        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.evaluateSequential(Unknown Source)
        	at java.base/java.util.stream.AbstractPipeline.evaluate(Unknown Source)
        	at java.base/java.util.stream.ReferencePipeline.forEach(Unknown Source)
        	at jadx.core.codegen.ClassGen.addInnerClsAndMethods(ClassGen.java:295)
        	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:284)
        	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:268)
        	at jadx.core.codegen.ClassGen.addClassCode(ClassGen.java:160)
        	at jadx.core.codegen.ClassGen.makeClass(ClassGen.java:104)
        	at jadx.core.codegen.CodeGen.wrapCodeGen(CodeGen.java:45)
        	at jadx.core.codegen.CodeGen.generateJavaCode(CodeGen.java:34)
        	at jadx.core.codegen.CodeGen.generate(CodeGen.java:22)
        	at jadx.core.ProcessClass.process(ProcessClass.java:89)
        	at jadx.core.ProcessClass.generateCode(ProcessClass.java:127)
        	at jadx.core.dex.nodes.ClassNode.generateClassCode(ClassNode.java:414)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:402)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:320)
        */

    private final Object u(Object obj, Object obj2, Object obj3) {
        int i;
        C7639sQ c7639sQ = (C7639sQ) obj2;
        if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            AbstractC2904ai3.b(0, 2, c7639sQ, null, AbstractC5952m63.i(R.string.settings_safety_touchguard_sensitivity_label, c7639sQ));
            float f = 8;
            C7184qi c7184qiG = AbstractC8255ui.g(f);
            InterfaceC6123mk1 interfaceC6123mk1 = (InterfaceC6123mk1) this.Q;
            FD2 fd2 = (FD2) this.R;
            AbstractC3956ef0.a(null, c7184qiG, null, 0, 0, null, ZF2.m(-1936590953, c7639sQ, new C3562dA2(2, interfaceC6123mk1, fd2)), c7639sQ, 1572912, 61);
            C2527Yh1 c2527Yh1 = C2527Yh1.b;
            int iOrdinal = ((EnumC7858tD2) AbstractC6494o8.s(c2527Yh1, f, c7639sQ, interfaceC6123mk1)).ordinal();
            if (iOrdinal == 0) {
                i = R.string.settings_safety_touchguard_sens_low_desc;
            } else if (iOrdinal == 1) {
                i = R.string.settings_safety_touchguard_sens_medium_desc;
            } else {
                if (iOrdinal != 2) {
                    throw new C6288nN();
                }
                i = R.string.settings_safety_touchguard_sens_high_desc;
            }
            String strI = AbstractC5952m63.i(i, c7639sQ);
            ZA2 za2B0 = C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f);
            C4506gi.a.a();
            DA2.b(strI, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B0, c7639sQ, 0, 0, 65530);
            AbstractC2904ai3.f(null, c7639sQ, 0);
            String strI2 = AbstractC5952m63.i(R.string.settings_safety_touchguard_unplug_label, c7639sQ);
            String strI3 = AbstractC5952m63.i(R.string.settings_safety_touchguard_unplug_sub, c7639sQ);
            InterfaceC6123mk1 interfaceC6123mk2 = (InterfaceC6123mk1) this.S;
            AbstractC2904ai3.k(strI2, ((Boolean) interfaceC6123mk2.getValue()).booleanValue(), new CD2(fd2, interfaceC6123mk2, 6), strI3, null, false, "touch_guard.unplug", c7639sQ, 1572864, 48);
            AbstractC2904ai3.f(null, c7639sQ, 0);
            String strI4 = AbstractC5952m63.i(R.string.settings_safety_touchguard_stealth_label, c7639sQ);
            String strI5 = AbstractC5952m63.i(R.string.settings_safety_touchguard_stealth_sub, c7639sQ);
            InterfaceC6123mk1 interfaceC6123mk3 = (InterfaceC6123mk1) this.T;
            AbstractC2904ai3.k(strI4, ((Boolean) interfaceC6123mk3.getValue()).booleanValue(), new CD2(fd2, interfaceC6123mk3, 7), strI5, null, false, "touch_guard.stealth", c7639sQ, 1572864, 48);
            if (((Boolean) interfaceC6123mk3.getValue()).booleanValue()) {
                AbstractC2904ai3.a(AbstractC7896tN0.h(c2527Yh1, 10, c7639sQ, R.string.settings_safety_touchguard_stealth_warn, c7639sQ), null, EnumC4567gx.P, c7639sQ, 384, 2);
            }
        }
        return UG2.a;
    }

    private final Object v(Object obj, Object obj2, Object obj3) {
        C7639sQ c7639sQ = (C7639sQ) obj2;
        if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            AbstractC8373v83.a(AbstractC5952m63.i(R.string.settings_core_oss_back_about, c7639sQ), (InterfaceC0035Ai0) this.Q, c7639sQ, 0);
            C2527Yh1 c2527Yh1 = C2527Yh1.b;
            String strH = AbstractC7896tN0.h(c2527Yh1, AbstractC7156qc1.c, c7639sQ, R.string.settings_core_ui_language_title, c7639sQ);
            ZA2 za2S = C6536oI.S();
            C4506gi c4506gi = C4506gi.a;
            c4506gi.a();
            DA2.b(strH, null, C4506gi.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2S, c7639sQ, 0, 0, 65530);
            String strI = AbstractC5952m63.i(R.string.settings_core_ui_language_sub, c7639sQ);
            ZA2 za2B0 = C6536oI.b0(14.0f, 20.0f, C1794Rg0.S, 0.0f);
            c4506gi.a();
            DA2.b(strI, a.q(c2527Yh1, 0.0f, AbstractC7156qc1.a, 0.0f, 0.0f, 13), C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B0, c7639sQ, 48, 0, 65528);
            AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, AbstractC7156qc1.d));
            String strJ = AbstractC5952m63.j(R.string.settings_core_ui_language_follow, new Object[]{AbstractC8229uc3.c((EnumC8942xG2) this.R)}, c7639sQ);
            InterfaceC6123mk1 interfaceC6123mk1 = (InterfaceC6123mk1) this.S;
            boolean z = ((EnumC8942xG2) interfaceC6123mk1.getValue()) == null;
            Context context = (Context) this.T;
            Context context2 = context;
            InterfaceC6123mk1 interfaceC6123mk2 = interfaceC6123mk1;
            C2527Yh1 c2527Yh2 = c2527Yh1;
            AbstractC2904ai3.e(strJ, null, z, new C1833Rq(20, interfaceC6123mk1, context), null, false, null, null, false, null, "", c7639sQ, 48, 6, 1008);
            C7639sQ c7639sQ2 = c7639sQ;
            c7639sQ2.b0(-1642402101);
            C5954m70 c5954m70 = EnumC8942xG2.Y;
            C2974b0 c2974b0K = AbstractC0707Gu0.k(c5954m70, c5954m70);
            while (c2974b0K.hasNext()) {
                EnumC8942xG2 enumC8942xG2 = (EnumC8942xG2) c2974b0K.next();
                AbstractC4857i13.a(c7639sQ2, d.f(c2527Yh2, 6));
                InterfaceC6123mk1 interfaceC6123mk3 = interfaceC6123mk2;
                Context context3 = context2;
                AbstractC2904ai3.e(AbstractC8229uc3.c(enumC8942xG2), null, ((EnumC8942xG2) interfaceC6123mk2.getValue()) == enumC8942xG2, new C0761Hh2(enumC8942xG2, context3, interfaceC6123mk3, 8), null, false, null, null, false, null, "", c7639sQ2, 48, 6, 1008);
                c7639sQ2 = c7639sQ2;
                context2 = context3;
                c2527Yh2 = c2527Yh2;
                interfaceC6123mk2 = interfaceC6123mk3;
            }
            C2527Yh1 c2527Yh3 = c2527Yh2;
            C7639sQ c7639sQ3 = c7639sQ2;
            c7639sQ3.r(false);
            AbstractC4857i13.a(c7639sQ3, d.f(c2527Yh3, AbstractC7156qc1.f));
        }
        return UG2.a;
    }

    private final Object w(Object obj, Object obj2, Object obj3) {
        C8177uQ1 c8177uQ1;
        C2527Yh1 c2527Yh1;
        C7639sQ c7639sQ = (C7639sQ) obj2;
        if ((((Number) obj3).intValue() & 81) != 16 || !c7639sQ.F()) {
            C6986pz0 c6986pz0B = N53.b;
            if (c6986pz0B == null) {
                C6450nz0 c6450nz0 = new C6450nz0("Filled.Star", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                int i = ZJ2.a;
                C0453Ei2 c0453Ei2 = new C0453Ei2(C8427vM.b);
                C0724Gy1 c0724Gy1G = AbstractC3708dj.g(12.0f, 17.27f, 18.18f, 21.0f);
                c0724Gy1G.h(-1.64f, -7.03f);
                c0724Gy1G.g(22.0f, 9.24f);
                c0724Gy1G.h(-7.19f, -0.61f);
                c0724Gy1G.g(12.0f, 2.0f);
                c0724Gy1G.g(9.19f, 8.63f);
                c0724Gy1G.g(2.0f, 9.24f);
                c0724Gy1G.h(5.46f, 4.73f);
                c0724Gy1G.g(5.82f, 21.0f);
                c0724Gy1G.b();
                C6450nz0.a(c6450nz0, c0724Gy1G.O, "", c0453Ei2, 1.0f, null, 1.0f, 1.0f, 0, 2, 1.0f, 14336);
                c6986pz0B = c6450nz0.b();
                N53.b = c6986pz0B;
            }
            long j = AbstractC5386k03.f().k;
            C2527Yh1 c2527Yh2 = C2527Yh1.b;
            AbstractC3760dw0.a(c6986pz0B, null, d.l(c2527Yh2, 34), j, c7639sQ, 432, 0);
            float f = 8;
            DA2.b(AbstractC7896tN0.h(c2527Yh2, f, c7639sQ, R.string.shell_lic_ref_title, c7639sQ), null, AbstractC5386k03.f().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.N(), c7639sQ, 0, 0, 65530);
            float f2 = 6;
            AbstractC4857i13.a(c7639sQ, d.f(c2527Yh2, f2));
            C8177uQ1 c8177uQ2 = (C8177uQ1) this.R;
            Integer numValueOf = c8177uQ2 != null ? Integer.valueOf(c8177uQ2.b) : null;
            DA2.b(AbstractC1329Mu.g("Recommend Maya to your friends — you earn ", numValueOf != null ? numValueOf.intValue() : 10, "% of each friend's first purchase."), null, AbstractC5386k03.f().q, Xa3.l(12.5d), null, null, null, 0L, null, null, Xa3.m(18), 0, false, 0, 0, null, null, c7639sQ, 3072, 6, 130034);
            C7639sQ c7639sQ2 = c7639sQ;
            c7639sQ2.b0(1546992375);
            if (c8177uQ2 == null) {
                AbstractC4857i13.a(c7639sQ2, d.f(c2527Yh2, 16));
                AbstractC3341cM1.a(d.l(c2527Yh2, 24), AbstractC5386k03.f().k, 0.0f, 0L, 0, c7639sQ2, 6, 28);
                c7639sQ2.r(false);
            } else {
                c7639sQ2.r(false);
                float f3 = 16;
                AbstractC4857i13.a(c7639sQ2, d.f(c2527Yh2, f3));
                InterfaceC3170bi1 interfaceC3170bi1D = d.d(c2527Yh2, 1.0f);
                C3118bX1 c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.f, C8289uq0.X, c7639sQ2, 6);
                int i2 = c7639sQ2.P;
                AB1 ab1N = c7639sQ2.n();
                InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ2, interfaceC3170bi1D);
                InterfaceC5228jQ.g.getClass();
                C4643hD0 c4643hD0 = C4962iQ.b;
                if (!(c7639sQ2.a instanceof InterfaceC5041ii)) {
                    AbstractC2904ai3.m();
                    throw null;
                }
                c7639sQ2.f0();
                if (c7639sQ2.O) {
                    c7639sQ2.m(c4643hD0);
                } else {
                    c7639sQ2.o0();
                }
                Ve3.g(c7639sQ2, C4962iQ.f, c3118bX1B);
                Ve3.g(c7639sQ2, C4962iQ.e, ab1N);
                MP mp = C4962iQ.g;
                if (c7639sQ2.O || !AbstractC2894ag3.b(c7639sQ2.Q(), Integer.valueOf(i2))) {
                    AbstractC6494o8.n(i2, c7639sQ2, i2, mp);
                }
                Ve3.g(c7639sQ2, C4962iQ.d, interfaceC3170bi1C);
                We3.e(AbstractC5952m63.i(R.string.shell_lic_ref_friends, c7639sQ2), String.valueOf(c8177uQ2.f), c7639sQ2, 0);
                We3.e(AbstractC5952m63.i(R.string.shell_lic_ref_pending, c7639sQ2), "₹" + ((int) c8177uQ2.g), c7639sQ2, 0);
                We3.e(AbstractC5952m63.i(R.string.shell_lic_ref_withdrawable, c7639sQ2), "₹" + ((int) c8177uQ2.h), c7639sQ2, 0);
                c7639sQ2.r(true);
                c7639sQ2.b0(1547015274);
                if (true ^ AbstractC8011tn2.o(c8177uQ2.d)) {
                    DA2.b(AbstractC7896tN0.h(c2527Yh2, f3, c7639sQ2, R.string.shell_lic_ref_your_code, c7639sQ2), null, AbstractC5386k03.f().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.R(), c7639sQ2, 0, 0, 65530);
                    AbstractC4857i13.a(c7639sQ2, d.f(c2527Yh2, 4));
                    DA2.b(c8177uQ2.d, null, AbstractC5386k03.f().l, 0L, null, C1794Rg0.V, AbstractC7442rg0.R, Xa3.m(3), null, null, 0L, 0, false, 0, 0, null, C6536oI.S(), c7639sQ2, 12779520, 0, 65306);
                    c2527Yh1 = c2527Yh2;
                    AbstractC4857i13.a(c7639sQ2, d.f(c2527Yh1, 14));
                    C7038q92 c7038q92 = new C7038q92(19, (C6742p4) ((InterfaceC0139Bi0) this.S), c8177uQ2);
                    InterfaceC3170bi1 interfaceC3170bi1D2 = d.d(c2527Yh1, 1.0f);
                    C2175Ux1 c2175Ux1 = AbstractC0186Bu.a;
                    c7639sQ2 = c7639sQ2;
                    IH.c(c7038q92, interfaceC3170bi1D2, false, null, AbstractC0186Bu.a(AbstractC5386k03.f().k, 0L, 0L, 0L, c7639sQ2, 14), null, null, null, null, JP.a, c7639sQ2, 805306416, 492);
                    AbstractC4857i13.a(c7639sQ2, d.f(c2527Yh1, f));
                    c8177uQ1 = c8177uQ2;
                    IH.g(new C7038q92(20, (InterfaceC6268nI) this.T, c8177uQ2), d.d(c2527Yh1, 1.0f), false, null, AbstractC0186Bu.e(AbstractC5386k03.f().l, 0L, c7639sQ2, 13), null, null, null, null, JP.b, c7639sQ2, 805306416, 492);
                } else {
                    c8177uQ1 = c8177uQ2;
                    c2527Yh1 = c2527Yh2;
                }
                c7639sQ2.r(false);
                AbstractC4857i13.a(c7639sQ2, d.f(c2527Yh1, 14));
                C7639sQ c7639sQ3 = c7639sQ2;
                DA2.b(AbstractC5952m63.j(R.string.shell_lic_ref_min_payout, new Object[]{"₹" + c8177uQ1.c}, c7639sQ2), null, AbstractC5386k03.f().q, Xa3.l(11.5d), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ3, 3072, 0, 131058);
                AbstractC4857i13.a(c7639sQ3, d.f(c2527Yh1, f2));
                C2175Ux1 c2175Ux2 = AbstractC0186Bu.a;
                IH.g((InterfaceC0035Ai0) this.Q, null, false, null, AbstractC0186Bu.e(AbstractC5386k03.f().l, 0L, c7639sQ3, 13), null, null, null, null, JP.c, c7639sQ3, 805306368, 494);
            }
            return UG2.a;
        }
        c7639sQ.V();
        return UG2.a;
    }

    @Override // defpackage.InterfaceC0659Gi0
    public final Object i(Object obj, Object obj2, Object obj3) {
        int i;
        String strJ;
        boolean z;
        C2527Yh1 c2527Yh1;
        switch (this.P) {
            case 0:
                C7639sQ c7639sQ = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ.F()) {
                    c7639sQ.V();
                } else {
                    AbstractC2904ai3.i(AbstractC3409cc3.c(), AbstractC5952m63.i(R.string.settings_core_advanced_theme_title, c7639sQ), (InterfaceC0035Ai0) this.Q, null, AbstractC5952m63.i(R.string.settings_core_advanced_theme_sub, c7639sQ), null, 0L, false, "page.theme", c7639sQ, 100663296, 232);
                    AbstractC2904ai3.i(N73.b(), AbstractC5952m63.i(R.string.settings_core_advanced_appearance_title, c7639sQ), (InterfaceC0035Ai0) this.R, null, AbstractC5952m63.i(R.string.settings_core_advanced_appearance_sub, c7639sQ), null, 0L, false, "page.appearance", c7639sQ, 100663296, 232);
                    AbstractC2904ai3.i(AbstractC3409cc3.c(), AbstractC5952m63.i(R.string.settings_core_advanced_behaviour_title, c7639sQ), (InterfaceC0035Ai0) this.S, null, AbstractC5952m63.i(R.string.settings_core_advanced_behaviour_sub, c7639sQ), null, 0L, false, "page.behaviour", c7639sQ, 100663296, 232);
                    AbstractC2904ai3.i(P53.a(), AbstractC5952m63.i(R.string.settings_core_advanced_typing_title, c7639sQ), (InterfaceC0035Ai0) this.T, null, AbstractC5952m63.i(R.string.settings_core_advanced_typing_sub, c7639sQ), null, 0L, false, "page.typing", c7639sQ, 113246208, 104);
                }
                return UG2.a;
            case 1:
                C7639sQ c7639sQ2 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ2.F()) {
                    c7639sQ2.V();
                } else {
                    InterfaceC6123mk1 interfaceC6123mk1 = (InterfaceC6123mk1) this.Q;
                    boolean zBooleanValue = ((Boolean) interfaceC6123mk1.getValue()).booleanValue();
                    C3639dU c3639dU = (C3639dU) ((WU) this.R);
                    Context context = (Context) this.S;
                    L83.n(zBooleanValue, new I3(2, c3639dU, interfaceC6123mk1, context), false, true, c7639sQ2, 3072, 4);
                    AbstractC2904ai3.f(null, c7639sQ2, 0);
                    String strI = AbstractC5952m63.i(R.string.settings_core_adv_edge_glow_label, c7639sQ2);
                    String strI2 = AbstractC5952m63.i(R.string.settings_core_adv_edge_glow_sub, c7639sQ2);
                    InterfaceC6123mk1 interfaceC6123mk2 = (InterfaceC6123mk1) this.T;
                    AbstractC2904ai3.k(strI, ((Boolean) interfaceC6123mk2.getValue()).booleanValue(), new I3(3, c3639dU, interfaceC6123mk2, context), strI2, null, false, "behaviour.edge_glow", c7639sQ2, 1572864, 48);
                }
                return UG2.a;
            case 2:
                C7639sQ c7639sQ3 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ3.F()) {
                    c7639sQ3.V();
                } else {
                    AbstractC2904ai3.k(AbstractC5952m63.i(R.string.toolsui_term_settings_label, c7639sQ3), ((Boolean) ((InterfaceC2232Vl2) this.R).getValue()).booleanValue(), new C1(1, (C3639dU) ((WU) this.S), (Context) this.T), ((Boolean) ((InterfaceC2232Vl2) this.Q).getValue()).booleanValue() ? PU1.c(c7639sQ3, 706150697, R.string.toolsui_term_settings_label_sub, c7639sQ3, false) : PU1.c(c7639sQ3, 706153194, R.string.toolsui_term_settings_server_off, c7639sQ3, false), null, false, "behaviour.terminal", c7639sQ3, 1572864, 48);
                }
                return UG2.a;
            case 3:
                InterfaceC7694sd interfaceC7694sd = (InterfaceC7694sd) obj;
                C7639sQ c7639sQ4 = (C7639sQ) obj2;
                int iIntValue = ((Number) obj3).intValue();
                if ((iIntValue & 6) == 0) {
                    iIntValue |= (iIntValue & 8) == 0 ? c7639sQ4.g(interfaceC7694sd) : c7639sQ4.i(interfaceC7694sd) ? 4 : 2;
                }
                if ((iIntValue & 19) == 18 && c7639sQ4.F()) {
                    c7639sQ4.V();
                } else {
                    C2628Zg2 c2628Zg2 = (C2628Zg2) this.Q;
                    boolean zG = c7639sQ4.g(c2628Zg2);
                    Object obj4 = this.R;
                    boolean zI = zG | c7639sQ4.i(obj4);
                    C5819ld c5819ld = (C5819ld) this.S;
                    boolean zI2 = zI | c7639sQ4.i(c5819ld);
                    Object objQ = c7639sQ4.Q();
                    C6536oI c6536oI = C6300nQ.a;
                    if (zI2 || objQ == c6536oI) {
                        objQ = new A1(c2628Zg2, obj4, c5819ld, 3);
                        c7639sQ4.l0(objQ);
                    }
                    A03.a(interfaceC7694sd, (InterfaceC0139Bi0) objQ, c7639sQ4);
                    c5819ld.d.i(obj4, ((C7962td) interfaceC7694sd).a);
                    Object objQ2 = c7639sQ4.Q();
                    if (objQ2 == c6536oI) {
                        objQ2 = new C4749hd();
                        c7639sQ4.l0(objQ2);
                    }
                    ((InterfaceC0763Hi0) this.T).q((C4749hd) objQ2, obj4, c7639sQ4, 0);
                }
                return UG2.a;
            case 4:
                C7639sQ c7639sQ5 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ5.F()) {
                    c7639sQ5.V();
                } else {
                    String strI3 = AbstractC5952m63.i(R.string.settings_safety_autoreply_enable, c7639sQ5);
                    String strI4 = AbstractC5952m63.i(R.string.settings_safety_autoreply_off_by_default, c7639sQ5);
                    InterfaceC6123mk1 interfaceC6123mk3 = (InterfaceC6123mk1) this.Q;
                    boolean zBooleanValue2 = ((Boolean) interfaceC6123mk3.getValue()).booleanValue();
                    C2017Tk c2017Tk = (C2017Tk) this.R;
                    AbstractC2904ai3.k(strI3, zBooleanValue2, new C1186Lk(c2017Tk, interfaceC6123mk3, 0), strI4, null, false, "autoreply.enable", c7639sQ5, 1572864, 48);
                    boolean z2 = false;
                    AbstractC2904ai3.f(null, c7639sQ5, 0);
                    String strI5 = AbstractC5952m63.i(R.string.settings_safety_autoreply_only_asleep, c7639sQ5);
                    String strI6 = AbstractC5952m63.i(R.string.settings_safety_autoreply_only_asleep_sub, c7639sQ5);
                    InterfaceC6123mk1 interfaceC6123mk4 = (InterfaceC6123mk1) this.S;
                    AbstractC2904ai3.k(strI5, ((Boolean) interfaceC6123mk4.getValue()).booleanValue(), new C1186Lk(c2017Tk, interfaceC6123mk4, 1), strI6, null, false, "autoreply.only_asleep", c7639sQ5, 1572864, 48);
                    AbstractC2904ai3.f(null, c7639sQ5, 0);
                    int i2 = 2;
                    AbstractC2904ai3.b(0, 2, c7639sQ5, null, AbstractC5952m63.i(R.string.settings_safety_autoreply_volume_label, c7639sQ5));
                    c7639sQ5.b0(-1441334071);
                    EnumC1809Rk[] enumC1809RkArrValues = EnumC1809Rk.values();
                    int length = enumC1809RkArrValues.length;
                    int i3 = 0;
                    int i4 = 0;
                    while (true) {
                        C2527Yh1 c2527Yh2 = C2527Yh1.b;
                        if (i4 < length) {
                            EnumC1809Rk enumC1809Rk = enumC1809RkArrValues[i4];
                            int i5 = i3 + 1;
                            c7639sQ5.b0(-1441333253);
                            if (i3 > 0) {
                                AbstractC4857i13.a(c7639sQ5, d.f(c2527Yh2, 6));
                            }
                            c7639sQ5.r(z2);
                            int iOrdinal = enumC1809Rk.ordinal();
                            if (iOrdinal == 0) {
                                i = R.string.settings_safety_autoreply_volume_normal;
                            } else if (iOrdinal == 1) {
                                i = R.string.settings_safety_autoreply_volume_more;
                            } else {
                                if (iOrdinal != i2) {
                                    throw new C6288nN();
                                }
                                i = R.string.settings_safety_autoreply_volume_most;
                            }
                            String strI7 = AbstractC5952m63.i(i, c7639sQ5);
                            String strJ2 = AbstractC5952m63.j(R.string.settings_safety_autoreply_volume_note, new Object[]{String.valueOf(enumC1809Rk.P), String.valueOf(enumC1809Rk.Q)}, c7639sQ5);
                            InterfaceC6123mk1 interfaceC6123mk5 = (InterfaceC6123mk1) this.T;
                            AbstractC2904ai3.e(strI7, strJ2, ((EnumC1809Rk) interfaceC6123mk5.getValue()) == enumC1809Rk ? true : z2, new C4595h3(enumC1809Rk, c2017Tk, interfaceC6123mk5, 3), null, false, null, null, false, null, "autoreply.volume", c7639sQ5, 0, 6, 1008);
                            i4++;
                            i3 = i5;
                            length = length;
                            enumC1809RkArrValues = enumC1809RkArrValues;
                            i2 = i2;
                            c2017Tk = c2017Tk;
                            z2 = false;
                        } else {
                            c7639sQ5.r(z2);
                            String strI8 = AbstractC5952m63.i(R.string.settings_safety_autoreply_batching_note, c7639sQ5);
                            ZA2 za2B0 = C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f);
                            C4506gi.a.a();
                            DA2.b(strI8, a.q(c2527Yh2, 0.0f, AbstractC7156qc1.b, 0.0f, 0.0f, 13), C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B0, c7639sQ5, 48, 0, 65528);
                        }
                    }
                }
                return UG2.a;
            case 5:
                C7639sQ c7639sQ6 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ6.F()) {
                    c7639sQ6.V();
                } else {
                    C2641Zk c2641Zk = (C2641Zk) this.Q;
                    int iOrdinal2 = c2641Zk.a.ordinal();
                    if (iOrdinal2 == 0) {
                        c7639sQ6.b0(-1441282018);
                        strJ = AbstractC5952m63.j(R.string.settings_safety_autoreply_writer_agentic, new Object[]{c2641Zk.b}, c7639sQ6);
                        c7639sQ6.r(false);
                    } else {
                        if (iOrdinal2 != 1) {
                            throw AbstractC3708dj.f(-1441566673, c7639sQ6, false);
                        }
                        strJ = PU1.c(c7639sQ6, -1441277393, R.string.settings_safety_autoreply_writer_helper, c7639sQ6, false);
                    }
                    ZA2 za2B1 = C6536oI.b0(14.0f, 20.0f, C1794Rg0.S, 0.0f);
                    C4506gi c4506gi = C4506gi.a;
                    c4506gi.a();
                    DA2.b(strJ, null, C4506gi.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B1, c7639sQ6, 0, 0, 65530);
                    String strI9 = AbstractC5952m63.i(R.string.settings_safety_autoreply_privacy_note, c7639sQ6);
                    ZA2 za2B2 = C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f);
                    c4506gi.a();
                    long j = C4506gi.c().q;
                    C2527Yh1 c2527Yh3 = C2527Yh1.b;
                    float f = AbstractC7156qc1.b;
                    DA2.b(strI9, a.q(c2527Yh3, 0.0f, f, 0.0f, 0.0f, 13), j, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B2, c7639sQ6, 48, 0, 65528);
                    AbstractC2904ai3.f(null, c7639sQ6, 0);
                    AbstractC2904ai3.b(0, 2, c7639sQ6, null, AbstractC5952m63.i(R.string.settings_safety_autoreply_instructions, c7639sQ6));
                    InterfaceC6123mk1 interfaceC6123mk6 = (InterfaceC6123mk1) this.R;
                    String str = (String) interfaceC6123mk6.getValue();
                    C1041Jz2 c1041Jz2N = AbstractC2904ai3.n(c7639sQ6);
                    InterfaceC3170bi1 interfaceC3170bi1D = d.d(c2527Yh3, 1.0f);
                    C2017Tk c2017Tk2 = (C2017Tk) this.S;
                    IH.i(str, new C1186Lk(c2017Tk2, interfaceC6123mk6, 2), interfaceC3170bi1D, false, false, null, null, VN.a, null, null, null, null, null, false, null, null, null, false, 0, 3, null, c1041Jz2N, c7639sQ6, 12583296, 805306368, 0, 1572728);
                    String strI10 = AbstractC5952m63.i(R.string.settings_safety_autoreply_instructions_note, c7639sQ6);
                    ZA2 za2B3 = C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f);
                    c4506gi.a();
                    DA2.b(strI10, a.q(c2527Yh3, 0.0f, f, 0.0f, 0.0f, 13), C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B3, c7639sQ6, 48, 0, 65528);
                    AbstractC2904ai3.f(null, c7639sQ6, 0);
                    AbstractC2904ai3.b(0, 2, c7639sQ6, null, AbstractC5952m63.i(R.string.settings_safety_autoreply_default_message, c7639sQ6));
                    InterfaceC6123mk1 interfaceC6123mk7 = (InterfaceC6123mk1) this.T;
                    IH.i((String) interfaceC6123mk7.getValue(), new C1186Lk(c2017Tk2, interfaceC6123mk7, 3), d.d(c2527Yh3, 1.0f), false, false, null, null, VN.b, null, null, null, null, null, false, null, null, null, false, 0, 0, null, AbstractC2904ai3.n(c7639sQ6), c7639sQ6, 12583296, 12582912, 0, 1965944);
                    String strJ3 = AbstractC5952m63.j(R.string.settings_safety_autoreply_default_note, new Object[]{"20"}, c7639sQ6);
                    ZA2 za2B4 = C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f);
                    c4506gi.a();
                    DA2.b(strJ3, a.q(c2527Yh3, 0.0f, f, 0.0f, 0.0f, 13), C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B4, c7639sQ6, 48, 0, 65528);
                }
                return UG2.a;
            case 6:
                C7639sQ c7639sQ7 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ7.F()) {
                    c7639sQ7.V();
                } else {
                    c7639sQ7.b0(-579154812);
                    if (((C3567dC) this.Q).c) {
                        AbstractC6622oc3.c(AbstractC5952m63.i(R.string.toolsui_proom_rules_end, c7639sQ7), false, c7639sQ7, 0, 2);
                    }
                    c7639sQ7.r(false);
                    C3834eC c3834eC = (C3834eC) this.R;
                    if (!c3834eC.a()) {
                        if (c3834eC.o != null) {
                            c7639sQ7.b0(-773760695);
                            c7639sQ7.r(false);
                        } else {
                            boolean z3 = c3834eC.m;
                            String str2 = (String) this.S;
                            if (z3) {
                                c7639sQ7.b0(-579148000);
                                AbstractC6622oc3.c(AbstractC5952m63.j(R.string.toolsui_proom_rematch_waiting, new Object[]{str2}, c7639sQ7), false, c7639sQ7, 0, 2);
                                c7639sQ7.r(false);
                            } else {
                                c7639sQ7.b0(-773610810);
                                c7639sQ7.b0(-579143886);
                                if (c3834eC.n) {
                                    AbstractC6622oc3.c(AbstractC5952m63.j(R.string.toolsui_proom_rematch_them, new Object[]{str2}, c7639sQ7), false, c7639sQ7, 0, 2);
                                }
                                c7639sQ7.r(false);
                                AbstractC7956tb3.q(AbstractC5952m63.i(R.string.toolsui_proom_rematch, c7639sQ7), new JB((WU) this.T, 0), null, AbstractC6726p03.k0(), false, c7639sQ7, 0, 20);
                                c7639sQ7.r(false);
                            }
                        }
                    }
                }
                return UG2.a;
            case 7:
                C7639sQ c7639sQ8 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ8.F()) {
                    c7639sQ8.V();
                } else {
                    String strI11 = AbstractC5952m63.i(R.string.shell_chat_past_title, c7639sQ8);
                    ZA2 za2N = C6536oI.N();
                    C4506gi.a.a();
                    long j2 = C4506gi.c().p;
                    C2527Yh1 c2527Yh4 = C2527Yh1.b;
                    DA2.b(strI11, a.n(c2527Yh4, AbstractC7156qc1.e, AbstractC7156qc1.b), j2, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2N, c7639sQ8, 48, 0, 65528);
                    Zg3.a(a.q(c2527Yh4, 0.0f, 0.0f, 0.0f, 24, 7), null, null, false, null, null, null, false, new C5670l4((InterfaceC6123mk1) ((InterfaceC2232Vl2) this.Q), (InterfaceC6123mk1) this.R, (InterfaceC6123mk1) this.S, (C2772aE) this.T, 4), c7639sQ8, 6, 254);
                }
                return UG2.a;
            case 8:
                C7639sQ c7639sQ9 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ9.F()) {
                    c7639sQ9.V();
                } else {
                    for (C3064bK c3064bK : (List) this.Q) {
                        AbstractC0630Gb.b(ZF2.m(-1980676018, c7639sQ9, new C6540oJ(c3064bK, 0)), new C8637w8((Object) c3064bK, (InterfaceC6123mk1) this.R, (InterfaceC6123mk1) this.S, (InterfaceC6123mk1) this.T, 6), null, null, null, false, null, null, null, c7639sQ9, 6, 508);
                    }
                }
                return UG2.a;
            case 9:
                C7639sQ c7639sQ10 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ10.F()) {
                    c7639sQ10.V();
                } else {
                    C2527Yh1 c2527Yh5 = C2527Yh1.b;
                    InterfaceC3170bi1 interfaceC3170bi1M = a.m(c2527Yh5, 16);
                    MM mmA = KM.a(AbstractC8255ui.c, C8289uq0.a0, c7639sQ10, 0);
                    int i6 = c7639sQ10.P;
                    AB1 ab1N = c7639sQ10.n();
                    InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ10, interfaceC3170bi1M);
                    InterfaceC5228jQ.g.getClass();
                    C4643hD0 c4643hD0 = C4962iQ.b;
                    boolean z4 = c7639sQ10.a instanceof InterfaceC5041ii;
                    if (!z4) {
                        AbstractC2904ai3.m();
                        throw null;
                    }
                    c7639sQ10.f0();
                    if (c7639sQ10.O) {
                        c7639sQ10.m(c4643hD0);
                    } else {
                        c7639sQ10.o0();
                    }
                    Ve3.g(c7639sQ10, C4962iQ.f, mmA);
                    Ve3.g(c7639sQ10, C4962iQ.e, ab1N);
                    MP mp = C4962iQ.g;
                    if (c7639sQ10.O || !AbstractC2894ag3.b(c7639sQ10.Q(), Integer.valueOf(i6))) {
                        AbstractC6494o8.n(i6, c7639sQ10, i6, mp);
                    }
                    Ve3.g(c7639sQ10, C4962iQ.d, interfaceC3170bi1C);
                    String strI12 = AbstractC5952m63.i(R.string.toolsui_code_memory_title, c7639sQ10);
                    C4506gi c4506gi2 = C4506gi.a;
                    c4506gi2.a();
                    DA2.b(strI12, null, C4506gi.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.L(), c7639sQ10, 0, 0, 65530);
                    String strH = AbstractC7896tN0.h(c2527Yh5, 4, c7639sQ10, R.string.toolsui_code_memory_note, c7639sQ10);
                    c4506gi2.a();
                    DA2.b(strH, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f), c7639sQ10, 0, 0, 65530);
                    C2527Yh1 c2527Yh6 = c2527Yh5;
                    AbstractC4857i13.a(c7639sQ10, d.f(c2527Yh6, 10));
                    List<JJ> list = (List) this.Q;
                    if (list.isEmpty()) {
                        c7639sQ10.b0(421053761);
                        String strI13 = AbstractC5952m63.i(R.string.toolsui_code_memory_empty, c7639sQ10);
                        c4506gi2.a();
                        DA2.b(strI13, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f), c7639sQ10, 0, 0, 65530);
                        c7639sQ10.r(false);
                        z = true;
                    } else {
                        boolean z5 = false;
                        float f2 = 18.0f;
                        float f3 = 0.0f;
                        float f4 = 13.0f;
                        c7639sQ10.b0(421315835);
                        for (JJ jj : list) {
                            C3118bX1 c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.a, C8289uq0.Y, c7639sQ10, 48);
                            int i7 = c7639sQ10.P;
                            AB1 ab1N2 = c7639sQ10.n();
                            InterfaceC3170bi1 interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ10, c2527Yh6);
                            InterfaceC5228jQ.g.getClass();
                            C4643hD0 c4643hD1 = C4962iQ.b;
                            if (!z4) {
                                AbstractC2904ai3.m();
                                throw null;
                            }
                            c7639sQ10.f0();
                            if (c7639sQ10.O) {
                                c7639sQ10.m(c4643hD1);
                            } else {
                                c7639sQ10.o0();
                            }
                            Ve3.g(c7639sQ10, C4962iQ.f, c3118bX1B);
                            Ve3.g(c7639sQ10, C4962iQ.e, ab1N2);
                            MP mp2 = C4962iQ.g;
                            if (c7639sQ10.O || !AbstractC2894ag3.b(c7639sQ10.Q(), Integer.valueOf(i7))) {
                                AbstractC6494o8.n(i7, c7639sQ10, i7, mp2);
                            }
                            Ve3.g(c7639sQ10, C4962iQ.d, interfaceC3170bi1C2);
                            String str3 = jj.b;
                            C4506gi.a.a();
                            long j3 = C4506gi.c().p;
                            ZA2 za2B5 = C6536oI.b0(f4, f2, C1794Rg0.T, f3);
                            if (1.0f <= 0.0d) {
                                throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                            }
                            C2527Yh1 c2527Yh7 = c2527Yh6;
                            DA2.b(str3, new LayoutWeightElement(AbstractC9316yf3.e(1.0f, Float.MAX_VALUE), true), j3, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B5, c7639sQ10, 0, 0, 65528);
                            Ze3.a(new C8637w8(this.R, (Object) jj, (Context) this.S, (InterfaceC6123mk1) this.T, 7), d.l(c2527Yh7, 32), false, null, null, AbstractC5220jO.f, c7639sQ10, 196656, 28);
                            c7639sQ10.r(true);
                            c2527Yh6 = c2527Yh7;
                            f2 = f2;
                            f3 = f3;
                            f4 = f4;
                            z5 = false;
                        }
                        z = true;
                        c7639sQ10.r(z5);
                    }
                    c7639sQ10.r(z);
                }
                return UG2.a;
            case 10:
                C7639sQ c7639sQ11 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ11.F()) {
                    c7639sQ11.V();
                } else {
                    String strI14 = AbstractC5952m63.i(R.string.settings_safety_triggers_master_label, c7639sQ11);
                    String strI15 = AbstractC5952m63.i(R.string.settings_safety_triggers_master_sub, c7639sQ11);
                    InterfaceC6123mk1 interfaceC6123mk8 = (InterfaceC6123mk1) this.Q;
                    boolean zBooleanValue3 = ((Boolean) interfaceC6123mk8.getValue()).booleanValue();
                    V70 v70 = (V70) this.R;
                    AbstractC2904ai3.k(strI14, zBooleanValue3, new W70(v70, interfaceC6123mk8, 0), strI15, null, false, "events.master", c7639sQ11, 1572864, 48);
                    AbstractC2904ai3.f(null, c7639sQ11, 0);
                    String strI16 = AbstractC5952m63.i(R.string.settings_safety_triggers_asleep_label, c7639sQ11);
                    String strI17 = AbstractC5952m63.i(R.string.settings_safety_triggers_asleep_sub, c7639sQ11);
                    InterfaceC6123mk1 interfaceC6123mk9 = (InterfaceC6123mk1) this.S;
                    AbstractC2904ai3.k(strI16, ((Boolean) interfaceC6123mk9.getValue()).booleanValue(), new W70(v70, interfaceC6123mk9, 1), strI17, null, false, "events.asleep", c7639sQ11, 1572864, 48);
                    AbstractC2904ai3.f(null, c7639sQ11, 0);
                    String strI18 = AbstractC5952m63.i(R.string.settings_safety_triggers_silent_label, c7639sQ11);
                    String strI19 = AbstractC5952m63.i(R.string.settings_safety_triggers_silent_sub, c7639sQ11);
                    InterfaceC6123mk1 interfaceC6123mk10 = (InterfaceC6123mk1) this.T;
                    AbstractC2904ai3.k(strI18, ((Boolean) interfaceC6123mk10.getValue()).booleanValue(), new W70(v70, interfaceC6123mk10, 2), strI19, null, false, "events.silent", c7639sQ11, 1572864, 48);
                }
                return UG2.a;
            case 11:
                return c(obj, obj2, obj3);
            case 12:
                return e(obj, obj2, obj3);
            case TYPE_UINT32_VALUE:
                return f(obj, obj2, obj3);
            case TYPE_ENUM_VALUE:
                return h(obj, obj2, obj3);
            case TYPE_SFIXED32_VALUE:
                return l(obj, obj2, obj3);
            case 16:
                return m(obj, obj2, obj3);
            case TYPE_SINT32_VALUE:
                C7639sQ c7639sQ12 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ12.F()) {
                    c7639sQ12.V();
                } else {
                    c7639sQ12.b0(759330486);
                    if (((C3048bG) this.R).c) {
                        AbstractC6622oc3.c(AbstractC5952m63.i(R.string.toolsui_proom_rules_end, c7639sQ12), false, c7639sQ12, 0, 2);
                    }
                    c7639sQ12.r(false);
                    C3315cG c3315cG = (C3315cG) this.S;
                    if (!c3315cG.a()) {
                        if (c3315cG.u != null) {
                            c7639sQ12.b0(2064564053);
                            c7639sQ12.r(false);
                        } else {
                            boolean z6 = c3315cG.s;
                            String str4 = (String) this.T;
                            if (z6) {
                                c7639sQ12.b0(759336720);
                                AbstractC6622oc3.c(AbstractC5952m63.j(R.string.toolsui_proom_rematch_waiting, new Object[]{str4}, c7639sQ12), false, c7639sQ12, 0, 2);
                                c7639sQ12.r(false);
                            } else {
                                c7639sQ12.b0(2064700546);
                                c7639sQ12.b0(759340450);
                                if (c3315cG.t) {
                                    AbstractC6622oc3.c(AbstractC5952m63.j(R.string.toolsui_proom_rematch_them, new Object[]{str4}, c7639sQ12), false, c7639sQ12, 0, 2);
                                }
                                c7639sQ12.r(false);
                                AbstractC7956tb3.q(AbstractC5952m63.i(R.string.toolsui_proom_rematch, c7639sQ12), (InterfaceC0035Ai0) this.Q, null, AbstractC6726p03.k0(), false, c7639sQ12, 0, 20);
                                c7639sQ12.r(false);
                            }
                        }
                    }
                }
                return UG2.a;
            case TYPE_SINT64_VALUE:
                return n(obj, obj2, obj3);
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                return o(obj, obj2, obj3);
            case 20:
                return p(obj, obj2, obj3);
            case 21:
                return r(obj, obj2, obj3);
            case 22:
                return s(obj, obj2, obj3);
            case 23:
                return t(obj, obj2, obj3);
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                return u(obj, obj2, obj3);
            case 25:
                return v(obj, obj2, obj3);
            case 26:
                return w(obj, obj2, obj3);
            default:
                C7639sQ c7639sQ13 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ13.F()) {
                    c7639sQ13.V();
                } else {
                    c7639sQ13.b0(245115475);
                    InterfaceC6123mk1 interfaceC6123mk11 = (InterfaceC6123mk1) this.Q;
                    boolean zIsEmpty = ((List) interfaceC6123mk11.getValue()).isEmpty();
                    C2527Yh1 c2527Yh8 = C2527Yh1.b;
                    InterfaceC6123mk1 interfaceC6123mk12 = (InterfaceC6123mk1) this.R;
                    if (zIsEmpty && ((C9529zT1) interfaceC6123mk12.getValue()) == null) {
                        String strI20 = AbstractC5952m63.i(R.string.settings_safety_wagroups_formats_empty, c7639sQ13);
                        ZA2 za2B6 = C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f);
                        C4506gi.a.a();
                        DA2.b(strI20, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B6, c7639sQ13, 0, 0, 65530);
                        c2527Yh1 = c2527Yh8;
                        AbstractC4857i13.a(c7639sQ13, d.f(c2527Yh1, 12));
                    } else {
                        c2527Yh1 = c2527Yh8;
                    }
                    int i8 = 0;
                    for (Object obj5 : (List) AbstractC6494o8.h(c7639sQ13, false, 245126803, interfaceC6123mk11)) {
                        int i9 = i8 + 1;
                        if (i8 < 0) {
                            AbstractC6820pM.q();
                            throw null;
                        }
                        C9529zT1 c9529zT1 = (C9529zT1) obj5;
                        c7639sQ13.b0(245127781);
                        if (i8 > 0) {
                            AbstractC2904ai3.f(null, c7639sQ13, 0);
                        }
                        c7639sQ13.r(false);
                        AbstractC7981tg3.d(c9529zT1, new C7038q92(24, c9529zT1, interfaceC6123mk12), new C0761Hh2((C9261yT1) this.S, c9529zT1, interfaceC6123mk11, 24), c7639sQ13, 8);
                        i8 = i9;
                    }
                    c7639sQ13.r(false);
                    if (((C9529zT1) interfaceC6123mk12.getValue()) == null) {
                        String strD = PU1.d(c2527Yh1, 14, c7639sQ13, R.string.settings_safety_wagroups_new_format, c7639sQ13);
                        C6986pz0 c6986pz0E = AbstractC6726p03.e();
                        boolean z7 = ((List) interfaceC6123mk11.getValue()).size() < 20;
                        c7639sQ13.b0(245149682);
                        Object objQ3 = c7639sQ13.Q();
                        if (objQ3 == C6300nQ.a) {
                            objQ3 = new C6643oh((InterfaceC6123mk1) this.T, interfaceC6123mk12, 20);
                            c7639sQ13.l0(objQ3);
                        }
                        c7639sQ13.r(false);
                        AbstractC3248c11.c(strD, (InterfaceC0035Ai0) objQ3, null, c6986pz0E, z7, 0L, c7639sQ13, 48, 36);
                    }
                }
                return UG2.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8880x3(Y92 y92, C7775sv2 c7775sv2, C7775sv2 c7775sv3, C7775sv2 c7775sv4) {
        super(3);
        this.P = 22;
        this.T = y92;
        this.Q = c7775sv2;
        this.R = c7775sv3;
        this.S = c7775sv4;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C8880x3(Object obj, Object obj2, Object obj3, Object obj4, int i) {
        super(3);
        this.P = i;
        this.Q = obj;
        this.R = obj2;
        this.S = obj3;
        this.T = obj4;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C8880x3(Object obj, Object obj2, String str, HH0 hh0, int i) {
        super(3);
        this.P = i;
        this.R = obj;
        this.S = obj2;
        this.T = str;
        this.Q = hh0;
    }
}
