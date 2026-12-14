package defpackage;

/* JADX INFO: renamed from: bT1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3102bT1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public InterfaceC0460Ek1 S;
    public InterfaceC0555Fi0 T;
    public int U;
    public final /* synthetic */ InterfaceC0460Ek1 V;
    public final /* synthetic */ InterfaceC0555Fi0 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3102bT1(InterfaceC0460Ek1 interfaceC0460Ek1, InterfaceC0555Fi0 interfaceC0555Fi0, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.V = interfaceC0460Ek1;
        this.W = interfaceC0555Fi0;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C3102bT1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C3102bT1(this.V, this.W, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) throws Throwable {
        InterfaceC0555Fi0 interfaceC0555Fi0;
        InterfaceC0460Ek1 interfaceC0460Ek1;
        InterfaceC0460Ek1 interfaceC0460Ek2;
        Throwable th;
        InterfaceC0460Ek1 interfaceC0460Ek3;
        XU xu = XU.O;
        int i = this.U;
        try {
            if (i == 0) {
                Gg3.i(obj);
                InterfaceC0460Ek1 interfaceC0460Ek4 = this.V;
                this.S = interfaceC0460Ek4;
                interfaceC0555Fi0 = this.W;
                this.T = interfaceC0555Fi0;
                this.U = 1;
                C0772Hk1 c0772Hk1 = (C0772Hk1) interfaceC0460Ek4;
                Object objD = c0772Hk1.d(this, null);
                interfaceC0460Ek1 = c0772Hk1;
                if (objD == xu) {
                    return xu;
                }
            } else {
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    interfaceC0460Ek2 = this.S;
                    try {
                        Gg3.i(obj);
                        interfaceC0460Ek3 = interfaceC0460Ek2;
                        ((C0772Hk1) interfaceC0460Ek3).f(null);
                        return UG2.a;
                    } catch (Throwable th2) {
                        th = th2;
                        ((C0772Hk1) interfaceC0460Ek2).f(null);
                        throw th;
                    }
                }
                interfaceC0555Fi0 = this.T;
                InterfaceC0460Ek1 interfaceC0460Ek5 = this.S;
                Gg3.i(obj);
                interfaceC0460Ek1 = interfaceC0460Ek5;
            }
            C2834aT1 c2834aT1 = new C2834aT1(interfaceC0555Fi0, null);
            this.S = interfaceC0460Ek1;
            this.T = null;
            this.U = 2;
            if (AbstractC8746wY2.h(c2834aT1, this) == xu) {
                return xu;
            }
            interfaceC0460Ek3 = interfaceC0460Ek1;
            ((C0772Hk1) interfaceC0460Ek3).f(null);
            return UG2.a;
        } catch (Throwable th3) {
            interfaceC0460Ek2 = interfaceC0460Ek1;
            th = th3;
            ((C0772Hk1) interfaceC0460Ek2).f(null);
            throw th;
        }
    }
}
