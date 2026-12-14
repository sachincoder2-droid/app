package defpackage;

import androidx.compose.foundation.layout.d;

/* JADX INFO: renamed from: Xs, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2465Xs extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ C6986pz0 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C2465Xs(C6986pz0 c6986pz0, int i) {
        super(2);
        this.P = i;
        this.Q = c6986pz0;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        UG2 ug2 = UG2.a;
        switch (this.P) {
            case 0:
                C7639sQ c7639sQ = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ.F()) {
                    c7639sQ.V();
                } else {
                    C4506gi.a.a();
                    AbstractC3760dw0.a(this.Q, null, null, C4506gi.c().q, c7639sQ, 48, 4);
                }
                break;
            default:
                C7639sQ c7639sQ2 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ2.F()) {
                    c7639sQ2.V();
                } else {
                    AbstractC3760dw0.a(this.Q, null, d.l(C2527Yh1.b, 20), 0L, c7639sQ2, 432, 8);
                }
                break;
        }
        return ug2;
    }
}
