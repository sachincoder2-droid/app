package defpackage;

/* JADX INFO: renamed from: da1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3665da1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public /* synthetic */ Object S;
    public final /* synthetic */ C3937eb1 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3665da1(C3937eb1 c3937eb1, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = c3937eb1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        C3665da1 c3665da1 = (C3665da1) r((InterfaceC4174fU) obj2, (WU) obj);
        UG2 ug2 = UG2.a;
        c3665da1.u(ug2);
        return ug2;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C3665da1 c3665da1 = new C3665da1(this.T, interfaceC4174fU);
        c3665da1.S = obj;
        return c3665da1;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        try {
            C1799Rh1.Z.p(this.T.a);
        } catch (Throwable unused) {
        }
        return UG2.a;
    }
}
