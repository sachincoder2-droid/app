package defpackage;

import java.util.List;

/* JADX INFO: renamed from: Gu2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0709Gu2 extends HH0 implements InterfaceC0659Gi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ List Q;
    public final /* synthetic */ List R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0709Gu2(List list, List list2, int i) {
        super(3);
        this.P = i;
        this.Q = list;
        this.R = list2;
    }

    @Override // defpackage.InterfaceC0659Gi0
    public final Object i(Object obj, Object obj2, Object obj3) {
        switch (this.P) {
            case 0:
                C7639sQ c7639sQ = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ.F()) {
                    c7639sQ.V();
                } else {
                    AbstractC9647zu2.f(this.Q, this.R, c7639sQ, 72);
                }
                break;
            default:
                C7639sQ c7639sQ2 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ2.F()) {
                    c7639sQ2.V();
                } else {
                    AbstractC9647zu2.f(this.Q, this.R, c7639sQ2, 72);
                }
                break;
        }
        return UG2.a;
    }
}
