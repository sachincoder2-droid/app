package defpackage;

import org.json.JSONArray;

/* JADX INFO: renamed from: hp2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4806hp2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public /* synthetic */ Object S;
    public final /* synthetic */ X7 T;
    public final /* synthetic */ JSONArray U;
    public final /* synthetic */ InterfaceC4950iN V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4806hp2(X7 x7, JSONArray jSONArray, XD0 xd0, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = x7;
        this.U = jSONArray;
        this.V = xd0;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C4806hp2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C4806hp2 c4806hp2 = new C4806hp2(this.T, this.U, (XD0) this.V, interfaceC4174fU);
        c4806hp2.S = obj;
        return c4806hp2;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Object nu1;
        Gg3.i(obj);
        X7 x7 = this.T;
        InterfaceC4950iN interfaceC4950iN = this.V;
        try {
            nu1 = X7.j(x7, this.U, null, interfaceC4950iN, 0, false, null, C0653Gg2.r0, 48);
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        if (nu1 instanceof NU1) {
            return null;
        }
        return nu1;
    }
}
