package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class I62 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public /* synthetic */ Object S;
    public final /* synthetic */ boolean T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public I62(boolean z, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = z;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        I62 i62 = (I62) r((InterfaceC4174fU) obj2, (C3179bk1) obj);
        UG2 ug2 = UG2.a;
        i62.u(ug2);
        return ug2;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        I62 i62 = new I62(this.T, interfaceC4174fU);
        i62.S = obj;
        return i62;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        C3179bk1 c3179bk1 = (C3179bk1) this.S;
        C3066bK1 c3066bK1 = S72.B;
        boolean z = this.T;
        c3179bk1.e(c3066bK1, Boolean.valueOf(z));
        if (z) {
            c3179bk1.e(S72.E, Boolean.FALSE);
        }
        return UG2.a;
    }
}
