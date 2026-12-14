package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import android.text.Spannable;
import androidx.compose.animation.a;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.c;
import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.shaded.protobuf.Reader;
import com.google.crypto.tink.subtle.Base64;
import java.text.SimpleDateFormat;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: renamed from: f4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4064f4 extends HH0 implements InterfaceC0659Gi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ Object Q;
    public final /* synthetic */ Object R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C4064f4(int i, Object obj, Object obj2) {
        super(3);
        this.P = i;
        this.Q = obj;
        this.R = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:68:0x01b6 A[PHI: r7
  0x01b6: PHI (r7v19 boolean) = (r7v6 boolean), (r7v7 boolean), (r7v8 boolean), (r7v20 boolean) binds: [B:67:0x01b4, B:63:0x019f, B:59:0x018a, B:53:0x016c] A[DONT_GENERATE, DONT_INLINE]] */
    private final Object c(Object obj, Object obj2, Object obj3) {
        boolean z;
        int i;
        boolean z2;
        NM nm = (NM) obj;
        C7639sQ c7639sQ = (C7639sQ) obj2;
        int iIntValue = ((Number) obj3).intValue();
        if ((iIntValue & 14) == 0) {
            iIntValue |= c7639sQ.g(nm) ? 4 : 2;
        }
        int i2 = iIntValue;
        if ((i2 & 91) == 18 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            C1309Mp c1309Mp = C8289uq0.Y;
            C2527Yh1 c2527Yh1 = C2527Yh1.b;
            C3118bX1 c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.a, c1309Mp, c7639sQ, 48);
            int i3 = c7639sQ.P;
            AB1 ab1N = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, c2527Yh1);
            InterfaceC5228jQ.g.getClass();
            C4643hD0 c4643hD0 = C4962iQ.b;
            boolean z3 = c7639sQ.a instanceof InterfaceC5041ii;
            if (!z3) {
                AbstractC2904ai3.m();
                throw null;
            }
            c7639sQ.f0();
            if (c7639sQ.O) {
                c7639sQ.m(c4643hD0);
            } else {
                c7639sQ.o0();
            }
            MP mp = C4962iQ.f;
            Ve3.g(c7639sQ, mp, c3118bX1B);
            MP mp2 = C4962iQ.e;
            Ve3.g(c7639sQ, mp2, ab1N);
            MP mp3 = C4962iQ.g;
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i3))) {
                AbstractC6494o8.n(i3, c7639sQ, i3, mp3);
            }
            MP mp4 = C4962iQ.d;
            Ve3.g(c7639sQ, mp4, interfaceC3170bi1C);
            if (1.0f <= 0.0d) {
                throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
            }
            LayoutWeightElement layoutWeightElement = new LayoutWeightElement(AbstractC9316yf3.e(1.0f, Float.MAX_VALUE), true);
            MM mmA = KM.a(AbstractC8255ui.c, C8289uq0.a0, c7639sQ, 0);
            int i4 = c7639sQ.P;
            AB1 ab1N2 = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ, layoutWeightElement);
            if (!z3) {
                AbstractC2904ai3.m();
                throw null;
            }
            c7639sQ.f0();
            if (c7639sQ.O) {
                c7639sQ.m(c4643hD0);
            } else {
                c7639sQ.o0();
            }
            Ve3.g(c7639sQ, mp, mmA);
            Ve3.g(c7639sQ, mp2, ab1N2);
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i4))) {
                AbstractC6494o8.n(i4, c7639sQ, i4, mp3);
            }
            Ve3.g(c7639sQ, mp4, interfaceC3170bi1C2);
            C4357g9 c4357g9 = (C4357g9) this.Q;
            String str = c4357g9.d;
            ZA2 za2B0 = C6536oI.b0(14.0f, 20.0f, C1794Rg0.S, 0.0f);
            C4506gi.a.a();
            DA2.b(str, null, C4506gi.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B0, c7639sQ, 0, 0, 65530);
            int iOrdinal = c4357g9.b.ordinal();
            if (iOrdinal != 0) {
                z = true;
                if (iOrdinal == 1) {
                    i = R.string.toolsui_market_kind_watchlist;
                } else {
                    if (iOrdinal != 2) {
                        throw new C6288nN();
                    }
                    i = R.string.toolsui_market_kind_portfolio;
                }
            } else {
                z = true;
                i = R.string.toolsui_market_kind_stock;
            }
            String strI = AbstractC5952m63.i(i, c7639sQ);
            c7639sQ.b0(-409593660);
            String strC = c4357g9.e;
            switch (strC.hashCode()) {
                case -1281977283:
                    z2 = false;
                    if (strC.equals("failed")) {
                        strC = PU1.c(c7639sQ, -2138590223, R.string.toolsui_market_status_failed, c7639sQ, false);
                    } else {
                        c7639sQ.b0(-2138585150);
                        c7639sQ.r(z2);
                    }
                    break;
                case 3089282:
                    z2 = false;
                    if (strC.equals("done")) {
                        strC = PU1.c(c7639sQ, -2138593169, R.string.toolsui_market_status_done, c7639sQ, false);
                    } else {
                        c7639sQ.b0(-2138585150);
                        c7639sQ.r(z2);
                    }
                    break;
                case 476588369:
                    z2 = false;
                    if (strC.equals("cancelled")) {
                        strC = PU1.c(c7639sQ, -2138587122, R.string.toolsui_code_st_cancelled, c7639sQ, false);
                    } else {
                        c7639sQ.b0(-2138585150);
                        c7639sQ.r(z2);
                    }
                    break;
                case 1550783935:
                    if (strC.equals("running")) {
                        z2 = false;
                        strC = PU1.c(c7639sQ, -2138596142, R.string.toolsui_market_status_running, c7639sQ, false);
                        break;
                    }
                default:
                    z2 = false;
                    c7639sQ.b0(-2138585150);
                    c7639sQ.r(z2);
                    break;
            }
            c7639sQ.r(z2);
            Long l = c4357g9.j;
            List listI = AbstractC6820pM.i(strI, strC, l != null ? NK.e(l.longValue(), new SimpleDateFormat("HH:mm", Locale.getDefault())) : "");
            ArrayList arrayList = new ArrayList();
            for (Object obj4 : listI) {
                if (AbstractC8011tn2.o((String) obj4) ^ z) {
                    arrayList.add(obj4);
                }
            }
            String strQ = AbstractC6552oM.Q(arrayList, " · ", null, null, null, 62);
            ZA2 za2B1 = C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f);
            C4506gi c4506gi = C4506gi.a;
            c4506gi.a();
            DA2.b(strQ, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B1, c7639sQ, 0, 0, 65530);
            c7639sQ.r(true);
            C6986pz0 c6986pz0T = AbstractC6726p03.t();
            c4506gi.a();
            AbstractC3760dw0.a(c6986pz0T, null, d.l(c2527Yh1, 18), C4506gi.c().q, c7639sQ, 432, 0);
            c7639sQ.r(true);
            a.b(nm, AbstractC2894ag3.b((String) ((InterfaceC6123mk1) this.R).getValue(), c4357g9.a), null, null, null, null, ZF2.m(618475791, c7639sQ, new CV0(c4357g9, 1)), c7639sQ, (i2 & 14) | 1572864);
        }
        return UG2.a;
    }

    private final Object e(Object obj, Object obj2, Object obj3) {
        C7639sQ c7639sQ;
        boolean z;
        C7639sQ c7639sQ2 = (C7639sQ) obj2;
        if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ2.F()) {
            c7639sQ2.V();
        } else {
            C2527Yh1 c2527Yh1 = C2527Yh1.b;
            InterfaceC3170bi1 interfaceC3170bi1Q = androidx.compose.foundation.layout.a.q(d.d(c2527Yh1, 1.0f), 0.0f, 0.0f, 0.0f, AbstractC7156qc1.a, 7);
            MM mmA = KM.a(AbstractC8255ui.c, C8289uq0.a0, c7639sQ2, 0);
            int i = c7639sQ2.P;
            AB1 ab1N = c7639sQ2.n();
            InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ2, interfaceC3170bi1Q);
            InterfaceC5228jQ.g.getClass();
            C4643hD0 c4643hD0 = C4962iQ.b;
            Integer numValueOf = null;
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
            Ve3.g(c7639sQ2, C4962iQ.f, mmA);
            Ve3.g(c7639sQ2, C4962iQ.e, ab1N);
            MP mp = C4962iQ.g;
            if (c7639sQ2.O || !AbstractC2894ag3.b(c7639sQ2.Q(), Integer.valueOf(i))) {
                AbstractC6494o8.n(i, c7639sQ2, i, mp);
            }
            Ve3.g(c7639sQ2, C4962iQ.d, interfaceC3170bi1C);
            String strI = AbstractC5952m63.i(R.string.toolsui_images_intro, c7639sQ2);
            ZA2 za2B0 = C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f);
            C4506gi c4506gi = C4506gi.a;
            c4506gi.a();
            DA2.b(strI, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B0, c7639sQ2, 0, 0, 65530);
            DateTimeFormatter dateTimeFormatter = AbstractC2331Wk1.a;
            AbstractC4304fy0 abstractC4304fy0 = (AbstractC4304fy0) ((InterfaceC6123mk1) this.Q).getValue();
            if (AbstractC2894ag3.b(abstractC4304fy0, C3233by0.a)) {
                numValueOf = Integer.valueOf(R.string.toolsui_images_needs_session);
            } else if (AbstractC2894ag3.b(abstractC4304fy0, C4036ey0.a)) {
                numValueOf = Integer.valueOf(R.string.toolsui_images_unreachable);
            } else if (AbstractC2894ag3.b(abstractC4304fy0, C3768dy0.a)) {
                numValueOf = Integer.valueOf(R.string.toolsui_images_refused);
            } else {
                if (!((abstractC4304fy0 instanceof C2966ay0 ? true : AbstractC2894ag3.b(abstractC4304fy0, C3501cy0.a)) || abstractC4304fy0 == null)) {
                    throw new C6288nN();
                }
            }
            c7639sQ2.b0(228773481);
            if (numValueOf == null) {
                c7639sQ = c7639sQ2;
                z = false;
            } else {
                String strH = AbstractC7896tN0.h(c2527Yh1, AbstractC7156qc1.b, c7639sQ2, numValueOf.intValue(), c7639sQ2);
                ZA2 za2B1 = C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f);
                c4506gi.a();
                DA2.b(strH, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B1, c7639sQ2, 0, 0, 65530);
                c7639sQ = c7639sQ2;
                c7639sQ.b0(-1933232777);
                Object objQ = c7639sQ.Q();
                if (objQ == C6300nQ.a) {
                    objQ = new C8250uh(18, (C8322uy1) this.R);
                    c7639sQ.l0(objQ);
                }
                z = false;
                c7639sQ.r(false);
                AbstractC6905pf3.c((InterfaceC0035Ai0) objQ, null, false, null, null, null, null, null, null, YO.a, c7639sQ, 805306374, 510);
            }
            c7639sQ.r(z);
            c7639sQ.r(true);
        }
        return UG2.a;
    }

    private final Object f(Object obj, Object obj2, Object obj3) {
        boolean z;
        String strC;
        C7639sQ c7639sQ;
        boolean z2;
        C7639sQ c7639sQ2 = (C7639sQ) obj2;
        if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ2.F()) {
            c7639sQ2.V();
        } else {
            AbstractC8373v83.a(AbstractC5952m63.i(R.string.settings_core_oss_back_about, c7639sQ2), (InterfaceC0035Ai0) this.R, c7639sQ2, 0);
            C2527Yh1 c2527Yh1 = C2527Yh1.b;
            String strH = AbstractC7896tN0.h(c2527Yh1, AbstractC7156qc1.c, c7639sQ2, R.string.settings_core_oss_title, c7639sQ2);
            ZA2 za2S = C6536oI.S();
            C4506gi c4506gi = C4506gi.a;
            c4506gi.a();
            C2527Yh1 c2527Yh2 = c2527Yh1;
            DA2.b(strH, null, C4506gi.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2S, c7639sQ2, 0, 0, 65530);
            String strI = AbstractC5952m63.i(R.string.settings_core_oss_sub, c7639sQ2);
            ZA2 za2B0 = C6536oI.b0(14.0f, 20.0f, C1794Rg0.S, 0.0f);
            c4506gi.a();
            DA2.b(strI, androidx.compose.foundation.layout.a.q(c2527Yh2, 0.0f, AbstractC7156qc1.a, 0.0f, 0.0f, 13), C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B0, c7639sQ2, 48, 0, 65528);
            C7639sQ c7639sQ3 = c7639sQ2;
            c7639sQ3.b0(689270025);
            for (C6163mu1 c6163mu1 : AbstractC6431nu1.d) {
                C2527Yh1 c2527Yh3 = c2527Yh2;
                AbstractC4857i13.a(c7639sQ3, d.f(c2527Yh3, AbstractC7156qc1.f));
                c7639sQ3.b0(-1099067935);
                List list = c6163mu1.c;
                if (list == AbstractC6431nu1.a) {
                    z = false;
                    strC = PU1.c(c7639sQ3, -480635804, R.string.settings_core_oss_section_voice, c7639sQ3, false);
                } else {
                    z = false;
                    if (list == AbstractC6431nu1.c) {
                        strC = PU1.c(c7639sQ3, -480632249, R.string.settings_core_oss_section_software, c7639sQ3, false);
                    } else {
                        c7639sQ3.b0(-480629743);
                        c7639sQ3.r(false);
                        strC = c6163mu1.a;
                    }
                }
                c7639sQ3.r(z);
                String upperCase = strC.toUpperCase(Locale.ROOT);
                ZA2 za2P = C6536oI.P();
                C4506gi c4506gi2 = C4506gi.a;
                c4506gi2.a();
                C2527Yh1 c2527Yh4 = c2527Yh3;
                C7639sQ c7639sQ4 = c7639sQ3;
                DA2.b(upperCase, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2P, c7639sQ4, 0, 0, 65530);
                c7639sQ4.b0(689277054);
                String str = c6163mu1.b;
                if (str == null) {
                    c7639sQ = c7639sQ4;
                    z2 = false;
                } else {
                    ZA2 za2B1 = C6536oI.b0(14.0f, 20.0f, C1794Rg0.S, 0.0f);
                    c4506gi2.a();
                    DA2.b(str, androidx.compose.foundation.layout.a.q(c2527Yh4, 0.0f, AbstractC7156qc1.b, 0.0f, 0.0f, 13), C4506gi.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B1, c7639sQ4, 48, 0, 65528);
                    c7639sQ = c7639sQ4;
                    z2 = false;
                }
                c7639sQ.r(z2);
                c7639sQ.b0(689284182);
                for (C5895lu1 c5895lu1 : c6163mu1.c) {
                    C2527Yh1 c2527Yh5 = c2527Yh4;
                    AbstractC4857i13.a(c7639sQ, d.f(c2527Yh5, AbstractC7156qc1.c));
                    c7639sQ.b0(689288259);
                    InterfaceC6123mk1 interfaceC6123mk1 = (InterfaceC6123mk1) this.Q;
                    boolean zG = c7639sQ.g(interfaceC6123mk1);
                    Object objQ = c7639sQ.Q();
                    if (zG || objQ == C6300nQ.a) {
                        objQ = new C4187fX0(interfaceC6123mk1, 13);
                        c7639sQ.l0(objQ);
                    }
                    c7639sQ.r(z2);
                    AbstractC8373v83.d(c5895lu1, (InterfaceC0139Bi0) objQ, c7639sQ, 8);
                    c2527Yh4 = c2527Yh5;
                }
                c7639sQ.r(z2);
                c7639sQ3 = c7639sQ;
                c2527Yh2 = c2527Yh4;
            }
            C7639sQ c7639sQ5 = c7639sQ3;
            c7639sQ5.r(false);
            AbstractC4857i13.a(c7639sQ5, d.f(c2527Yh2, AbstractC7156qc1.f));
        }
        return UG2.a;
    }

    private final Object h(Object obj, Object obj2, Object obj3) {
        C7639sQ c7639sQ = (C7639sQ) obj2;
        ((Number) obj3).intValue();
        c7639sQ.b0(759876635);
        Object objQ = c7639sQ.Q();
        C6536oI c6536oI = C6300nQ.a;
        if (objQ == c6536oI) {
            objQ = T03.d((InterfaceC0035Ai0) this.R);
            c7639sQ.l0(objQ);
        }
        InterfaceC2232Vl2 interfaceC2232Vl2 = (InterfaceC2232Vl2) objQ;
        Object objQ2 = c7639sQ.Q();
        if (objQ2 == c6536oI) {
            objQ2 = new C2505Yc(new C1935Sp1(((C1935Sp1) interfaceC2232Vl2.getValue()).a), AbstractC6472o32.b, new C1935Sp1(AbstractC6472o32.c), 8);
            c7639sQ.l0(objQ2);
        }
        C2505Yc c2505Yc = (C2505Yc) objQ2;
        UG2 ug2 = UG2.a;
        boolean zI = c7639sQ.i(c2505Yc);
        Object objQ3 = c7639sQ.Q();
        if (zI || objQ3 == c6536oI) {
            objQ3 = new C6204n32(interfaceC2232Vl2, c2505Yc, null);
            c7639sQ.l0(objQ3);
        }
        A03.e(c7639sQ, (InterfaceC0555Fi0) objQ3, ug2);
        C9570zd c9570zd = c2505Yc.c;
        boolean zG = c7639sQ.g(c9570zd);
        Object objQ4 = c7639sQ.Q();
        if (zG || objQ4 == c6536oI) {
            objQ4 = new C3480ct(c9570zd, 8);
            c7639sQ.l0(objQ4);
        }
        InterfaceC3170bi1 interfaceC3170bi1 = (InterfaceC3170bi1) ((InterfaceC0139Bi0) this.Q).k((InterfaceC0035Ai0) objQ4);
        c7639sQ.r(false);
        return interfaceC3170bi1;
    }

    private final Object l(Object obj, Object obj2, Object obj3) {
        C7639sQ c7639sQ = (C7639sQ) obj2;
        if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            ZA2 za2N = C6536oI.N();
            C4506gi.a.a();
            DA2.b((String) this.Q, null, C4506gi.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2N, c7639sQ, 0, 0, 65530);
            AbstractC4857i13.a(c7639sQ, d.f(C2527Yh1.b, AbstractC7156qc1.c));
            ((InterfaceC0555Fi0) this.R).j(c7639sQ, 0);
        }
        return UG2.a;
    }

    private final Object m(Object obj, Object obj2, Object obj3) {
        C7639sQ c7639sQ = (C7639sQ) obj2;
        if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            c7639sQ.b0(-351464907);
            InterfaceC0139Bi0 interfaceC0139Bi0 = (InterfaceC0139Bi0) this.Q;
            boolean zG = c7639sQ.g(interfaceC0139Bi0);
            InterfaceC6123mk1 interfaceC6123mk1 = (InterfaceC6123mk1) this.R;
            boolean zG2 = zG | c7639sQ.g(interfaceC6123mk1);
            Object objQ = c7639sQ.Q();
            if (zG2 || objQ == C6300nQ.a) {
                objQ = new C1250Ma0((OZ0) interfaceC0139Bi0, interfaceC6123mk1, 6);
                c7639sQ.l0(objQ);
            }
            c7639sQ.r(false);
            AbstractC6905pf3.c((InterfaceC0035Ai0) objQ, d.d(C2527Yh1.b, 1.0f), false, null, null, null, null, null, null, AbstractC7100qP.f, c7639sQ, 805306416, 508);
        }
        return UG2.a;
    }

    private final Object n(Object obj, Object obj2, Object obj3) {
        C7639sQ c7639sQ;
        C7639sQ c7639sQ2 = (C7639sQ) obj2;
        if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ2.F()) {
            c7639sQ2.V();
        } else {
            c7639sQ2.b0(417980526);
            InterfaceC6123mk1 interfaceC6123mk1 = (InterfaceC6123mk1) this.Q;
            if (((List) interfaceC6123mk1.getValue()).isEmpty()) {
                String strI = AbstractC5952m63.i(R.string.settings_safety_skills_none, c7639sQ2);
                C4506gi.a.a();
                c7639sQ = c7639sQ2;
                DA2.b(strI, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f), c7639sQ, 0, 0, 65530);
            } else {
                c7639sQ = c7639sQ2;
            }
            C7639sQ c7639sQ3 = c7639sQ;
            c7639sQ3.r(false);
            int i = 0;
            for (Object obj4 : (List) interfaceC6123mk1.getValue()) {
                int i2 = i + 1;
                if (i < 0) {
                    AbstractC6820pM.q();
                    throw null;
                }
                C2608Zb2 c2608Zb2 = (C2608Zb2) obj4;
                c7639sQ3.b0(417989953);
                if (i > 0) {
                    AbstractC2904ai3.f(null, c7639sQ3, 0);
                }
                c7639sQ3.r(false);
                C5281jc2 c5281jc2 = (C5281jc2) this.R;
                WW.c(c2608Zb2, new C0317Da2(c5281jc2, c2608Zb2, interfaceC6123mk1, 2), new TW0(c5281jc2, c2608Zb2, interfaceC6123mk1, 29), c7639sQ3, 0);
                i = i2;
            }
        }
        return UG2.a;
    }

    private final Object o(Object obj, Object obj2, Object obj3) {
        int i = 3;
        int i2 = 2;
        C7639sQ c7639sQ = (C7639sQ) obj2;
        if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            AbstractC7956tb3.g(AbstractC5952m63.i(R.string.toolsui_snakes_players, c7639sQ), null, 0L, c7639sQ, 0);
            List listI = AbstractC6820pM.i(2, 3, 4);
            ArrayList arrayList = new ArrayList(AbstractC7088qM.r(listI, 10));
            Iterator it = listI.iterator();
            while (it.hasNext()) {
                arrayList.add(new C7477ro0(String.valueOf(((Number) it.next()).intValue()), null));
            }
            C8322uy1 c8322uy1 = (C8322uy1) this.Q;
            AbstractC7956tb3.c(arrayList, listI.indexOf(Integer.valueOf(c8322uy1.h())), new C6581oT0(listI, c8322uy1, 1), null, AbstractC0143Bj0.n, c7639sQ, 24584, 8);
            InterfaceC3170bi1 interfaceC3170bi1D = d.d(C2527Yh1.b, 1.0f);
            Ki3 ki3 = AbstractC8255ui.a;
            AbstractC3956ef0.a(interfaceC3170bi1D, AbstractC8255ui.h(12), AbstractC8255ui.g(4), 0, 0, null, ZF2.m(-509727498, c7639sQ, new C7982th(i, c8322uy1)), c7639sQ, 1573302, 56);
            AbstractC7956tb3.h(AbstractC5952m63.i(R.string.toolsui_snakes_players_note, c7639sQ), null, false, false, null, null, c7639sQ, 0, 62);
            String strI = AbstractC5952m63.i(R.string.toolsui_snakes_start, c7639sQ);
            c7639sQ.b0(-2007553747);
            boolean zG = c7639sQ.g(c8322uy1);
            Object objQ = c7639sQ.Q();
            if (zG || objQ == C6300nQ.a) {
                objQ = new C1360Nb2(i2, c8322uy1);
                c7639sQ.l0(objQ);
            }
            c7639sQ.r(false);
            AbstractC7956tb3.q(strI, (InterfaceC0035Ai0) objQ, null, null, false, c7639sQ, 0, 28);
            C4494gf2 c4494gf2 = (C4494gf2) this.R;
            int i3 = c4494gf2.h.a;
            if (i3 > 0) {
                AbstractC7956tb3.h(AbstractC5952m63.j(R.string.toolsui_snakes_record, new Object[]{String.valueOf(i3), String.valueOf(c4494gf2.h.b)}, c7639sQ), null, false, false, null, null, c7639sQ, 0, 62);
            }
        }
        return UG2.a;
    }

    private final Object p(Object obj, Object obj2, Object obj3) {
        C7639sQ c7639sQ = (C7639sQ) obj2;
        if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            InterfaceC2232Vl2 interfaceC2232Vl2 = (InterfaceC2232Vl2) this.Q;
            C4499gg2 c4499gg2 = ((C4494gf2) interfaceC2232Vl2.getValue()).c;
            if (!((C4494gf2) interfaceC2232Vl2.getValue()).a) {
                c7639sQ.b0(1543217490);
                AbstractC7956tb3.p(null, c7639sQ, 0);
                c7639sQ.r(false);
            } else if (c4499gg2 == null) {
                c7639sQ.b0(1543218719);
                D03.d((C4494gf2) interfaceC2232Vl2.getValue(), (TZ0) ((InterfaceC0035Ai0) this.R), c7639sQ, 8);
                c7639sQ.r(false);
            } else {
                c7639sQ.b0(1543220152);
                D03.c((C4494gf2) interfaceC2232Vl2.getValue(), c4499gg2, c7639sQ, 72);
                c7639sQ.r(false);
            }
        }
        return UG2.a;
    }

    private final Object r(Object obj, Object obj2, Object obj3) {
        String strJ;
        C7639sQ c7639sQ = (C7639sQ) obj2;
        if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            if (((Boolean) ((InterfaceC6123mk1) this.R).getValue()).booleanValue()) {
                strJ = PU1.c(c7639sQ, 1652021432, R.string.settings_safety_sos_show_less, c7639sQ, false);
            } else {
                c7639sQ.b0(1652024146);
                strJ = AbstractC5952m63.j(R.string.settings_safety_sos_show_all, new Object[]{String.valueOf(((C2628Zg2) this.Q).size())}, c7639sQ);
                c7639sQ.r(false);
            }
            C4506gi.a.a();
            DA2.b(strJ, null, C4506gi.c().k, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ, 0, 0, 131066);
        }
        return UG2.a;
    }

    private final Object s(Object obj, Object obj2, Object obj3) {
        C7192qj2 c7192qj2 = (C7192qj2) obj;
        int iIntValue = ((Number) obj2).intValue();
        int iIntValue2 = ((Number) obj3).intValue();
        AbstractC7442rg0 abstractC7442rg0 = c7192qj2.f;
        C1794Rg0 c1794Rg0 = c7192qj2.c;
        if (c1794Rg0 == null) {
            c1794Rg0 = C1794Rg0.S;
        }
        C1378Ng0 c1378Ng0 = c7192qj2.d;
        C1378Ng0 c1378Ng1 = new C1378Ng0(c1378Ng0 != null ? c1378Ng0.a : 0);
        C1482Og0 c1482Og0 = c7192qj2.e;
        ((Spannable) this.Q).setSpan(new C8246ug0((Typeface) ((InterfaceC0763Hi0) this.R).q(abstractC7442rg0, c1794Rg0, c1378Ng1, new C1482Og0(c1482Og0 != null ? c1482Og0.a : 1)), 1), iIntValue, iIntValue2, 33);
        return UG2.a;
    }

    private final Object t(Object obj, Object obj2, Object obj3) {
        C7639sQ c7639sQ = (C7639sQ) obj2;
        if ((((Number) obj3).intValue() & 17) == 16 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            AbstractC0385Dr2.d((JN) ((InterfaceC0555Fi0) this.Q), (InterfaceC0555Fi0) this.R, c7639sQ, 0);
        }
        return UG2.a;
    }

    private final Object u(Object obj, Object obj2, Object obj3) {
        C7639sQ c7639sQ = (C7639sQ) obj2;
        if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            C0821Hw2 c0821Hw2 = ((C5150j70) ((AbstractC5418k70) this.Q)).b;
            String string = c0821Hw2.b;
            int length = string.length();
            int i = c0821Hw2.d;
            if (i < length) {
                if (i < 0) {
                    i = 0;
                }
                string = AbstractC5868ln2.u0(string.substring(0, i)).toString();
            }
            Y83.f(string, (ZA2) this.R, c7639sQ, 0);
        }
        return UG2.a;
    }

    /* JADX WARN: Code duplicated, block: B:345:0x0ac5  */
    @Override // defpackage.InterfaceC0659Gi0
    public final Object i(Object obj, Object obj2, Object obj3) {
        InterfaceC3170bi1 interfaceC3170bi1B;
        int i;
        long jD;
        long jA;
        int i2;
        int i3;
        String upperCase;
        long j;
        C6536oI c6536oI = C6300nQ.a;
        C2527Yh1 c2527Yh1 = C2527Yh1.b;
        UG2 ug2 = UG2.a;
        Object obj4 = this.Q;
        Object obj5 = this.R;
        switch (this.P) {
            case 0:
                C7639sQ c7639sQ = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ.F()) {
                    c7639sQ.V();
                } else {
                    AbstractC7158qc3.a((S72) obj4, c7639sQ, 8);
                    AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, 16));
                    AbstractC2904ai3.h(Z03.c(), AbstractC5952m63.i(R.string.settings_core_adv_decision_log_title, c7639sQ), AbstractC5952m63.i(R.string.settings_core_adv_decision_log_sub, c7639sQ), (InterfaceC0035Ai0) obj5, null, 0L, "page.decision_log", c7639sQ, 1572864);
                    AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, 24));
                }
                return ug2;
            case 1:
                C7639sQ c7639sQ2 = (C7639sQ) obj2;
                ((Number) obj3).intValue();
                C5 c5 = (C5) obj4;
                if (c5 != null) {
                    if (AbstractC6647oh3.g()) {
                        interfaceC3170bi1B = AbstractC6647oh3.f(c2527Yh1, KH.R, 999);
                    } else {
                        InterfaceC3170bi1 interfaceC3170bi1A = AbstractC7183qh3.a(c2527Yh1, RW1.a());
                        C4506gi.a.a();
                        interfaceC3170bi1B = androidx.compose.foundation.a.b(interfaceC3170bi1A, C4506gi.c().i, AbstractC5416k63.a);
                    }
                    float f = 4;
                    InterfaceC3170bi1 interfaceC3170bi1P = androidx.compose.foundation.layout.a.p(interfaceC3170bi1B, 6, f, 16, f);
                    C3118bX1 c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.a, C8289uq0.Y, c7639sQ2, 48);
                    int i4 = c7639sQ2.P;
                    AB1 ab1N = c7639sQ2.n();
                    InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ2, interfaceC3170bi1P);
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
                    if (c7639sQ2.O || !AbstractC2894ag3.b(c7639sQ2.Q(), Integer.valueOf(i4))) {
                        AbstractC6494o8.n(i4, c7639sQ2, i4, mp);
                    }
                    Ve3.g(c7639sQ2, C4962iQ.d, interfaceC3170bi1C);
                    C9126xy1 c9126xy1 = AbstractC7282r5.a;
                    EnumC2025Tm enumC2025TmA = AbstractC7282r5.a((Context) obj5);
                    if (enumC2025TmA == null) {
                        enumC2025TmA = c5.O;
                    }
                    W83.c(enumC2025TmA, 40, true, null, c7639sQ2, 432);
                    AbstractC4857i13.a(c7639sQ2, d.p(c2527Yh1, 8));
                    switch (c5.ordinal()) {
                        case 0:
                            i = R.string.shell_agents_role_research;
                            break;
                        case 1:
                            i = R.string.shell_agents_role_search;
                            break;
                        case 2:
                            i = R.string.shell_agents_role_money;
                            break;
                        case 3:
                            i = R.string.shell_agents_role_images;
                            break;
                        case 4:
                            i = R.string.shell_agents_role_website;
                            break;
                        case 5:
                            i = R.string.shell_agents_role_coding;
                            break;
                        case 6:
                            i = R.string.shell_agents_role_office;
                            break;
                        case 7:
                            i = R.string.shell_agents_role_music;
                            break;
                        case 8:
                            i = R.string.shell_agents_role_reels;
                            break;
                        case 9:
                            i = R.string.shell_agents_role_messages;
                            break;
                        case 10:
                            i = R.string.shell_agents_role_guard;
                            break;
                        case 11:
                            i = R.string.shell_agents_role_travel;
                            break;
                        case 12:
                            i = R.string.shell_agents_role_phone;
                            break;
                        case TYPE_UINT32_VALUE:
                            i = R.string.shell_agents_role_mission;
                            break;
                        case TYPE_ENUM_VALUE:
                            i = R.string.shell_agents_role_helper;
                            break;
                        case TYPE_SFIXED32_VALUE:
                            i = R.string.shell_agents_role_study;
                            break;
                        case 16:
                            i = R.string.shell_agents_role_memory;
                            break;
                        case TYPE_SINT32_VALUE:
                            i = R.string.shell_agents_role_analysis;
                            break;
                        case TYPE_SINT64_VALUE:
                            i = R.string.shell_agents_role_creative;
                            break;
                        case Base64.Encoder.LINE_GROUPS /* 19 */:
                            i = R.string.shell_agents_role_forecast;
                            break;
                        case 20:
                            i = R.string.shell_agents_role_background;
                            break;
                        case 21:
                            i = R.string.shell_agents_role_look;
                            break;
                        case 22:
                            i = R.string.shell_agents_role_home_pc;
                            break;
                        case 23:
                            i = R.string.shell_agents_role_review;
                            break;
                        case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                            i = R.string.shell_agents_role_skill;
                            break;
                        case 25:
                            i = R.string.shell_agents_role_working;
                            break;
                        default:
                            throw new C6288nN();
                    }
                    String strJ = AbstractC3708dj.j(AbstractC5952m63.i(i, c7639sQ2), "…");
                    ZA2 za2G = C8289uq0.G(13.0f, C1794Rg0.W, 0.0f);
                    if (AbstractC6647oh3.g()) {
                        jD = AbstractC8407vH.d();
                    } else {
                        C4506gi.a.a();
                        jD = C4506gi.c().p;
                    }
                    DA2.b(strJ, null, jD, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, za2G, c7639sQ2, 0, 3072, 57338);
                    c7639sQ2.r(true);
                }
                return ug2;
            case 2:
                InterfaceC3145bd1 interfaceC3145bd1 = (InterfaceC3145bd1) obj;
                AbstractC4380gE1 abstractC4380gE1B = ((InterfaceC2299Wc1) obj2).b(((C5772lS) obj3).a);
                if (!interfaceC3145bd1.u()) {
                    jA = Mf3.a(abstractC4380gE1B.O, abstractC4380gE1B.P);
                } else if (((Boolean) ((InterfaceC0139Bi0) obj4).k(((OE2) obj5).d.getValue())).booleanValue()) {
                    jA = Mf3.a(abstractC4380gE1B.O, abstractC4380gE1B.P);
                } else {
                    jA = 0;
                }
                return interfaceC3145bd1.q((int) (jA >> 32), (int) (jA & 4294967295L), R50.O, new C3940ec(abstractC4380gE1B, 1));
            case 3:
                C7639sQ c7639sQ3 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ3.F()) {
                    c7639sQ3.V();
                } else {
                    InterfaceC6123mk1 interfaceC6123mk1 = (InterfaceC6123mk1) obj4;
                    boolean z = ((Integer) interfaceC6123mk1.getValue()) == null;
                    C2175Ux1 c2175Ux1 = AbstractC0186Bu.a;
                    C4506gi.a.a();
                    IH.c(new C8518vh((BU0) obj5, 3), d.d(c2527Yh1, 1.0f), z, null, AbstractC0186Bu.a(C4506gi.c().k, 0L, 0L, 0L, c7639sQ3, 14), null, null, null, null, ZF2.m(1015847286, c7639sQ3, new C3698dh(interfaceC6123mk1, 3)), c7639sQ3, 805306416, 488);
                    AbstractC2904ai3.a(AbstractC7896tN0.h(c2527Yh1, 12, c7639sQ3, R.string.settings_safety_backup_restore_callout, c7639sQ3), null, EnumC4567gx.O, c7639sQ3, 384, 2);
                }
                return ug2;
            case 4:
                C7639sQ c7639sQ4 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ4.F()) {
                    c7639sQ4.V();
                } else {
                    C3118bX1 c3118bX1B2 = AbstractC2850aX1.b(AbstractC8255ui.a, C8289uq0.Y, c7639sQ4, 48);
                    int i5 = c7639sQ4.P;
                    AB1 ab1N2 = c7639sQ4.n();
                    InterfaceC3170bi1 interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ4, c2527Yh1);
                    InterfaceC5228jQ.g.getClass();
                    C4643hD0 c4643hD1 = C4962iQ.b;
                    if (!(c7639sQ4.a instanceof InterfaceC5041ii)) {
                        AbstractC2904ai3.m();
                        throw null;
                    }
                    c7639sQ4.f0();
                    if (c7639sQ4.O) {
                        c7639sQ4.m(c4643hD1);
                    } else {
                        c7639sQ4.o0();
                    }
                    Ve3.g(c7639sQ4, C4962iQ.f, c3118bX1B2);
                    Ve3.g(c7639sQ4, C4962iQ.e, ab1N2);
                    MP mp2 = C4962iQ.g;
                    if (c7639sQ4.O || !AbstractC2894ag3.b(c7639sQ4.Q(), Integer.valueOf(i5))) {
                        AbstractC6494o8.n(i5, c7639sQ4, i5, mp2);
                    }
                    Ve3.g(c7639sQ4, C4962iQ.d, interfaceC3170bi1C2);
                    LE le = (LE) obj4;
                    AbstractC3760dw0.a(AbstractC6726p03.q(), null, d.l(c2527Yh1, 20), AbstractC5307jh3.C(le.b), c7639sQ4, 432, 0);
                    AbstractC4857i13.a(c7639sQ4, d.p(c2527Yh1, 10));
                    DA2.b(AbstractC5952m63.j(R.string.toolsui_chess_coach_line, new Object[]{AbstractC5307jh3.D(le.b, c7639sQ4), (String) obj5}, c7639sQ4), null, C0247Cj0.i, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, AbstractC0143Bj0.J, c7639sQ4, 0, 1572864, 65530);
                    c7639sQ4.r(true);
                }
                return ug2;
            case 5:
                C7639sQ c7639sQ5 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 17) == 16 && c7639sQ5.F()) {
                    c7639sQ5.V();
                } else {
                    Object objQ = c7639sQ5.Q();
                    if (objQ == c6536oI) {
                        objQ = new VT();
                        c7639sQ5.l0(objQ);
                    }
                    VT vt = (VT) objQ;
                    vt.a.clear();
                    ((InterfaceC0139Bi0) obj4).k(vt);
                    vt.a((PT) obj5, c7639sQ5, 0);
                }
                return ug2;
            case 6:
                C9489zJ1 c9489zJ1 = (C9489zJ1) obj;
                C9489zJ1 c9489zJ2 = (C9489zJ1) obj2;
                long j2 = ((C1935Sp1) obj3).a;
                H20 h20 = (H20) obj4;
                if (((Boolean) h20.e0.k(c9489zJ1)).booleanValue()) {
                    if (!h20.j0) {
                        if (h20.h0 == null) {
                            i2 = 0;
                            h20.h0 = Og3.a(Reader.READ_DONE, 0, 6);
                        } else {
                            i2 = 0;
                        }
                        h20.j0 = true;
                        AbstractC5030if3.f(h20.E0(), null, i2, new G20(h20, null), 3);
                    }
                    AbstractC4763hf3.a((N7) obj5, c9489zJ1);
                    long jH = C1935Sp1.h(c9489zJ2.c, j2);
                    InterfaceC8659wD interfaceC8659wD = h20.h0;
                    if (interfaceC8659wD != null) {
                        interfaceC8659wD.s(new C5661l20(jH));
                    }
                }
                return ug2;
            case 7:
                C7639sQ c7639sQ6 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ6.F()) {
                    c7639sQ6.V();
                } else {
                    String strI = AbstractC5952m63.i(R.string.settings_safety_flset_intro, c7639sQ6);
                    ZA2 za2B0 = C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f);
                    C4506gi.a.a();
                    DA2.b(strI, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B0, c7639sQ6, 0, 0, 65530);
                    float f2 = 10;
                    AbstractC2904ai3.a(AbstractC7896tN0.h(c2527Yh1, f2, c7639sQ6, R.string.settings_safety_flset_copy_warning, c7639sQ6), null, EnumC4567gx.P, c7639sQ6, 384, 2);
                    if (((Boolean) ((InterfaceC6123mk1) obj4).getValue()).booleanValue()) {
                        InterfaceC6123mk1 interfaceC6123mk2 = (InterfaceC6123mk1) obj5;
                        if (((EnumC3195bo1) interfaceC6123mk2.getValue()) != null) {
                            int iOrdinal = ((EnumC3195bo1) AbstractC6494o8.s(c2527Yh1, f2, c7639sQ6, interfaceC6123mk2)).ordinal();
                            if (iOrdinal == 0) {
                                i3 = R.string.settings_safety_flset_need_owner;
                            } else if (iOrdinal == 1) {
                                i3 = R.string.settings_safety_flset_need_model;
                            } else if (iOrdinal == 2) {
                                i3 = R.string.settings_safety_flset_need_engine;
                            } else {
                                if (iOrdinal != 3) {
                                    throw new C6288nN();
                                }
                                i3 = R.string.settings_safety_flset_need_screen_lock;
                            }
                            AbstractC2904ai3.a(AbstractC5952m63.i(i3, c7639sQ6), null, EnumC4567gx.Q, c7639sQ6, 384, 2);
                        }
                    }
                }
                return ug2;
            case 8:
                C7639sQ c7639sQ7 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ7.F()) {
                    c7639sQ7.V();
                } else {
                    C8322uy1 c8322uy1 = (C8322uy1) obj4;
                    AbstractC2904ai3.i(AbstractC6726p03.M(), AbstractC5952m63.i(R.string.settings_safety_flset_who_tried, c7639sQ7), (InterfaceC0035Ai0) obj5, null, AbstractC5952m63.i(R.string.settings_safety_flset_who_tried_sub, c7639sQ7), c8322uy1.h() > 0 ? String.valueOf(c8322uy1.h()) : null, 0L, false, "page.face_attempts", c7639sQ7, 113246208, 72);
                }
                return ug2;
            case 9:
                C7639sQ c7639sQ8 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ8.F()) {
                    c7639sQ8.V();
                } else {
                    C3118bX1 c3118bX1B3 = AbstractC2850aX1.b(AbstractC8255ui.a, C8289uq0.Y, c7639sQ8, 48);
                    int i6 = c7639sQ8.P;
                    AB1 ab1N3 = c7639sQ8.n();
                    InterfaceC3170bi1 interfaceC3170bi1C3 = AbstractC3172bi3.c(c7639sQ8, c2527Yh1);
                    InterfaceC5228jQ.g.getClass();
                    C4643hD0 c4643hD2 = C4962iQ.b;
                    boolean z2 = c7639sQ8.a instanceof InterfaceC5041ii;
                    if (!z2) {
                        AbstractC2904ai3.m();
                        throw null;
                    }
                    c7639sQ8.f0();
                    if (c7639sQ8.O) {
                        c7639sQ8.m(c4643hD2);
                    } else {
                        c7639sQ8.o0();
                    }
                    MP mp3 = C4962iQ.f;
                    Ve3.g(c7639sQ8, mp3, c3118bX1B3);
                    MP mp4 = C4962iQ.e;
                    Ve3.g(c7639sQ8, mp4, ab1N3);
                    MP mp5 = C4962iQ.g;
                    if (c7639sQ8.O || !AbstractC2894ag3.b(c7639sQ8.Q(), Integer.valueOf(i6))) {
                        AbstractC6494o8.n(i6, c7639sQ8, i6, mp5);
                    }
                    MP mp6 = C4962iQ.d;
                    Ve3.g(c7639sQ8, mp6, interfaceC3170bi1C3);
                    if (1.0f <= 0.0d) {
                        throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                    }
                    LayoutWeightElement layoutWeightElement = new LayoutWeightElement(AbstractC9316yf3.e(1.0f, Float.MAX_VALUE), true);
                    MM mmA = KM.a(AbstractC8255ui.c, C8289uq0.a0, c7639sQ8, 0);
                    int i7 = c7639sQ8.P;
                    AB1 ab1N4 = c7639sQ8.n();
                    InterfaceC3170bi1 interfaceC3170bi1C4 = AbstractC3172bi3.c(c7639sQ8, layoutWeightElement);
                    if (!z2) {
                        AbstractC2904ai3.m();
                        throw null;
                    }
                    c7639sQ8.f0();
                    if (c7639sQ8.O) {
                        c7639sQ8.m(c4643hD2);
                    } else {
                        c7639sQ8.o0();
                    }
                    Ve3.g(c7639sQ8, mp3, mmA);
                    Ve3.g(c7639sQ8, mp4, ab1N4);
                    if (c7639sQ8.O || !AbstractC2894ag3.b(c7639sQ8.Q(), Integer.valueOf(i7))) {
                        AbstractC6494o8.n(i7, c7639sQ8, i7, mp5);
                    }
                    Ve3.g(c7639sQ8, mp6, interfaceC3170bi1C4);
                    DA2.b(AbstractC5952m63.i(R.string.toolsui_play_switch, c7639sQ8), null, C0247Cj0.i, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, AbstractC0143Bj0.G, c7639sQ8, 0, 1572864, 65530);
                    DA2.b(AbstractC5952m63.i(R.string.toolsui_play_switch_sub, c7639sQ8), null, C0247Cj0.j, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, AbstractC0143Bj0.O, c7639sQ8, 0, 1572864, 65530);
                    c7639sQ8.r(true);
                    InterfaceC6123mk1 interfaceC6123mk3 = (InterfaceC6123mk1) obj4;
                    androidx.compose.material3.a.a(((Boolean) interfaceC6123mk3.getValue()).booleanValue(), new C1562Pa0(4, (C5730lH1) obj5, interfaceC6123mk3), null, null, false, AbstractC9564zb3.i(c7639sQ8), null, c7639sQ8, 0, 92);
                    c7639sQ8.r(true);
                }
                return ug2;
            case 10:
                c cVar = (c) obj;
                C7639sQ c7639sQ9 = (C7639sQ) obj2;
                int iIntValue = ((Number) obj3).intValue();
                if ((iIntValue & 14) == 0) {
                    iIntValue |= c7639sQ9.g(cVar) ? 4 : 2;
                }
                if ((iIntValue & 91) == 18 && c7639sQ9.F()) {
                    c7639sQ9.V();
                } else {
                    float fB = cVar.b();
                    InterfaceC3170bi1 interfaceC3170bi1D = AbstractC9058xh3.d(d.d(c2527Yh1, 1.0f), AbstractC9058xh3.c(0, c7639sQ9, 0, 1));
                    MM mmA2 = KM.a(AbstractC8255ui.c, C8289uq0.a0, c7639sQ9, 0);
                    int i8 = c7639sQ9.P;
                    AB1 ab1N5 = c7639sQ9.n();
                    InterfaceC3170bi1 interfaceC3170bi1C5 = AbstractC3172bi3.c(c7639sQ9, interfaceC3170bi1D);
                    InterfaceC5228jQ.g.getClass();
                    C4643hD0 c4643hD3 = C4962iQ.b;
                    boolean z3 = c7639sQ9.a instanceof InterfaceC5041ii;
                    if (!z3) {
                        AbstractC2904ai3.m();
                        throw null;
                    }
                    c7639sQ9.f0();
                    if (c7639sQ9.O) {
                        c7639sQ9.m(c4643hD3);
                    } else {
                        c7639sQ9.o0();
                    }
                    MP mp7 = C4962iQ.f;
                    Ve3.g(c7639sQ9, mp7, mmA2);
                    MP mp8 = C4962iQ.e;
                    Ve3.g(c7639sQ9, mp8, ab1N5);
                    MP mp9 = C4962iQ.g;
                    if (c7639sQ9.O || !AbstractC2894ag3.b(c7639sQ9.Q(), Integer.valueOf(i8))) {
                        AbstractC6494o8.n(i8, c7639sQ9, i8, mp9);
                    }
                    MP mp10 = C4962iQ.d;
                    Ve3.g(c7639sQ9, mp10, interfaceC3170bi1C5);
                    InterfaceC3170bi1 interfaceC3170bi1H = d.h(d.d(c2527Yh1, 1.0f), fB, 0.0f, 2);
                    float f3 = AbstractC0039Aj0.b;
                    InterfaceC3170bi1 interfaceC3170bi1P2 = androidx.compose.foundation.layout.a.p(interfaceC3170bi1H, f3, AbstractC0039Aj0.a, f3, 22);
                    MM mmA3 = KM.a(AbstractC8255ui.g(14), (W8) obj4, c7639sQ9, 6);
                    int i9 = c7639sQ9.P;
                    AB1 ab1N6 = c7639sQ9.n();
                    InterfaceC3170bi1 interfaceC3170bi1C6 = AbstractC3172bi3.c(c7639sQ9, interfaceC3170bi1P2);
                    if (!z3) {
                        AbstractC2904ai3.m();
                        throw null;
                    }
                    c7639sQ9.f0();
                    if (c7639sQ9.O) {
                        c7639sQ9.m(c4643hD3);
                    } else {
                        c7639sQ9.o0();
                    }
                    Ve3.g(c7639sQ9, mp7, mmA3);
                    Ve3.g(c7639sQ9, mp8, ab1N6);
                    if (c7639sQ9.O || !AbstractC2894ag3.b(c7639sQ9.Q(), Integer.valueOf(i9))) {
                        AbstractC6494o8.n(i9, c7639sQ9, i9, mp9);
                    }
                    Ve3.g(c7639sQ9, mp10, interfaceC3170bi1C6);
                    ((InterfaceC0659Gi0) obj5).i(NM.a, c7639sQ9, 6);
                    c7639sQ9.r(true);
                    c7639sQ9.r(true);
                }
                return ug2;
            case 11:
                C7639sQ c7639sQ10 = (C7639sQ) obj2;
                ((Number) obj3).intValue();
                c7639sQ10.b0(-353972293);
                InterfaceC2702Zz0 interfaceC2702Zz0A = ((InterfaceC2598Yz0) obj4).a((C1703Qj1) obj5, c7639sQ10);
                boolean zG = c7639sQ10.g(interfaceC2702Zz0A);
                Object objQ2 = c7639sQ10.Q();
                if (zG || objQ2 == c6536oI) {
                    objQ2 = new C2757aA0(interfaceC2702Zz0A);
                    c7639sQ10.l0(objQ2);
                }
                C2757aA0 c2757aA0 = (C2757aA0) objQ2;
                c7639sQ10.r(false);
                return c2757aA0;
            case 12:
                C7639sQ c7639sQ11 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ11.F()) {
                    c7639sQ11.V();
                } else {
                    C3118bX1 c3118bX1B4 = AbstractC2850aX1.b(AbstractC8255ui.g(8), C8289uq0.Y, c7639sQ11, 54);
                    int i10 = c7639sQ11.P;
                    AB1 ab1N7 = c7639sQ11.n();
                    InterfaceC3170bi1 interfaceC3170bi1C7 = AbstractC3172bi3.c(c7639sQ11, c2527Yh1);
                    InterfaceC5228jQ.g.getClass();
                    C4643hD0 c4643hD4 = C4962iQ.b;
                    boolean z4 = c7639sQ11.a instanceof InterfaceC5041ii;
                    if (!z4) {
                        AbstractC2904ai3.m();
                        throw null;
                    }
                    c7639sQ11.f0();
                    if (c7639sQ11.O) {
                        c7639sQ11.m(c4643hD4);
                    } else {
                        c7639sQ11.o0();
                    }
                    MP mp11 = C4962iQ.f;
                    Ve3.g(c7639sQ11, mp11, c3118bX1B4);
                    MP mp12 = C4962iQ.e;
                    Ve3.g(c7639sQ11, mp12, ab1N7);
                    MP mp13 = C4962iQ.g;
                    if (c7639sQ11.O || !AbstractC2894ag3.b(c7639sQ11.Q(), Integer.valueOf(i10))) {
                        AbstractC6494o8.n(i10, c7639sQ11, i10, mp13);
                    }
                    MP mp14 = C4962iQ.d;
                    Ve3.g(c7639sQ11, mp14, interfaceC3170bi1C7);
                    C8201uW1 c8201uW1 = (C8201uW1) obj4;
                    if (c8201uW1 != null) {
                        c7639sQ11.b0(1457142493);
                        String strJ2 = c8201uW1.b;
                        boolean zO = AbstractC8011tn2.o(strJ2);
                        String str = c8201uW1.a;
                        if (zO) {
                            strJ2 = str;
                        }
                        int iCharCount = 0;
                        while (true) {
                            if (iCharCount < strJ2.length()) {
                                int iCodePointAt = strJ2.codePointAt(iCharCount);
                                if (Character.isLetterOrDigit(iCodePointAt)) {
                                    upperCase = new String(Character.toChars(iCodePointAt)).toUpperCase(Locale.ROOT);
                                } else {
                                    iCharCount += Character.charCount(iCodePointAt);
                                }
                            } else {
                                upperCase = "?";
                            }
                        }
                        String str2 = upperCase;
                        GP0 gp0 = (GP0) obj5;
                        if (gp0.d) {
                            j = C0247Cj0.u;
                        } else {
                            List list = C0247Cj0.H;
                            int size = list.size();
                            j = ((C8427vM) list.get(size <= 0 ? 0 : Math.floorMod(str.hashCode(), size))).a;
                        }
                        long j3 = j;
                        boolean z5 = gp0.c;
                        AbstractC6349nb3.a(str2, j3, z5 ? C0247Cj0.n : C0247Cj0.h, EnumC2550Yn0.S, null, null, c7639sQ11, 3072, 48);
                        if (1.0f <= 0.0d) {
                            throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                        }
                        LayoutWeightElement layoutWeightElement2 = new LayoutWeightElement(AbstractC9316yf3.e(1.0f, Float.MAX_VALUE), true);
                        MM mmA4 = KM.a(AbstractC8255ui.c, C8289uq0.a0, c7639sQ11, 0);
                        int i11 = c7639sQ11.P;
                        AB1 ab1N8 = c7639sQ11.n();
                        InterfaceC3170bi1 interfaceC3170bi1C8 = AbstractC3172bi3.c(c7639sQ11, layoutWeightElement2);
                        if (!z4) {
                            AbstractC2904ai3.m();
                            throw null;
                        }
                        c7639sQ11.f0();
                        if (c7639sQ11.O) {
                            c7639sQ11.m(c4643hD4);
                        } else {
                            c7639sQ11.o0();
                        }
                        Ve3.g(c7639sQ11, mp11, mmA4);
                        Ve3.g(c7639sQ11, mp12, ab1N8);
                        if (c7639sQ11.O || !AbstractC2894ag3.b(c7639sQ11.Q(), Integer.valueOf(i11))) {
                            AbstractC6494o8.n(i11, c7639sQ11, i11, mp13);
                        }
                        Ve3.g(c7639sQ11, mp14, interfaceC3170bi1C8);
                        c7639sQ11.b0(-937403277);
                        if (gp0.d) {
                            strJ2 = AbstractC5952m63.j(R.string.toolsui_proom_you, new Object[]{strJ2}, c7639sQ11);
                        }
                        c7639sQ11.r(false);
                        DA2.b(strJ2, null, C0247Cj0.i, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, AbstractC0143Bj0.N, c7639sQ11, 0, 1575984, 55290);
                        c7639sQ11.b0(-937395898);
                        if (z5) {
                            DA2.b(AbstractC5952m63.i(R.string.toolsui_plobby_host, c7639sQ11), null, C0247Cj0.n, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, AbstractC0143Bj0.U, c7639sQ11, 0, 1575936, 57338);
                        }
                        AbstractC9355yo2.l(c7639sQ11, false, true, false);
                    } else {
                        c7639sQ11.b0(1457823377);
                        DA2.b(AbstractC5952m63.i(R.string.toolsui_plobby_seat_empty, c7639sQ11), d.h(d.d(c2527Yh1, 1.0f), 40, 0.0f, 2), C0247Cj0.k, 0L, null, null, null, 0L, null, new C9131xz2(3), 0L, 0, false, 1, 0, null, AbstractC0143Bj0.M, c7639sQ11, 48, 1575936, 56824);
                        c7639sQ11.r(false);
                    }
                    c7639sQ11.r(true);
                }
                return ug2;
            case TYPE_UINT32_VALUE:
                return c(obj, obj2, obj3);
            case TYPE_ENUM_VALUE:
                return Boolean.valueOf(C3937eb1.s((C3937eb1) obj4, (String) obj, ((Number) obj2).longValue(), ((Number) obj3).longValue(), (H7) obj5));
            case TYPE_SFIXED32_VALUE:
                return e(obj, obj2, obj3);
            case 16:
                C7639sQ c7639sQ12 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ12.F()) {
                    c7639sQ12.V();
                } else {
                    for (C5359ju1 c5359ju1 : ((C5895lu1) obj4).f) {
                        String str3 = c5359ju1.a;
                        c7639sQ12.b0(-2092036881);
                        InterfaceC0139Bi0 interfaceC0139Bi0 = (InterfaceC0139Bi0) obj5;
                        boolean zG2 = c7639sQ12.g(interfaceC0139Bi0) | c7639sQ12.g(c5359ju1);
                        Object objQ3 = c7639sQ12.Q();
                        if (zG2 || objQ3 == c6536oI) {
                            objQ3 = new C5806la1(12, interfaceC0139Bi0, c5359ju1);
                            c7639sQ12.l0(objQ3);
                        }
                        c7639sQ12.r(false);
                        AbstractC3248c11.c(str3, (InterfaceC0035Ai0) objQ3, null, null, false, 0L, c7639sQ12, 0, 60);
                    }
                }
                return ug2;
            case TYPE_SINT32_VALUE:
                return f(obj, obj2, obj3);
            case TYPE_SINT64_VALUE:
                C7639sQ c7639sQ13 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ13.F()) {
                    c7639sQ13.V();
                } else {
                    AbstractC7956tb3.h(AbstractC5952m63.j(R.string.toolsui_proom_draw_them, new Object[]{(String) obj4}, c7639sQ13), null, false, true, AbstractC0143Bj0.a0, null, c7639sQ13, 27648, 38);
                    InterfaceC3170bi1 interfaceC3170bi1D2 = d.d(c2527Yh1, 1.0f);
                    C3118bX1 c3118bX1B5 = AbstractC2850aX1.b(AbstractC8255ui.g(10), C8289uq0.X, c7639sQ13, 6);
                    int i12 = c7639sQ13.P;
                    AB1 ab1N9 = c7639sQ13.n();
                    InterfaceC3170bi1 interfaceC3170bi1C9 = AbstractC3172bi3.c(c7639sQ13, interfaceC3170bi1D2);
                    InterfaceC5228jQ.g.getClass();
                    C4643hD0 c4643hD5 = C4962iQ.b;
                    if (!(c7639sQ13.a instanceof InterfaceC5041ii)) {
                        AbstractC2904ai3.m();
                        throw null;
                    }
                    c7639sQ13.f0();
                    if (c7639sQ13.O) {
                        c7639sQ13.m(c4643hD5);
                    } else {
                        c7639sQ13.o0();
                    }
                    Ve3.g(c7639sQ13, C4962iQ.f, c3118bX1B5);
                    Ve3.g(c7639sQ13, C4962iQ.e, ab1N9);
                    MP mp15 = C4962iQ.g;
                    if (c7639sQ13.O || !AbstractC2894ag3.b(c7639sQ13.Q(), Integer.valueOf(i12))) {
                        AbstractC6494o8.n(i12, c7639sQ13, i12, mp15);
                    }
                    Ve3.g(c7639sQ13, C4962iQ.d, interfaceC3170bi1C9);
                    String strI2 = AbstractC5952m63.i(R.string.toolsui_proom_draw_accept, c7639sQ13);
                    C3639dU c3639dU = (C3639dU) ((WU) obj5);
                    JB jb = new JB(c3639dU, 13);
                    if (1.0f <= 0.0d) {
                        throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                    }
                    AbstractC7956tb3.r(strI2, jb, new LayoutWeightElement(AbstractC9316yf3.e(1.0f, Float.MAX_VALUE), true), null, AbstractC4532go0.r, false, c7639sQ13, 24576, 40);
                    String strI3 = AbstractC5952m63.i(R.string.toolsui_proom_draw_decline, c7639sQ13);
                    JB jb2 = new JB(c3639dU, 14);
                    if (1.0f <= 0.0d) {
                        throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                    }
                    AbstractC7956tb3.r(strI3, jb2, new LayoutWeightElement(AbstractC9316yf3.e(1.0f, Float.MAX_VALUE), true), null, null, false, c7639sQ13, 0, 56);
                    c7639sQ13.r(true);
                }
                return ug2;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                return h(obj, obj2, obj3);
            case 20:
                return l(obj, obj2, obj3);
            case 21:
                return m(obj, obj2, obj3);
            case 22:
                return n(obj, obj2, obj3);
            case 23:
                return o(obj, obj2, obj3);
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                return p(obj, obj2, obj3);
            case 25:
                return r(obj, obj2, obj3);
            case 26:
                return s(obj, obj2, obj3);
            case 27:
                return t(obj, obj2, obj3);
            case 28:
                return u(obj, obj2, obj3);
            default:
                C7639sQ c7639sQ14 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ14.F()) {
                    c7639sQ14.V();
                } else {
                    Context context = (Context) obj5;
                    C1029Jw2 c1029Jw2 = (C1029Jw2) obj4;
                    AbstractC8051tx2.o(c1029Jw2, new C4838hx2(context, c1029Jw2, 0), new C4838hx2(context, c1029Jw2, 1), c7639sQ14, 8);
                }
                return ug2;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C4064f4(InterfaceC0035Ai0 interfaceC0035Ai0, Object obj, int i) {
        super(3);
        this.P = i;
        this.R = interfaceC0035Ai0;
        this.Q = obj;
    }
}
