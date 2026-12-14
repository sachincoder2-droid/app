package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class BD extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ CD U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BD(CD cd, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = cd;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((BD) r((InterfaceC4174fU) obj2, (InterfaceC9576ze0) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        BD bd = new BD(this.U, interfaceC4174fU);
        bd.T = obj;
        return bd;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            InterfaceC9576ze0 interfaceC9576ze0 = (InterfaceC9576ze0) this.T;
            this.S = 1;
            if (this.U.f(interfaceC9576ze0, this) == xu) {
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
