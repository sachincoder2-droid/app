package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class CB2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ DB2 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CB2(DB2 db2, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = db2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((CB2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new CB2(this.T, interfaceC4174fU);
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
        C5230jQ1 c5230jQ1 = new C5230jQ1();
        DB2 db2 = this.T;
        C3398ca2 c3398ca2 = db2.b0.a;
        C1578Pe0 c1578Pe0 = new C1578Pe0(11, c5230jQ1, db2);
        this.S = 1;
        c3398ca2.getClass();
        C3398ca2.j(c3398ca2, c1578Pe0, this);
        return xu;
    }
}
