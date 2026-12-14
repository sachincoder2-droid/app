package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class PM implements InterfaceC9576ze0 {
    public final /* synthetic */ InterfaceC8659wD O;
    public final /* synthetic */ int P;

    public PM(C2053Tt c2053Tt, int i) {
        this.O = c2053Tt;
        this.P = i;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.InterfaceC9576ze0
    public final Object p(Object obj, InterfaceC4174fU interfaceC4174fU) {
        OM om;
        if (interfaceC4174fU instanceof OM) {
            om = (OM) interfaceC4174fU;
            int i = om.T;
            if ((i & Integer.MIN_VALUE) != 0) {
                om.T = i - Integer.MIN_VALUE;
            } else {
                om = new OM(this, interfaceC4174fU);
            }
        } else {
            om = new OM(this, interfaceC4174fU);
        }
        Object obj2 = om.R;
        XU xu = XU.O;
        int i2 = om.T;
        if (i2 != 0) {
            if (i2 == 1) {
                Gg3.i(obj2);
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(obj2);
            }
            return UG2.a;
        }
        Gg3.i(obj2);
        C2390Wz0 c2390Wz0 = new C2390Wz0(this.P, obj);
        om.T = 1;
        if (this.O.k(om, c2390Wz0) == xu) {
            return xu;
        }
        om.T = 2;
        if (Sg3.h(om) == xu) {
            return xu;
        }
        return UG2.a;
    }
}
