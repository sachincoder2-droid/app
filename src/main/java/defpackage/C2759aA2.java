package defpackage;

/* JADX INFO: renamed from: aA2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2759aA2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public InterfaceC6123mk1 S;
    public int T;
    public final /* synthetic */ InterfaceC6123mk1 U;
    public final /* synthetic */ boolean V;
    public final /* synthetic */ C1703Qj1 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2759aA2(InterfaceC6123mk1 interfaceC6123mk1, boolean z, C1703Qj1 c1703Qj1, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = interfaceC6123mk1;
        this.V = z;
        this.W = c1703Qj1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C2759aA2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C2759aA2(this.U, this.V, this.W, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        InterfaceC6123mk1 interfaceC6123mk1;
        InterfaceC6123mk1 interfaceC6123mk2;
        XU xu = XU.O;
        int i = this.T;
        if (i == 0) {
            Gg3.i(obj);
            interfaceC6123mk1 = this.U;
            BK1 bk1 = (BK1) interfaceC6123mk1.getValue();
            if (bk1 != null) {
                InterfaceC5173jC0 ck1 = this.V ? new CK1(bk1) : new AK1(bk1);
                C1703Qj1 c1703Qj1 = this.W;
                if (c1703Qj1 != null) {
                    this.S = interfaceC6123mk1;
                    this.T = 1;
                    if (c1703Qj1.a(ck1, this) == xu) {
                        return xu;
                    }
                    interfaceC6123mk2 = interfaceC6123mk1;
                }
                interfaceC6123mk1.setValue(null);
            }
            return UG2.a;
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        interfaceC6123mk2 = this.S;
        Gg3.i(obj);
        interfaceC6123mk1 = interfaceC6123mk2;
        interfaceC6123mk1.setValue(null);
        return UG2.a;
    }
}
