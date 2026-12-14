package defpackage;

/* JADX INFO: renamed from: Vr1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2255Vr1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ C3211bs1 T;
    public final /* synthetic */ C6932pl2 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2255Vr1(C3211bs1 c3211bs1, C6932pl2 c6932pl2, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = c3211bs1;
        this.U = c6932pl2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C2255Vr1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C2255Vr1(this.T, this.U, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            VX vxB = C3211bs1.b(this.T, this.U);
            this.S = 1;
            if (vxB.W(this) == xu) {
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
