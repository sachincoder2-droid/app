package defpackage;

/* JADX INFO: renamed from: ep2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4002ep2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public /* synthetic */ Object S;
    public final /* synthetic */ YJ1 T;
    public final /* synthetic */ String U;
    public final /* synthetic */ String V;
    public final /* synthetic */ InterfaceC4950iN W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4002ep2(YJ1 yj1, String str, String str2, XD0 xd0, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = yj1;
        this.U = str;
        this.V = str2;
        this.W = xd0;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C4002ep2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C4002ep2 c4002ep2 = new C4002ep2(this.T, this.U, this.V, (XD0) this.W, interfaceC4174fU);
        c4002ep2.S = obj;
        return c4002ep2;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Object nu1;
        Gg3.i(obj);
        try {
            nu1 = this.T.q(this.U, this.V, (XD0) this.W);
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        if (nu1 instanceof NU1) {
            return null;
        }
        return nu1;
    }
}
