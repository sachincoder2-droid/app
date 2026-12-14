package defpackage;

/* JADX INFO: renamed from: c72, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3279c72 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public /* synthetic */ Object S;
    public final /* synthetic */ String T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3279c72(String str, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = str;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        C3279c72 c3279c72 = (C3279c72) r((InterfaceC4174fU) obj2, (C3179bk1) obj);
        UG2 ug2 = UG2.a;
        c3279c72.u(ug2);
        return ug2;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C3279c72 c3279c72 = new C3279c72(this.T, interfaceC4174fU);
        c3279c72.S = obj;
        return c3279c72;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        C3179bk1 c3179bk1 = (C3179bk1) this.S;
        c3179bk1.e(S72.U, AbstractC5868ln2.s0(this.T).toString());
        c3179bk1.e(S72.V, new Long(System.currentTimeMillis()));
        return UG2.a;
    }
}
