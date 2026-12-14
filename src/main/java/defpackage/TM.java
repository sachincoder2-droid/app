package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class TM extends H {
    public String v0;
    public InterfaceC0035Ai0 w0;
    public InterfaceC0035Ai0 x0;

    @Override // defpackage.H
    public final void T0(C5137j42 c5137j42) {
        if (this.w0 != null) {
            String str = this.v0;
            C8864x c8864x = new C8864x(this, 17);
            InterfaceC2777aF0[] interfaceC2777aF0Arr = AbstractC8084u42.a;
            c5137j42.f(AbstractC4871i42.c, new I0(str, c8864x));
        }
    }

    @Override // defpackage.H
    public final Object U0(C3738dq2 c3738dq2, InterfaceC4174fU interfaceC4174fU) {
        int i = 1;
        boolean z = this.h0;
        InterfaceC4174fU interfaceC4174fU2 = null;
        SM sm = (!z || this.x0 == null) ? null : new SM(this, 0);
        SM sm2 = (!z || this.w0 == null) ? null : new SM(this, 1);
        C3858eI c3858eI = new C3858eI(this, interfaceC4174fU2, i);
        SM sm3 = new SM(this, 2);
        N20 n20 = AbstractC4286ft2.a;
        Object objH = AbstractC8746wY2.h(new C3750dt2(c3738dq2, c3858eI, sm2, sm, sm3, null), interfaceC4174fU);
        XU xu = XU.O;
        UG2 ug2 = UG2.a;
        if (objH != xu) {
            objH = ug2;
        }
        return objH == xu ? objH : ug2;
    }
}
