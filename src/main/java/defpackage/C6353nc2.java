package defpackage;

/* JADX INFO: renamed from: nc2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6353nc2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ WU S;
    public final /* synthetic */ InterfaceC6123mk1 T;
    public final /* synthetic */ InterfaceC6123mk1 U;
    public final /* synthetic */ C5281jc2 V;
    public final /* synthetic */ InterfaceC6123mk1 W;
    public final /* synthetic */ InterfaceC6123mk1 X;
    public final /* synthetic */ InterfaceC6123mk1 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6353nc2(C3639dU c3639dU, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, C5281jc2 c5281jc2, InterfaceC6123mk1 interfaceC6123mk3, InterfaceC6123mk1 interfaceC6123mk4, InterfaceC6123mk1 interfaceC6123mk5, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = c3639dU;
        this.T = interfaceC6123mk1;
        this.U = interfaceC6123mk2;
        this.V = c5281jc2;
        this.W = interfaceC6123mk3;
        this.X = interfaceC6123mk4;
        this.Y = interfaceC6123mk5;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        C6353nc2 c6353nc2 = (C6353nc2) r((InterfaceC4174fU) obj2, (WU) obj);
        UG2 ug2 = UG2.a;
        c6353nc2.u(ug2);
        return ug2;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C6353nc2((C3639dU) this.S, this.T, this.U, this.V, this.W, this.X, this.Y, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        Boolean bool = Boolean.TRUE;
        InterfaceC6123mk1 interfaceC6123mk1 = this.T;
        interfaceC6123mk1.setValue(bool);
        InterfaceC6123mk1 interfaceC6123mk2 = this.U;
        interfaceC6123mk2.setValue(null);
        AbstractC5030if3.f(this.S, null, 0, new C7424rc2(this.V, false, this.W, interfaceC6123mk2, this.X, this.Y, interfaceC6123mk1, null), 3);
        return UG2.a;
    }
}
