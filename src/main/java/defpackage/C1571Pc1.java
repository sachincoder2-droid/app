package defpackage;

/* JADX INFO: renamed from: Pc1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1571Pc1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ C2195Vc1 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1571Pc1(C2195Vc1 c2195Vc1, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = c2195Vc1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        C1571Pc1 c1571Pc1 = (C1571Pc1) r((InterfaceC4174fU) obj2, (WU) obj);
        UG2 ug2 = UG2.a;
        c1571Pc1.u(ug2);
        return ug2;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C1571Pc1(this.S, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        C2195Vc1 c2195Vc1 = this.S;
        c2195Vc1.o = false;
        c2195Vc1.r = false;
        c2195Vc1.f(false);
        return UG2.a;
    }
}
