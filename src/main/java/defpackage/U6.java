package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class U6 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ H7 S;
    public final /* synthetic */ C8711wQ T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public U6(H7 h7, C8711wQ c8711wQ, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = h7;
        this.T = c8711wQ;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        U6 u6 = (U6) r((InterfaceC4174fU) obj2, (WU) obj);
        UG2 ug2 = UG2.a;
        u6.u(ug2);
        return ug2;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new U6(this.S, this.T, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        C8711wQ c8711wQ = this.T;
        H7.E(this.S, c8711wQ, c8711wQ.h());
        return UG2.a;
    }
}
