package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class SC1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ C3038bD1 S;
    public final /* synthetic */ String T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SC1(C3038bD1 c3038bD1, String str, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = c3038bD1;
        this.T = str;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((SC1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new SC1(this.S, this.T, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        return AbstractC6652oi3.k(this.S.a, this.T);
    }
}
