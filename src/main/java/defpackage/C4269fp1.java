package defpackage;

import android.content.Context;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: fp1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4269fp1 implements InterfaceC3035bC2 {
    public static final C0432Ed1 d;
    public final Context a;
    public final C4273fq1 b;
    public final List c;

    static {
        Pattern pattern = C0432Ed1.d;
        d = AbstractC2983b13.b("application/json");
    }

    public C4269fp1(Context context) {
        this.a = context;
        C4005eq1 c4005eq1 = new C4005eq1();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        c4005eq1.b(15L, timeUnit);
        this.b = AbstractC0094Ax.c(c4005eq1, 25L, timeUnit, c4005eq1);
        this.c = AbstractC6820pM.i("notion_search", "notion_read_page", "notion_create_page", "notion_append_text");
    }

    public static KT1 d(String str, String str2) {
        KT1 kt1F = AbstractC6494o8.f(str);
        kt1F.c.g("Authorization", "Bearer ".concat(str2));
        kt1F.c.g("Notion-Version", "2022-06-28");
        kt1F.c.g("Content-Type", "application/json");
        return kt1F;
    }

    public static JSONObject e(NY ny, String str) {
        Object nu1;
        String str2;
        int iZ = ny.z();
        Integer num = (Integer) ny.P;
        int iIntValue = num != null ? num.intValue() : 0;
        try {
            String str3 = (String) ny.Q;
            if (str3 == null) {
                str3 = "";
            }
            nu1 = new JSONObject(str3).optString("message");
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        if (nu1 instanceof NU1) {
            nu1 = null;
        }
        String str4 = (String) nu1;
        String strF = H53.f(2, iZ, str, iIntValue, str4 == null ? "" : str4, false, 32);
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

    public static String f(JSONArray jSONArray) {
        if (jSONArray == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
            String strOptString = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optString("plain_text") : null;
            if (strOptString == null) {
                strOptString = "";
            }
            sb.append(strOptString);
        }
        return sb.toString();
    }

    public static JSONArray g(String str) throws JSONException {
        List listE0 = AbstractC5868ln2.e0(AbstractC5868ln2.s0(str).toString(), new String[]{"\n\n"});
        ArrayList<String> arrayList = new ArrayList();
        for (Object obj : listE0) {
            if (!AbstractC8011tn2.o((String) obj)) {
                arrayList.add(obj);
            }
        }
        JSONArray jSONArray = new JSONArray();
        for (String str2 : arrayList) {
            JSONObject jSONObjectQ = AbstractC0094Ax.q("object", "block", "type", "paragraph");
            jSONObjectQ.put("paragraph", new JSONObject().put("rich_text", new JSONArray().put(j(AbstractC5868ln2.s0(str2).toString()))));
            jSONArray.put(jSONObjectQ);
        }
        if (jSONArray.length() == 0) {
            JSONObject jSONObjectQ2 = AbstractC0094Ax.q("object", "block", "type", "paragraph");
            jSONObjectQ2.put("paragraph", new JSONObject().put("rich_text", new JSONArray().put(j(AbstractC5868ln2.s0(str).toString()))));
            jSONArray.put(jSONObjectQ2);
        }
        return jSONArray;
    }

    public static JSONObject h(NY ny) {
        Object nu1;
        try {
            String str = (String) ny.Q;
            if (str == null) {
                str = "";
            }
            nu1 = new JSONObject(str);
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        if (nu1 instanceof NU1) {
            nu1 = null;
        }
        return (JSONObject) nu1;
    }

    public static JSONObject j(String str) throws JSONException {
        JSONObject jSONObjectJ = AbstractC6079mb1.j("type", "text");
        jSONObjectJ.put("text", new JSONObject().put("content", AbstractC5868ln2.p0(1990, str)));
        return jSONObjectJ;
    }

    @Override // defpackage.InterfaceC3035bC2
    public final List a() {
        return this.c;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.InterfaceC3035bC2
    public final Object b(String str, JSONObject jSONObject, InterfaceC4174fU interfaceC4174fU) {
        C3733dp1 c3733dp1;
        C4269fp1 c4269fp1;
        String str2;
        JSONObject jSONObject2;
        if (interfaceC4174fU instanceof C3733dp1) {
            c3733dp1 = (C3733dp1) interfaceC4174fU;
            int i = c3733dp1.W;
            if ((i & Integer.MIN_VALUE) != 0) {
                c3733dp1.W = i - Integer.MIN_VALUE;
            } else {
                c3733dp1 = new C3733dp1(this, interfaceC4174fU);
            }
        } else {
            c3733dp1 = new C3733dp1(this, interfaceC4174fU);
        }
        Object objA = c3733dp1.U;
        XU xu = XU.O;
        int i2 = c3733dp1.W;
        if (i2 != 0) {
            if (i2 == 1) {
                JSONObject jSONObject3 = c3733dp1.T;
                String str3 = c3733dp1.S;
                C4269fp1 c4269fp2 = c3733dp1.R;
                Gg3.i(objA);
                str2 = str3;
                jSONObject2 = jSONObject3;
                c4269fp1 = c4269fp2;
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(objA);
            }
        }
        Gg3.i(objA);
        C8179uR c8179uRI = C8179uR.c.I(this.a);
        c3733dp1.R = this;
        c3733dp1.S = str;
        c3733dp1.T = jSONObject;
        c3733dp1.W = 1;
        objA = c8179uRI.a("notion", c3733dp1);
        if (objA == xu) {
            return xu;
        }
        c4269fp1 = this;
        str2 = str;
        jSONObject2 = jSONObject;
        String str4 = (String) objA;
        if (str4 == null) {
            return AbstractC0094Ax.r("success", "message", "Notion connect nahi hai. Settings → Connectors se Notion link kar do.", false);
        }
        ExecutorC8203uX executorC8203uX = AbstractC5651l00.b;
        C4001ep1 c4001ep1 = new C4001ep1(str2, c4269fp1, str4, jSONObject2, null);
        c3733dp1.R = null;
        c3733dp1.S = null;
        c3733dp1.T = null;
        c3733dp1.W = 2;
        objA = AbstractC5030if3.h(executorC8203uX, c4001ep1, c3733dp1);
        return objA == xu ? xu : objA;
    }

    @Override // defpackage.InterfaceC3035bC2
    public final List c() {
        return AbstractC6820pM.i(C7854tC2.a("notion_search"), C7854tC2.a("notion_read_page"), C7854tC2.a("notion_create_page"), C7854tC2.a("notion_append_text"));
    }

    public final NY i(String str, String str2, String str3, JSONObject jSONObject) {
        KT1 kt1D = d(str2, str3);
        String string = jSONObject.toString();
        Charset charset = SD.a;
        C0432Ed1 c0432Ed1D = d;
        if (c0432Ed1D != null) {
            Charset charsetA = c0432Ed1D.a(null);
            if (charsetA == null) {
                Pattern pattern = C0432Ed1.d;
                c0432Ed1D = AbstractC6494o8.d(c0432Ed1D, "; charset=utf-8");
            } else {
                charset = charsetA;
            }
        }
        byte[] bytes = string.getBytes(charset);
        int length = bytes.length;
        AbstractC5471kJ2.c(bytes.length, 0, length);
        kt1D.d(str, new NT1(c0432Ed1D, length, bytes, 0));
        return AbstractC7163qd3.b(this.b, kt1D.a());
    }
}
