package defpackage;

/* JADX INFO: renamed from: oF, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6524oF extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ OJ1 S;
    public final /* synthetic */ int T;
    public final /* synthetic */ C5850lj0 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6524oF(OJ1 oj1, int i, C5850lj0 c5850lj0, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = oj1;
        this.T = i;
        this.U = c5850lj0;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C6524oF) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C6524oF(this.S, this.T, this.U, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        return new C3036bD(25000L, (C0340Dg1) C9203yF.v.getValue(), 3).a(this.S, this.T, this.U.c.size() - 1, EZ0.e0);
    }
}
