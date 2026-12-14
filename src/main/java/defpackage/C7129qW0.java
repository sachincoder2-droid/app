package defpackage;

/* JADX INFO: renamed from: qW0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7129qW0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ InterfaceC4414gN U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7129qW0(InterfaceC4414gN interfaceC4414gN, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = interfaceC4414gN;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C7129qW0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C7129qW0 c7129qW0 = new C7129qW0(this.U, interfaceC4174fU);
        c7129qW0.T = obj;
        return c7129qW0;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Object nu1;
        XU xu = XU.O;
        int i = this.S;
        try {
            if (i == 0) {
                Gg3.i(obj);
                InterfaceC4414gN interfaceC4414gN = this.U;
                this.S = 1;
                obj = ((C4682hN) interfaceC4414gN).A(this);
                if (obj == xu) {
                    return xu;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(obj);
            }
            nu1 = (IW0) obj;
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        if (nu1 instanceof NU1) {
            return null;
        }
        return nu1;
    }
}
