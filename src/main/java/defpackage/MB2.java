package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class MB2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public /* synthetic */ Object S;
    public final /* synthetic */ C8516vg2 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MB2(C8516vg2 c8516vg2, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = c8516vg2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((MB2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        MB2 mb2 = new MB2(this.T, interfaceC4174fU);
        mb2.S = obj;
        return mb2;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Object nu1;
        Gg3.i(obj);
        try {
            nu1 = AbstractC7183qh3.d(this.T.b, "show_alarms");
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        if (nu1 instanceof NU1) {
            return null;
        }
        return nu1;
    }
}
