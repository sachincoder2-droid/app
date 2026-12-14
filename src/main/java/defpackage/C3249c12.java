package defpackage;

/* JADX INFO: renamed from: c12, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3249c12 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ C9141y12 U;
    public final /* synthetic */ long V;
    public final /* synthetic */ C4964iQ1 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3249c12(C9141y12 c9141y12, long j, C4964iQ1 c4964iQ1, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = c9141y12;
        this.V = j;
        this.W = c4964iQ1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C3249c12) r((InterfaceC4174fU) obj2, (C8337v12) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C3249c12 c3249c12 = new C3249c12(this.U, this.V, this.W, interfaceC4174fU);
        c3249c12.T = obj;
        return c3249c12;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            C8337v12 c8337v12 = (C8337v12) this.T;
            C9141y12 c9141y12 = this.U;
            float f = c9141y12.f(this.V);
            U7 u7 = new U7(this.W, c9141y12, c8337v12, 17);
            this.S = 1;
            if (AbstractC3013b73.c(0.0f, f, null, u7, this, 12) == xu) {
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
