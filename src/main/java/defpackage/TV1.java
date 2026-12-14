package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class TV1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public /* synthetic */ Object S;
    public final /* synthetic */ WV1 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TV1(WV1 wv1, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = wv1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((TV1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        TV1 tv1 = new TV1(this.T, interfaceC4174fU);
        tv1.S = obj;
        return tv1;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        WU wu = (WU) this.S;
        WV1 wv1 = this.T;
        AbstractC5030if3.f(wu, null, 0, new QV1(wv1, null), 3);
        AbstractC5030if3.f(wu, null, 0, new RV1(wv1, null), 3);
        return AbstractC5030if3.f(wu, null, 0, new SV1(wv1, null), 3);
    }
}
