package defpackage;

/* JADX INFO: renamed from: k92, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5430k92 extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ InterfaceC6289nN0 Q;
    public final /* synthetic */ InterfaceC2232Vl2 R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C5430k92(InterfaceC6289nN0 interfaceC6289nN0, InterfaceC6123mk1 interfaceC6123mk1, int i) {
        super(1);
        this.P = i;
        this.Q = interfaceC6289nN0;
        this.R = interfaceC6123mk1;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        switch (this.P) {
            case 0:
                C9138y1 c9138y1 = new C9138y1((InterfaceC6123mk1) this.R, 5);
                InterfaceC6289nN0 interfaceC6289nN0 = this.Q;
                interfaceC6289nN0.f().a(c9138y1);
                return new C4317g1(interfaceC6289nN0, c9138y1, 11);
            default:
                C1625Pq c1625Pq = new C1625Pq(6, new C4696hQ1(), (InterfaceC6123mk1) this.R);
                InterfaceC6289nN0 interfaceC6289nN1 = this.Q;
                interfaceC6289nN1.f().a(c1625Pq);
                return new C4317g1(interfaceC6289nN1, c1625Pq, 12);
        }
    }
}
