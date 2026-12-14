package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class FM0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public /* synthetic */ Object S;

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((FM0) r((InterfaceC4174fU) obj2, (XM0) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        FM0 fm0 = new FM0(2, interfaceC4174fU);
        fm0.S = obj;
        return fm0;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        return Boolean.valueOf(((XM0) this.S) != XM0.O);
    }
}
