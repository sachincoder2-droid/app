package defpackage;

import org.json.JSONObject;

/* JADX INFO: renamed from: oM2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6555oM2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ ND2 U;
    public final /* synthetic */ JSONObject V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6555oM2(ND2 nd2, JSONObject jSONObject, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = nd2;
        this.V = jSONObject;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C6555oM2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C6555oM2 c6555oM2 = new C6555oM2(this.U, this.V, interfaceC4174fU);
        c6555oM2.T = obj;
        return c6555oM2;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Object nu1;
        XU xu = XU.O;
        int i = this.S;
        try {
            if (i == 0) {
                Gg3.i(obj);
                ND2 nd2 = this.U;
                JSONObject jSONObject = this.V;
                this.S = 1;
                obj = ND2.e(nd2, jSONObject, this);
                if (obj == xu) {
                    return xu;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(obj);
            }
            nu1 = (JSONObject) obj;
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        Throwable thA = OU1.a(nu1);
        if (thA == null) {
            return nu1;
        }
        String simpleName = thA.getClass().getSimpleName();
        String message = thA.getMessage();
        if (message == null) {
            message = "";
        }
        return AbstractC0094Ax.r("success", "message", AbstractC1258Mc0.j("File khul nahi paayi: ", simpleName, " ", AbstractC5868ln2.p0(80, message)), false);
    }
}
