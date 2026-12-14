package defpackage;

/* JADX INFO: renamed from: iq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5074iq extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ C8824wq S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5074iq(C8824wq c8824wq, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = c8824wq;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        C5074iq c5074iq = (C5074iq) r((InterfaceC4174fU) obj2, (WU) obj);
        UG2 ug2 = UG2.a;
        c5074iq.u(ug2);
        return ug2;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C5074iq(this.S, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        this.S.c();
        return UG2.a;
    }
}
