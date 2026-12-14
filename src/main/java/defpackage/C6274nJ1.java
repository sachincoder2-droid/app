package defpackage;

/* JADX INFO: renamed from: nJ1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6274nJ1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public InterfaceC0460Ek1 S;
    public String T;
    public int U;
    public final /* synthetic */ String V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6274nJ1(String str, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.V = str;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C6274nJ1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C6274nJ1(this.V, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) throws Throwable {
        String str;
        InterfaceC0460Ek1 interfaceC0460Ek1;
        InterfaceC0460Ek1 interfaceC0460Ek2;
        Throwable th;
        InterfaceC0460Ek1 interfaceC0460Ek3;
        XU xu = XU.O;
        int i = this.U;
        try {
            if (i == 0) {
                Gg3.i(obj);
                C0772Hk1 c0772Hk1 = C7345rJ1.d;
                this.S = c0772Hk1;
                str = this.V;
                this.T = str;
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
                        interfaceC0460Ek3 = interfaceC0460Ek2;
                        ((C0772Hk1) interfaceC0460Ek3).f(null);
                        return UG2.a;
                    } catch (Throwable th2) {
                        th = th2;
                        ((C0772Hk1) interfaceC0460Ek2).f(null);
                        throw th;
                    }
                }
                str = this.T;
                InterfaceC0460Ek1 interfaceC0460Ek4 = this.S;
                Gg3.i(obj);
                interfaceC0460Ek1 = interfaceC0460Ek4;
            }
            C7345rJ1 c7345rJ1 = C7345rJ1.a;
            AbstractC4621h80 abstractC4621h80B = C7345rJ1.b();
            C1303Mn1 c1303Mn1 = C1303Mn1.P;
            abstractC4621h80B.getClass();
            PU puB = AbstractC1743Qt1.b(abstractC4621h80B, c1303Mn1);
            C6006mJ1 c6006mJ1 = new C6006mJ1(str, null);
            this.S = interfaceC0460Ek1;
            this.T = null;
            this.U = 2;
            if (AbstractC5030if3.h(puB, c6006mJ1, this) == xu) {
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
