package defpackage;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class HP2 extends AbstractC2352Wp2 implements InterfaceC0139Bi0 {
    public int S;
    public final /* synthetic */ String T;
    public final /* synthetic */ String U;
    public final /* synthetic */ UP2 V;
    public final /* synthetic */ String W;
    public final /* synthetic */ boolean X;
    public final /* synthetic */ boolean Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HP2(String str, String str2, UP2 up2, String str3, boolean z, boolean z2, InterfaceC4174fU interfaceC4174fU) {
        super(1, interfaceC4174fU);
        this.T = str;
        this.U = str2;
        this.V = up2;
        this.W = str3;
        this.X = z;
        this.Y = z2;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        boolean z = this.X;
        boolean z2 = this.Y;
        return new HP2(this.T, this.U, this.V, this.W, z, z2, (InterfaceC4174fU) obj).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) throws JSONException {
        XU xu = XU.O;
        int i = this.S;
        String str = this.T;
        if (i == 0) {
            Gg3.i(obj);
            if (ZS1.c(EP2.b, str)) {
                return AbstractC0094Ax.r("success", "message", NK.h(new StringBuilder("Ye same voice note '"), this.U, "' ko abhi bheja hi tha — dobara nahi bhej rahi (repeat rok diya)."), true);
            }
            this.S = 1;
            obj = UP2.e(this.V, this.U, this.W, this.X, this.Y, this);
            if (obj == xu) {
                return xu;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        }
        JSONObject jSONObject = (JSONObject) obj;
        if (!jSONObject.optBoolean("success") && EP2.a.a(C4133fJ2.b.get(), System.currentTimeMillis(), this.U) == null) {
            EP2.b.b(str);
        }
        return jSONObject;
    }
}
