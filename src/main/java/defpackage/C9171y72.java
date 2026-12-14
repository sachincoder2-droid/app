package defpackage;

/* JADX INFO: renamed from: y72, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9171y72 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public /* synthetic */ Object S;
    public final /* synthetic */ String T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9171y72(String str, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = str;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        C9171y72 c9171y72 = (C9171y72) r((InterfaceC4174fU) obj2, (C3179bk1) obj);
        UG2 ug2 = UG2.a;
        c9171y72.u(ug2);
        return ug2;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C9171y72 c9171y72 = new C9171y72(this.T, interfaceC4174fU);
        c9171y72.S = obj;
        return c9171y72;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        ((C3179bk1) this.S).e(S72.y0, AbstractC5868ln2.s0(this.T).toString());
        return UG2.a;
    }
}
