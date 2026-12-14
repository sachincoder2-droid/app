package defpackage;

/* JADX INFO: renamed from: lD, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5712lD extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ C6516oD T;
    public final /* synthetic */ InterfaceC7062qF1 U;
    public final /* synthetic */ InterfaceC8401vF1 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5712lD(C6516oD c6516oD, InterfaceC7062qF1 interfaceC7062qF1, InterfaceC8401vF1 interfaceC8401vF1, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = c6516oD;
        this.U = interfaceC7062qF1;
        this.V = interfaceC8401vF1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        ((C5712lD) r((InterfaceC4174fU) obj2, (UG2) obj)).u(UG2.a);
        return XU.O;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C5712lD(this.T, this.U, this.V, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            C0539Fe0 c0539Fe0Q = T03.q(new C8864x(this.T, 9));
            C5444kD c5444kD = new C5444kD(this.U, this.V, null);
            this.S = 1;
            if (AbstractC7301r83.b(c0539Fe0Q, c5444kD, this) == xu) {
                return xu;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        }
        throw new IllegalStateException("Interceptors flow should never terminate.".toString());
    }
}
