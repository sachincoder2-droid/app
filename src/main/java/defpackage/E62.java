package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class E62 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public /* synthetic */ Object S;

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        E62 e62 = (E62) r((InterfaceC4174fU) obj2, (C3179bk1) obj);
        UG2 ug2 = UG2.a;
        e62.u(ug2);
        return ug2;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        E62 e62 = new E62(2, interfaceC4174fU);
        e62.S = obj;
        return e62;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        ((C3179bk1) this.S).e(S72.w, new Long(System.currentTimeMillis()));
        return UG2.a;
    }
}
