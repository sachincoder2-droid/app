package defpackage;

/* JADX INFO: renamed from: Tr1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2047Tr1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ C3211bs1 T;
    public final /* synthetic */ String U;
    public final /* synthetic */ C2563Yq1 V;
    public final /* synthetic */ C2147Uq1 W;
    public final /* synthetic */ InterfaceC0035Ai0 X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2047Tr1(C3211bs1 c3211bs1, String str, C2563Yq1 c2563Yq1, C2147Uq1 c2147Uq1, InterfaceC0035Ai0 interfaceC0035Ai0, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = c3211bs1;
        this.U = str;
        this.V = c2563Yq1;
        this.W = c2147Uq1;
        this.X = interfaceC0035Ai0;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C2047Tr1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C2047Tr1(this.T, this.U, this.V, this.W, this.X, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            VX vxG = C3211bs1.g(this.T, this.U, this.V.a, this.W.a, this.X);
            this.S = 1;
            obj = vxG.W(this);
            if (obj == xu) {
                return xu;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        }
        return obj;
    }
}
