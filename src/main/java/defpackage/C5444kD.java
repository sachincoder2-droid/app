package defpackage;

/* JADX INFO: renamed from: kD, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5444kD extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ InterfaceC7062qF1 U;
    public final /* synthetic */ InterfaceC8401vF1 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5444kD(InterfaceC7062qF1 interfaceC7062qF1, InterfaceC8401vF1 interfaceC8401vF1, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = interfaceC7062qF1;
        this.V = interfaceC8401vF1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        ((C5444kD) r((InterfaceC4174fU) obj2, (C9082xn1) obj)).u(UG2.a);
        return XU.O;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C5444kD c5444kD = new C5444kD(this.U, this.V, interfaceC4174fU);
        c5444kD.T = obj;
        return c5444kD;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
            throw new C6288nN();
        }
        Gg3.i(obj);
        C9082xn1 c9082xn1 = (C9082xn1) this.T;
        this.S = 1;
        c9082xn1.a(this.U, this.V, this);
        return xu;
    }
}
