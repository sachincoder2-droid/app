package defpackage;

/* JADX INFO: renamed from: Lf0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1167Lf0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ C1703Qj1 T;
    public final /* synthetic */ InterfaceC5173jC0 U;
    public final /* synthetic */ InterfaceC8062u00 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1167Lf0(C1703Qj1 c1703Qj1, InterfaceC5173jC0 interfaceC5173jC0, InterfaceC8062u00 interfaceC8062u00, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = c1703Qj1;
        this.U = interfaceC5173jC0;
        this.V = interfaceC8062u00;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C1167Lf0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C1167Lf0(this.T, this.U, this.V, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            this.S = 1;
            if (this.T.a(this.U, this) == xu) {
                return xu;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        }
        InterfaceC8062u00 interfaceC8062u00 = this.V;
        if (interfaceC8062u00 != null) {
            interfaceC8062u00.a();
        }
        return UG2.a;
    }
}
