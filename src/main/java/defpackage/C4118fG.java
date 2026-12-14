package defpackage;

/* JADX INFO: renamed from: fG, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4118fG extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ InterfaceC2232Vl2 S;
    public final /* synthetic */ C8322uy1 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4118fG(InterfaceC4174fU interfaceC4174fU, InterfaceC6123mk1 interfaceC6123mk1, C8322uy1 c8322uy1) {
        super(2, interfaceC4174fU);
        this.S = interfaceC6123mk1;
        this.T = c8322uy1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        C4118fG c4118fG = (C4118fG) r((InterfaceC4174fU) obj2, (WU) obj);
        UG2 ug2 = UG2.a;
        c4118fG.u(ug2);
        return ug2;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C4118fG(interfaceC4174fU, (InterfaceC6123mk1) this.S, this.T);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        InterfaceC2232Vl2 interfaceC2232Vl2 = this.S;
        if (((PE) interfaceC2232Vl2.getValue()).s != null && System.currentTimeMillis() - ((PE) interfaceC2232Vl2.getValue()).t < 15000) {
            AbstractC5307jh3.q(2, this.T);
        }
        return UG2.a;
    }
}
