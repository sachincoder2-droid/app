package defpackage;

/* JADX INFO: renamed from: aX0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2849aX0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ C9644zu T;
    public final /* synthetic */ FT U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2849aX0(C9644zu c9644zu, FT ft, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = c9644zu;
        this.U = ft;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C2849aX0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C2849aX0(this.T, this.U, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        UG2 ug2 = UG2.a;
        if (i != 0) {
            if (i == 1) {
                Gg3.i(obj);
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(obj);
            }
        }
        Gg3.i(obj);
        this.S = 1;
        C9644zu c9644zu = this.T;
        c9644zu.getClass();
        Object objH = AbstractC5030if3.h(AbstractC5651l00.b, new C8304uu(c9644zu, null), this);
        if (objH != xu) {
            objH = ug2;
        }
        if (objH == xu) {
            return xu;
        }
        this.S = 2;
        FT ft = this.U;
        ft.getClass();
        Object objH2 = AbstractC5030if3.h(AbstractC5651l00.b, new AT(ft, null), this);
        if (objH2 != xu) {
            objH2 = ug2;
        }
        return objH2 == xu ? xu : ug2;
    }
}
