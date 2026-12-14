package defpackage;

/* JADX INFO: renamed from: gN0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4415gN0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public /* synthetic */ Object S;
    public final /* synthetic */ C4683hN0 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4415gN0(C4683hN0 c4683hN0, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = c4683hN0;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        C4415gN0 c4415gN0 = (C4415gN0) r((InterfaceC4174fU) obj2, (WU) obj);
        UG2 ug2 = UG2.a;
        c4415gN0.u(ug2);
        return ug2;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C4415gN0 c4415gN0 = new C4415gN0(this.T, interfaceC4174fU);
        c4415gN0.S = obj;
        return c4415gN0;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        WU wu = (WU) this.S;
        C4683hN0 c4683hN0 = this.T;
        if (c4683hN0.O.d.compareTo(EnumC3344cN0.P) >= 0) {
            c4683hN0.O.a(c4683hN0);
        } else {
            AbstractC7981tg3.e(wu.i(), null);
        }
        return UG2.a;
    }
}
