package defpackage;

/* JADX INFO: renamed from: u1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8066u1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ InterfaceC0139Bi0 T;
    public final /* synthetic */ InterfaceC6123mk1 U;
    public final /* synthetic */ C8322uy1 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8066u1(InterfaceC0139Bi0 interfaceC0139Bi0, InterfaceC6123mk1 interfaceC6123mk1, C8322uy1 c8322uy1, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = interfaceC0139Bi0;
        this.U = interfaceC6123mk1;
        this.V = c8322uy1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C8066u1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C8066u1(this.T, this.U, this.V, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        InterfaceC6123mk1 interfaceC6123mk1 = this.U;
        C8322uy1 c8322uy1 = this.V;
        try {
            if (i == 0) {
                Gg3.i(obj);
                interfaceC6123mk1.setValue(Boolean.TRUE);
                InterfaceC0139Bi0 interfaceC0139Bi0 = this.T;
                this.S = 1;
                if (interfaceC0139Bi0.k(this) == xu) {
                    return xu;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(obj);
            }
            interfaceC6123mk1.setValue(Boolean.FALSE);
            AbstractC6494o8.o(1, c8322uy1);
            return UG2.a;
        } catch (Throwable th) {
            interfaceC6123mk1.setValue(Boolean.FALSE);
            AbstractC6494o8.o(1, c8322uy1);
            throw th;
        }
    }
}
