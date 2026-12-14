package defpackage;

/* JADX INFO: renamed from: xD, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C8927xD extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ InterfaceC9576ze0 U;
    public final /* synthetic */ AbstractC9463zD V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8927xD(InterfaceC9576ze0 interfaceC9576ze0, AbstractC9463zD abstractC9463zD, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = interfaceC9576ze0;
        this.V = abstractC9463zD;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C8927xD) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C8927xD c8927xD = new C8927xD(this.U, this.V, interfaceC4174fU);
        c8927xD.T = obj;
        return c8927xD;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        UG2 ug2 = UG2.a;
        if (i == 0) {
            Gg3.i(obj);
            WU wu = (WU) this.T;
            AbstractC9463zD abstractC9463zD = this.V;
            int i2 = abstractC9463zD.P;
            if (i2 == -3) {
                i2 = -2;
            }
            InterfaceC0555Fi0 c9195yD = new C9195yD(abstractC9463zD, null);
            C9497zL1 c9497zL1 = new C9497zL1(ZF2.l(wu, abstractC9463zD.O), Og3.a(i2, abstractC9463zD.Q, 4));
            c9497zL1.x0(3, c9497zL1, c9195yD);
            this.S = 1;
            Object objA = AbstractC7837t83.a(this.U, c9497zL1, true, this);
            if (objA != xu) {
                objA = ug2;
            }
            if (objA == xu) {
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
