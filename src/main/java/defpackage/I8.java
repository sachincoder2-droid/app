package defpackage;

import androidx.compose.foundation.layout.HorizontalAlignElement;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.a;
import androidx.compose.foundation.layout.d;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class I8 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ InterfaceC0555Fi0 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ I8(InterfaceC0555Fi0 interfaceC0555Fi0, int i) {
        super(2);
        this.P = i;
        this.Q = interfaceC0555Fi0;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        LX1 lx1;
        switch (this.P) {
            case 0:
                C7639sQ c7639sQ = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c7639sQ.F()) {
                    c7639sQ.V();
                } else {
                    InterfaceC3170bi1 interfaceC3170bi1K = a.l(C2527Yh1.b, U8.f).k(new HorizontalAlignElement(C8289uq0.b0));
                    InterfaceC2611Zc1 interfaceC2611Zc1E = AbstractC1837Rr.e(C8289uq0.O, false);
                    int i = c7639sQ.P;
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
                    if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i))) {
                        AbstractC6494o8.n(i, c7639sQ, i, mp);
                    }
                    Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
                    this.Q.j(c7639sQ, 0);
                    c7639sQ.r(true);
                }
                return UG2.a;
            case 1:
                C7639sQ c7639sQ2 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c7639sQ2.F()) {
                    c7639sQ2.V();
                } else {
                    if (1.0f <= 0.0d) {
                        throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                    }
                    InterfaceC3170bi1 interfaceC3170bi1K2 = a.l(new LayoutWeightElement(AbstractC9316yf3.e(1.0f, Float.MAX_VALUE), false), U8.h).k(new HorizontalAlignElement(C8289uq0.a0));
                    InterfaceC2611Zc1 interfaceC2611Zc1E2 = AbstractC1837Rr.e(C8289uq0.O, false);
                    int i2 = c7639sQ2.P;
                    AB1 ab1N2 = c7639sQ2.n();
                    InterfaceC3170bi1 interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ2, interfaceC3170bi1K2);
                    InterfaceC5228jQ.g.getClass();
                    C4643hD0 c4643hD1 = C4962iQ.b;
                    if (!(c7639sQ2.a instanceof InterfaceC5041ii)) {
                        AbstractC2904ai3.m();
                        throw null;
                    }
                    c7639sQ2.f0();
                    if (c7639sQ2.O) {
                        c7639sQ2.m(c4643hD1);
                    } else {
                        c7639sQ2.o0();
                    }
                    Ve3.g(c7639sQ2, C4962iQ.f, interfaceC2611Zc1E2);
                    Ve3.g(c7639sQ2, C4962iQ.e, ab1N2);
                    MP mp2 = C4962iQ.g;
                    if (c7639sQ2.O || !AbstractC2894ag3.b(c7639sQ2.Q(), Integer.valueOf(i2))) {
                        AbstractC6494o8.n(i2, c7639sQ2, i2, mp2);
                    }
                    Ve3.g(c7639sQ2, C4962iQ.d, interfaceC3170bi1C2);
                    this.Q.j(c7639sQ2, 0);
                    c7639sQ2.r(true);
                }
                return UG2.a;
            case 2:
                C7639sQ c7639sQ3 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ3.F()) {
                    c7639sQ3.V();
                } else {
                    this.Q.j(c7639sQ3, 0);
                }
                return UG2.a;
            case 3:
                C7639sQ c7639sQ4 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ4.F()) {
                    c7639sQ4.V();
                } else {
                    DA2.a(ZA2.b(C8289uq0.G(13.0f, C1794Rg0.W, 0.0f), AbstractC8407vH.e(), 0L, null, null, null, null, 0L, null, 0, 0L, null, null, 16777214), ZF2.m(-2016505525, c7639sQ4, new I8(this.Q, 2)), c7639sQ4, 48);
                }
                return UG2.a;
            case 4:
                C7639sQ c7639sQ5 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ5.F()) {
                    c7639sQ5.V();
                } else {
                    this.Q.j(c7639sQ5, 0);
                }
                return UG2.a;
            case 5:
                C7639sQ c7639sQ6 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ6.F()) {
                    c7639sQ6.V();
                } else {
                    this.Q.j(c7639sQ6, 0);
                }
                return UG2.a;
            case 6:
                C7639sQ c7639sQ7 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ7.F()) {
                    c7639sQ7.V();
                } else {
                    this.Q.j(c7639sQ7, 0);
                }
                return UG2.a;
            case 7:
                C7639sQ c7639sQ8 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ8.F()) {
                    c7639sQ8.V();
                } else {
                    this.Q.j(c7639sQ8, 0);
                }
                return UG2.a;
            case 8:
                C7639sQ c7639sQ9 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ9.F()) {
                    c7639sQ9.V();
                } else {
                    this.Q.j(c7639sQ9, 0);
                }
                return UG2.a;
            case 9:
                GX1 gx1 = (GX1) obj;
                List list = (List) this.Q.j(gx1, obj2);
                int size = list.size();
                for (int i3 = 0; i3 < size; i3++) {
                    Object obj3 = list.get(i3);
                    if (obj3 != null && (lx1 = gx1.P) != null && !lx1.b(obj3)) {
                        throw new IllegalArgumentException("item can't be saved".toString());
                    }
                }
                if (!list.isEmpty()) {
                    return new ArrayList(list);
                }
                return null;
            case 10:
                C7639sQ c7639sQ10 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c7639sQ10.F()) {
                    c7639sQ10.V();
                } else {
                    InterfaceC3170bi1 interfaceC3170bi1B = d.b(C2527Yh1.b, AbstractC6561oO0.d, 0.0f, 2);
                    InterfaceC2611Zc1 interfaceC2611Zc1E3 = AbstractC1837Rr.e(C8289uq0.O, false);
                    int i4 = c7639sQ10.P;
                    AB1 ab1N3 = c7639sQ10.n();
                    InterfaceC3170bi1 interfaceC3170bi1C3 = AbstractC3172bi3.c(c7639sQ10, interfaceC3170bi1B);
                    InterfaceC5228jQ.g.getClass();
                    C4643hD0 c4643hD2 = C4962iQ.b;
                    if (!(c7639sQ10.a instanceof InterfaceC5041ii)) {
                        AbstractC2904ai3.m();
                        throw null;
                    }
                    c7639sQ10.f0();
                    if (c7639sQ10.O) {
                        c7639sQ10.m(c4643hD2);
                    } else {
                        c7639sQ10.o0();
                    }
                    Ve3.g(c7639sQ10, C4962iQ.f, interfaceC2611Zc1E3);
                    Ve3.g(c7639sQ10, C4962iQ.e, ab1N3);
                    MP mp3 = C4962iQ.g;
                    if (c7639sQ10.O || !AbstractC2894ag3.b(c7639sQ10.Q(), Integer.valueOf(i4))) {
                        AbstractC6494o8.n(i4, c7639sQ10, i4, mp3);
                    }
                    Ve3.g(c7639sQ10, C4962iQ.d, interfaceC3170bi1C3);
                    this.Q.j(c7639sQ10, 0);
                    c7639sQ10.r(true);
                }
                return UG2.a;
            case 11:
                C7639sQ c7639sQ11 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c7639sQ11.F()) {
                    c7639sQ11.V();
                } else {
                    InterfaceC3170bi1 interfaceC3170bi1B2 = d.b(C2527Yh1.b, AbstractC6561oO0.e, 0.0f, 2);
                    InterfaceC2611Zc1 interfaceC2611Zc1E4 = AbstractC1837Rr.e(C8289uq0.O, false);
                    int i5 = c7639sQ11.P;
                    AB1 ab1N4 = c7639sQ11.n();
                    InterfaceC3170bi1 interfaceC3170bi1C4 = AbstractC3172bi3.c(c7639sQ11, interfaceC3170bi1B2);
                    InterfaceC5228jQ.g.getClass();
                    C4643hD0 c4643hD3 = C4962iQ.b;
                    if (!(c7639sQ11.a instanceof InterfaceC5041ii)) {
                        AbstractC2904ai3.m();
                        throw null;
                    }
                    c7639sQ11.f0();
                    if (c7639sQ11.O) {
                        c7639sQ11.m(c4643hD3);
                    } else {
                        c7639sQ11.o0();
                    }
                    Ve3.g(c7639sQ11, C4962iQ.f, interfaceC2611Zc1E4);
                    Ve3.g(c7639sQ11, C4962iQ.e, ab1N4);
                    MP mp4 = C4962iQ.g;
                    if (c7639sQ11.O || !AbstractC2894ag3.b(c7639sQ11.Q(), Integer.valueOf(i5))) {
                        AbstractC6494o8.n(i5, c7639sQ11, i5, mp4);
                    }
                    Ve3.g(c7639sQ11, C4962iQ.d, interfaceC3170bi1C4);
                    this.Q.j(c7639sQ11, 0);
                    c7639sQ11.r(true);
                }
                return UG2.a;
            case 12:
                C7639sQ c7639sQ12 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c7639sQ12.F()) {
                    c7639sQ12.V();
                } else {
                    this.Q.j(c7639sQ12, 0);
                }
                return UG2.a;
            default:
                C7639sQ c7639sQ13 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c7639sQ13.F()) {
                    c7639sQ13.V();
                } else {
                    DA2.a(ZA2.b(AbstractC7602sG2.a(AbstractC2802aL1.c, c7639sQ13), 0L, 0L, null, null, null, null, 0L, null, 3, 0L, null, null, 16744447), this.Q, c7639sQ13, 0);
                }
                return UG2.a;
        }
    }
}
