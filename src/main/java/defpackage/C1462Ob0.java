package defpackage;

import android.content.Context;

/* JADX INFO: renamed from: Ob0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1462Ob0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ WU S;
    public final /* synthetic */ C2628Zg2 T;
    public final /* synthetic */ Context U;
    public final /* synthetic */ InterfaceC6123mk1 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1462Ob0(C3639dU c3639dU, C2628Zg2 c2628Zg2, Context context, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = c3639dU;
        this.T = c2628Zg2;
        this.U = context;
        this.V = interfaceC6123mk1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        C1462Ob0 c1462Ob0 = (C1462Ob0) r((InterfaceC4174fU) obj2, (WU) obj);
        UG2 ug2 = UG2.a;
        c1462Ob0.u(ug2);
        return ug2;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C1462Ob0((C3639dU) this.S, this.T, this.U, this.V, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        AbstractC2190Vb0.e(this.S, this.T, this.U, this.V);
        return UG2.a;
    }
}
