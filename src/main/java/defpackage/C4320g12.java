package defpackage;

/* JADX INFO: renamed from: g12, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4320g12 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ C6194n12 T;
    public final /* synthetic */ long U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4320g12(C6194n12 c6194n12, long j, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = c6194n12;
        this.U = j;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C4320g12) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C4320g12(this.T, this.U, interfaceC4174fU);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0054  */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Object objU;
        XU xu = XU.O;
        int i = this.S;
        UG2 ug2 = UG2.a;
        if (i == 0) {
            Gg3.i(obj);
            C9141y12 c9141y12 = this.T.q0;
            this.S = 1;
            EnumC1855Rv1 enumC1855Rv1 = c9141y12.d;
            EnumC1855Rv1 enumC1855Rv2 = EnumC1855Rv1.P;
            long j = this.U;
            long jA = enumC1855Rv1 == enumC1855Rv2 ? C5475kK2.a(0.0f, 0.0f, 1, j) : C5475kK2.a(0.0f, 0.0f, 2, j);
            C8605w12 c8605w12 = new C8605w12(c9141y12, null);
            InterfaceC0820Hw1 interfaceC0820Hw1 = c9141y12.b;
            if (interfaceC0820Hw1 == null || !(c9141y12.a.d() || c9141y12.a.a())) {
                C8605w12 c8605w13 = new C8605w12(c8605w12.V, this);
                c8605w13.U = jA;
                objU = c8605w13.u(ug2);
                if (objU != xu) {
                    objU = ug2;
                }
            } else {
                objU = interfaceC0820Hw1.f(jA, c8605w12, this);
                if (objU != xu) {
                    objU = ug2;
                }
            }
            if (objU == xu) {
                return xu;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        }
        return ug2;
    }
}
