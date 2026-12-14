package defpackage;

import androidx.compose.foundation.a;
import androidx.compose.foundation.layout.d;
import java.util.List;

/* JADX INFO: renamed from: Wr0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2358Wr0 extends HH0 implements InterfaceC0763Hi0 {
    public final /* synthetic */ List P;
    public final /* synthetic */ float Q;
    public final /* synthetic */ InterfaceC0139Bi0 R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2358Wr0(List list, float f, InterfaceC0139Bi0 interfaceC0139Bi0) {
        super(4);
        this.P = list;
        this.Q = f;
        this.R = interfaceC0139Bi0;
    }

    @Override // defpackage.InterfaceC0763Hi0
    public final Object q(Object obj, Object obj2, Object obj3, Object obj4) {
        int i;
        InterfaceC3170bi1 interfaceC3170bi1B;
        long jA;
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
            C4148fN1 c4148fN1 = (C4148fN1) this.P.get(iIntValue);
            c7639sQ.b0(-609727796);
            C2527Yh1 c2527Yh1 = C2527Yh1.b;
            InterfaceC3170bi1 interfaceC3170bi1F = d.f(d.p(c2527Yh1, this.Q), 44);
            if (AbstractC6647oh3.g()) {
                interfaceC3170bi1B = AbstractC6647oh3.f(c2527Yh1, KH.R, 18);
            } else {
                float f = 18;
                C4506gi c4506gi = C4506gi.a;
                c4506gi.a();
                InterfaceC3170bi1 interfaceC3170bi1A = AbstractC7183qh3.a(c2527Yh1, RW1.b(C4506gi.b().P * f));
                c4506gi.a();
                InterfaceC3170bi1 interfaceC3170bi1B2 = a.b(interfaceC3170bi1A, C8427vM.b(0.42f, C4506gi.c().i), AbstractC5416k63.a);
                c4506gi.a();
                long jB = C8427vM.b(0.55f, C4506gi.c().j);
                c4506gi.a();
                interfaceC3170bi1B = C4401gJ2.b(1, jB, interfaceC3170bi1B2, RW1.b(C4506gi.b().P * f));
            }
            InterfaceC3170bi1 interfaceC3170bi1K = interfaceC3170bi1F.k(interfaceC3170bi1B);
            c7639sQ.b0(1781477470);
            InterfaceC0139Bi0 interfaceC0139Bi0 = this.R;
            boolean zG = c7639sQ.g(interfaceC0139Bi0) | c7639sQ.g(c4148fN1);
            Object objQ = c7639sQ.Q();
            if (zG || objQ == C6300nQ.a) {
                objQ = new C1458Oa0(8, interfaceC0139Bi0, c4148fN1);
                c7639sQ.l0(objQ);
            }
            c7639sQ.r(false);
            InterfaceC3170bi1 interfaceC3170bi1E = a.e(interfaceC3170bi1K, false, null, null, (InterfaceC0035Ai0) objQ, 7);
            C3118bX1 c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.e, C8289uq0.Y, c7639sQ, 54);
            int i2 = c7639sQ.P;
            AB1 ab1N = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1E);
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
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i2))) {
                AbstractC6494o8.n(i2, c7639sQ, i2, mp);
            }
            Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
            C6986pz0 c6986pz0 = c4148fN1.a;
            if (AbstractC6647oh3.g()) {
                jA = AbstractC8407vH.a();
            } else {
                C4506gi.a.a();
                jA = C4506gi.c().q;
            }
            AbstractC3760dw0.a(c6986pz0, null, d.l(c2527Yh1, 17), jA, c7639sQ, 432, 0);
            AbstractC4857i13.a(c7639sQ, d.p(c2527Yh1, AbstractC7156qc1.b));
            String strI = AbstractC5952m63.i(c4148fN1.b, c7639sQ);
            ZA2 za2B0 = C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f);
            C4506gi.a.a();
            DA2.b(strI, null, C4506gi.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, za2B0, c7639sQ, 0, 3072, 57338);
            c7639sQ.r(true);
            c7639sQ.r(false);
        }
        return UG2.a;
    }
}
