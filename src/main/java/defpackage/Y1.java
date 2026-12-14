package defpackage;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class Y1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ C5124j2 T;
    public final /* synthetic */ String U;
    public final /* synthetic */ String V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Y1(C5124j2 c5124j2, String str, String str2, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = c5124j2;
        this.U = str;
        this.V = str2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((Y1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new Y1(this.T, this.U, this.V, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) throws JSONException {
        Object objJ;
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("email", AbstractC5868ln2.s0(this.U).toString());
            jSONObject.put("password", this.V);
            C5124j2 c5124j2 = this.T;
            C5911ly1 c5911ly1L = c5124j2.l("/auth/login", null, c5124j2.e(), jSONObject);
            int iIntValue = ((Number) c5911ly1L.O).intValue();
            JSONObject jSONObject2 = (JSONObject) c5911ly1L.P;
            if (jSONObject2 == null) {
                c5124j2.getClass();
                return new OU1(C5124j2.f(iIntValue, false));
            }
            C5124j2.d(c5124j2, jSONObject2);
            this.S = 1;
            objJ = c5124j2.j(null, this);
            if (objJ == xu) {
                return xu;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
            objJ = ((OU1) obj).O;
        }
        return new OU1(objJ);
    }
}
