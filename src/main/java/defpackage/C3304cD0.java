package defpackage;

/* JADX INFO: renamed from: cD0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3304cD0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ C6517oD0 S;
    public final /* synthetic */ boolean T;
    public final /* synthetic */ InterfaceC6123mk1 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3304cD0(C6517oD0 c6517oD0, boolean z, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = c6517oD0;
        this.T = z;
        this.U = interfaceC6123mk1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        C3304cD0 c3304cD0 = (C3304cD0) r((InterfaceC4174fU) obj2, (WU) obj);
        UG2 ug2 = UG2.a;
        c3304cD0.u(ug2);
        return ug2;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C3304cD0(this.S, this.T, this.U, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        if (AbstractC4911iD0.c(this.U)) {
            C6517oD0 c6517oD0 = this.S;
            boolean z = this.T;
            c6517oD0.p = z;
            if (!z) {
                c6517oD0.w = true;
            }
            c6517oD0.e();
        }
        return UG2.a;
    }
}
