package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class ZA extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ C8387vC S;
    public final /* synthetic */ EnumC4366gB T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ZA(C8387vC c8387vC, EnumC4366gB enumC4366gB, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = c8387vC;
        this.T = enumC4366gB;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((ZA) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new ZA(this.S, this.T, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        int i = 1 - C4098fB.k.b;
        XW2 xw2 = C4098fB.g;
        return Ki3.i(this.S, i, this.T, xw2, false, 112);
    }
}
