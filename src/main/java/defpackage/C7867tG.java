package defpackage;

/* JADX INFO: renamed from: tG, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7867tG extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ Integer T;
    public final /* synthetic */ boolean U;
    public final /* synthetic */ int V;
    public final /* synthetic */ boolean W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7867tG(Integer num, boolean z, int i, boolean z2, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = num;
        this.U = z;
        this.V = i;
        this.W = z2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C7867tG) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C7867tG(this.T, this.U, this.V, this.W, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            C9203yF c9203yF = C9203yF.a;
            boolean z = this.U;
            Boolean boolValueOf = Boolean.valueOf(z);
            Integer num = z ? null : new Integer(this.V);
            Boolean boolValueOf2 = Boolean.valueOf(this.W);
            this.S = 1;
            if (c9203yF.q(this.T, boolValueOf, num, boolValueOf2, true, this) == xu) {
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
