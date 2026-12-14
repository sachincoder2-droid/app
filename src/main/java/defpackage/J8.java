package defpackage;

import androidx.compose.foundation.layout.HorizontalAlignElement;
import androidx.compose.foundation.layout.a;

/* JADX INFO: loaded from: classes.dex */
public final class J8 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ InterfaceC0555Fi0 Q;
    public final /* synthetic */ InterfaceC0555Fi0 R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ J8(InterfaceC0555Fi0 interfaceC0555Fi0, InterfaceC0555Fi0 interfaceC0555Fi1, int i) {
        super(2);
        this.P = i;
        this.Q = interfaceC0555Fi0;
        this.R = interfaceC0555Fi1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        int i = 1;
        UG2 ug2 = UG2.a;
        InterfaceC0555Fi0 interfaceC0555Fi0 = this.Q;
        InterfaceC0555Fi0 interfaceC0555Fi1 = this.R;
        switch (this.P) {
            case 0:
                C7639sQ c7639sQ = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c7639sQ.F()) {
                    c7639sQ.V();
                } else {
                    InterfaceC3170bi1 interfaceC3170bi1K = a.l(C2527Yh1.b, U8.g).k(new HorizontalAlignElement(interfaceC0555Fi0 == null ? C8289uq0.a0 : C8289uq0.b0));
                    InterfaceC2611Zc1 interfaceC2611Zc1E = AbstractC1837Rr.e(C8289uq0.O, false);
                    int i2 = c7639sQ.P;
                    AB1 ab1N = c7639sQ.n();
                    InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1K);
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
                    Ve3.g(c7639sQ, C4962iQ.f, interfaceC2611Zc1E);
                    Ve3.g(c7639sQ, C4962iQ.e, ab1N);
                    MP mp = C4962iQ.g;
                    if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i2))) {
                        AbstractC6494o8.n(i2, c7639sQ, i2, mp);
                    }
                    Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
                    interfaceC0555Fi1.j(c7639sQ, 0);
                    c7639sQ.r(true);
                }
                return ug2;
            case 1:
                C7639sQ c7639sQ2 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c7639sQ2.F()) {
                    c7639sQ2.V();
                } else {
                    c7639sQ2.b0(1497073862);
                    if (interfaceC0555Fi0 != null) {
                        interfaceC0555Fi0.j(c7639sQ2, 0);
                    }
                    c7639sQ2.r(false);
                    interfaceC0555Fi1.j(c7639sQ2, 0);
                }
                return ug2;
            default:
                C7639sQ c7639sQ3 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c7639sQ3.F()) {
                    c7639sQ3.V();
                } else {
                    float f = U8.a;
                    U8.b(ZF2.m(1887135077, c7639sQ3, new J8(interfaceC0555Fi0, (JN) interfaceC0555Fi1, i)), c7639sQ3, 438);
                }
                return ug2;
        }
    }
}
