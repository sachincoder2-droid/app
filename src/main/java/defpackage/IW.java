package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class IW extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ PW T;
    public final /* synthetic */ boolean U = false;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IW(PW pw, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = pw;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((IW) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new IW(this.T, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) throws Throwable {
        XU xu = XU.O;
        int i = this.S;
        PW pw = this.T;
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
                return (AbstractC2128Ul2) obj;
            }
            Gg3.i(obj);
            if (pw.U.i() instanceof C9303yd0) {
                return pw.U.i();
            }
            this.S = 1;
            if (pw.g(this) == xu) {
                return xu;
            }
            this.S = 2;
            obj = PW.b(pw, this.U, this);
            if (obj == xu) {
                return xu;
            }
            return (AbstractC2128Ul2) obj;
        } catch (Throwable th) {
            return new VN1(-1, th);
        }
    }
}
