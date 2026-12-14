package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class W62 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public /* synthetic */ Object S;
    public final /* synthetic */ boolean T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public W62(boolean z, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = z;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        W62 w62 = (W62) r((InterfaceC4174fU) obj2, (C3179bk1) obj);
        UG2 ug2 = UG2.a;
        w62.u(ug2);
        return ug2;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        W62 w62 = new W62(this.T, interfaceC4174fU);
        w62.S = obj;
        return w62;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        ((C3179bk1) this.S).e(S72.P, Boolean.valueOf(this.T));
        return UG2.a;
    }
}
