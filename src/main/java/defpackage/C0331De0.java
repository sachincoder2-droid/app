package defpackage;

/* JADX INFO: renamed from: De0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0331De0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ PU T;
    public final /* synthetic */ InterfaceC9308ye0 U;
    public final /* synthetic */ C9229yL1 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0331De0(PU pu, InterfaceC9308ye0 interfaceC9308ye0, C9229yL1 c9229yL1, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = pu;
        this.U = interfaceC9308ye0;
        this.V = c9229yL1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C0331De0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C0331De0(this.T, this.U, this.V, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            O50 o50 = O50.O;
            PU pu = this.T;
            boolean zB = AbstractC2894ag3.b(pu, o50);
            C9229yL1 c9229yL1 = this.V;
            InterfaceC9308ye0 interfaceC9308ye0 = this.U;
            if (zB) {
                C0123Be0 c0123Be0 = new C0123Be0(c9229yL1, 0);
                this.S = 1;
                if (interfaceC9308ye0.b(c0123Be0, this) == xu) {
                    return xu;
                }
            } else {
                C0227Ce0 c0227Ce0 = new C0227Ce0(interfaceC9308ye0, c9229yL1, null);
                this.S = 2;
                if (AbstractC5030if3.h(pu, c0227Ce0, this) == xu) {
                    return xu;
                }
            }
        } else {
            if (i != 1 && i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        }
        return UG2.a;
    }
}
