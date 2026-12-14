package defpackage;

/* JADX INFO: renamed from: nv, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6433nv extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ C7504rv U;
    public final /* synthetic */ C5766lQ1 V;
    public final /* synthetic */ C5230jQ1 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6433nv(C7504rv c7504rv, C5766lQ1 c5766lQ1, C5230jQ1 c5230jQ1, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = c7504rv;
        this.V = c5766lQ1;
        this.W = c5230jQ1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C6433nv) r((InterfaceC4174fU) obj2, (String) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C6433nv c6433nv = new C6433nv(this.U, this.V, this.W, interfaceC4174fU);
        c6433nv.T = obj;
        return c6433nv;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        String str;
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            String str2 = (String) this.T;
            this.U.j = true;
            if (Ff3.g(str2, this.U.s)) {
                return C6701ov.x(this.W, "heard her own line");
            }
            C8844wv c8844wv = C8844wv.a;
            String strF = S72.g.d(this.U.a).f();
            String str3 = this.U.t;
            this.T = str2;
            this.S = 1;
            Enum enumB = c8844wv.b(strF, str3, str2, this);
            if (enumB == xu) {
                return xu;
            }
            str = str2;
            obj = enumB;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = (String) this.T;
            Gg3.i(obj);
        }
        EnumC4827hv enumC4827hv = (EnumC4827hv) obj;
        if (enumC4827hv == EnumC4827hv.Q) {
            return C6701ov.x(this.W, "not an answer");
        }
        if (enumC4827hv == EnumC4827hv.O) {
            this.U.u = AbstractC0818Hw.a(str).a;
        }
        this.V.O = enumC4827hv;
        return EnumC2916al2.O;
    }
}
