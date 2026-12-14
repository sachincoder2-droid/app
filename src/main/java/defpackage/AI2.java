package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class AI2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ WM0 U;
    public final /* synthetic */ C8981xQ1 V;
    public final /* synthetic */ InterfaceC6123mk1 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AI2(WM0 wm0, C8981xQ1 c8981xQ1, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = wm0;
        this.V = c8981xQ1;
        this.W = interfaceC6123mk1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((AI2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        AI2 ai2 = new AI2(this.U, this.V, this.W, interfaceC4174fU);
        ai2.T = obj;
        return ai2;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0072 A[RETURN] */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        WM0 wm0 = this.U;
        try {
            if (i != 0) {
                if (i == 1) {
                    Gg3.i(obj);
                } else if (i == 2) {
                    Gg3.i(obj);
                    this.T = null;
                    this.S = 3;
                    if (this.V.b(this) == xu) {
                        return xu;
                    }
                } else {
                    if (i != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Gg3.i(obj);
                }
                return UG2.a;
            }
            Gg3.i(obj);
            this.T = (WU) this.T;
            this.S = 1;
            obj = wm0.b.j(this);
            if (obj == xu) {
                return xu;
            }
            String strConcat = (String) obj;
            if (strConcat.length() > 10) {
                strConcat = AbstractC5868ln2.p0(6, strConcat).concat("••••-••••");
            }
            this.W.setValue(strConcat);
            this.T = null;
            this.S = 2;
            if (wm0.C(30000L, this) == xu) {
                return xu;
            }
        } catch (Throwable unused) {
        }
        this.T = null;
        this.S = 3;
        if (this.V.b(this) == xu) {
            return xu;
        }
        return UG2.a;
    }
}
