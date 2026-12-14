package defpackage;

/* JADX INFO: renamed from: rU, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7387rU extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ C3875eM0 T;
    public final /* synthetic */ InterfaceC2232Vl2 U;
    public final /* synthetic */ C8382vA2 V;
    public final /* synthetic */ C4901iA2 W;
    public final /* synthetic */ C8593vz0 X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7387rU(C3875eM0 c3875eM0, InterfaceC6123mk1 interfaceC6123mk1, C8382vA2 c8382vA2, C4901iA2 c4901iA2, C8593vz0 c8593vz0, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = c3875eM0;
        this.U = interfaceC6123mk1;
        this.V = c8382vA2;
        this.W = c4901iA2;
        this.X = c8593vz0;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C7387rU) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C8382vA2 c8382vA2 = this.V;
        return new C7387rU(this.T, (InterfaceC6123mk1) this.U, c8382vA2, this.W, this.X, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        C3875eM0 c3875eM0 = this.T;
        try {
            if (i == 0) {
                Gg3.i(obj);
                C0539Fe0 c0539Fe0Q = T03.q(new C3480ct((InterfaceC6123mk1) this.U, 1));
                GD gd = new GD(c3875eM0, this.V, this.W, this.X, 1);
                this.S = 1;
                if (c0539Fe0Q.b(gd, this) == xu) {
                    return xu;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(obj);
            }
            AbstractC7404rY0.e(c3875eM0);
            return UG2.a;
        } catch (Throwable th) {
            AbstractC7404rY0.e(c3875eM0);
            throw th;
        }
    }
}
