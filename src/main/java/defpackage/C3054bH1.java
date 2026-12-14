package defpackage;

/* JADX INFO: renamed from: bH1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3054bH1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ boolean U;
    public final /* synthetic */ C5730lH1 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3054bH1(boolean z, C5730lH1 c5730lH1, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = z;
        this.V = c5730lH1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C3054bH1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C3054bH1 c3054bH1 = new C3054bH1(this.U, this.V, interfaceC4174fU);
        c3054bH1.T = obj;
        return c3054bH1;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            WU wu = (WU) this.T;
            if (this.U) {
                this.T = wu;
                this.S = 1;
                if (R03.b(2000L, this) == xu) {
                    return xu;
                }
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        }
        C5730lH1 c5730lH1 = this.V;
        try {
            ((C7074qI1) c5730lH1.x.getValue()).b((C5998mH1) c5730lH1.d.getValue());
        } catch (Throwable unused) {
        }
        return UG2.a;
    }
}
