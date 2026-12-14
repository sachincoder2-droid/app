package defpackage;

import androidx.compose.foundation.layout.FillElement;
import androidx.compose.foundation.layout.d;
import com.getmaya.android.ui.browser.BrowserActivity;

/* JADX INFO: renamed from: ht, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4819ht extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ BrowserActivity Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C4819ht(BrowserActivity browserActivity, int i) {
        super(2);
        this.P = i;
        this.Q = browserActivity;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        switch (this.P) {
            case 0:
                C7639sQ c7639sQ = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ.F()) {
                    c7639sQ.V();
                } else {
                    C1381Nh c1381Nh = C1381Nh.O;
                    InterfaceC6123mk1 interfaceC6123mk1B = T03.b(C1381Nh.U, c7639sQ);
                    boolean z = ((Number) interfaceC6123mk1B.getValue()).intValue() >= 0 && c1381Nh.j();
                    Integer numValueOf = Integer.valueOf(((Number) interfaceC6123mk1B.getValue()).intValue());
                    BrowserActivity browserActivity = this.Q;
                    A03.e(c7639sQ, new C4551gt(browserActivity, null), numValueOf);
                    InterfaceC3170bi1 interfaceC3170bi1A = C2527Yh1.b;
                    FillElement fillElement = d.c;
                    C1413Np c1413Np = C8289uq0.O;
                    InterfaceC2611Zc1 interfaceC2611Zc1E = AbstractC1837Rr.e(c1413Np, false);
                    int i = c7639sQ.P;
                    AB1 ab1N = c7639sQ.n();
                    InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, fillElement);
                    InterfaceC5228jQ.g.getClass();
                    C4643hD0 c4643hD0 = C4962iQ.b;
                    boolean z2 = c7639sQ.a instanceof InterfaceC5041ii;
                    if (!z2) {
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
                    if (z) {
                        interfaceC3170bi1A = AbstractC5673l42.a(interfaceC3170bi1A, C9616zn.Y);
                    }
                    InterfaceC3170bi1 interfaceC3170bi1K = fillElement.k(interfaceC3170bi1A);
                    InterfaceC2611Zc1 interfaceC2611Zc1E2 = AbstractC1837Rr.e(c1413Np, false);
                    int i2 = c7639sQ.P;
                    AB1 ab1N2 = c7639sQ.n();
                    InterfaceC3170bi1 interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1K);
                    if (!z2) {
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
                    BrowserActivity.o(browserActivity, c7639sQ, 8);
                    c7639sQ.r(true);
                    c7639sQ.b0(599606411);
                    if (z) {
                        AbstractC7693sc3.a(false, new C2945at(browserActivity, 1), c7639sQ, 0, 1);
                        AbstractC3137bb3.a(C9616zn.Z, null, null, null, false, c7639sQ, 6, 30);
                    }
                    c7639sQ.r(false);
                    c7639sQ.r(true);
                }
                return UG2.a;
            case 1:
                C7639sQ c7639sQ2 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ2.F()) {
                    c7639sQ2.V();
                } else {
                    AbstractC7959tc1.a(ZF2.m(-389240251, c7639sQ2, new C4819ht(this.Q, 0)), c7639sQ2, 6);
                }
                return UG2.a;
            default:
                C7639sQ c7639sQ3 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ3.F()) {
                    c7639sQ3.V();
                } else {
                    Ca3.c(ZF2.m(-302950301, c7639sQ3, new C4819ht(this.Q, 1)), c7639sQ3, 6);
                }
                return UG2.a;
        }
    }
}
