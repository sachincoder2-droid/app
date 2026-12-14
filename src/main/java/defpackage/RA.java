package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class RA extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public /* synthetic */ Object S;
    public final /* synthetic */ C8655wC T;
    public final /* synthetic */ IA U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RA(C8655wC c8655wC, IA ia, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = c8655wC;
        this.U = ia;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((RA) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        RA ra = new RA(this.T, this.U, interfaceC4174fU);
        ra.S = obj;
        return ra;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Object nu1;
        Gg3.i(obj);
        try {
            nu1 = Boolean.valueOf(this.T.a(this.U));
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        return new OU1(nu1);
    }
}
