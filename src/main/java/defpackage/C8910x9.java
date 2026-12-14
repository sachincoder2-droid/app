package defpackage;

/* JADX INFO: renamed from: x9, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8910x9 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ InterfaceC0035Ai0 U;
    public final /* synthetic */ InterfaceC0555Fi0 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8910x9(InterfaceC0035Ai0 interfaceC0035Ai0, InterfaceC0555Fi0 interfaceC0555Fi0, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = interfaceC0035Ai0;
        this.V = interfaceC0555Fi0;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C8910x9) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C8910x9 c8910x9 = new C8910x9(this.U, this.V, interfaceC4174fU);
        c8910x9.T = obj;
        return c8910x9;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            WU wu = (WU) this.T;
            C5766lQ1 c5766lQ1 = new C5766lQ1();
            C0539Fe0 c0539Fe0Q = T03.q(this.U);
            C8642w9 c8642w9 = new C8642w9(c5766lQ1, wu, this.V, 0);
            this.S = 1;
            if (c0539Fe0Q.b(c8642w9, this) == xu) {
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
