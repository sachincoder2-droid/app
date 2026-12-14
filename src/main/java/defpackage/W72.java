package defpackage;

import androidx.compose.foundation.layout.d;

/* JADX INFO: loaded from: classes.dex */
public final class W72 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ H52 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ W72(H52 h52, int i) {
        super(2);
        this.P = i;
        this.Q = h52;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        UG2 ug2 = UG2.a;
        H52 h52 = this.Q;
        switch (this.P) {
            case 0:
                C7639sQ c7639sQ = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ.F()) {
                    c7639sQ.V();
                } else {
                    DA2.b(AbstractC5952m63.i(h52.c, c7639sQ), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, null, c7639sQ, 0, 3072, 122878);
                }
                break;
            default:
                C7639sQ c7639sQ2 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ2.F()) {
                    c7639sQ2.V();
                } else {
                    AbstractC3760dw0.a(AbstractC5693l82.h(h52.h), null, d.l(C2527Yh1.b, 16), 0L, c7639sQ2, 432, 8);
                }
                break;
        }
        return ug2;
    }
}
