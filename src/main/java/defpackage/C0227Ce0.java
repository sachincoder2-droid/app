package defpackage;

/* JADX INFO: renamed from: Ce0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0227Ce0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ InterfaceC9308ye0 T;
    public final /* synthetic */ C9229yL1 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0227Ce0(InterfaceC9308ye0 interfaceC9308ye0, C9229yL1 c9229yL1, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = interfaceC9308ye0;
        this.U = c9229yL1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C0227Ce0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C0227Ce0(this.T, this.U, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            C0123Be0 c0123Be0 = new C0123Be0(this.U, 1);
            this.S = 1;
            if (this.T.b(c0123Be0, this) == xu) {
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
