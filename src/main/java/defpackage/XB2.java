package defpackage;

import java.net.URLEncoder;
import java.nio.charset.Charset;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class XB2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ String S;
    public final /* synthetic */ YB2 T;
    public final /* synthetic */ String U;
    public final /* synthetic */ JSONObject V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XB2(String str, YB2 yb2, String str2, JSONObject jSONObject, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = str;
        this.T = yb2;
        this.U = str2;
        this.V = jSONObject;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((XB2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new XB2(this.S, this.T, this.U, this.V, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) throws JSONException {
        String str;
        Object nu1;
        Object nu2;
        Gg3.i(obj);
        String str2 = this.S;
        int iHashCode = str2.hashCode();
        String str3 = this.U;
        YB2 yb2 = this.T;
        JSONObject jSONObject = this.V;
        if (iHashCode == -1271024048) {
            str = "message";
            if (str2.equals("todoist_complete_task")) {
                String string = jSONObject.getString("task_id");
                C0432Ed1 c0432Ed1 = YB2.d;
                yb2.getClass();
                KT1 kt1D = YB2.d("https://api.todoist.com/rest/v2/tasks/" + AbstractC8011tn2.r(URLEncoder.encode(string, "UTF-8"), "+", "%20", false) + "/close", str3);
                Charset charset = SD.a;
                C0432Ed1 c0432Ed1D = YB2.d;
                if (c0432Ed1D != null) {
                    Charset charsetA = c0432Ed1D.a(null);
                    if (charsetA == null) {
                        Pattern pattern = C0432Ed1.d;
                        c0432Ed1D = AbstractC6494o8.d(c0432Ed1D, "; charset=utf-8");
                    } else {
                        charset = charsetA;
                    }
                }
                byte[] bytes = "".getBytes(charset);
                int length = bytes.length;
                AbstractC5471kJ2.c(bytes.length, 0, length);
                kt1D.d("POST", new NT1(c0432Ed1D, length, bytes, 0));
                NY nyB = AbstractC7163qd3.b(yb2.b, kt1D.a());
                return nyB.A() ? AbstractC0094Ax.r("success", str, "Task complete mark kar diya ✅", true) : YB2.e(nyB, string, true);
            }
        } else if (iHashCode == -817596088) {
            str = "message";
            if (str2.equals("todoist_list_tasks")) {
                String strOptString = jSONObject.optString("filter");
                if (AbstractC8011tn2.o(strOptString)) {
                    strOptString = "today | overdue";
                }
                String str4 = strOptString;
                C0432Ed1 c0432Ed2 = YB2.d;
                yb2.getClass();
                NY nyB2 = AbstractC7163qd3.b(yb2.b, YB2.d("https://api.todoist.com/rest/v2/tasks?filter=".concat(AbstractC8011tn2.r(URLEncoder.encode(str4, "UTF-8"), "+", "%20", false)), str3).a());
                if (!nyB2.A()) {
                    return YB2.e(nyB2, "", false);
                }
                try {
                    String str5 = (String) nyB2.Q;
                    if (str5 == null) {
                        str5 = "";
                    }
                    nu1 = new JSONArray(str5);
                } catch (Throwable th) {
                    nu1 = new NU1(th);
                }
                if (nu1 instanceof NU1) {
                    nu1 = null;
                }
                JSONArray jSONArray = (JSONArray) nu1;
                if (jSONArray == null) {
                    JSONObject jSONObjectR = AbstractC0094Ax.r("success", str, "Todoist ka jawab samajh nahi aaya.", false);
                    if (AbstractC8011tn2.o("error")) {
                        return jSONObjectR;
                    }
                    jSONObjectR.put("_reason", "error");
                    return jSONObjectR;
                }
                if (jSONArray.length() == 0) {
                    return AbstractC0094Ax.r("success", str, AbstractC6079mb1.e("'", str4, "' me kuch bhi pending nahi hai 🎉"), true);
                }
                C3348cO0 c3348cO0 = new C3348cO0();
                int length2 = jSONArray.length();
                for (int i = 0; i < length2; i++) {
                    JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                    if (jSONObjectOptJSONObject != null) {
                        JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("due");
                        String strOptString2 = jSONObjectOptJSONObject2 != null ? jSONObjectOptJSONObject2.optString("string") : null;
                        if (strOptString2 == null) {
                            strOptString2 = "";
                        }
                        c3348cO0.add(AbstractC1258Mc0.k(jSONObjectOptJSONObject.optString("content"), AbstractC8011tn2.o(strOptString2) ^ true ? " — ".concat(strOptString2) : "", " (id: ", jSONObjectOptJSONObject.optString("id"), ")"));
                    }
                }
                return AbstractC0094Ax.r("success", str, AbstractC1258Mc0.j("Todoist (", str4, "):\n", AbstractC6552oM.Q(AbstractC6820pM.c(c3348cO0), "\n", null, null, null, 62)), true);
            }
        } else {
            if (iHashCode == 1229616574 && str2.equals("todoist_add_task")) {
                String string2 = jSONObject.getString("content");
                String strOptString3 = jSONObject.optString("due");
                String strOptString4 = jSONObject.optString("priority");
                C0432Ed1 c0432Ed3 = YB2.d;
                yb2.getClass();
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("content", string2);
                if (!AbstractC8011tn2.o(strOptString3)) {
                    jSONObject2.put("due_string", strOptString3);
                }
                Integer numJ = AbstractC7743sn2.j(10, strOptString4);
                if (numJ != null) {
                    int iIntValue = numJ.intValue();
                    if (1 > iIntValue || iIntValue >= 5) {
                        numJ = null;
                    }
                    if (numJ != null) {
                        jSONObject2.put("priority", numJ.intValue());
                    }
                }
                KT1 kt1D2 = YB2.d("https://api.todoist.com/rest/v2/tasks", str3);
                String string3 = jSONObject2.toString();
                Charset charset2 = SD.a;
                C0432Ed1 c0432Ed1D2 = YB2.d;
                if (c0432Ed1D2 != null) {
                    Charset charsetA2 = c0432Ed1D2.a(null);
                    if (charsetA2 == null) {
                        Pattern pattern2 = C0432Ed1.d;
                        c0432Ed1D2 = AbstractC6494o8.d(c0432Ed1D2, "; charset=utf-8");
                    } else {
                        charset2 = charsetA2;
                    }
                }
                byte[] bytes2 = string3.getBytes(charset2);
                int length3 = bytes2.length;
                AbstractC5471kJ2.c(bytes2.length, 0, length3);
                kt1D2.d("POST", new NT1(c0432Ed1D2, length3, bytes2, 0));
                NY nyB3 = AbstractC7163qd3.b(yb2.b, kt1D2.a());
                if (!nyB3.A()) {
                    return YB2.e(nyB3, string2, false);
                }
                try {
                    String str6 = (String) nyB3.Q;
                    if (str6 == null) {
                        str6 = "";
                    }
                    nu2 = new JSONObject(str6);
                } catch (Throwable th2) {
                    nu2 = new NU1(th2);
                }
                Object obj2 = nu2;
                if (obj2 instanceof NU1) {
                    obj2 = null;
                }
                JSONObject jSONObject3 = (JSONObject) obj2;
                if (jSONObject3 == null) {
                    return AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("Todoist me add kar diya: '", string2, "'"), true);
                }
                JSONObject jSONObjectOptJSONObject3 = jSONObject3.optJSONObject("due");
                String strOptString5 = jSONObjectOptJSONObject3 != null ? jSONObjectOptJSONObject3.optString("string") : null;
                if (strOptString5 == null) {
                    strOptString5 = "";
                }
                return AbstractC0094Ax.r("success", "message", AbstractC1258Mc0.j("Todoist me add kar diya: '", string2, "'", AbstractC8011tn2.o(strOptString5) ^ true ? AbstractC6079mb1.e(" (", strOptString5, ")") : ""), true);
            }
            str = "message";
        }
        return AbstractC0094Ax.r("success", str, "Unknown tool: ".concat(str2), false);
    }
}
