package defpackage;

/* JADX INFO: renamed from: pR0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6841pR0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ C3738dq2 T;
    public final /* synthetic */ InterfaceC0937Iz2 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6841pR0(C3738dq2 c3738dq2, InterfaceC0937Iz2 interfaceC0937Iz2, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = c3738dq2;
        this.U = interfaceC0937Iz2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C6841pR0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C6841pR0(this.T, this.U, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        int i = 0;
        XU xu = XU.O;
        int i2 = this.S;
        UG2 ug2 = UG2.a;
        if (i2 == 0) {
            Gg3.i(obj);
            this.S = 1;
            InterfaceC0937Iz2 interfaceC0937Iz2 = this.U;
            C7376rR0 c7376rR0 = new C7376rR0(interfaceC0937Iz2, 0);
            C7644sR0 c7644sR0 = new C7644sR0(interfaceC0937Iz2, 0);
            C7644sR0 c7644sR1 = new C7644sR0(interfaceC0937Iz2, 1);
            K k = new K(interfaceC0937Iz2, 19);
            float f = AbstractC9144y20.a;
            Object objD = B93.d(this.T, new C7804t20(BQ.m0, new C5498kQ1(), null, new C7536s20(i, c7376rR0), k, c7644sR1, new D7(1, c7644sR0), null), this);
            if (objD != xu) {
                objD = ug2;
            }
            if (objD != xu) {
                objD = ug2;
            }
            if (objD != xu) {
                objD = ug2;
            }
            if (objD == xu) {
                return xu;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        }
        return ug2;
    }
}
