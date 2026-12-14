package defpackage;

/* JADX INFO: renamed from: Va1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2187Va1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ String T;
    public final /* synthetic */ H7 U;
    public final /* synthetic */ C3937eb1 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2187Va1(String str, H7 h7, C3937eb1 c3937eb1, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = str;
        this.U = h7;
        this.V = c3937eb1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C2187Va1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C2187Va1(this.T, this.U, this.V, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        C3937eb1 c3937eb1 = this.V;
        if (i == 0) {
            Gg3.i(obj);
            C2083Ua1 c2083Ua1 = new C2083Ua1(c3937eb1, null);
            this.S = 1;
            if (AbstractC6885pb3.q(10000L, c2083Ua1, this) == xu) {
                return xu;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        }
        String strH = NK.h(new StringBuilder("[DUET] Boss ne dusre device pe kaha: \""), this.T, "\". Jawab wahan wali Maya degi; tum tabhi bolo jab baat tum par aaye.");
        if (this.U != null) {
            GM2 gm2 = c3937eb1.X;
            (gm2 != null ? gm2 : null).k(strH);
        } else {
            GM2 gm3 = c3937eb1.X;
            (gm3 != null ? gm3 : null).i(strH);
        }
        return UG2.a;
    }
}
