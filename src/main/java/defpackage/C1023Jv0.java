package defpackage;

/* JADX INFO: renamed from: Jv0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1023Jv0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ C1750Qv0 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1023Jv0(C1750Qv0 c1750Qv0, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = c1750Qv0;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C1023Jv0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C1023Jv0 c1023Jv0 = new C1023Jv0(this.U, interfaceC4174fU);
        c1023Jv0.T = obj;
        return c1023Jv0;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        try {
            if (i != 0) {
                if (i == 1) {
                    Gg3.i(obj);
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Gg3.i(obj);
                }
                return UG2.a;
            }
            Gg3.i(obj);
            this.T = (WU) this.T;
            this.S = 1;
            if (R03.b(1500L, this) == xu) {
                return xu;
            }
            C1750Qv0 c1750Qv0 = this.U;
            this.T = null;
            this.S = 2;
            if (c1750Qv0.g(this) == xu) {
                return xu;
            }
        } catch (Throwable unused) {
        }
        return UG2.a;
    }
}
