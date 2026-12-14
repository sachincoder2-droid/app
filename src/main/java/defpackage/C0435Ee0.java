package defpackage;

/* JADX INFO: renamed from: Ee0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0435Ee0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ C6825pN0 U;
    public final /* synthetic */ EnumC3344cN0 V;
    public final /* synthetic */ PU W;
    public final /* synthetic */ InterfaceC9308ye0 X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0435Ee0(C6825pN0 c6825pN0, EnumC3344cN0 enumC3344cN0, PU pu, InterfaceC9308ye0 interfaceC9308ye0, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = c6825pN0;
        this.V = enumC3344cN0;
        this.W = pu;
        this.X = interfaceC9308ye0;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C0435Ee0) r((InterfaceC4174fU) obj2, (C9229yL1) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C0435Ee0 c0435Ee0 = new C0435Ee0(this.U, this.V, this.W, this.X, interfaceC4174fU);
        c0435Ee0.T = obj;
        return c0435Ee0;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            C9229yL1 c9229yL1 = (C9229yL1) this.T;
            C0331De0 c0331De0 = new C0331De0(this.W, this.X, c9229yL1, null);
            this.S = 1;
            if (AbstractC8785wg3.d(this.U, this.V, c0331De0, this) == xu) {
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
