package defpackage;

/* JADX INFO: renamed from: w41, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8619w41 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public /* synthetic */ Object S;

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C8619w41) r((InterfaceC4174fU) obj2, (String) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C8619w41 c8619w41 = new C8619w41(2, interfaceC4174fU);
        c8619w41.S = obj;
        return c8619w41;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        return AbstractC6392nk2.n((String) this.S, AbstractC6392nk2.f) == 1 ? EnumC2916al2.O : EnumC2916al2.P;
    }
}
