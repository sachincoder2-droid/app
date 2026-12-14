package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class G extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ H U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public G(H h, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = h;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((G) r((InterfaceC4174fU) obj2, (C3738dq2) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        G g = new G(this.U, interfaceC4174fU);
        g.T = obj;
        return g;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            C3738dq2 c3738dq2 = (C3738dq2) this.T;
            this.S = 1;
            if (this.U.U0(c3738dq2, this) == xu) {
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
