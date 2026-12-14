package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class D62 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public /* synthetic */ Object S;

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        D62 d62 = (D62) r((InterfaceC4174fU) obj2, (C3179bk1) obj);
        UG2 ug2 = UG2.a;
        d62.u(ug2);
        return ug2;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        D62 d62 = new D62(2, interfaceC4174fU);
        d62.S = obj;
        return d62;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        C3179bk1 c3179bk1 = (C3179bk1) this.S;
        c3179bk1.e(S72.u, Boolean.TRUE);
        c3179bk1.e(S72.w, new Long(System.currentTimeMillis()));
        c3179bk1.e(S72.v, new Integer(1));
        c3179bk1.e(S72.t, new Integer(0));
        return UG2.a;
    }
}
