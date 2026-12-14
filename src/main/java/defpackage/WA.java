package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class WA extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ C8387vC S;
    public final /* synthetic */ MA T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WA(C8387vC c8387vC, MA ma, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = c8387vC;
        this.T = ma;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((WA) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new WA(this.S, this.T, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        return Ki3.i(this.S, this.T.c, C4098fB.b, C4098fB.g, false, 112);
    }
}
