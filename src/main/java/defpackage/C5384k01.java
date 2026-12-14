package defpackage;

/* JADX INFO: renamed from: k01, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5384k01 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ C8682wI2 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5384k01(C8682wI2 c8682wI2, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = c8682wI2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        C5384k01 c5384k01 = (C5384k01) r((InterfaceC4174fU) obj2, (WU) obj);
        UG2 ug2 = UG2.a;
        c5384k01.u(ug2);
        return ug2;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C5384k01(this.S, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        this.S.g("offer shown via=dialog");
        return UG2.a;
    }
}
