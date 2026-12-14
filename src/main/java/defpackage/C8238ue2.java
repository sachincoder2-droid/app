package defpackage;

/* JADX INFO: renamed from: ue2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8238ue2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ C0853Ie2 T;
    public final /* synthetic */ String U;
    public final /* synthetic */ String V;
    public final /* synthetic */ InterfaceC4414gN W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8238ue2(C0853Ie2 c0853Ie2, String str, String str2, C4682hN c4682hN, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = c0853Ie2;
        this.U = str;
        this.V = str2;
        this.W = c4682hN;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C8238ue2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C8238ue2(this.T, this.U, this.V, (C4682hN) this.W, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        PU pu = this.W;
        XU xu = XU.O;
        int i = this.S;
        String str = this.U;
        try {
            if (i == 0) {
                Gg3.i(obj);
                C9633zr0 c9633zr0 = this.T.c;
                this.S = 1;
                C0432Ed1 c0432Ed1 = C9633zr0.d;
                c9633zr0.getClass();
                obj = AbstractC5030if3.h(AbstractC5651l00.b, new C8561vr0(c9633zr0, str, "", null), this);
                if (obj == xu) {
                    return xu;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(obj);
            }
            C1630Pr0 c1630Pr0 = (C1630Pr0) obj;
            if (c1630Pr0 != null && AbstractC8011tn2.n(c1630Pr0.a, this.V) && !((C5181jE0) pu).h0()) {
                ((C4682hN) pu).j0(str);
            }
        } catch (Exception e) {
            e.getMessage();
        }
        return UG2.a;
    }
}
