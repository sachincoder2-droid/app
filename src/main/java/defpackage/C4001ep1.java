package defpackage;

import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: ep1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4001ep1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ String S;
    public final /* synthetic */ C4269fp1 T;
    public final /* synthetic */ String U;
    public final /* synthetic */ JSONObject V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4001ep1(String str, C4269fp1 c4269fp1, String str2, JSONObject jSONObject, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = str;
        this.T = c4269fp1;
        this.U = str2;
        this.V = jSONObject;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C4001ep1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C4001ep1(this.S, this.T, this.U, this.V, interfaceC4174fU);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) throws JSONException {
        JSONObject jSONObjectR;
        int i;
        String str;
        String str2;
        String str3;
        Gg3.i(obj);
        String str4 = this.S;
        int iHashCode = str4.hashCode();
        String str5 = this.U;
        C4269fp1 c4269fp1 = this.T;
        String str6 = "title";
        String str7 = "type";
        String str8 = "properties";
        JSONObject jSONObject = this.V;
        switch (iHashCode) {
            case -1436297464:
                if (str4.equals("notion_create_page")) {
                    String string = jSONObject.getString("parent_page_id");
                    String string2 = jSONObject.getString(str6);
                    String strOptString = jSONObject.optString("content");
                    C0432Ed1 c0432Ed1 = C4269fp1.d;
                    c4269fp1.getClass();
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("parent", new JSONObject().put("page_id", AbstractC5868ln2.t0(AbstractC5868ln2.s0(string).toString(), '\"')));
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.put(str6, new JSONObject().put(str6, new JSONArray().put(C4269fp1.j(string2))));
                    jSONObject2.put(str8, jSONObject3);
                    if (!AbstractC8011tn2.o(strOptString)) {
                        jSONObject2.put("children", C4269fp1.g(strOptString));
                    }
                    NY nyI = c4269fp1.i("POST", "https://api.notion.com/v1/pages", str5, jSONObject2);
                    if (nyI.A()) {
                        JSONObject jSONObjectH = C4269fp1.h(nyI);
                        String strOptString2 = jSONObjectH != null ? jSONObjectH.optString("url") : null;
                        jSONObjectR = AbstractC0094Ax.r("success", "message", AbstractC1258Mc0.j("'", string2, "' page ban gaya ✅\n", strOptString2 == null ? "" : strOptString2), true);
                    } else {
                        jSONObjectR = C4269fp1.e(nyI, string2);
                    }
                    return jSONObjectR;
                }
                break;
            case -1002816466:
                if (str4.equals("notion_read_page")) {
                    String string3 = jSONObject.getString("page_id");
                    C0432Ed1 c0432Ed2 = C4269fp1.d;
                    c4269fp1.getClass();
                    NY nyB = AbstractC7163qd3.b(c4269fp1.b, C4269fp1.d("https://api.notion.com/v1/blocks/" + AbstractC5868ln2.t0(AbstractC5868ln2.s0(string3).toString(), '\"') + "/children?page_size=100", str5).a());
                    if (!nyB.A()) {
                        return C4269fp1.e(nyB, string3);
                    }
                    JSONObject jSONObjectH2 = C4269fp1.h(nyB);
                    if (jSONObjectH2 == null) {
                        JSONObject jSONObjectR2 = AbstractC0094Ax.r("success", "message", "Notion ka jawab samajh nahi aaya.", false);
                        if (AbstractC8011tn2.o("error")) {
                            return jSONObjectR2;
                        }
                        jSONObjectR2.put("_reason", "error");
                        return jSONObjectR2;
                    }
                    JSONArray jSONArrayOptJSONArray = jSONObjectH2.optJSONArray("results");
                    if (jSONArrayOptJSONArray == null) {
                        jSONArrayOptJSONArray = new JSONArray();
                    }
                    C3348cO0 c3348cO0 = new C3348cO0();
                    int length = jSONArrayOptJSONArray.length();
                    int i2 = 0;
                    while (i2 < length) {
                        JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i2);
                        if (jSONObjectOptJSONObject == null) {
                            i = 1;
                        } else {
                            JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject(jSONObjectOptJSONObject.optString(str7));
                            String strF = jSONObjectOptJSONObject2 == null ? "" : C4269fp1.f(jSONObjectOptJSONObject2.optJSONArray("rich_text"));
                            i = 1;
                            if (!AbstractC8011tn2.o(strF)) {
                                c3348cO0.add(strF);
                            }
                        }
                        i2 += i;
                    }
                    C3348cO0 c3348cO0C = AbstractC6820pM.c(c3348cO0);
                    return c3348cO0C.isEmpty() ? AbstractC0094Ax.r("success", "message", "Page khali hai.", true) : AbstractC0094Ax.r("success", "message", AbstractC6552oM.Q(c3348cO0C, "\n", null, null, null, 62), true);
                }
                break;
            case -739528494:
                if (str4.equals("notion_search")) {
                    String strOptString3 = jSONObject.optString("query");
                    C0432Ed1 c0432Ed3 = C4269fp1.d;
                    c4269fp1.getClass();
                    JSONObject jSONObject4 = new JSONObject();
                    if (!AbstractC8011tn2.o(strOptString3)) {
                        jSONObject4.put("query", strOptString3);
                    }
                    jSONObject4.put("filter", AbstractC0094Ax.q("property", "object", "value", "page"));
                    jSONObject4.put("page_size", 25);
                    NY nyI2 = c4269fp1.i("POST", "https://api.notion.com/v1/search", str5, jSONObject4);
                    if (!nyI2.A()) {
                        return C4269fp1.e(nyI2, strOptString3);
                    }
                    JSONObject jSONObjectH3 = C4269fp1.h(nyI2);
                    if (jSONObjectH3 == null) {
                        JSONObject jSONObjectR3 = AbstractC0094Ax.r("success", "message", "Notion ka jawab samajh nahi aaya.", false);
                        if (AbstractC8011tn2.o("error")) {
                            return jSONObjectR3;
                        }
                        jSONObjectR3.put("_reason", "error");
                        return jSONObjectR3;
                    }
                    JSONArray jSONArrayOptJSONArray2 = jSONObjectH3.optJSONArray("results");
                    if (jSONArrayOptJSONArray2 == null || jSONArrayOptJSONArray2.length() == 0) {
                        JSONObject jSONObjectR4 = AbstractC0094Ax.r("success", "message", "Kuch nahi mila. Notion me page kholo → ••• → Connections → Maya wala integration add karo, tabhi main use dekh paungi.", false);
                        if (AbstractC8011tn2.o("nothing_to_do")) {
                            return jSONObjectR4;
                        }
                        jSONObjectR4.put("_reason", "nothing_to_do");
                        return jSONObjectR4;
                    }
                    C3348cO0 c3348cO1 = new C3348cO0();
                    int length2 = jSONArrayOptJSONArray2.length();
                    int i3 = 0;
                    while (i3 < length2) {
                        JSONObject jSONObjectOptJSONObject3 = jSONArrayOptJSONArray2.optJSONObject(i3);
                        if (jSONObjectOptJSONObject3 == null) {
                            str3 = str6;
                            str2 = str7;
                            str = str8;
                        } else {
                            str = str8;
                            JSONObject jSONObjectOptJSONObject4 = jSONObjectOptJSONObject3.optJSONObject(str);
                            String str9 = "(untitled)";
                            if (jSONObjectOptJSONObject4 == null) {
                                str3 = str6;
                                str2 = str7;
                            } else {
                                Iterator<String> itKeys = jSONObjectOptJSONObject4.keys();
                                while (true) {
                                    if (itKeys.hasNext()) {
                                        JSONObject jSONObjectOptJSONObject5 = jSONObjectOptJSONObject4.optJSONObject(itKeys.next());
                                        if (jSONObjectOptJSONObject5 == null) {
                                            str3 = str6;
                                            str2 = str7;
                                        } else {
                                            str2 = str7;
                                            str3 = str6;
                                            if (AbstractC2894ag3.b(jSONObjectOptJSONObject5.optString(str2), str3)) {
                                                String strF2 = C4269fp1.f(jSONObjectOptJSONObject5.optJSONArray(str3));
                                                if (!AbstractC8011tn2.o(strF2)) {
                                                    str9 = strF2;
                                                }
                                            } else {
                                                continue;
                                            }
                                        }
                                        str7 = str2;
                                        str6 = str3;
                                    } else {
                                        str3 = str6;
                                        str2 = str7;
                                    }
                                }
                            }
                            c3348cO1.add(str9 + " — id: " + jSONObjectOptJSONObject3.optString("id"));
                        }
                        i3++;
                        str8 = str;
                        str7 = str2;
                        str6 = str3;
                    }
                    return AbstractC0094Ax.r("success", "message", "Notion pages:\n".concat(AbstractC6552oM.Q(AbstractC6820pM.c(c3348cO1), "\n", null, null, null, 62)), true);
                }
                break;
            case 1466216008:
                if (str4.equals("notion_append_text")) {
                    String string4 = jSONObject.getString("page_id");
                    String string5 = jSONObject.getString("text");
                    C0432Ed1 c0432Ed4 = C4269fp1.d;
                    c4269fp1.getClass();
                    NY nyI3 = c4269fp1.i("PATCH", AbstractC6079mb1.e("https://api.notion.com/v1/blocks/", AbstractC5868ln2.t0(AbstractC5868ln2.s0(string4).toString(), '\"'), "/children"), str5, new JSONObject().put("children", C4269fp1.g(string5)));
                    return !nyI3.A() ? C4269fp1.e(nyI3, string4) : AbstractC0094Ax.r("success", "message", "Page me add kar diya ✅", true);
                }
                break;
        }
        return AbstractC0094Ax.r("success", "message", "Unknown tool: ".concat(str4), false);
    }
}
