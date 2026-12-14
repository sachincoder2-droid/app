package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class AT extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ FT S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AT(FT ft, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = ft;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        AT at = (AT) r((InterfaceC4174fU) obj2, (WU) obj);
        UG2 ug2 = UG2.a;
        at.u(ug2);
        return ug2;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new AT(this.S, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        FT ft = this.S;
        synchronized (ft.b) {
            ft.c();
        }
        return UG2.a;
    }
}
