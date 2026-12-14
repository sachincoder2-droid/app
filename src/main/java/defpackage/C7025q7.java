package defpackage;

/* JADX INFO: renamed from: q7, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7025q7 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ H7 U;
    public final /* synthetic */ F6 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7025q7(F6 f6, H7 h7, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = h7;
        this.V = f6;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C7025q7) r((InterfaceC4174fU) obj2, (TJ1) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C7025q7 c7025q7 = new C7025q7(this.V, this.U, interfaceC4174fU);
        c7025q7.T = obj;
        return c7025q7;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            TJ1 tj1 = (TJ1) this.T;
            this.S = 1;
            if (H7.P(this.U, this.V, tj1, this) == xu) {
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
