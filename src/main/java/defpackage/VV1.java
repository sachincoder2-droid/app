package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class VV1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public /* synthetic */ Object S;
    public final /* synthetic */ WV1 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VV1(WV1 wv1, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = wv1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((VV1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        VV1 vv1 = new VV1(this.T, interfaceC4174fU);
        vv1.S = obj;
        return vv1;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        return AbstractC5030if3.f((WU) this.S, null, 0, new UV1(this.T, null), 3);
    }
}
