package defpackage;

/* JADX INFO: renamed from: Gb0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0631Gb0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ C1404Nm2 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0631Gb0(C1404Nm2 c1404Nm2, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = c1404Nm2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C0631Gb0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C0631Gb0(this.S, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        C9561zb0 c9561zb0 = C9561zb0.a;
        return Boolean.valueOf(C9561zb0.h(this.S.a));
    }
}
