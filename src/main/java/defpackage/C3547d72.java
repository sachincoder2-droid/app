package defpackage;

/* JADX INFO: renamed from: d72, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3547d72 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public /* synthetic */ Object S;
    public final /* synthetic */ boolean T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3547d72(boolean z, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = z;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        C3547d72 c3547d72 = (C3547d72) r((InterfaceC4174fU) obj2, (C3179bk1) obj);
        UG2 ug2 = UG2.a;
        c3547d72.u(ug2);
        return ug2;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C3547d72 c3547d72 = new C3547d72(this.T, interfaceC4174fU);
        c3547d72.S = obj;
        return c3547d72;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        ((C3179bk1) this.S).e(S72.W, Boolean.valueOf(this.T));
        return UG2.a;
    }
}
