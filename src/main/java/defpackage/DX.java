package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class DX extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ GX U;
    public final /* synthetic */ InterfaceC0555Fi0 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DX(GX gx, InterfaceC0555Fi0 interfaceC0555Fi0, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = gx;
        this.V = interfaceC0555Fi0;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((DX) r((InterfaceC4174fU) obj2, (T02) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        DX dx = new DX(this.U, this.V, interfaceC4174fU);
        dx.T = obj;
        return dx;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        GX gx = this.U;
        try {
            if (i == 0) {
                Gg3.i(obj);
                T02 t02 = (T02) this.T;
                gx.d.setValue(Boolean.TRUE);
                InterfaceC0555Fi0 interfaceC0555Fi0 = this.V;
                this.S = 1;
                if (interfaceC0555Fi0.j(t02, this) == xu) {
                    return xu;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(obj);
            }
            gx.d.setValue(Boolean.FALSE);
            return UG2.a;
        } catch (Throwable th) {
            gx.d.setValue(Boolean.FALSE);
            throw th;
        }
    }
}
