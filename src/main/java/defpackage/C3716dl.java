package defpackage;

import org.json.JSONArray;

/* JADX INFO: renamed from: dl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3716dl extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public /* synthetic */ Object S;
    public final /* synthetic */ C4084f8 T;
    public final /* synthetic */ C5412k6 U;
    public final /* synthetic */ JSONArray V;
    public final /* synthetic */ InterfaceC4950iN W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3716dl(C4084f8 c4084f8, C5412k6 c5412k6, JSONArray jSONArray, XD0 xd0, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = c4084f8;
        this.U = c5412k6;
        this.V = jSONArray;
        this.W = xd0;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C3716dl) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C3716dl c3716dl = new C3716dl(this.T, this.U, this.V, (XD0) this.W, interfaceC4174fU);
        c3716dl.S = obj;
        return c3716dl;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Object nu1;
        Gg3.i(obj);
        C4084f8 c4084f8 = this.T;
        C5412k6 c5412k6 = this.U;
        InterfaceC4950iN interfaceC4950iN = this.W;
        try {
            nu1 = X7.j(C0675Gm0.M(C0675Gm0.Q, c4084f8, c5412k6.c, 4, false, 0, false, 0L, C3673dc.j0, 120), this.V, null, interfaceC4950iN, 600, false, null, C3673dc.k0, 48);
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        if (nu1 instanceof NU1) {
            return null;
        }
        return nu1;
    }
}
