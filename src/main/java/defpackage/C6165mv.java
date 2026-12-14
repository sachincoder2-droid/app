package defpackage;

/* JADX INFO: renamed from: mv, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6165mv extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ C7504rv S;
    public final /* synthetic */ InterfaceC0139Bi0 T;
    public final /* synthetic */ C5766lQ1 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6165mv(C7504rv c7504rv, C11 c11, C5766lQ1 c5766lQ1, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = c7504rv;
        this.T = c11;
        this.U = c5766lQ1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        C6165mv c6165mv = (C6165mv) r((InterfaceC4174fU) obj2, (WU) obj);
        UG2 ug2 = UG2.a;
        c6165mv.u(ug2);
        return ug2;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C6165mv(this.S, (C11) this.T, this.U, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        this.S.e();
        this.T.k(this.U.O);
        return UG2.a;
    }
}
