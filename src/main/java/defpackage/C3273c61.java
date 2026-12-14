package defpackage;

/* JADX INFO: renamed from: c61, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3273c61 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ C9293yb0 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3273c61(C9293yb0 c9293yb0, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = c9293yb0;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        C3273c61 c3273c61 = (C3273c61) r((InterfaceC4174fU) obj2, (WU) obj);
        UG2 ug2 = UG2.a;
        c3273c61.u(ug2);
        return ug2;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C3273c61(this.S, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        this.S.e();
        return UG2.a;
    }
}
