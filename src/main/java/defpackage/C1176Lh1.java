package defpackage;

/* JADX INFO: renamed from: Lh1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1176Lh1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ InterfaceC0035Ai0 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1176Lh1(InterfaceC0035Ai0 interfaceC0035Ai0, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = interfaceC0035Ai0;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C1176Lh1) r((InterfaceC4174fU) obj2, (C3738dq2) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C1176Lh1 c1176Lh1 = new C1176Lh1(this.U, interfaceC4174fU);
        c1176Lh1.T = obj;
        return c1176Lh1;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            C3738dq2 c3738dq2 = (C3738dq2) this.T;
            D7 d7 = new D7(7, this.U);
            this.S = 1;
            if (AbstractC4286ft2.d(c3738dq2, null, d7, this, 7) == xu) {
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
