package defpackage;

import androidx.compose.foundation.layout.FillElement;
import androidx.compose.foundation.layout.c;
import androidx.compose.foundation.layout.d;

/* JADX INFO: loaded from: classes.dex */
public final class VH extends HH0 implements InterfaceC0659Gi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ float Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ VH(float f, int i) {
        super(3);
        this.P = i;
        this.Q = f;
    }

    @Override // defpackage.InterfaceC0659Gi0
    public final Object i(Object obj, Object obj2, Object obj3) {
        float fZ0;
        switch (this.P) {
            case 0:
                c cVar = (c) obj;
                C7639sQ c7639sQ = (C7639sQ) obj2;
                int iIntValue = ((Number) obj3).intValue();
                if ((iIntValue & 14) == 0) {
                    iIntValue |= c7639sQ.g(cVar) ? 4 : 2;
                }
                if ((iIntValue & 91) == 18 && c7639sQ.F()) {
                    c7639sQ.V();
                } else {
                    float fH = AbstractC9316yf3.h(this.Q, 0.0f, 1.0f);
                    if (fH > 0.0f) {
                        C2527Yh1 c2527Yh1 = C2527Yh1.b;
                        long j = cVar.b;
                        if (C5772lS.e(j)) {
                            fZ0 = cVar.a.z0(C5772lS.i(j));
                        } else {
                            fZ0 = Float.POSITIVE_INFINITY;
                        }
                        AbstractC1837Rr.a(AbstractC6647oh3.f(d.p(c2527Yh1, fZ0 * fH).k(d.b), KH.a0, 999), c7639sQ, 0);
                    }
                }
                break;
            default:
                C7639sQ c7639sQ2 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ2.F()) {
                    c7639sQ2.V();
                } else {
                    FillElement fillElement = d.c;
                    c7639sQ2.b0(199752707);
                    float f = this.Q;
                    boolean zD = c7639sQ2.d(f);
                    Object objQ = c7639sQ2.Q();
                    if (zD || objQ == C6300nQ.a) {
                        objQ = new C0988Jm1(f);
                        c7639sQ2.l0(objQ);
                    }
                    c7639sQ2.r(false);
                    AbstractC6106mg3.a(fillElement, (InterfaceC0139Bi0) objQ, c7639sQ2, 6);
                }
                break;
        }
        return UG2.a;
    }
}
