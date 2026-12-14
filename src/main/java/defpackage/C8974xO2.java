package defpackage;

/* JADX INFO: renamed from: xO2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8974xO2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ AO2 U;
    public final /* synthetic */ int V;
    public final /* synthetic */ SD0 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8974xO2(AO2 ao2, int i, C2020Tk2 c2020Tk2, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = ao2;
        this.V = i;
        this.W = c2020Tk2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C8974xO2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C8974xO2 c8974xO2 = new C8974xO2(this.U, this.V, (C2020Tk2) this.W, interfaceC4174fU);
        c8974xO2.T = obj;
        return c8974xO2;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            WU wu = (WU) this.T;
            this.S = 1;
            if (AO2.d(this.U, wu, this.V, (C2020Tk2) this.W, this) == xu) {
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
