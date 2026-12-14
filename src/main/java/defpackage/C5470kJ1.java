package defpackage;

/* JADX INFO: renamed from: kJ1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5470kJ1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public /* synthetic */ Object S;
    public final /* synthetic */ InterfaceC0035Ai0 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5470kJ1(InterfaceC0035Ai0 interfaceC0035Ai0, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = interfaceC0035Ai0;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        C5470kJ1 c5470kJ1 = (C5470kJ1) r((InterfaceC4174fU) obj2, (WU) obj);
        UG2 ug2 = UG2.a;
        c5470kJ1.u(ug2);
        return ug2;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C5470kJ1 c5470kJ1 = new C5470kJ1(this.T, interfaceC4174fU);
        c5470kJ1.S = obj;
        return c5470kJ1;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        try {
            this.T.a();
        } catch (Throwable unused) {
        }
        return UG2.a;
    }
}
