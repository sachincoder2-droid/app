package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class MW extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ PW U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MW(PW pw, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = pw;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((MW) r((InterfaceC4174fU) obj2, (C0232Cf1) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        MW mw = new MW(this.U, interfaceC4174fU);
        mw.T = obj;
        return mw;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            C0232Cf1 c0232Cf1 = (C0232Cf1) this.T;
            this.S = 1;
            if (PW.a(this.U, c0232Cf1, this) == xu) {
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
