package defpackage;

/* JADX INFO: renamed from: Xt2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2472Xt2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ C3487cu2 T;
    public final /* synthetic */ C2056Tt2 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2472Xt2(C3487cu2 c3487cu2, C2056Tt2 c2056Tt2, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = c3487cu2;
        this.U = c2056Tt2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C2472Xt2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C2472Xt2(this.T, this.U, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            this.S = 1;
            GD0 gd0 = C3487cu2.m;
            if (this.T.g(this.U, this) == xu) {
                return xu;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        }
        return UG2.a;
    }
}
