package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class JT0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public /* synthetic */ Object S;

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((JT0) r((InterfaceC4174fU) obj2, (C6045mT0) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        JT0 jt0 = new JT0(2, interfaceC4174fU);
        jt0.S = obj;
        return jt0;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        C6045mT0 c6045mT0 = (C6045mT0) this.S;
        return Boolean.valueOf(c6045mT0 != null && c6045mT0.c());
    }
}
