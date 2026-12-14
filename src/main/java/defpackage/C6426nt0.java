package defpackage;

/* JADX INFO: renamed from: nt0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6426nt0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public /* synthetic */ Object S;
    public final /* synthetic */ C7230qt0 T;
    public final /* synthetic */ String U;
    public final /* synthetic */ int V;
    public final /* synthetic */ C4696hQ1 W;
    public final /* synthetic */ long X;
    public final /* synthetic */ String Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6426nt0(C7230qt0 c7230qt0, String str, int i, C4696hQ1 c4696hQ1, long j, String str2, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = c7230qt0;
        this.U = str;
        this.V = i;
        this.W = c4696hQ1;
        this.X = j;
        this.Y = str2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C6426nt0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C6426nt0 c6426nt0 = new C6426nt0(this.T, this.U, this.V, this.W, this.X, this.Y, interfaceC4174fU);
        c6426nt0.S = obj;
        return c6426nt0;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Object nu1;
        Gg3.i(obj);
        C7230qt0 c7230qt0 = this.T;
        String str = this.U;
        int i = this.V;
        try {
            nu1 = c7230qt0.P.b(str, new C3811e7(c7230qt0, i, 3), new C6158mt0(c7230qt0, i, this.W, this.X, str, this.Y));
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        Throwable thA = OU1.a(nu1);
        return thA == null ? nu1 : new C7095qN2(20000L, 7, thA.getClass().getSimpleName());
    }
}
