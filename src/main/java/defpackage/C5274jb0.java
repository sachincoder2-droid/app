package defpackage;

/* JADX INFO: renamed from: jb0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5274jb0 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ long Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C5274jb0(int i, long j) {
        super(2);
        this.P = i;
        this.Q = j;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        switch (this.P) {
            case 0:
                long jLongValue = ((Number) obj).longValue();
                ((Number) obj2).longValue();
                C2544Yl2 c2544Yl2 = AbstractC6078mb0.e;
                C3936eb0 c3936eb0 = new C3936eb0(this.Q + jLongValue, AbstractC6078mb0.d);
                c2544Yl2.getClass();
                c2544Yl2.j(null, c3936eb0);
                break;
            default:
                long jLongValue2 = ((Number) obj).longValue();
                ((Number) obj2).longValue();
                C2544Yl2 c2544Yl3 = C2363Ws1.e;
                C1116Ks1 c1116Ks1 = new C1116Ks1(this.Q + jLongValue2, C2363Ws1.b.f);
                c2544Yl3.getClass();
                c2544Yl3.j(null, c1116Ks1);
                break;
        }
        return UG2.a;
    }
}
