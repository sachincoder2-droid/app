package defpackage;

/* JADX INFO: renamed from: If2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0857If2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ C5730lH1 T;
    public final /* synthetic */ FW1 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0857If2(C5730lH1 c5730lH1, FW1 fw1, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = c5730lH1;
        this.U = fw1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C0857If2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C0857If2(this.T, this.U, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            ZN1 zn1 = this.T.i;
            C0753Hf2 c0753Hf2 = new C0753Hf2(this.U, null);
            this.S = 1;
            obj = AbstractC7301r83.e(zn1, c0753Hf2, this);
            if (obj == xu) {
                return xu;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        }
        return obj;
    }
}
