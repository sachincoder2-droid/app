package defpackage;

/* JADX INFO: renamed from: mL0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6013mL0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ C6549oL0 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6013mL0(C6549oL0 c6549oL0, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = c6549oL0;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C6013mL0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C6013mL0 c6013mL0 = new C6013mL0(this.U, interfaceC4174fU);
        c6013mL0.T = obj;
        return c6013mL0;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Object nu1;
        XU xu = XU.O;
        int i = this.S;
        try {
            if (i == 0) {
                Gg3.i(obj);
                S72 s72D = S72.g.d(this.U.b);
                this.S = 1;
                obj = AbstractC7301r83.d(s72D.f, this);
                if (obj == xu) {
                    return xu;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(obj);
            }
            nu1 = ((C4205fb1) obj).b0;
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        return nu1 instanceof NU1 ? "91" : nu1;
    }
}
