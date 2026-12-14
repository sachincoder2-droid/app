package defpackage;

/* JADX INFO: renamed from: vK0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8420vK0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ C9224yK0 S;
    public final /* synthetic */ int T;
    public final /* synthetic */ int U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8420vK0(C9224yK0 c9224yK0, int i, int i2, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = c9224yK0;
        this.T = i;
        this.U = i2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        C8420vK0 c8420vK0 = (C8420vK0) r((InterfaceC4174fU) obj2, (T02) obj);
        UG2 ug2 = UG2.a;
        c8420vK0.u(ug2);
        return ug2;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C8420vK0(this.S, this.T, this.U, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        this.S.k(this.T, this.U);
        return UG2.a;
    }
}
