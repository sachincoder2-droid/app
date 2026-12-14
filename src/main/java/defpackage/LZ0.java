package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class LZ0 extends HH0 implements InterfaceC0763Hi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ C3454cm1 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ LZ0(C3454cm1 c3454cm1, int i) {
        super(4);
        this.P = i;
        this.Q = c3454cm1;
    }

    @Override // defpackage.InterfaceC0763Hi0
    public final Object q(Object obj, Object obj2, Object obj3, Object obj4) {
        switch (this.P) {
            case 0:
                ((Number) obj4).intValue();
                AbstractC6101mf3.a(new KZ0(this.Q, 0), (C7639sQ) obj3, 0);
                break;
            case 1:
                ((Number) obj4).intValue();
                M90.c(new KZ0(this.Q, 4), (C7639sQ) obj3, 0);
                break;
            default:
                ((Number) obj4).intValue();
                S32.e(new KZ0(this.Q, 5), (C7639sQ) obj3, 0);
                break;
        }
        return UG2.a;
    }
}
