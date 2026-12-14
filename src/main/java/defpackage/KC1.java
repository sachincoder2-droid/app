package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class KC1 extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ C3038bD1 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ KC1(C3038bD1 c3038bD1, int i) {
        super(1);
        this.P = i;
        this.Q = c3038bD1;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        switch (this.P) {
            case 0:
                return C6887pc0.e.F(this.Q.a).b(Z80.d0, (String) obj);
            default:
                return C6887pc0.e.F(this.Q.a).b(Z80.e0, (String) obj);
        }
    }
}
