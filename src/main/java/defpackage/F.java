package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class F extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ H S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public F(H h, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = h;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        F f = (F) r((InterfaceC4174fU) obj2, (WU) obj);
        UG2 ug2 = UG2.a;
        f.u(ug2);
        return ug2;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new F(this.S, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        H h = this.S;
        C7493rs0 c7493rs0 = h.o0;
        if (c7493rs0 != null) {
            C7761ss0 c7761ss0 = new C7761ss0(c7493rs0);
            C1703Qj1 c1703Qj1 = h.d0;
            if (c1703Qj1 != null) {
                AbstractC5030if3.f(h.E0(), null, 0, new C9400z(c1703Qj1, c7761ss0, null), 3);
            }
            h.o0 = null;
        }
        return UG2.a;
    }
}
