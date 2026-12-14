package defpackage;

import androidx.compose.foundation.layout.d;

/* JADX INFO: renamed from: lV1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5786lV1 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ C6986pz0 Q;
    public final /* synthetic */ String R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C5786lV1(int i, C6986pz0 c6986pz0, String str) {
        super(2);
        this.P = i;
        this.Q = c6986pz0;
        this.R = str;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        UG2 ug2 = UG2.a;
        C2527Yh1 c2527Yh1 = C2527Yh1.b;
        switch (this.P) {
            case 0:
                C7639sQ c7639sQ = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ.F()) {
                    c7639sQ.V();
                } else {
                    AbstractC3760dw0.a(this.Q, this.R, d.l(c2527Yh1, 40), 0L, c7639sQ, 384, 8);
                }
                break;
            default:
                C7639sQ c7639sQ2 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ2.F()) {
                    c7639sQ2.V();
                } else {
                    AbstractC3760dw0.a(this.Q, this.R, d.l(c2527Yh1, 28), 0L, c7639sQ2, 384, 8);
                }
                break;
        }
        return ug2;
    }
}
