package defpackage;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: lU2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5783lU2 extends AbstractC2352Wp2 implements InterfaceC0139Bi0 {
    public int S;
    public final /* synthetic */ C7658sU2 T;
    public final /* synthetic */ String U;
    public final /* synthetic */ String V;
    public final /* synthetic */ String W;
    public final /* synthetic */ boolean X;
    public final /* synthetic */ C5778lT1 Y;
    public final /* synthetic */ boolean Z;
    public final /* synthetic */ boolean a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5783lU2(C7658sU2 c7658sU2, String str, String str2, String str3, boolean z, C5778lT1 c5778lT1, boolean z2, boolean z3, InterfaceC4174fU interfaceC4174fU) {
        super(1, interfaceC4174fU);
        this.T = c7658sU2;
        this.U = str;
        this.V = str2;
        this.W = str3;
        this.X = z;
        this.Y = c5778lT1;
        this.Z = z2;
        this.a0 = z3;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        boolean z = this.Z;
        boolean z2 = this.a0;
        return new C5783lU2(this.T, this.U, this.V, this.W, this.X, this.Y, z, z2, (InterfaceC4174fU) obj).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) throws JSONException {
        XU xu = XU.O;
        int i = this.S;
        String str = this.U;
        C7658sU2 c7658sU2 = this.T;
        if (i == 0) {
            Gg3.i(obj);
            if (ZS1.c(c7658sU2.i, str)) {
                return AbstractC0094Ax.r("success", "message", NK.h(new StringBuilder("Ye same message '"), this.V, "' ko abhi bheja hi tha — dobara nahi bhej rahi (repeat rok diya)."), true);
            }
            this.S = 1;
            obj = C7658sU2.e(this.T, this.V, this.W, this.X, this.Y, this.Z, this.a0, this);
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
        if (!jSONObject.optBoolean("success")) {
            c7658sU2.i.b(str);
        }
        return jSONObject;
    }
}
