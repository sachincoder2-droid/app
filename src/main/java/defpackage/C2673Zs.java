package defpackage;

/* JADX INFO: renamed from: Zs, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2673Zs extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ C0335Df0 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2673Zs(C0335Df0 c0335Df0, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = c0335Df0;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        C2673Zs c2673Zs = (C2673Zs) r((InterfaceC4174fU) obj2, (WU) obj);
        UG2 ug2 = UG2.a;
        c2673Zs.u(ug2);
        return ug2;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C2673Zs(this.S, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        this.S.b();
        return UG2.a;
    }
}
