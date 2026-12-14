package defpackage;

import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.a;
import androidx.compose.foundation.layout.d;
import java.util.List;
import java.util.Set;

/* JADX INFO: renamed from: Qa0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1666Qa0 extends HH0 implements InterfaceC0763Hi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ List Q;
    public final /* synthetic */ InterfaceC6123mk1 R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1666Qa0(List list, InterfaceC6123mk1 interfaceC6123mk1, int i) {
        super(4);
        this.P = i;
        this.Q = list;
        this.R = interfaceC6123mk1;
    }

    @Override // defpackage.InterfaceC0763Hi0
    public final Object q(Object obj, Object obj2, Object obj3, Object obj4) {
        int i;
        int i2;
        switch (this.P) {
            case 0:
                GJ0 gj0 = (GJ0) obj;
                int iIntValue = ((Number) obj2).intValue();
                C7639sQ c7639sQ = (C7639sQ) obj3;
                int iIntValue2 = ((Number) obj4).intValue();
                if ((iIntValue2 & 6) == 0) {
                    i = (c7639sQ.g(gj0) ? 4 : 2) | iIntValue2;
                } else {
                    i = iIntValue2;
                }
                if ((iIntValue2 & 48) == 0) {
                    i |= c7639sQ.e(iIntValue) ? 32 : 16;
                }
                if ((i & 147) == 146 && c7639sQ.F()) {
                    c7639sQ.V();
                } else {
                    C3970ei c3970ei = (C3970ei) this.Q.get(iIntValue);
                    c7639sQ.b0(-386490708);
                    C2527Yh1 c2527Yh1 = C2527Yh1.b;
                    InterfaceC3170bi1 interfaceC3170bi1D = d.d(c2527Yh1, 1.0f);
                    InterfaceC6123mk1 interfaceC6123mk1 = this.R;
                    InterfaceC3170bi1 interfaceC3170bi1O = a.o(androidx.compose.foundation.a.e(interfaceC3170bi1D, false, null, null, new C1458Oa0(0, c3970ei, interfaceC6123mk1), 7), 0.0f, 4, 1);
                    C3118bX1 c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.a, C8289uq0.Y, c7639sQ, 48);
                    int i3 = c7639sQ.P;
                    AB1 ab1N = c7639sQ.n();
                    InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1O);
                    InterfaceC5228jQ.g.getClass();
                    C4643hD0 c4643hD0 = C4962iQ.b;
                    boolean z = c7639sQ.a instanceof InterfaceC5041ii;
                    if (!z) {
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
                    InterfaceC3170bi1 interfaceC3170bi1A = AbstractC7183qh3.a(d.l(c2527Yh1, 34), RW1.b(8));
                    C4506gi c4506gi = C4506gi.a;
                    c4506gi.a();
                    InterfaceC3170bi1 interfaceC3170bi1B = androidx.compose.foundation.a.b(interfaceC3170bi1A, C4506gi.c().i, AbstractC5416k63.a);
                    InterfaceC2611Zc1 interfaceC2611Zc1E = AbstractC1837Rr.e(C8289uq0.O, false);
                    int i4 = c7639sQ.P;
                    AB1 ab1N2 = c7639sQ.n();
                    InterfaceC3170bi1 interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1B);
                    if (!z) {
                        AbstractC2904ai3.m();
                        throw null;
                    }
                    c7639sQ.f0();
                    if (c7639sQ.O) {
                        c7639sQ.m(c4643hD0);
                    } else {
                        c7639sQ.o0();
                    }
                    Ve3.g(c7639sQ, mp, interfaceC2611Zc1E);
                    Ve3.g(c7639sQ, mp2, ab1N2);
                    if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i4))) {
                        AbstractC6494o8.n(i4, c7639sQ, i4, mp3);
                    }
                    Ve3.g(c7639sQ, mp4, interfaceC3170bi1C2);
                    C6613ob c6613ob = c3970ei.c;
                    c7639sQ.b0(-1335233460);
                    if (c6613ob != null) {
                        AbstractC5030if3.b(c6613ob, null, d.c, null, c7639sQ, 440, 248);
                    }
                    c7639sQ.r(false);
                    c7639sQ.r(true);
                    AbstractC4857i13.a(c7639sQ, d.p(c2527Yh1, 10));
                    ZA2 za2B0 = C6536oI.b0(16.0f, 24.0f, C1794Rg0.S, 0.0f);
                    c4506gi.a();
                    long j = C4506gi.c().p;
                    if (1.0f <= 0.0d) {
                        throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                    }
                    DA2.b(c3970ei.b, new LayoutWeightElement(AbstractC9316yf3.e(1.0f, Float.MAX_VALUE), true), j, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B0, c7639sQ, 0, 0, 65528);
                    boolean zContains = ((Set) interfaceC6123mk1.getValue()).contains(c3970ei.a);
                    C1562Pa0 c1562Pa0 = new C1562Pa0(0, c3970ei, interfaceC6123mk1);
                    c4506gi.a();
                    AbstractC7591sE.a(zContains, c1562Pa0, null, false, AbstractC2899ah3.b(C4506gi.c().k, c7639sQ), null, c7639sQ, 0);
                    c7639sQ.r(true);
                    c7639sQ.r(false);
                }
                return UG2.a;
            default:
                C6005mJ0 c6005mJ0 = (C6005mJ0) obj;
                int iIntValue3 = ((Number) obj2).intValue();
                C7639sQ c7639sQ2 = (C7639sQ) obj3;
                int iIntValue4 = ((Number) obj4).intValue();
                if ((iIntValue4 & 6) == 0) {
                    i2 = (c7639sQ2.g(c6005mJ0) ? 4 : 2) | iIntValue4;
                } else {
                    i2 = iIntValue4;
                }
                if ((iIntValue4 & 48) == 0) {
                    i2 |= c7639sQ2.e(iIntValue3) ? 32 : 16;
                }
                if ((i2 & 147) == 146 && c7639sQ2.F()) {
                    c7639sQ2.V();
                } else {
                    AbstractC6978px0 abstractC6978px0 = (AbstractC6978px0) this.Q.get(iIntValue3);
                    c7639sQ2.b0(-229241613);
                    c7639sQ2.b0(-1254320322);
                    boolean zG = c7639sQ2.g(abstractC6978px0);
                    Object objQ = c7639sQ2.Q();
                    if (zG || objQ == C6300nQ.a) {
                        objQ = new C5806la1(4, abstractC6978px0, this.R);
                        c7639sQ2.l0(objQ);
                    }
                    c7639sQ2.r(false);
                    AbstractC2331Wk1.d(abstractC6978px0, (InterfaceC0035Ai0) objQ, c7639sQ2, 0);
                    c7639sQ2.r(false);
                }
                return UG2.a;
        }
    }
}
