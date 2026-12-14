package defpackage;

/* JADX INFO: renamed from: Dc2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0325Dc2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ C1703Qj1 T;
    public final /* synthetic */ C2628Zg2 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0325Dc2(C1703Qj1 c1703Qj1, C2628Zg2 c2628Zg2, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = c1703Qj1;
        this.U = c2628Zg2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C0325Dc2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C0325Dc2(this.T, this.U, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) throws Throwable {
        XU xu = XU.O;
        int i = this.S;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
            return UG2.a;
        }
        Gg3.i(obj);
        C3398ca2 c3398ca2 = this.T.a;
        C0290Cu c0290Cu = new C0290Cu(this.U, 2);
        this.S = 1;
        c3398ca2.getClass();
        C3398ca2.j(c3398ca2, c0290Cu, this);
        return xu;
    }
}
