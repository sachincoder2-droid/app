package defpackage;

/* JADX INFO: renamed from: iJ0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4935iJ0 extends HH0 implements InterfaceC0763Hi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ InterfaceC0659Gi0 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C4935iJ0(InterfaceC0659Gi0 interfaceC0659Gi0, int i) {
        super(4);
        this.P = i;
        this.Q = interfaceC0659Gi0;
    }

    @Override // defpackage.InterfaceC0763Hi0
    public final Object q(Object obj, Object obj2, Object obj3, Object obj4) {
        switch (this.P) {
            case 0:
                C6005mJ0 c6005mJ0 = (C6005mJ0) obj;
                ((Number) obj2).intValue();
                C7639sQ c7639sQ = (C7639sQ) obj3;
                int iIntValue = ((Number) obj4).intValue();
                if ((iIntValue & 6) == 0) {
                    iIntValue |= c7639sQ.g(c6005mJ0) ? 4 : 2;
                }
                if ((iIntValue & 131) == 130 && c7639sQ.F()) {
                    c7639sQ.V();
                } else {
                    this.Q.i(c6005mJ0, c7639sQ, Integer.valueOf(iIntValue & 14));
                }
                break;
            default:
                GJ0 gj0 = (GJ0) obj;
                ((Number) obj2).intValue();
                C7639sQ c7639sQ2 = (C7639sQ) obj3;
                int iIntValue2 = ((Number) obj4).intValue();
                if ((iIntValue2 & 6) == 0) {
                    iIntValue2 |= c7639sQ2.g(gj0) ? 4 : 2;
                }
                if ((iIntValue2 & 131) == 130 && c7639sQ2.F()) {
                    c7639sQ2.V();
                } else {
                    this.Q.i(gj0, c7639sQ2, Integer.valueOf(iIntValue2 & 14));
                }
                break;
        }
        return UG2.a;
    }
}
