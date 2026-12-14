package defpackage;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class IN0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ String S;
    public final /* synthetic */ JN0 T;
    public final /* synthetic */ String U;
    public final /* synthetic */ JSONObject V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IN0(String str, JN0 jn0, String str2, JSONObject jSONObject, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = str;
        this.T = jn0;
        this.U = str2;
        this.V = jSONObject;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((IN0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new IN0(this.S, this.T, this.U, this.V, interfaceC4174fU);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) throws JSONException {
        JSONObject jSONObjectOptJSONObject;
        Gg3.i(obj);
        String str = this.S;
        int iHashCode = str.hashCode();
        String str2 = this.U;
        JSONArray jSONArrayOptJSONArray = null;
        JN0 jn0 = this.T;
        int i = 0;
        if (iHashCode != -1640931664) {
            if (iHashCode != -1599633389) {
                if (iHashCode == 2098920495 && str.equals("linear_list_teams")) {
                    C0432Ed1 c0432Ed1 = JN0.d;
                    jn0.getClass();
                    JSONObject jSONObjectD = jn0.d(str2, "{ teams(first: 20) { nodes { id name key } } }", null);
                    if (jSONObjectD == null) {
                        return AbstractC0094Ax.r("success", "message", "Linear teams nahi mili.", false);
                    }
                    JSONObject jSONObjectOptJSONObject2 = jSONObjectD.optJSONObject("teams");
                    jSONArrayOptJSONArray = jSONObjectOptJSONObject2 != null ? jSONObjectOptJSONObject2.optJSONArray("nodes") : null;
                    if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() == 0) {
                        return AbstractC0094Ax.r("success", "message", "Koi team nahi mili.", false);
                    }
                    C3348cO0 c3348cO0 = new C3348cO0();
                    int length = jSONArrayOptJSONArray.length();
                    while (i < length) {
                        JSONObject jSONObjectOptJSONObject3 = jSONArrayOptJSONArray.optJSONObject(i);
                        if (jSONObjectOptJSONObject3 != null) {
                            c3348cO0.add(AbstractC1258Mc0.k(jSONObjectOptJSONObject3.optString("name"), " (", jSONObjectOptJSONObject3.optString("key"), ") — id: ", jSONObjectOptJSONObject3.optString("id")));
                        }
                        i++;
                    }
                    return AbstractC0094Ax.r("success", "message", "Linear teams:\n".concat(AbstractC6552oM.Q(AbstractC6820pM.c(c3348cO0), "\n", null, null, null, 62)), true);
                }
            } else if (str.equals("linear_my_issues")) {
                C0432Ed1 c0432Ed2 = JN0.d;
                jn0.getClass();
                JSONObject jSONObjectD2 = jn0.d(str2, "{ viewer { assignedIssues(first: 30, filter: { completedAt: { null: true } }) {\n    nodes { identifier title state { name } } } } }", null);
                if (jSONObjectD2 == null) {
                    return AbstractC0094Ax.r("success", "message", "Linear se issues nahi mile — API key check karo.", false);
                }
                JSONObject jSONObjectOptJSONObject4 = jSONObjectD2.optJSONObject("viewer");
                JSONArray jSONArrayOptJSONArray2 = (jSONObjectOptJSONObject4 == null || (jSONObjectOptJSONObject = jSONObjectOptJSONObject4.optJSONObject("assignedIssues")) == null) ? null : jSONObjectOptJSONObject.optJSONArray("nodes");
                if (jSONArrayOptJSONArray2 == null || jSONArrayOptJSONArray2.length() == 0) {
                    return AbstractC0094Ax.r("success", "message", "Linear pe tumhare naam koi pending issue nahi hai 🎉", true);
                }
                C3348cO0 c3348cO1 = new C3348cO0();
                int length2 = jSONArrayOptJSONArray2.length();
                while (i < length2) {
                    JSONObject jSONObjectOptJSONObject5 = jSONArrayOptJSONArray2.optJSONObject(i);
                    if (jSONObjectOptJSONObject5 != null) {
                        String strOptString = jSONObjectOptJSONObject5.optString("identifier");
                        String strOptString2 = jSONObjectOptJSONObject5.optString("title");
                        JSONObject jSONObjectOptJSONObject6 = jSONObjectOptJSONObject5.optJSONObject("state");
                        c3348cO1.add(AbstractC1258Mc0.k(strOptString, " ", strOptString2, " — ", jSONObjectOptJSONObject6 != null ? jSONObjectOptJSONObject6.optString("name") : jSONArrayOptJSONArray));
                    }
                    i++;
                    jSONArrayOptJSONArray = null;
                }
                return AbstractC0094Ax.r("success", "message", "Linear issues:\n".concat(AbstractC6552oM.Q(AbstractC6820pM.c(c3348cO1), "\n", null, null, null, 62)), true);
            }
        } else if (str.equals("linear_create_issue")) {
            JSONObject jSONObject = this.V;
            String string = jSONObject.getString("team_id");
            String string2 = jSONObject.getString("title");
            String strOptString3 = jSONObject.optString("body");
            C0432Ed1 c0432Ed3 = JN0.d;
            jn0.getClass();
            JSONObject jSONObject2 = new JSONObject();
            JSONObject jSONObjectQ = AbstractC0094Ax.q("teamId", string, "title", string2);
            if (!AbstractC8011tn2.o(strOptString3)) {
                jSONObjectQ.put("description", strOptString3);
            }
            JSONObject jSONObjectD3 = jn0.d(str2, "mutation Create($input: IssueCreateInput!) {\n  issueCreate(input: $input) { success issue { identifier url } }\n}", jSONObject2.put("input", jSONObjectQ));
            if (jSONObjectD3 == null) {
                return AbstractC0094Ax.r("success", "message", "Issue nahi bana — team id sahi hai?", false);
            }
            JSONObject jSONObjectOptJSONObject7 = jSONObjectD3.optJSONObject("issueCreate");
            JSONObject jSONObjectOptJSONObject8 = jSONObjectOptJSONObject7 != null ? jSONObjectOptJSONObject7.optJSONObject("issue") : null;
            return jSONObjectOptJSONObject8 == null ? AbstractC0094Ax.r("success", "message", "Issue nahi bana.", false) : AbstractC0094Ax.r("success", "message", AbstractC1258Mc0.j("Issue ", jSONObjectOptJSONObject8.optString("identifier"), " ban gaya ✅\n", jSONObjectOptJSONObject8.optString("url")), true);
        }
        return AbstractC0094Ax.r("success", "message", "Unknown tool: ".concat(str), false);
    }
}
