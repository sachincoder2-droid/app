package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class B20 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ H20 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public B20(H20 h20, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = h20;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((B20) r((InterfaceC4174fU) obj2, (C3738dq2) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        B20 b20 = new B20(this.U, interfaceC4174fU);
        b20.T = obj;
        return b20;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            C3738dq2 c3738dq2 = (C3738dq2) this.T;
            N7 n7 = new N7(5);
            H20 h20 = this.U;
            C9412z20 c9412z20 = new C9412z20(h20, c3738dq2, new C4064f4(6, h20, n7), new C1(23, n7, h20), new A20(h20, 0), new A20(h20, 1), new S8(11, n7, h20), null);
            this.S = 1;
            if (AbstractC8746wY2.h(c9412z20, this) == xu) {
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
