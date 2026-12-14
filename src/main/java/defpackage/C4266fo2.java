package defpackage;

/* JADX INFO: renamed from: fo2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4266fo2 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ C4534go2 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C4266fo2(C4534go2 c4534go2, int i) {
        super(2);
        this.P = i;
        this.Q = c4534go2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        switch (this.P) {
            case 0:
                this.Q.a().P = (AbstractC8175uQ) obj2;
                break;
            case 1:
                XI0 xi0A = this.Q.a();
                ((HI0) obj).a0(new UI0(xi0A, (InterfaceC0555Fi0) obj2, xi0A.d0));
                break;
            default:
                HI0 hi0 = (HI0) obj;
                XI0 xi0 = hi0.m0;
                C4534go2 c4534go2 = this.Q;
                if (xi0 == null) {
                    xi0 = new XI0(hi0, c4534go2.a);
                    hi0.m0 = xi0;
                }
                c4534go2.b = xi0;
                c4534go2.a().b();
                XI0 xi0A2 = c4534go2.a();
                InterfaceC5336jo2 interfaceC5336jo2 = xi0A2.Q;
                InterfaceC5336jo2 interfaceC5336jo3 = c4534go2.a;
                if (interfaceC5336jo2 != interfaceC5336jo3) {
                    xi0A2.Q = interfaceC5336jo3;
                    xi0A2.f(false);
                    HI0.U(xi0A2.O, false, 7);
                }
                break;
        }
        return UG2.a;
    }
}
