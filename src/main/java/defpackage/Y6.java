package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class Y6 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ H7 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Y6(H7 h7, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = h7;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        Y6 y6 = (Y6) r((InterfaceC4174fU) obj2, (WU) obj);
        UG2 ug2 = UG2.a;
        y6.u(ug2);
        return ug2;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new Y6(this.S, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        if (!this.S.t0) {
            this.S.k.m();
        }
        return UG2.a;
    }
}
