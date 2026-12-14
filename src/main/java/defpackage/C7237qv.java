package defpackage;

/* JADX INFO: renamed from: qv, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7237qv extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ C4522gl2 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7237qv(C4522gl2 c4522gl2, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = c4522gl2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C7237qv) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C7237qv c7237qv = new C7237qv(this.U, interfaceC4174fU);
        c7237qv.T = obj;
        return c7237qv;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        UG2 ug2 = UG2.a;
        try {
            if (i == 0) {
                Gg3.i(obj);
                C4522gl2 c4522gl2 = this.U;
                this.S = 1;
                c4522gl2.getClass();
                Object objH = AbstractC5030if3.h(AbstractC5651l00.b, new C4254fl2(c4522gl2, null), this);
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
        } catch (Throwable unused) {
        }
        return ug2;
    }
}
