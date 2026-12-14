package defpackage;

/* JADX INFO: renamed from: nt1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6427nt1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ C1396Nk2 S;
    public final /* synthetic */ InterfaceC6123mk1 T;
    public final /* synthetic */ InterfaceC6123mk1 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6427nt1(C1396Nk2 c1396Nk2, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = c1396Nk2;
        this.T = interfaceC6123mk1;
        this.U = interfaceC6123mk2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        C6427nt1 c6427nt1 = (C6427nt1) r((InterfaceC4174fU) obj2, (WU) obj);
        UG2 ug2 = UG2.a;
        c6427nt1.u(ug2);
        return ug2;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C6427nt1(this.S, this.T, this.U, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        InterfaceC6123mk1 interfaceC6123mk1 = this.T;
        boolean zC = AbstractC6230n83.c(interfaceC6123mk1);
        C1396Nk2 c1396Nk2 = this.S;
        InterfaceC6123mk1 interfaceC6123mk2 = this.U;
        if (!zC || ((Boolean) interfaceC6123mk2.getValue()).booleanValue()) {
            c1396Nk2.b = 1.0f;
        }
        if (((Boolean) interfaceC6123mk1.getValue()).booleanValue() && !((Boolean) interfaceC6123mk2.getValue()).booleanValue()) {
            c1396Nk2.a.setValue(EnumC0773Hk2.P);
        }
        return UG2.a;
    }
}
