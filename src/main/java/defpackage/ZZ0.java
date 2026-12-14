package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class ZZ0 extends HH0 implements InterfaceC0763Hi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ long Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ZZ0(int i, long j) {
        super(4);
        this.P = i;
        this.Q = j;
    }

    @Override // defpackage.InterfaceC0763Hi0
    public final Object q(Object obj, Object obj2, Object obj3, Object obj4) throws Throwable {
        switch (this.P) {
            case 0:
                ((Number) obj4).intValue();
                Tg3.b(this.Q, (C7639sQ) obj3, 0);
                break;
            case 1:
                ((Number) obj4).intValue();
                AbstractC5307jh3.l(this.Q, (C7639sQ) obj3, 0);
                break;
            default:
                ((Number) obj4).intValue();
                AbstractC9137y03.a(this.Q, (C7639sQ) obj3, 0);
                break;
        }
        return UG2.a;
    }
}
