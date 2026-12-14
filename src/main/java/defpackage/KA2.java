package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class KA2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ QN0 T;
    public final /* synthetic */ C1703Qj1 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KA2(QN0 qn0, C1703Qj1 c1703Qj1, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = qn0;
        this.U = c1703Qj1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((KA2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new KA2(this.T, this.U, interfaceC4174fU);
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
        this.S = 1;
        QN0 qn0 = this.T;
        qn0.getClass();
        C2535Yj1 c2535Yj1 = new C2535Yj1();
        C3398ca2 c3398ca2 = this.U.a;
        C1578Pe0 c1578Pe0 = new C1578Pe0(2, c2535Yj1, qn0);
        c3398ca2.getClass();
        C3398ca2.j(c3398ca2, c1578Pe0, this);
        return xu;
    }
}
