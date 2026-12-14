package defpackage;

import java.util.Base64;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: mm0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6130mm0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ String S;
    public final /* synthetic */ C6398nm0 T;
    public final /* synthetic */ String U;
    public final /* synthetic */ JSONObject V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6130mm0(String str, C6398nm0 c6398nm0, String str2, JSONObject jSONObject, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = str;
        this.T = c6398nm0;
        this.U = str2;
        this.V = jSONObject;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C6130mm0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C6130mm0(this.S, this.T, this.U, this.V, interfaceC4174fU);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) throws JSONException {
        Object nu1;
        String str;
        String str2;
        Gg3.i(obj);
        String str3 = this.S;
        int iHashCode = str3.hashCode();
        String str4 = "title";
        String str5 = this.U;
        String str6 = "iid";
        C6398nm0 c6398nm0 = this.T;
        JSONObject jSONObject = this.V;
        switch (iHashCode) {
            case -1963384550:
                if (str3.equals("gitlab_create_issue")) {
                    String string = jSONObject.getString("project");
                    String string2 = jSONObject.getString(str4);
                    String strOptString = jSONObject.optString("body");
                    C0432Ed1 c0432Ed1 = C6398nm0.d;
                    c6398nm0.getClass();
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put(str4, string2);
                    if (!AbstractC8011tn2.o(strOptString)) {
                        jSONObject2.put("description", strOptString);
                    }
                    JSONObject jSONObjectJ = c6398nm0.j("POST", AbstractC6079mb1.e("https://gitlab.com/api/v4/projects/", C6398nm0.i(string), "/issues"), str5, jSONObject2);
                    return jSONObjectJ == null ? AbstractC0094Ax.r("success", "message", "Issue nahi bana — token ko `api` scope chahiye.", false) : AbstractC0094Ax.r("success", "message", AbstractC6079mb1.c(jSONObjectJ.optInt(str6), "Issue #", " ban gaya ✅\n", jSONObjectJ.optString("web_url")), true);
                }
                break;
            case -483530815:
                if (str3.equals("gitlab_read_file")) {
                    String string3 = jSONObject.getString("project");
                    String string4 = jSONObject.getString("path");
                    String strOptString2 = jSONObject.optString("branch");
                    C0432Ed1 c0432Ed2 = C6398nm0.d;
                    c6398nm0.getClass();
                    if (AbstractC8011tn2.o(strOptString2) && (strOptString2 = c6398nm0.e(str5, string3)) == null) {
                        strOptString2 = "main";
                    }
                    String strI = C6398nm0.i(string3);
                    String strF = C6398nm0.f(string4);
                    String strF2 = C6398nm0.f(strOptString2);
                    StringBuilder sbN = AbstractC0094Ax.n("https://gitlab.com/api/v4/projects/", strI, "/repository/files/", strF, "?ref=");
                    sbN.append(strF2);
                    JSONObject jSONObjectG = c6398nm0.g(sbN.toString(), str5);
                    if (jSONObjectG == null) {
                        StringBuilder sbC = AbstractC2868ab2.c(string3, " me '", string4, "' nahi mila (", strOptString2);
                        sbC.append(" branch pe).");
                        return AbstractC0094Ax.r("success", "message", sbC.toString(), false);
                    }
                    try {
                        nu1 = new String(Base64.getMimeDecoder().decode(jSONObjectG.optString("content")), SD.a);
                        break;
                    } catch (Throwable th) {
                        nu1 = new NU1(th);
                    }
                    String str7 = (String) (nu1 instanceof NU1 ? null : nu1);
                    return str7 == null ? AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("'", string4, "' binary lag rahi hai."), false) : AbstractC0094Ax.r("success", "message", AbstractC1258Mc0.k(string3, "/", string4, ":\n\n", str7), true);
                }
                break;
            case 330176439:
                if (str3.equals("gitlab_list_issues")) {
                    String string5 = jSONObject.getString("project");
                    String strOptString3 = jSONObject.optString("state");
                    if (AbstractC8011tn2.o(strOptString3)) {
                        strOptString3 = "opened";
                    }
                    C0432Ed1 c0432Ed3 = C6398nm0.d;
                    c6398nm0.getClass();
                    JSONArray jSONArrayH = c6398nm0.h(AbstractC6079mb1.f("https://gitlab.com/api/v4/projects/", C6398nm0.i(string5), "/issues?state=", C6398nm0.f(strOptString3), "&per_page=30"), str5);
                    if (jSONArrayH == null) {
                        return AbstractC0094Ax.r("success", "message", string5.concat(" ke issues nahi mile."), false);
                    }
                    if (jSONArrayH.length() == 0) {
                        return AbstractC0094Ax.r("success", "message", AbstractC7055qD2.k(string5, " me koi ", strOptString3, " issue nahi hai."), true);
                    }
                    C3348cO0 c3348cO0 = new C3348cO0();
                    int length = jSONArrayH.length();
                    int i = 0;
                    while (i < length) {
                        JSONObject jSONObjectOptJSONObject = jSONArrayH.optJSONObject(i);
                        if (jSONObjectOptJSONObject == null) {
                            str2 = str4;
                            str = str6;
                        } else {
                            str = str6;
                            int iOptInt = jSONObjectOptJSONObject.optInt(str);
                            str2 = str4;
                            String strOptString4 = jSONObjectOptJSONObject.optString(str2);
                            String strOptString5 = jSONObjectOptJSONObject.optString("state");
                            StringBuilder sbK = AbstractC0094Ax.k("#", iOptInt, " ", strOptString4, " — ");
                            sbK.append(strOptString5);
                            c3348cO0.add(sbK.toString());
                        }
                        i++;
                        str6 = str;
                        str4 = str2;
                    }
                    return AbstractC0094Ax.r("success", "message", NK.g(string5, " issues:\n", AbstractC6552oM.Q(AbstractC6820pM.c(c3348cO0), "\n", null, null, null, 62)), true);
                }
                break;
            case 1723730976:
                if (str3.equals("gitlab_write_file")) {
                    String string6 = jSONObject.getString("project");
                    String string7 = jSONObject.getString("path");
                    String string8 = jSONObject.getString("content");
                    String strOptString6 = jSONObject.optString("message");
                    if (AbstractC8011tn2.o(strOptString6)) {
                        strOptString6 = "Update via Maya";
                    }
                    String strOptString7 = jSONObject.optString("branch");
                    C0432Ed1 c0432Ed4 = C6398nm0.d;
                    c6398nm0.getClass();
                    if (string8.length() == 0) {
                        JSONObject jSONObjectR = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("'", string7, "' ke liye 'content' khaali aaya — khaali file commit nahi karungi. Poora content bhejo (multi-line ho to run_tool me text_arg='content' + text)."), false);
                        if (AbstractC8011tn2.o("needs_input")) {
                            return jSONObjectR;
                        }
                        jSONObjectR.put("_reason", "needs_input");
                        return jSONObjectR;
                    }
                    if (AbstractC8011tn2.o(strOptString7) && (strOptString7 = c6398nm0.e(str5, string6)) == null) {
                        strOptString7 = "main";
                    }
                    String strJ = AbstractC1258Mc0.j("https://gitlab.com/api/v4/projects/", C6398nm0.i(string6), "/repository/files/", C6398nm0.f(string7));
                    JSONObject jSONObjectQ = AbstractC0094Ax.q("branch", strOptString7, "content", string8);
                    jSONObjectQ.put("commit_message", strOptString6);
                    JSONObject jSONObjectJ2 = c6398nm0.j("PUT", strJ, str5, jSONObjectQ);
                    Object objJ = jSONObjectJ2 == null ? c6398nm0.j("POST", strJ, str5, jSONObjectQ) : null;
                    if (jSONObjectJ2 == null && objJ == null) {
                        return AbstractC0094Ax.r("success", "message", "Commit nahi hua — token ko `api` scope chahiye, `read_api` se write nahi hota.", false);
                    }
                    return AbstractC0094Ax.r("success", "message", AbstractC1329Mu.i(" ✅ (branch ", strOptString7, ")", AbstractC2868ab2.c(string6, "/", string7, " ", jSONObjectJ2 != null ? "update ho gaya" : "ban gaya")), true);
                }
                break;
            case 2069525047:
                if (str3.equals("gitlab_list_projects")) {
                    String strOptString8 = jSONObject.optString("query");
                    C0432Ed1 c0432Ed5 = C6398nm0.d;
                    c6398nm0.getClass();
                    JSONArray jSONArrayH2 = c6398nm0.h("https://gitlab.com/api/v4/projects?membership=true&order_by=last_activity_at&per_page=50" + (AbstractC8011tn2.o(strOptString8) ^ true ? "&search=".concat(C6398nm0.f(strOptString8)) : ""), str5);
                    if (jSONArrayH2 == null) {
                        return AbstractC0094Ax.r("success", "message", "GitLab se projects nahi mile.", false);
                    }
                    if (jSONArrayH2.length() == 0) {
                        return AbstractC0094Ax.r("success", "message", "Koi project nahi mila.", false);
                    }
                    C3348cO0 c3348cO1 = new C3348cO0();
                    int length2 = jSONArrayH2.length();
                    for (int i2 = 0; i2 < length2; i2++) {
                        JSONObject jSONObjectOptJSONObject2 = jSONArrayH2.optJSONObject(i2);
                        if (jSONObjectOptJSONObject2 != null) {
                            c3348cO1.add(jSONObjectOptJSONObject2.optString("path_with_namespace") + " (id: " + jSONObjectOptJSONObject2.optInt("id") + ")");
                        }
                    }
                    return AbstractC0094Ax.r("success", "message", "GitLab projects:\n".concat(AbstractC6552oM.Q(AbstractC6820pM.c(c3348cO1), "\n", null, null, null, 62)), true);
                }
                break;
        }
        return AbstractC0094Ax.r("success", "message", "Unknown tool: ".concat(str3), false);
    }
}
