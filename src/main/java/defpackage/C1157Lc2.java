package defpackage;

/* JADX INFO: renamed from: Lc2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1157Lc2 extends AbstractC2352Wp2 implements InterfaceC0659Gi0 {
    public /* synthetic */ long S;
    public final /* synthetic */ C1572Pc2 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1157Lc2(C1572Pc2 c1572Pc2, InterfaceC4174fU interfaceC4174fU) {
        super(3, interfaceC4174fU);
        this.T = c1572Pc2;
    }

    @Override // defpackage.InterfaceC0659Gi0
    public final Object i(Object obj, Object obj2, Object obj3) {
        long j = ((C1935Sp1) obj2).a;
        C1157Lc2 c1157Lc2 = new C1157Lc2(this.T, (InterfaceC4174fU) obj3);
        c1157Lc2.S = j;
        UG2 ug2 = UG2.a;
        c1157Lc2.u(ug2);
        return ug2;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        long j = this.S;
        C1572Pc2 c1572Pc2 = this.T;
        c1572Pc2.b0.i((c1572Pc2.V ? c1572Pc2.U.h() - C1935Sp1.e(j) : C1935Sp1.e(j)) - c1572Pc2.a0.h());
        return UG2.a;
    }
}
