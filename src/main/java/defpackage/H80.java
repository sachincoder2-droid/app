package defpackage;

import androidx.compose.foundation.a;
import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class H80 extends HH0 implements InterfaceC0659Gi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ boolean Q;
    public final /* synthetic */ Object R;
    public final /* synthetic */ Object S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public H80(C4365gA2 c4365gA2, boolean z, C1703Qj1 c1703Qj1) {
        super(3);
        this.P = 5;
        this.R = c4365gA2;
        this.Q = z;
        this.S = c1703Qj1;
    }

    @Override // defpackage.InterfaceC0659Gi0
    public final Object i(Object obj, Object obj2, Object obj3) {
        boolean z;
        String strG;
        C2527Yh1 c2527Yh1 = C2527Yh1.b;
        int i = 10;
        UG2 ug2 = UG2.a;
        boolean z2 = this.Q;
        Object obj4 = this.S;
        Object obj5 = this.R;
        switch (this.P) {
            case 0:
                InterfaceC3145bd1 interfaceC3145bd1 = (InterfaceC3145bd1) obj;
                InterfaceC2299Wc1 interfaceC2299Wc1 = (InterfaceC2299Wc1) obj2;
                long j = ((C5772lS) obj3).a;
                float f = N80.a;
                int iH = AbstractC5848li3.h(((C8322uy1) obj5).h(), j);
                int iG = AbstractC5848li3.g(((C8322uy1) obj4).h(), j);
                int iK = z2 ? iH : C5772lS.k(j);
                if (!z2) {
                    iH = C5772lS.i(j);
                }
                AbstractC4380gE1 abstractC4380gE1B = interfaceC2299Wc1.b(C5772lS.b(j, iK, iH, 0, iG, 4));
                return interfaceC3145bd1.q(abstractC4380gE1B.O, abstractC4380gE1B.P, R50.O, new C3940ec(abstractC4380gE1B, 5));
            case 1:
                C7639sQ c7639sQ = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ.F()) {
                    c7639sQ.V();
                } else {
                    c7639sQ.b0(1812010903);
                    C7477ro0 c7477ro0 = (C7477ro0) obj5;
                    if (c7477ro0.b != null) {
                        InterfaceC3170bi1 interfaceC3170bi1L = d.l(c2527Yh1, AbstractC0039Aj0.h1);
                        long j2 = c7477ro0.b.a;
                        QW1 qw1 = RW1.a;
                        InterfaceC3170bi1 interfaceC3170bi1B = C4401gJ2.b(1, C0247Cj0.B, a.b(interfaceC3170bi1L, j2, qw1), qw1);
                        z = false;
                        AbstractC1837Rr.a(interfaceC3170bi1B, c7639sQ, 0);
                        AbstractC4857i13.a(c7639sQ, d.p(c2527Yh1, 6));
                    } else {
                        z = false;
                    }
                    c7639sQ.r(z);
                    Bb3.b(c7477ro0.a, (ZA2) obj4, z2 ? C0247Cj0.s : C0247Cj0.i, null, 0, 0L, c7639sQ, 0, 56);
                }
                return ug2;
            case 2:
                C7639sQ c7639sQ2 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ2.F()) {
                    c7639sQ2.V();
                    return ug2;
                }
                float f2 = 16;
                InterfaceC3170bi1 interfaceC3170bi1M = androidx.compose.foundation.layout.a.m(c2527Yh1, f2);
                MM mmA = KM.a(AbstractC8255ui.c, C8289uq0.a0, c7639sQ2, 0);
                int i2 = c7639sQ2.P;
                AB1 ab1N = c7639sQ2.n();
                InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ2, interfaceC3170bi1M);
                InterfaceC5228jQ.g.getClass();
                C4643hD0 c4643hD0 = C4962iQ.b;
                boolean z3 = c7639sQ2.a instanceof InterfaceC5041ii;
                if (!z3) {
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
                Ve3.g(c7639sQ2, mp, mmA);
                MP mp2 = C4962iQ.e;
                Ve3.g(c7639sQ2, mp2, ab1N);
                MP mp3 = C4962iQ.g;
                if (c7639sQ2.O || !AbstractC2894ag3.b(c7639sQ2.Q(), Integer.valueOf(i2))) {
                    AbstractC6494o8.n(i2, c7639sQ2, i2, mp3);
                }
                MP mp4 = C4962iQ.d;
                Ve3.g(c7639sQ2, mp4, interfaceC3170bi1C);
                C4045f00 c4045f00 = (C4045f00) obj5;
                String str = c4045f00.a.b;
                C4506gi c4506gi = C4506gi.a;
                c4506gi.a();
                DA2.b(str, null, C4506gi.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.N(), c7639sQ2, 0, 0, 65530);
                C1630Pr0 c1630Pr0 = c4045f00.a;
                String strJ = AbstractC5952m63.j(R.string.toolsui_home_id, new Object[]{c1630Pr0.a}, c7639sQ2);
                List list = c1630Pr0.e;
                String str2 = strJ + " • " + AbstractC5952m63.h(R.plurals.toolsui_home_channels_n, list.size(), new Object[]{String.valueOf(list.size())}, c7639sQ2);
                c4506gi.a();
                DA2.b(str2, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f), c7639sQ2, 0, 0, 65530);
                if (c1630Pr0.g < 3) {
                    strG = AbstractC7896tN0.g(c7639sQ2, 1195000376, R.string.toolsui_home_old_fw, c7639sQ2, false);
                } else if (c1630Pr0.h) {
                    c7639sQ2.b0(1195003416);
                    strG = AbstractC5952m63.j(R.string.toolsui_home_default_pw, new Object[]{"admin"}, c7639sQ2);
                    c7639sQ2.r(false);
                } else {
                    strG = AbstractC7896tN0.g(c7639sQ2, 1195006744, R.string.toolsui_home_has_pw, c7639sQ2, false);
                }
                String str3 = strG;
                c4506gi.a();
                DA2.b(str3, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f), c7639sQ2, 0, 0, 65530);
                AbstractC4857i13.a(c7639sQ2, d.f(c2527Yh1, 10));
                C3118bX1 c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.a, C8289uq0.Y, c7639sQ2, 48);
                int i3 = c7639sQ2.P;
                AB1 ab1N2 = c7639sQ2.n();
                InterfaceC3170bi1 interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ2, c2527Yh1);
                if (!z3) {
                    AbstractC2904ai3.m();
                    throw null;
                }
                c7639sQ2.f0();
                if (c7639sQ2.O) {
                    c7639sQ2.m(c4643hD0);
                } else {
                    c7639sQ2.o0();
                }
                Ve3.g(c7639sQ2, mp, c3118bX1B);
                Ve3.g(c7639sQ2, mp2, ab1N2);
                if (c7639sQ2.O || !AbstractC2894ag3.b(c7639sQ2.Q(), Integer.valueOf(i3))) {
                    AbstractC6494o8.n(i3, c7639sQ2, i3, mp3);
                }
                Ve3.g(c7639sQ2, mp4, interfaceC3170bi1C2);
                float f3 = 12;
                QW1 qw1B = RW1.b(f3);
                C2175Ux1 c2175Ux1 = AbstractC0186Bu.a;
                c4506gi.a();
                IH.c((InterfaceC0035Ai0) obj4, null, !z2, qw1B, AbstractC0186Bu.a(C4506gi.c().k, 0L, 0L, 0L, c7639sQ2, 14), null, null, null, null, RO.c, c7639sQ2, 805306368, 482);
                c7639sQ2.b0(753380212);
                if (z2) {
                    AbstractC4857i13.a(c7639sQ2, d.p(c2527Yh1, f3));
                    c4506gi.a();
                    AbstractC3341cM1.a(d.l(c2527Yh1, f2), C4506gi.c().k, 2, 0L, 0, c7639sQ2, 390, 24);
                }
                AbstractC9355yo2.l(c7639sQ2, false, true, true);
                return ug2;
            case 3:
                ((Number) obj3).intValue();
                C0637Gc2.a.a((C1703Qj1) obj5, null, (C0117Bc2) obj4, this.Q, 0L, (C7639sQ) obj2, 196608);
                return ug2;
            case 4:
                C7639sQ c7639sQ3 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ3.F()) {
                    c7639sQ3.V();
                } else {
                    InterfaceC0035Ai0 interfaceC0035Ai0 = (InterfaceC0035Ai0) obj4;
                    if (z2) {
                        c7639sQ3.b0(-932368858);
                        AbstractC9647zu2.c(AbstractC5952m63.i(R.string.system_tapsend_quick_share, c7639sQ3), (InterfaceC0035Ai0) obj5, c7639sQ3, 0);
                        AbstractC9647zu2.d(AbstractC5952m63.i(R.string.system_tapsend_close, c7639sQ3), interfaceC0035Ai0, c7639sQ3, 0);
                        c7639sQ3.r(false);
                    } else {
                        c7639sQ3.b0(-932185214);
                        AbstractC9647zu2.c(AbstractC5952m63.i(R.string.system_tapsend_close, c7639sQ3), interfaceC0035Ai0, c7639sQ3, 0);
                        c7639sQ3.r(false);
                    }
                }
                return ug2;
            default:
                C7639sQ c7639sQ4 = (C7639sQ) obj2;
                ((Number) obj3).intValue();
                c7639sQ4.b0(805428266);
                C4365gA2 c4365gA2 = (C4365gA2) obj5;
                boolean z4 = ((EnumC1855Rv1) c4365gA2.e.getValue()) == EnumC1855Rv1.O || !(c7639sQ4.l(CQ.l) == EnumC8144uI0.P);
                boolean zG = c7639sQ4.g(c4365gA2);
                Object objQ = c7639sQ4.Q();
                C6536oI c6536oI = C6300nQ.a;
                if (zG || objQ == c6536oI) {
                    objQ = new C2316Wg2(c4365gA2, i);
                    c7639sQ4.l0(objQ);
                }
                InterfaceC6123mk1 interfaceC6123mk1O = T03.o((InterfaceC0139Bi0) objQ, c7639sQ4);
                Object objQ2 = c7639sQ4.Q();
                if (objQ2 == c6536oI) {
                    GX gx = new GX(new C8731wV(interfaceC6123mk1O, 4));
                    c7639sQ4.l0(gx);
                    objQ2 = gx;
                }
                InterfaceC6462o12 interfaceC6462o12 = (InterfaceC6462o12) objQ2;
                boolean zG2 = c7639sQ4.g(interfaceC6462o12) | c7639sQ4.g(c4365gA2);
                Object objQ3 = c7639sQ4.Q();
                if (zG2 || objQ3 == c6536oI) {
                    objQ3 = new C4097fA2(interfaceC6462o12, c4365gA2);
                    c7639sQ4.l0(objQ3);
                }
                InterfaceC3170bi1 interfaceC3170bi1B2 = androidx.compose.foundation.gestures.a.b(C2527Yh1.b, (C4097fA2) objQ3, (EnumC1855Rv1) c4365gA2.e.getValue(), null, z2 && c4365gA2.b.h() != 0.0f, z4, null, (C1703Qj1) obj4, null);
                c7639sQ4.r(false);
                return interfaceC3170bi1B2;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ H80(Object obj, Object obj2, boolean z, int i) {
        super(3);
        this.P = i;
        this.R = obj;
        this.S = obj2;
        this.Q = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ H80(boolean z, Object obj, Object obj2, int i) {
        super(3);
        this.P = i;
        this.Q = z;
        this.R = obj;
        this.S = obj2;
    }
}
