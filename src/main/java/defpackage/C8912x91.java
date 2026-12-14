package defpackage;

/* JADX INFO: renamed from: x91, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8912x91 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ InterfaceC0139Bi0 T;
    public final /* synthetic */ InterfaceC0139Bi0 U;
    public final /* synthetic */ InterfaceC6123mk1 V;
    public final /* synthetic */ InterfaceC6123mk1 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8912x91(InterfaceC0139Bi0 interfaceC0139Bi0, InterfaceC0139Bi0 interfaceC0139Bi1, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = interfaceC0139Bi0;
        this.U = interfaceC0139Bi1;
        this.V = interfaceC6123mk1;
        this.W = interfaceC6123mk2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C8912x91) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C8912x91(this.T, this.U, this.V, this.W, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        InterfaceC9305yd2 interfaceC9305yd2;
        XU xu = XU.O;
        int i = this.S;
        InterfaceC6123mk1 interfaceC6123mk1 = this.V;
        try {
            try {
                if (i == 0) {
                    Gg3.i(obj);
                    InterfaceC0139Bi0 interfaceC0139Bi0 = this.T;
                    this.S = 1;
                    obj = interfaceC0139Bi0.k(this);
                    if (obj == xu) {
                        return xu;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Gg3.i(obj);
                }
                interfaceC9305yd2 = (InterfaceC9305yd2) obj;
            } catch (Exception unused) {
                interfaceC9305yd2 = C7429rd2.a;
            }
            AbstractC6190n03.g(interfaceC6123mk1, false);
            if (interfaceC9305yd2 instanceof C7697sd2) {
                this.U.k(interfaceC9305yd2);
            } else {
                this.W.setValue(AbstractC3424cf3.a(interfaceC9305yd2));
            }
            return UG2.a;
        } catch (Throwable th) {
            AbstractC6190n03.g(interfaceC6123mk1, false);
            throw th;
        }
    }
}
