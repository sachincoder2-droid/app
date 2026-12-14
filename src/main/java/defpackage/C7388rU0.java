package defpackage;

import androidx.compose.foundation.layout.FillElement;
import androidx.compose.foundation.layout.b;
import androidx.compose.foundation.layout.d;
import com.getmaya.android.MainActivity;

/* JADX INFO: renamed from: rU0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7388rU0 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ S72 Q;
    public final /* synthetic */ MainActivity R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C7388rU0(S72 s72, MainActivity mainActivity, int i) {
        super(2);
        this.P = i;
        this.Q = s72;
        this.R = mainActivity;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        switch (this.P) {
            case 0:
                C7639sQ c7639sQ = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ.F()) {
                    c7639sQ.V();
                } else {
                    C2527Yh1 c2527Yh1 = C2527Yh1.b;
                    FillElement fillElement = d.c;
                    InterfaceC2611Zc1 interfaceC2611Zc1E = AbstractC1837Rr.e(C8289uq0.O, false);
                    int i = c7639sQ.P;
                    AB1 ab1N = c7639sQ.n();
                    InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, fillElement);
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
                    b bVar = b.a;
                    MainActivity mainActivity = this.R;
                    WM0 wm0 = mainActivity.i0;
                    AbstractC8331v01.a(this.Q, wm0 != null ? wm0 : null, new C7121qU0(mainActivity, 0), c7639sQ, 72);
                    Mg3.a(bVar.b(c2527Yh1, C8289uq0.P), c7639sQ, 0);
                    c7639sQ.r(true);
                }
                return UG2.a;
            default:
                C7639sQ c7639sQ2 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ2.F()) {
                    c7639sQ2.V();
                } else {
                    Ca3.c(ZF2.m(1708030493, c7639sQ2, new C7388rU0(this.Q, this.R, 0)), c7639sQ2, 6);
                }
                return UG2.a;
        }
    }
}
