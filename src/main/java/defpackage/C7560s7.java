package defpackage;

/* JADX INFO: renamed from: s7, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7560s7 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ H7 T;
    public final /* synthetic */ F6 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7560s7(F6 f6, H7 h7, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = h7;
        this.U = f6;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C7560s7) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C7560s7(this.U, this.T, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        UG2 ug2 = UG2.a;
        if (i == 0) {
            Gg3.i(obj);
            this.S = 1;
            H7 h7 = this.T;
            h7.getClass();
            Object objH = AbstractC8746wY2.h(new F7(this.U, h7, null), this);
            if (objH != xu) {
                objH = ug2;
            }
            if (objH == xu) {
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
