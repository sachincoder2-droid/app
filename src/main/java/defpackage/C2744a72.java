package defpackage;

/* JADX INFO: renamed from: a72, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2744a72 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public /* synthetic */ Object S;
    public final /* synthetic */ boolean T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2744a72(boolean z, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = z;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        C2744a72 c2744a72 = (C2744a72) r((InterfaceC4174fU) obj2, (C3179bk1) obj);
        UG2 ug2 = UG2.a;
        c2744a72.u(ug2);
        return ug2;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C2744a72 c2744a72 = new C2744a72(this.T, interfaceC4174fU);
        c2744a72.S = obj;
        return c2744a72;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        ((C3179bk1) this.S).e(S72.G, Boolean.valueOf(this.T));
        return UG2.a;
    }
}
