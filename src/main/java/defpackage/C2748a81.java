package defpackage;

/* JADX INFO: renamed from: a81, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2748a81 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public /* synthetic */ Object S;
    public final /* synthetic */ C6630oe1 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2748a81(C6630oe1 c6630oe1, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = c6630oe1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        C2748a81 c2748a81 = (C2748a81) r((InterfaceC4174fU) obj2, (WU) obj);
        UG2 ug2 = UG2.a;
        c2748a81.u(ug2);
        return ug2;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C2748a81 c2748a81 = new C2748a81(this.T, interfaceC4174fU);
        c2748a81.S = obj;
        return c2748a81;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        try {
            C6630oe1.e(this.T);
        } catch (Throwable unused) {
        }
        return UG2.a;
    }
}
