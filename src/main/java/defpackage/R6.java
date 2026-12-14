package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class R6 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ InterfaceC4414gN T;
    public final /* synthetic */ H7 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public R6(InterfaceC4414gN interfaceC4414gN, H7 h7, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = interfaceC4414gN;
        this.U = h7;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((R6) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new R6(this.T, this.U, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            H22 h22 = new H22(this.P);
            C4682hN c4682hN = (C4682hN) this.T;
            c4682hN.getClass();
            C4379gE0 c4379gE0 = C4379gE0.W;
            ZF2.d(3, c4379gE0);
            C4647hE0 c4647hE0 = C4647hE0.W;
            ZF2.d(3, c4647hE0);
            h22.g(new F22(h22, c4682hN, c4379gE0, c4647hE0, null, new P6(2, null), null), false);
            h22.f(this.U.d0.p(), new Q6(2, null));
            this.S = 1;
            obj = H22.T.get(h22) instanceof F22 ? h22.c(this) : h22.d(this);
            if (obj == xu) {
                return xu;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        }
        return obj;
    }
}
