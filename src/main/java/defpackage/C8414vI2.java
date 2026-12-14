package defpackage;

/* JADX INFO: renamed from: vI2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8414vI2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ C8682wI2 S;
    public final /* synthetic */ C4665hI2 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8414vI2(C8682wI2 c8682wI2, C4665hI2 c4665hI2, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = c8682wI2;
        this.T = c4665hI2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C8414vI2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C8414vI2(this.S, this.T, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        return this.S.p(this.T);
    }
}
