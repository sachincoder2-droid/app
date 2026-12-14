package defpackage;

/* JADX INFO: renamed from: q72, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7028q72 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public /* synthetic */ Object S;
    public final /* synthetic */ int T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7028q72(int i, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = i;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        C7028q72 c7028q72 = (C7028q72) r((InterfaceC4174fU) obj2, (C3179bk1) obj);
        UG2 ug2 = UG2.a;
        c7028q72.u(ug2);
        return ug2;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C7028q72 c7028q72 = new C7028q72(this.T, interfaceC4174fU);
        c7028q72.S = obj;
        return c7028q72;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        ((C3179bk1) this.S).e(S72.k0, new Integer(AbstractC9316yf3.i(this.T, 120, 300)));
        return UG2.a;
    }
}
