package defpackage;

import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.a;
import androidx.compose.foundation.layout.d;

/* JADX INFO: renamed from: zH, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9479zH extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ InterfaceC0555Fi0 P;
    public final /* synthetic */ InterfaceC0555Fi0 Q;
    public final /* synthetic */ InterfaceC0555Fi0 R;
    public final /* synthetic */ InterfaceC0555Fi0 S;
    public final /* synthetic */ boolean T;
    public final /* synthetic */ InterfaceC0555Fi0 U;
    public final /* synthetic */ InterfaceC0555Fi0 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9479zH(InterfaceC0555Fi0 interfaceC0555Fi0, InterfaceC0555Fi0 interfaceC0555Fi1, InterfaceC0555Fi0 interfaceC0555Fi2, InterfaceC0555Fi0 interfaceC0555Fi3, boolean z, InterfaceC0555Fi0 interfaceC0555Fi4, InterfaceC0555Fi0 interfaceC0555Fi5) {
        super(2);
        this.P = interfaceC0555Fi0;
        this.Q = interfaceC0555Fi1;
        this.R = interfaceC0555Fi2;
        this.S = interfaceC0555Fi3;
        this.T = z;
        this.U = interfaceC0555Fi4;
        this.V = interfaceC0555Fi5;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        InterfaceC0555Fi0 interfaceC0555Fi0;
        C7639sQ c7639sQ = (C7639sQ) obj;
        if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            c7639sQ.b0(-2047027425);
            C2527Yh1 c2527Yh1 = C2527Yh1.b;
            InterfaceC0555Fi0 interfaceC0555Fi1 = this.P;
            if (interfaceC0555Fi1 != null) {
                interfaceC0555Fi1.j(c7639sQ, 0);
                AbstractC4857i13.a(c7639sQ, d.p(c2527Yh1, 8));
            }
            c7639sQ.r(false);
            c7639sQ.b0(-2047024559);
            InterfaceC0555Fi0 interfaceC0555Fi2 = this.Q;
            if (interfaceC0555Fi2 != null) {
                DA2.a(ZA2.b(C8289uq0.G(15.0f, C1794Rg0.V, 0.0f), AbstractC8407vH.e(), 0L, null, null, null, null, 0L, null, 0, 0L, null, null, 16777214), ZF2.m(-1036353066, c7639sQ, new I8(interfaceC0555Fi2, 4)), c7639sQ, 48);
            }
            c7639sQ.r(false);
            if (1.0f <= 0.0d) {
                throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
            }
            LayoutWeightElement layoutWeightElement = new LayoutWeightElement(AbstractC9316yf3.e(1.0f, Float.MAX_VALUE), true);
            InterfaceC0555Fi0 interfaceC0555Fi3 = this.R;
            InterfaceC3170bi1 interfaceC3170bi1Q = a.q(layoutWeightElement, (interfaceC0555Fi1 != null || interfaceC0555Fi3 == null) ? 0 : 8, 0.0f, 0.0f, 0.0f, 14);
            C1413Np c1413Np = C8289uq0.O;
            InterfaceC2611Zc1 interfaceC2611Zc1E = AbstractC1837Rr.e(c1413Np, false);
            int i = c7639sQ.P;
            AB1 ab1N = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1Q);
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
            Ve3.g(c7639sQ, mp, interfaceC2611Zc1E);
            MP mp2 = C4962iQ.e;
            Ve3.g(c7639sQ, mp2, ab1N);
            MP mp3 = C4962iQ.g;
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i))) {
                AbstractC6494o8.n(i, c7639sQ, i, mp3);
            }
            MP mp4 = C4962iQ.d;
            Ve3.g(c7639sQ, mp4, interfaceC3170bi1C);
            c7639sQ.b0(1281210528);
            if (this.T && (interfaceC0555Fi0 = this.U) != null) {
                InterfaceC3170bi1 interfaceC3170bi1F = d.f(d.d(c2527Yh1, 1.0f), 20);
                InterfaceC2611Zc1 interfaceC2611Zc1E2 = AbstractC1837Rr.e(c1413Np, false);
                int i2 = c7639sQ.P;
                AB1 ab1N2 = c7639sQ.n();
                InterfaceC3170bi1 interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1F);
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
                Ve3.g(c7639sQ, mp, interfaceC2611Zc1E2);
                Ve3.g(c7639sQ, mp2, ab1N2);
                if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i2))) {
                    AbstractC6494o8.n(i2, c7639sQ, i2, mp3);
                }
                Ve3.g(c7639sQ, mp4, interfaceC3170bi1C2);
                DA2.a(ZA2.b(C8289uq0.G(15.0f, C1794Rg0.V, 0.0f), C8427vM.b(0.75f, AbstractC8407vH.e()), 0L, null, null, null, null, 0L, null, 0, 0L, null, null, 16777214), ZF2.m(-231935391, c7639sQ, new I8(interfaceC0555Fi0, 5)), c7639sQ, 48);
                c7639sQ.r(true);
            }
            c7639sQ.r(false);
            this.V.j(c7639sQ, 0);
            c7639sQ.r(true);
            c7639sQ.b0(-2047000367);
            InterfaceC0555Fi0 interfaceC0555Fi4 = this.S;
            if (interfaceC0555Fi4 != null) {
                DA2.a(ZA2.b(C8289uq0.G(15.0f, C1794Rg0.V, 0.0f), AbstractC8407vH.e(), 0L, null, null, null, null, 0L, null, 0, 0L, null, null, 16777214), ZF2.m(461093045, c7639sQ, new I8(interfaceC0555Fi4, 6)), c7639sQ, 48);
            }
            c7639sQ.r(false);
            if (interfaceC0555Fi3 != null) {
                interfaceC0555Fi3.j(c7639sQ, 0);
            }
        }
        return UG2.a;
    }
}
