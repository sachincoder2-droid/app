package defpackage;

/* JADX INFO: renamed from: Ps2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1636Ps2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ C3738dq2 U;
    public final /* synthetic */ InterfaceC0659Gi0 V;
    public final /* synthetic */ InterfaceC0139Bi0 W;
    public final /* synthetic */ C9493zK1 X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1636Ps2(C3738dq2 c3738dq2, InterfaceC0659Gi0 interfaceC0659Gi0, InterfaceC0139Bi0 interfaceC0139Bi0, C9493zK1 c9493zK1, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = c3738dq2;
        this.V = interfaceC0659Gi0;
        this.W = interfaceC0139Bi0;
        this.X = c9493zK1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C1636Ps2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C1636Ps2 c1636Ps2 = new C1636Ps2(this.U, this.V, this.W, this.X, interfaceC4174fU);
        c1636Ps2.T = obj;
        return c1636Ps2;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            C1532Os2 c1532Os2 = new C1532Os2((WU) this.T, this.V, this.W, this.X, null);
            this.S = 1;
            if (B93.d(this.U, c1532Os2, this) == xu) {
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
