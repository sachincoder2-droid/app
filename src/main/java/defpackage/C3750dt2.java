package defpackage;

/* JADX INFO: renamed from: dt2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3750dt2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ C3738dq2 U;
    public final /* synthetic */ InterfaceC0659Gi0 V;
    public final /* synthetic */ InterfaceC0139Bi0 W;
    public final /* synthetic */ InterfaceC0139Bi0 X;
    public final /* synthetic */ InterfaceC0139Bi0 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3750dt2(C3738dq2 c3738dq2, InterfaceC0659Gi0 interfaceC0659Gi0, InterfaceC0139Bi0 interfaceC0139Bi0, InterfaceC0139Bi0 interfaceC0139Bi1, InterfaceC0139Bi0 interfaceC0139Bi2, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = c3738dq2;
        this.V = interfaceC0659Gi0;
        this.W = interfaceC0139Bi0;
        this.X = interfaceC0139Bi1;
        this.Y = interfaceC0139Bi2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C3750dt2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C3750dt2 c3750dt2 = new C3750dt2(this.U, this.V, this.W, this.X, this.Y, interfaceC4174fU);
        c3750dt2.T = obj;
        return c3750dt2;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            WU wu = (WU) this.T;
            C3738dq2 c3738dq2 = this.U;
            C9493zK1 c9493zK1 = new C9493zK1(c3738dq2);
            C3483ct2 c3483ct2 = new C3483ct2(wu, this.V, this.W, this.X, this.Y, c9493zK1, null);
            this.S = 1;
            if (B93.d(c3738dq2, c3483ct2, this) == xu) {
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
