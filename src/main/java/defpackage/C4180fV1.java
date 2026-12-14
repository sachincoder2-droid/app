package defpackage;

/* JADX INFO: renamed from: fV1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4180fV1 extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ C4448gV1 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C4180fV1(C4448gV1 c4448gV1, int i) {
        super(1);
        this.P = i;
        this.Q = c4448gV1;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        switch (this.P) {
            case 0:
                double dDoubleValue = ((Number) obj).doubleValue();
                C4448gV1 c4448gV1 = this.Q;
                return Double.valueOf(c4448gV1.n.d(AbstractC9316yf3.g(dDoubleValue, c4448gV1.e, c4448gV1.f)));
            default:
                double dDoubleValue2 = ((Number) obj).doubleValue();
                C4448gV1 c4448gV2 = this.Q;
                return Double.valueOf(AbstractC9316yf3.g(c4448gV2.k.d(dDoubleValue2), c4448gV2.e, c4448gV2.f));
        }
    }
}
