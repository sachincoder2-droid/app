package defpackage;

import android.content.Context;
import java.util.ArrayList;
import java.util.Base64;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: Jl0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0983Jl0 extends AbstractC0775Hl0 {
    public final List b;

    public C0983Jl0(Context context) {
        super(context);
        this.b = AbstractC6820pM.i("github_list_repos", "github_read_file", "github_write_file", "github_edit_file", "github_delete_file", "github_search_code", "github_list_issues", "github_read_issue", "github_create_issue", "github_comment_issue", "github_close_issue");
    }

    public static JSONObject e(C0359Dl0 c0359Dl0, String str, String str2, String str3, String str4, String str5, String str6) throws JSONException {
        JSONObject jSONObjectJ = AbstractC6079mb1.j("message", str6);
        jSONObjectJ.put("content", Base64.getEncoder().encodeToString(str3.getBytes(SD.a)));
        if (str4 != null) {
            jSONObjectJ.put("sha", str4);
        }
        if (!AbstractC8011tn2.o(str5)) {
            jSONObjectJ.put("branch", str5);
        }
        C0432Ed1 c0432Ed1 = C8537vl0.b;
        String strJ = AbstractC1258Mc0.j("/repos/", str, "/contents/", C0675Gm0.A(str2));
        String str7 = str + "/" + str2;
        c0359Dl0.getClass();
        return new JSONObject(C0359Dl0.b(c0359Dl0.a.g("PUT", strJ, jSONObjectJ.toString()), str7));
    }

    public static String f(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("commit");
        if (jSONObjectOptJSONObject == null) {
            return "commit ho gaya";
        }
        String strOptString = jSONObjectOptJSONObject.optString("html_url");
        String str = null;
        if (strOptString == null || !(!AbstractC8011tn2.o(strOptString)) || strOptString.equals("null")) {
            strOptString = null;
        }
        String strOptString2 = jSONObjectOptJSONObject.optString("sha");
        if (strOptString2 != null && (!AbstractC8011tn2.o(strOptString2)) && !strOptString2.equals("null")) {
            str = strOptString2;
        }
        if (str == null) {
            str = "";
        }
        return AbstractC6079mb1.e("commit ", AbstractC5868ln2.p0(7, str), strOptString != null ? "\n".concat(strOptString) : "");
    }

    public static String g(String str, String str2, String str3) {
        C0432Ed1 c0432Ed1 = C8537vl0.b;
        return AbstractC6079mb1.f("/repos/", str, "/contents/", C0675Gm0.A(str2), AbstractC8011tn2.o(str3) ^ true ? "?ref=".concat(C0675Gm0.z(str3)) : "");
    }

    public static String h(JSONObject jSONObject) {
        String strOptString;
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("labels");
        if (jSONArrayOptJSONArray == null) {
            return "";
        }
        ZB0 zb0O = AbstractC9316yf3.o(0, jSONArrayOptJSONArray.length());
        ArrayList arrayList = new ArrayList();
        YB0 it = zb0O.iterator();
        while (it.Q) {
            JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(it.a());
            String str = null;
            if (jSONObjectOptJSONObject != null && (strOptString = jSONObjectOptJSONObject.optString("name")) != null && (!AbstractC8011tn2.o(strOptString))) {
                str = strOptString;
            }
            if (str != null) {
                arrayList.add(str);
            }
        }
        return AbstractC6552oM.Q(arrayList, ", ", null, null, null, 62);
    }

    @Override // defpackage.InterfaceC3035bC2
    public final List a() {
        return this.b;
    }

    @Override // defpackage.InterfaceC3035bC2
    public final Object b(String str, JSONObject jSONObject, InterfaceC4174fU interfaceC4174fU) {
        return d(new C0879Il0(str, this, jSONObject, null), interfaceC4174fU);
    }

    @Override // defpackage.InterfaceC3035bC2
    public final List c() {
        return AbstractC6820pM.i(C7854tC2.a("github_list_repos"), C7854tC2.a("github_read_file"), C7854tC2.a("github_write_file"), C7854tC2.a("github_edit_file"), C7854tC2.a("github_delete_file"), C7854tC2.a("github_search_code"), C7854tC2.a("github_list_issues"), C7854tC2.a("github_read_issue"), C7854tC2.a("github_create_issue"), C7854tC2.a("github_comment_issue"), C7854tC2.a("github_close_issue"));
    }
}
