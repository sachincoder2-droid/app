package defpackage;

/* JADX INFO: renamed from: x72, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8903x72 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public /* synthetic */ Object S;
    public final /* synthetic */ boolean T = true;

    public C8903x72(InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        C8903x72 c8903x72 = (C8903x72) r((InterfaceC4174fU) obj2, (C3179bk1) obj);
        UG2 ug2 = UG2.a;
        c8903x72.u(ug2);
        return ug2;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C8903x72 c8903x72 = new C8903x72(interfaceC4174fU);
        c8903x72.S = obj;
        return c8903x72;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        ((C3179bk1) this.S).e(S72.x, Boolean.valueOf(this.T));
        return UG2.a;
    }
}
