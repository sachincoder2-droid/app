package defpackage;

import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.a;
import androidx.compose.foundation.layout.d;

/* JADX INFO: renamed from: zo0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9621zo0 extends HH0 implements InterfaceC0659Gi0 {
    public final /* synthetic */ int P = 1;
    public final /* synthetic */ C6986pz0 Q;
    public final /* synthetic */ long R;
    public final /* synthetic */ String S;
    public final /* synthetic */ String T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9621zo0(C6986pz0 c6986pz0, long j, String str, String str2) {
        super(3);
        this.Q = c6986pz0;
        this.R = j;
        this.S = str;
        this.T = str2;
    }

    @Override // defpackage.InterfaceC0659Gi0
    public final Object i(Object obj, Object obj2, Object obj3) {
        switch (this.P) {
            case 0:
                InterfaceC3385cX1 interfaceC3385cX1 = (InterfaceC3385cX1) obj;
                C7639sQ c7639sQ = (C7639sQ) obj2;
                int iIntValue = ((Number) obj3).intValue();
                if ((iIntValue & 14) == 0) {
                    iIntValue |= c7639sQ.g(interfaceC3385cX1) ? 4 : 2;
                }
                if ((iIntValue & 91) == 18 && c7639sQ.F()) {
                    c7639sQ.V();
                } else {
                    long j = ((C8427vM) c7639sQ.l(RS.a)).a;
                    C2527Yh1 c2527Yh1 = C2527Yh1.b;
                    AbstractC3760dw0.a(this.Q, null, d.l(c2527Yh1, AbstractC0039Aj0.n1), j, c7639sQ, 432, 0);
                    AbstractC4857i13.a(c7639sQ, d.p(c2527Yh1, 14));
                    InterfaceC3170bi1 interfaceC3170bi1A = interfaceC3385cX1.a(true);
                    MM mmA = KM.a(AbstractC8255ui.g(2), C8289uq0.a0, c7639sQ, 6);
                    int i = c7639sQ.P;
                    AB1 ab1N = c7639sQ.n();
                    InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1A);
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
                    Ve3.g(c7639sQ, C4962iQ.f, mmA);
                    Ve3.g(c7639sQ, C4962iQ.e, ab1N);
                    MP mp = C4962iQ.g;
                    if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i))) {
                        AbstractC6494o8.n(i, c7639sQ, i, mp);
                    }
                    Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
                    DA2.b(this.S, null, j, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, (ZA2) c7639sQ.l(DA2.a), c7639sQ, 0, 0, 65530);
                    c7639sQ.b0(-1628627729);
                    String str = this.T;
                    if (str != null && !AbstractC8011tn2.o(str)) {
                        DA2.b(str, null, this.R, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, AbstractC0143Bj0.J, c7639sQ, 0, 1572864, 65530);
                    }
                    c7639sQ.r(false);
                    c7639sQ.r(true);
                }
                return UG2.a;
            default:
                C7639sQ c7639sQ2 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ2.F()) {
                    c7639sQ2.V();
                } else {
                    C1309Mp c1309Mp = C8289uq0.Y;
                    C2527Yh1 c2527Yh2 = C2527Yh1.b;
                    C3118bX1 c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.a, c1309Mp, c7639sQ2, 48);
                    int i2 = c7639sQ2.P;
                    AB1 ab1N2 = c7639sQ2.n();
                    InterfaceC3170bi1 interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ2, c2527Yh2);
                    InterfaceC5228jQ.g.getClass();
                    C4643hD0 c4643hD1 = C4962iQ.b;
                    boolean z = c7639sQ2.a instanceof InterfaceC5041ii;
                    if (!z) {
                        AbstractC2904ai3.m();
                        throw null;
                    }
                    c7639sQ2.f0();
                    if (c7639sQ2.O) {
                        c7639sQ2.m(c4643hD1);
                    } else {
                        c7639sQ2.o0();
                    }
                    MP mp2 = C4962iQ.f;
                    Ve3.g(c7639sQ2, mp2, c3118bX1B);
                    MP mp3 = C4962iQ.e;
                    Ve3.g(c7639sQ2, mp3, ab1N2);
                    MP mp4 = C4962iQ.g;
                    if (c7639sQ2.O || !AbstractC2894ag3.b(c7639sQ2.Q(), Integer.valueOf(i2))) {
                        AbstractC6494o8.n(i2, c7639sQ2, i2, mp4);
                    }
                    MP mp5 = C4962iQ.d;
                    Ve3.g(c7639sQ2, mp5, interfaceC3170bi1C2);
                    AbstractC2904ai3.c(this.Q, this.R, 40, c7639sQ2, 384, 0);
                    AbstractC4857i13.a(c7639sQ2, d.p(c2527Yh2, AbstractC7156qc1.c));
                    if (1.0f <= 0.0d) {
                        throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                    }
                    LayoutWeightElement layoutWeightElement = new LayoutWeightElement(AbstractC9316yf3.e(1.0f, Float.MAX_VALUE), true);
                    MM mmA2 = KM.a(AbstractC8255ui.c, C8289uq0.a0, c7639sQ2, 0);
                    int i3 = c7639sQ2.P;
                    AB1 ab1N3 = c7639sQ2.n();
                    InterfaceC3170bi1 interfaceC3170bi1C3 = AbstractC3172bi3.c(c7639sQ2, layoutWeightElement);
                    if (!z) {
                        AbstractC2904ai3.m();
                        throw null;
                    }
                    c7639sQ2.f0();
                    if (c7639sQ2.O) {
                        c7639sQ2.m(c4643hD1);
                    } else {
                        c7639sQ2.o0();
                    }
                    Ve3.g(c7639sQ2, mp2, mmA2);
                    Ve3.g(c7639sQ2, mp3, ab1N3);
                    if (c7639sQ2.O || !AbstractC2894ag3.b(c7639sQ2.Q(), Integer.valueOf(i3))) {
                        AbstractC6494o8.n(i3, c7639sQ2, i3, mp4);
                    }
                    Ve3.g(c7639sQ2, mp5, interfaceC3170bi1C3);
                    ZA2 za2N = C6536oI.N();
                    C4506gi c4506gi = C4506gi.a;
                    c4506gi.a();
                    DA2.b(this.S, null, C4506gi.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2N, c7639sQ2, 0, 0, 65530);
                    ZA2 za2B0 = C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f);
                    c4506gi.a();
                    DA2.b(this.T, a.q(c2527Yh2, 0.0f, 2, 0.0f, 0.0f, 13), C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B0, c7639sQ2, 48, 0, 65528);
                    c7639sQ2.r(true);
                    AbstractC4857i13.a(c7639sQ2, d.p(c2527Yh2, AbstractC7156qc1.b));
                    C6986pz0 c6986pz0T = AbstractC6726p03.t();
                    c4506gi.a();
                    AbstractC3760dw0.a(c6986pz0T, null, d.l(c2527Yh2, 20), C4506gi.c().r, c7639sQ2, 432, 0);
                    c7639sQ2.r(true);
                }
                return UG2.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9621zo0(C6986pz0 c6986pz0, String str, String str2, long j) {
        super(3);
        this.Q = c6986pz0;
        this.S = str;
        this.T = str2;
        this.R = j;
    }
}
