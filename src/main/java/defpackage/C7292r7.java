package defpackage;

/* JADX INFO: renamed from: r7, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7292r7 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ F6 T;
    public final /* synthetic */ H7 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7292r7(F6 f6, H7 h7, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = f6;
        this.U = h7;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C7292r7) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C7292r7(this.T, this.U, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            F6 f6 = this.T;
            E6 e6 = f6.a;
            C7025q7 c7025q7 = new C7025q7(f6, this.U, null);
            this.S = 1;
            if (e6.e(c7025q7, this) == xu) {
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
