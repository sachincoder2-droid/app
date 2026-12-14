package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class RC extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public /* synthetic */ Object S;

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((RC) r((InterfaceC4174fU) obj2, (C3834eC) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        RC rc = new RC(2, interfaceC4174fU);
        rc.S = obj;
        return rc;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        C3834eC c3834eC = (C3834eC) this.S;
        return Boolean.valueOf(c3834eC != null && c3834eC.a());
    }
}
