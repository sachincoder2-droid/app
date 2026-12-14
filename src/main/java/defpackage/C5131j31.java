package defpackage;

/* JADX INFO: renamed from: j31, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5131j31 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ C9561zb0 S;
    public final /* synthetic */ C1404Nm2 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5131j31(C9561zb0 c9561zb0, C1404Nm2 c1404Nm2, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = c9561zb0;
        this.T = c1404Nm2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C5131j31) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C5131j31(this.S, this.T, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        String str = this.T.a;
        this.S.getClass();
        return Boolean.valueOf(C9561zb0.h(str));
    }
}
