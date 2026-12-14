package defpackage;

/* JADX INFO: renamed from: qp1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7215qp1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ EH0 T;
    public final /* synthetic */ C6801pH0 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7215qp1(EH0 eh0, C6801pH0 c6801pH0, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = eh0;
        this.U = c6801pH0;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C7215qp1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C7215qp1(this.T, this.U, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        UG2 ug2 = UG2.a;
        if (i == 0) {
            Gg3.i(obj);
            long j = this.U.a;
            this.S = 1;
            EH0 eh0 = this.T;
            eh0.getClass();
            Object objH = AbstractC5030if3.h(AbstractC5651l00.b, new C9212yH0(eh0, j, null), this);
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
