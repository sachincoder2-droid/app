package defpackage;

/* JADX INFO: renamed from: fJ1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4132fJ1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public InterfaceC0460Ek1 S;
    public S60 T;
    public int U;
    public final /* synthetic */ S60 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4132fJ1(S60 s60, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.V = s60;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C4132fJ1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C4132fJ1(this.V, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) throws Throwable {
        S60 s60;
        InterfaceC0460Ek1 interfaceC0460Ek1;
        InterfaceC0460Ek1 interfaceC0460Ek2;
        Throwable th;
        XU xu = XU.O;
        int i = this.U;
        try {
            if (i == 0) {
                Gg3.i(obj);
                C0772Hk1 c0772Hk1 = C7345rJ1.d;
                this.S = c0772Hk1;
                s60 = this.V;
                this.T = s60;
                this.U = 1;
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
                        interfaceC0460Ek2 = interfaceC0460Ek2;
                        InterfaceC3062bJ1 interfaceC3062bJ1 = (InterfaceC3062bJ1) obj;
                        ((C0772Hk1) interfaceC0460Ek2).f(null);
                        return interfaceC3062bJ1;
                    } catch (Throwable th2) {
                        th = th2;
                        ((C0772Hk1) interfaceC0460Ek2).f(null);
                        throw th;
                    }
                }
                s60 = this.T;
                InterfaceC0460Ek1 interfaceC0460Ek3 = this.S;
                Gg3.i(obj);
                interfaceC0460Ek1 = interfaceC0460Ek3;
            }
            C7345rJ1 c7345rJ1 = C7345rJ1.a;
            AbstractC4621h80 abstractC4621h80B = C7345rJ1.b();
            C1303Mn1 c1303Mn1 = C1303Mn1.P;
            abstractC4621h80B.getClass();
            PU puB = AbstractC1743Qt1.b(abstractC4621h80B, c1303Mn1);
            C3864eJ1 c3864eJ1 = new C3864eJ1(s60, null);
            this.S = interfaceC0460Ek1;
            this.T = null;
            this.U = 2;
            Object objH = AbstractC5030if3.h(puB, c3864eJ1, this);
            if (objH == xu) {
                return xu;
            }
            interfaceC0460Ek2 = interfaceC0460Ek1;
            obj = objH;
            InterfaceC3062bJ1 interfaceC3062bJ2 = (InterfaceC3062bJ1) obj;
            ((C0772Hk1) interfaceC0460Ek2).f(null);
            return interfaceC3062bJ2;
        } catch (Throwable th3) {
            interfaceC0460Ek2 = interfaceC0460Ek1;
            th = th3;
            ((C0772Hk1) interfaceC0460Ek2).f(null);
            throw th;
        }
    }
}
