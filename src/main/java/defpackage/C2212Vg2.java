package defpackage;

/* JADX INFO: renamed from: Vg2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2212Vg2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ PU U;
    public final /* synthetic */ InterfaceC9308ye0 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2212Vg2(PU pu, InterfaceC9308ye0 interfaceC9308ye0, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = pu;
        this.V = interfaceC9308ye0;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C2212Vg2) r((InterfaceC4174fU) obj2, (C9229yL1) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C2212Vg2 c2212Vg2 = new C2212Vg2(this.U, this.V, interfaceC4174fU);
        c2212Vg2.T = obj;
        return c2212Vg2;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            C9229yL1 c9229yL1 = (C9229yL1) this.T;
            O50 o50 = O50.O;
            PU pu = this.U;
            boolean zB = AbstractC2894ag3.b(pu, o50);
            InterfaceC9308ye0 interfaceC9308ye0 = this.V;
            if (zB) {
                C0123Be0 c0123Be0 = new C0123Be0(c9229yL1, 2);
                this.S = 1;
                if (interfaceC9308ye0.b(c0123Be0, this) == xu) {
                    return xu;
                }
            } else {
                C2108Ug2 c2108Ug2 = new C2108Ug2(interfaceC9308ye0, c9229yL1, null);
                this.S = 2;
                if (AbstractC5030if3.h(pu, c2108Ug2, this) == xu) {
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
