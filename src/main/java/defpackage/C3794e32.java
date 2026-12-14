package defpackage;

/* JADX INFO: renamed from: e32, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3794e32 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ InterfaceC9329yi1 U;
    public final /* synthetic */ InterfaceC0937Iz2 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3794e32(InterfaceC9329yi1 interfaceC9329yi1, InterfaceC0937Iz2 interfaceC0937Iz2, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = interfaceC9329yi1;
        this.V = interfaceC0937Iz2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C3794e32) r((InterfaceC4174fU) obj2, (C3738dq2) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C3794e32 c3794e32 = new C3794e32(this.U, this.V, interfaceC4174fU);
        c3794e32.T = obj;
        return c3794e32;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            C3738dq2 c3738dq2 = (C3738dq2) this.T;
            c3738dq2.getClass();
            C3527d32 c3527d32 = new C3527d32(this.U, new C0991Jn0(S03.h(c3738dq2).h0), this.V, null);
            this.S = 1;
            if (B93.d(c3738dq2, c3527d32, this) == xu) {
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
