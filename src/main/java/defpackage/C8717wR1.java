package defpackage;

/* JADX INFO: renamed from: wR1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8717wR1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ NR1 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8717wR1(NR1 nr1, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = nr1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C8717wR1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C8717wR1 c8717wR1 = new C8717wR1(this.U, interfaceC4174fU);
        c8717wR1.T = obj;
        return c8717wR1;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Object nu1;
        XU xu = XU.O;
        int i = this.S;
        NR1 nr1 = this.U;
        try {
            if (i == 0) {
                Gg3.i(obj);
                UN0 un0G = UN0.e.g(nr1.a);
                this.S = 1;
                obj = un0G.b(this);
                if (obj == xu) {
                    return xu;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(obj);
            }
            nu1 = (Boolean) obj;
            nu1.getClass();
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        Object obj2 = Boolean.FALSE;
        if (nu1 instanceof NU1) {
            nu1 = obj2;
        }
        String strConcat = "RING sender list ".concat(((Boolean) nu1).booleanValue() ? "fetched" : "not fetched");
        nr1.getClass();
        NR1.F(strConcat);
        AbstractC5030if3.f(nr1.A, null, 0, new C8449vR1(nr1, null), 3);
        return UG2.a;
    }
}
