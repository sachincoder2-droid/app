package defpackage;

/* JADX INFO: renamed from: j72, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5152j72 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public /* synthetic */ Object S;
    public final /* synthetic */ String T;
    public final /* synthetic */ long U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5152j72(String str, long j, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = str;
        this.U = j;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        C5152j72 c5152j72 = (C5152j72) r((InterfaceC4174fU) obj2, (C3179bk1) obj);
        UG2 ug2 = UG2.a;
        c5152j72.u(ug2);
        return ug2;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C5152j72 c5152j72 = new C5152j72(this.T, this.U, interfaceC4174fU);
        c5152j72.S = obj;
        return c5152j72;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        C3179bk1 c3179bk1 = (C3179bk1) this.S;
        c3179bk1.e(S72.D0, this.T);
        c3179bk1.e(S72.E0, new Long(this.U));
        return UG2.a;
    }
}
