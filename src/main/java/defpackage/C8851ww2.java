package defpackage;

import androidx.compose.foundation.layout.a;
import com.getmaya.android.R;

/* JADX INFO: renamed from: ww2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8851ww2 extends HH0 implements InterfaceC0659Gi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ QO0 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C8851ww2(QO0 qo0, int i) {
        super(3);
        this.P = i;
        this.Q = qo0;
    }

    @Override // defpackage.InterfaceC0659Gi0
    public final Object i(Object obj, Object obj2, Object obj3) {
        switch (this.P) {
            case 0:
                C7639sQ c7639sQ = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ.F()) {
                    c7639sQ.V();
                } else {
                    AbstractC8051tx2.f(0, c7639sQ, AbstractC5952m63.j(R.string.toolsui_term_dropped, new Object[]{String.valueOf(this.Q.l)}, c7639sQ));
                }
                return UG2.a;
            default:
                C7639sQ c7639sQ2 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ2.F()) {
                    c7639sQ2.V();
                } else {
                    InterfaceC3170bi1 interfaceC3170bi1Q = a.q(C2527Yh1.b, 0.0f, 4, 0.0f, 10, 5);
                    MM mmA = KM.a(AbstractC8255ui.c, C8289uq0.a0, c7639sQ2, 0);
                    int i = c7639sQ2.P;
                    AB1 ab1N = c7639sQ2.n();
                    InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ2, interfaceC3170bi1Q);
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
                    Ve3.g(c7639sQ2, C4962iQ.f, mmA);
                    Ve3.g(c7639sQ2, C4962iQ.e, ab1N);
                    MP mp = C4962iQ.g;
                    if (c7639sQ2.O || !AbstractC2894ag3.b(c7639sQ2.Q(), Integer.valueOf(i))) {
                        AbstractC6494o8.n(i, c7639sQ2, i, mp);
                    }
                    Ve3.g(c7639sQ2, C4962iQ.d, interfaceC3170bi1C);
                    QO0 qo0 = this.Q;
                    AbstractC8051tx2.b(qo0.f, qo0.g, qo0.h, c7639sQ2, 0);
                    c7639sQ2.r(true);
                }
                return UG2.a;
        }
    }
}
