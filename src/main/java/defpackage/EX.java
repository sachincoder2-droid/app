package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class EX extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ GX T;
    public final /* synthetic */ EnumC8802wk1 U;
    public final /* synthetic */ InterfaceC0555Fi0 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EX(GX gx, EnumC8802wk1 enumC8802wk1, InterfaceC0555Fi0 interfaceC0555Fi0, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = gx;
        this.U = enumC8802wk1;
        this.V = interfaceC0555Fi0;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((EX) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new EX(this.T, this.U, this.V, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            GX gx = this.T;
            C0148Bk1 c0148Bk1 = gx.c;
            DX dx = new DX(gx, this.V, null);
            this.S = 1;
            c0148Bk1.getClass();
            if (AbstractC8746wY2.h(new C0044Ak1(this.U, c0148Bk1, dx, gx.b, null), this) == xu) {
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
