package defpackage;

/* JADX INFO: renamed from: qJ1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7078qJ1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ InterfaceC0139Bi0 S;
    public final /* synthetic */ C0464El1 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7078qJ1(InterfaceC0139Bi0 interfaceC0139Bi0, C0464El1 c0464El1, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = interfaceC0139Bi0;
        this.T = c0464El1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C7078qJ1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C7078qJ1(this.S, this.T, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        return this.S.k(this.T);
    }
}
