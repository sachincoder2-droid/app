package defpackage;

import android.content.Context;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class YB2 implements InterfaceC3035bC2 {
    public static final C0432Ed1 d;
    public final Context a;
    public final C4273fq1 b;
    public final List c;

    static {
        Pattern pattern = C0432Ed1.d;
        d = AbstractC2983b13.b("application/json");
    }

    public YB2(Context context) {
        this.a = context;
        C4005eq1 c4005eq1 = new C4005eq1();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        c4005eq1.b(15L, timeUnit);
        this.b = AbstractC0094Ax.c(c4005eq1, 20L, timeUnit, c4005eq1);
        this.c = AbstractC6820pM.i("todoist_add_task", "todoist_list_tasks", "todoist_complete_task");
    }

    public static KT1 d(String str, String str2) {
        KT1 kt1F = AbstractC6494o8.f(str);
        kt1F.c.g("Authorization", "Bearer ".concat(str2));
        return kt1F;
    }

    public static JSONObject e(NY ny, String str, boolean z) throws JSONException {
        String str2;
        int iZ = ny.z();
        Integer num = (Integer) ny.P;
        String strF = H53.f(1, iZ, str, num != null ? num.intValue() : 0, null, z, 16);
        switch (AbstractC0094Ax.C(iZ)) {
            case 0:
                str2 = "unreachable";
                break;
            case 1:
            case 2:
                str2 = "unauthorized";
                break;
            case 3:
                str2 = "not_found";
                break;
            case 4:
                str2 = "rate_limited";
                break;
            case 5:
            case 7:
                str2 = "error";
                break;
            case 6:
                str2 = "server_down";
                break;
            default:
                throw new C6288nN();
        }
        JSONObject jSONObjectR = AbstractC0094Ax.r("success", "message", strF, false);
        if (!AbstractC8011tn2.o(str2)) {
            jSONObjectR.put("_reason", str2);
        }
        return jSONObjectR;
    }

    @Override // defpackage.InterfaceC3035bC2
    public final List a() {
        return this.c;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.InterfaceC3035bC2
    public final Object b(String str, JSONObject jSONObject, InterfaceC4174fU interfaceC4174fU) {
        WB2 wb2;
        YB2 yb2;
        String str2;
        JSONObject jSONObject2;
        if (interfaceC4174fU instanceof WB2) {
            wb2 = (WB2) interfaceC4174fU;
            int i = wb2.W;
            if ((i & Integer.MIN_VALUE) != 0) {
                wb2.W = i - Integer.MIN_VALUE;
            } else {
                wb2 = new WB2(this, interfaceC4174fU);
            }
        } else {
            wb2 = new WB2(this, interfaceC4174fU);
        }
        Object objA = wb2.U;
        XU xu = XU.O;
        int i2 = wb2.W;
        if (i2 != 0) {
            if (i2 == 1) {
                JSONObject jSONObject3 = wb2.T;
                String str3 = wb2.S;
                YB2 yb3 = wb2.R;
                Gg3.i(objA);
                str2 = str3;
                jSONObject2 = jSONObject3;
                yb2 = yb3;
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(objA);
            }
        }
        Gg3.i(objA);
        C8179uR c8179uRI = C8179uR.c.I(this.a);
        wb2.R = this;
        wb2.S = str;
        wb2.T = jSONObject;
        wb2.W = 1;
        objA = c8179uRI.a("todoist", wb2);
        if (objA == xu) {
            return xu;
        }
        yb2 = this;
        str2 = str;
        jSONObject2 = jSONObject;
        String str4 = (String) objA;
        if (str4 == null) {
            return AbstractC0094Ax.r("success", "message", "Todoist connect nahi hai. Settings → Connectors se token daal do.", false);
        }
        ExecutorC8203uX executorC8203uX = AbstractC5651l00.b;
        XB2 xb2 = new XB2(str2, yb2, str4, jSONObject2, null);
        wb2.R = null;
        wb2.S = null;
        wb2.T = null;
        wb2.W = 2;
        objA = AbstractC5030if3.h(executorC8203uX, xb2, wb2);
        return objA == xu ? xu : objA;
    }

    @Override // defpackage.InterfaceC3035bC2
    public final List c() {
        return AbstractC6820pM.i(C7854tC2.a("todoist_add_task"), C7854tC2.a("todoist_list_tasks"), C7854tC2.a("todoist_complete_task"));
    }
}
