package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class JS0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ C5730lH1 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JS0(C5730lH1 c5730lH1, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = c5730lH1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((JS0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        JS0 js0 = new JS0(this.U, interfaceC4174fU);
        js0.T = obj;
        return js0;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        UG2 ug2 = UG2.a;
        if (i == 0) {
            Gg3.i(obj);
            C5730lH1 c5730lH1 = this.U;
            ZN1 zn1 = c5730lH1.i;
            InterfaceC9308ye0 interfaceC9308ye0C = AbstractC7301r83.c(new C7555s6(c5730lH1.e, 4));
            C8383vB c8383vB = new C8383vB(3, 2, null);
            C8467vW c8467vW = new C8467vW(7);
            this.S = 1;
            Object objA = Sh3.a(this, c8467vW, C2618Ze0.Q, new C1682Qe0(c8383vB, null, 1), new InterfaceC9308ye0[]{zn1, interfaceC9308ye0C});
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
