package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class NV1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ C1703Qj1 U;
    public final /* synthetic */ AbstractC3381cW1 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NV1(C1703Qj1 c1703Qj1, C5012ic c5012ic, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = c1703Qj1;
        this.V = c5012ic;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((NV1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        NV1 nv1 = new NV1(this.U, (C5012ic) this.V, interfaceC4174fU);
        nv1.T = obj;
        return nv1;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) throws Throwable {
        XU xu = XU.O;
        int i = this.S;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
            return UG2.a;
        }
        Gg3.i(obj);
        WU wu = (WU) this.T;
        C3398ca2 c3398ca2 = this.U.a;
        C1578Pe0 c1578Pe0 = new C1578Pe0(6, (C5012ic) this.V, wu);
        this.S = 1;
        c3398ca2.getClass();
        C3398ca2.j(c3398ca2, c1578Pe0, this);
        return xu;
    }
}
