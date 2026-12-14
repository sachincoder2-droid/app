package defpackage;

/* JADX INFO: renamed from: lv, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5897lv extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ C7504rv S;
    public final /* synthetic */ InterfaceC0139Bi0 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5897lv(C7504rv c7504rv, C11 c11, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = c7504rv;
        this.T = c11;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        C5897lv c5897lv = (C5897lv) r((InterfaceC4174fU) obj2, (WU) obj);
        UG2 ug2 = UG2.a;
        c5897lv.u(ug2);
        return ug2;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C5897lv(this.S, (C11) this.T, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        this.S.e();
        this.T.k(EnumC4827hv.Q);
        return UG2.a;
    }
}
