package defpackage;

/* JADX INFO: renamed from: eT1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3904eT1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ C6825pN0 U;
    public final /* synthetic */ EnumC3344cN0 V;
    public final /* synthetic */ InterfaceC0555Fi0 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3904eT1(C6825pN0 c6825pN0, EnumC3344cN0 enumC3344cN0, InterfaceC0555Fi0 interfaceC0555Fi0, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = c6825pN0;
        this.V = enumC3344cN0;
        this.W = interfaceC0555Fi0;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C3904eT1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C3904eT1 c3904eT1 = new C3904eT1(this.U, this.V, this.W, interfaceC4174fU);
        c3904eT1.T = obj;
        return c3904eT1;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            WU wu = (WU) this.T;
            AX ax = AbstractC5651l00.a;
            C6946pp0 c6946pp0 = AbstractC8996xU0.a.S;
            C3637dT1 c3637dT1 = new C3637dT1(this.U, this.V, wu, this.W, null);
            this.S = 1;
            if (AbstractC5030if3.h(c6946pp0, c3637dT1, this) == xu) {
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
