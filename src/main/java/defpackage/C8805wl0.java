package defpackage;

import java.util.ArrayList;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: wl0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8805wl0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ String U;
    public final /* synthetic */ C9341yl0 V;
    public final /* synthetic */ JSONObject W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8805wl0(String str, C9341yl0 c9341yl0, JSONObject jSONObject, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = str;
        this.V = c9341yl0;
        this.W = jSONObject;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C8805wl0) r((InterfaceC4174fU) obj2, (C0359Dl0) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C8805wl0 c8805wl0 = new C8805wl0(this.U, this.V, this.W, interfaceC4174fU);
        c8805wl0.T = obj;
        return c8805wl0;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v40, types: [boolean, int] */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) throws JSONException {
        String str;
        String str2;
        JSONObject jSONObjectR;
        String str3;
        String strJ;
        String strI;
        String str4;
        Object nu1;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        String str10;
        String strH;
        String str11;
        String strG;
        String str12;
        String str13;
        String strH2;
        JSONObject jSONObjectOptJSONObject;
        int i;
        int i2;
        Object objF;
        XU xu = XU.O;
        int i3 = this.S;
        if (i3 == 0) {
            Gg3.i(obj);
            C0359Dl0 c0359Dl0 = (C0359Dl0) this.T;
            String str14 = this.U;
            int iHashCode = str14.hashCode();
            String str15 = ")";
            String str16 = "status";
            String str17 = "#";
            String str18 = "base";
            String str19 = "head";
            String str20 = " — ";
            String str21 = " ";
            String str22 = ", ";
            JSONObject jSONObject = this.W;
            C9341yl0 c9341yl0 = this.V;
            switch (iHashCode) {
                case -1501424986:
                    str = "success";
                    str2 = "message";
                    if (str14.equals("github_actions_log")) {
                        return C9341yl0.e(c9341yl0, c0359Dl0, jSONObject);
                    }
                    return AbstractC0094Ax.r(str, str2, AbstractC1329Mu.h("Unknown tool: ", str14), false);
                case -957379248:
                    str = "success";
                    str2 = "message";
                    String str23 = str16;
                    String str24 = "name";
                    if (str14.equals("github_actions_status")) {
                        Set set = C9341yl0.c;
                        c9341yl0.getClass();
                        String strG2 = C0359Dl0.g(c0359Dl0, jSONObject);
                        StringBuilder sb = new StringBuilder("/repos/" + strG2 + "/actions/runs?per_page=" + AbstractC9316yf3.i(jSONObject.optInt("limit", 8), 1, 20));
                        String strOptString = jSONObject.optString("branch");
                        if (!(!AbstractC8011tn2.o(strOptString))) {
                            strOptString = null;
                        }
                        if (strOptString != null) {
                            C0432Ed1 c0432Ed1 = C8537vl0.b;
                            sb.append("&branch=".concat(C0675Gm0.z(strOptString)));
                        }
                        JSONArray jSONArrayOptJSONArray = C0359Dl0.d(c0359Dl0, sb.toString(), strG2 + " ke builds").optJSONArray("workflow_runs");
                        if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() == 0) {
                            jSONObjectR = AbstractC0094Ax.r(str, str2, AbstractC3708dj.j(strG2, " pe koi GitHub Actions run nahi hai."), true);
                        } else {
                            ZB0 zb0O = AbstractC9316yf3.o(0, jSONArrayOptJSONArray.length());
                            ArrayList arrayList = new ArrayList();
                            YB0 it = zb0O.iterator();
                            while (it.Q) {
                                JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray.optJSONObject(it.a());
                                if (jSONObjectOptJSONObject2 == null) {
                                    str3 = str23;
                                    strI = null;
                                } else {
                                    if (AbstractC2894ag3.b(jSONObjectOptJSONObject2.optString(str23), "completed")) {
                                        if (AbstractC2894ag3.b(jSONObjectOptJSONObject2.optString("conclusion"), str)) {
                                            strJ = "PASS:";
                                        } else {
                                            str3 = str23;
                                            strJ = AbstractC2894ag3.b(jSONObjectOptJSONObject2.optString("conclusion"), "failure") ? "FAIL:" : AbstractC3708dj.j(jSONObjectOptJSONObject2.optString("conclusion"), ":");
                                        }
                                        String strOptString2 = jSONObjectOptJSONObject2.optString(str24);
                                        String strOptString3 = jSONObjectOptJSONObject2.optString("head_branch");
                                        String strD = C8289uq0.d(C8289uq0.z("created_at", jSONObjectOptJSONObject2));
                                        long jOptLong = jSONObjectOptJSONObject2.optLong("id");
                                        StringBuilder sbC = AbstractC2868ab2.c(strJ, str21, strOptString2, str20, strOptString3);
                                        sbC.append(str22);
                                        sbC.append(strD);
                                        sbC.append(" (run ");
                                        strI = AbstractC3708dj.i(jOptLong, str15, sbC);
                                    } else {
                                        strJ = "chal raha hai:";
                                    }
                                    str3 = str23;
                                    String strOptString4 = jSONObjectOptJSONObject2.optString(str24);
                                    String strOptString5 = jSONObjectOptJSONObject2.optString("head_branch");
                                    String strD2 = C8289uq0.d(C8289uq0.z("created_at", jSONObjectOptJSONObject2));
                                    long jOptLong2 = jSONObjectOptJSONObject2.optLong("id");
                                    StringBuilder sbC2 = AbstractC2868ab2.c(strJ, str21, strOptString4, str20, strOptString5);
                                    sbC2.append(str22);
                                    sbC2.append(strD2);
                                    sbC2.append(" (run ");
                                    strI = AbstractC3708dj.i(jOptLong2, str15, sbC2);
                                }
                                if (strI != null) {
                                    arrayList.add(strI);
                                }
                                it = it;
                                str23 = str3;
                                str24 = str24;
                            }
                            JSONObject jSONObjectI = C9341yl0.i(jSONArrayOptJSONArray);
                            jSONObjectR = AbstractC0094Ax.r(str, str2, AbstractC7055qD2.k(strG2, " builds:\n", AbstractC6552oM.Q(arrayList, "\n", null, null, null, 62), jSONObjectI != null ? AbstractC2951au1.f(jSONObjectI.optLong("id"), "\n\nSabse nayi failure run ", " hai — log padhne ke liye github_actions_log bolo.") : ""), true);
                        }
                        return jSONObjectR;
                    }
                    return AbstractC0094Ax.r(str, str2, AbstractC1329Mu.h("Unknown tool: ", str14), false);
                case -501622545:
                    String str25 = "filename";
                    if (!str14.equals("github_read_pr")) {
                        str = "success";
                        str2 = "message";
                        return AbstractC0094Ax.r(str, str2, AbstractC1329Mu.h("Unknown tool: ", str14), false);
                    }
                    Set set2 = C9341yl0.c;
                    c9341yl0.getClass();
                    String strG3 = C0359Dl0.g(c0359Dl0, jSONObject);
                    int iOptInt = jSONObject.optInt("number");
                    JSONObject jSONObjectD = C0359Dl0.d(c0359Dl0, "/repos/" + strG3 + "/pulls/" + iOptInt, strG3 + str17 + iOptInt);
                    StringBuilder sb2 = new StringBuilder();
                    String strOptString6 = jSONObjectD.optString("title");
                    String strOptString7 = jSONObjectD.optString("state");
                    StringBuilder sbK = AbstractC0094Ax.k(str17, iOptInt, str21, strOptString6, " (");
                    sbK.append(strOptString7);
                    sb2.append(sbK.toString());
                    if (jSONObjectD.optBoolean("draft")) {
                        sb2.append(", draft");
                    }
                    sb2.append(")\n");
                    JSONObject jSONObjectOptJSONObject3 = jSONObjectD.optJSONObject("head");
                    String strOptString8 = jSONObjectOptJSONObject3 != null ? jSONObjectOptJSONObject3.optString("ref") : null;
                    JSONObject jSONObjectOptJSONObject4 = jSONObjectD.optJSONObject("base");
                    sb2.append(strOptString8 + " → " + (jSONObjectOptJSONObject4 != null ? jSONObjectOptJSONObject4.optString("ref") : null));
                    JSONObject jSONObjectOptJSONObject5 = jSONObjectD.optJSONObject("user");
                    sb2.append(AbstractC6079mb1.f(str20, jSONObjectOptJSONObject5 != null ? jSONObjectOptJSONObject5.optString("login") : null, str22, C8289uq0.d(C8289uq0.z("created_at", jSONObjectD)), "\n"));
                    sb2.append(jSONObjectD.optInt("commits") + " commits, " + jSONObjectD.optInt("changed_files") + " files, ");
                    sb2.append(AbstractC1329Mu.e(jSONObjectD.optInt("additions"), jSONObjectD.optInt("deletions"), "+", " -", "\n"));
                    if (jSONObjectD.optBoolean("merged")) {
                        str4 = "Merge ho chuka hai.";
                    } else if (jSONObjectD.isNull("mergeable")) {
                        str4 = "GitHub abhi check kar raha hai ki merge ho payega ya nahi.";
                    } else {
                        str4 = jSONObjectD.optBoolean("mergeable") ? "Cleanly merge ho jayega." : "Conflict hai — merge nahi hoga jab tak resolve na ho.";
                    }
                    sb2.append(str4);
                    JSONObject jSONObjectOptJSONObject6 = jSONObjectD.optJSONObject("head");
                    String strG4 = C9341yl0.g(c0359Dl0, strG3, jSONObjectOptJSONObject6 != null ? jSONObjectOptJSONObject6.optString("sha") : null);
                    if (strG4 != null) {
                        sb2.append("\n".concat(strG4));
                    }
                    String strZ = C8289uq0.z("body", jSONObjectD);
                    if (strZ != null) {
                        sb2.append("\n\n" + C8289uq0.g(strZ, 1200, "…(aur bhi hai)"));
                    }
                    if (jSONObject.optBoolean("with_files", true)) {
                        try {
                            nu1 = C0359Dl0.a(c0359Dl0, "/repos/" + strG3 + "/pulls/" + iOptInt + "/files?per_page=40", strG3 + str17 + iOptInt + " files");
                        } catch (Throwable th) {
                            nu1 = new NU1(th);
                        }
                        JSONArray jSONArray = (JSONArray) (nu1 instanceof NU1 ? null : nu1);
                        if (jSONArray != null && jSONArray.length() > 0) {
                            sb2.append("\n\nFiles:");
                            int length = jSONArray.length();
                            int i4 = 0;
                            while (i4 < length) {
                                JSONObject jSONObjectOptJSONObject7 = jSONArray.optJSONObject(i4);
                                if (jSONObjectOptJSONObject7 == null) {
                                    str7 = str15;
                                    str5 = str16;
                                    str6 = str25;
                                } else {
                                    str5 = str16;
                                    str6 = str25;
                                    sb2.append(AbstractC6079mb1.f("\n", jSONObjectOptJSONObject7.optString(str5), ": ", jSONObjectOptJSONObject7.optString(str6), str21));
                                    str7 = str15;
                                    sb2.append(AbstractC1329Mu.e(jSONObjectOptJSONObject7.optInt("additions"), jSONObjectOptJSONObject7.optInt("deletions"), "(+", " -", str7));
                                }
                                i4++;
                                str25 = str6;
                                str16 = str5;
                                str15 = str7;
                            }
                        }
                        break;
                    }
                    sb2.append("\n" + jSONObjectD.optString("html_url"));
                    String string = sb2.toString();
                    if (string.length() > 3500) {
                        String strP0 = AbstractC5868ln2.p0(3500, string);
                        int iP = AbstractC5868ln2.P(strP0, '\n', 0, 6);
                        if (iP > 1750) {
                            strP0 = AbstractC5868ln2.p0(iP, strP0);
                        }
                        string = strP0.concat("\n…(aur bhi hai)");
                    }
                    return AbstractC0094Ax.r("success", "message", string, true);
                case -452208532:
                    String str26 = str22;
                    String str27 = "number";
                    if (str14.equals("github_list_prs")) {
                        Set set3 = C9341yl0.c;
                        c9341yl0.getClass();
                        String strG5 = C0359Dl0.g(c0359Dl0, jSONObject);
                        String strOptString9 = jSONObject.optString("state");
                        if (AbstractC8011tn2.o(strOptString9)) {
                            strOptString9 = "open";
                        }
                        JSONArray jSONArrayA = C0359Dl0.a(c0359Dl0, AbstractC6079mb1.f("/repos/", strG5, "/pulls?state=", strOptString9, "&per_page=25"), strG5 + " ke PR");
                        if (jSONArrayA.length() == 0) {
                            jSONObjectR = AbstractC0094Ax.r("success", "message", AbstractC7055qD2.k(strG5, " me koi ", strOptString9, " pull request nahi hai."), true);
                        } else {
                            ZB0 zb0O2 = AbstractC9316yf3.o(0, jSONArrayA.length());
                            ArrayList arrayList2 = new ArrayList();
                            YB0 it2 = zb0O2.iterator();
                            while (it2.Q) {
                                JSONObject jSONObjectOptJSONObject8 = jSONArrayA.optJSONObject(it2.a());
                                if (jSONObjectOptJSONObject8 == null) {
                                    jSONArrayA = jSONArrayA;
                                    str18 = str18;
                                    str19 = str19;
                                    str8 = str17;
                                    str9 = str20;
                                    strH = null;
                                    str10 = str26;
                                } else {
                                    String str28 = jSONObjectOptJSONObject8.optBoolean("draft") ? " [draft]" : "";
                                    int iOptInt2 = jSONObjectOptJSONObject8.optInt(str27);
                                    String strOptString10 = jSONObjectOptJSONObject8.optString("title");
                                    JSONObject jSONObjectOptJSONObject9 = jSONObjectOptJSONObject8.optJSONObject(str19);
                                    String strOptString11 = jSONObjectOptJSONObject9 != null ? jSONObjectOptJSONObject9.optString("ref") : null;
                                    JSONObject jSONObjectOptJSONObject10 = jSONObjectOptJSONObject8.optJSONObject(str18);
                                    String strOptString12 = jSONObjectOptJSONObject10 != null ? jSONObjectOptJSONObject10.optString("ref") : null;
                                    String strD3 = C8289uq0.d(C8289uq0.z("updated_at", jSONObjectOptJSONObject8));
                                    str8 = str17;
                                    StringBuilder sbK2 = AbstractC0094Ax.k(str8, iOptInt2, str21, strOptString10, str28);
                                    str9 = str20;
                                    AbstractC0707Gu0.p(sbK2, str9, strOptString11, " → ", strOptString12);
                                    str10 = str26;
                                    strH = NK.h(sbK2, str10, strD3);
                                }
                                if (strH != null) {
                                    arrayList2.add(strH);
                                }
                                str20 = str9;
                                str17 = str8;
                                str26 = str10;
                                it2 = it2;
                                str19 = str19;
                                str18 = str18;
                                str27 = str27;
                                jSONArrayA = jSONArrayA;
                            }
                            jSONObjectR = AbstractC0094Ax.r("success", "message", NK.g(strG5, " pull requests:\n", AbstractC6552oM.Q(arrayList2, "\n", null, null, null, 62)), true);
                        }
                        return jSONObjectR;
                    }
                    str = "success";
                    str2 = "message";
                    return AbstractC0094Ax.r(str, str2, AbstractC1329Mu.h("Unknown tool: ", str14), false);
                case -222097295:
                    if (str14.equals("github_list_releases")) {
                        Set set4 = C9341yl0.c;
                        c9341yl0.getClass();
                        String strG6 = C0359Dl0.g(c0359Dl0, jSONObject);
                        JSONArray jSONArrayA2 = C0359Dl0.a(c0359Dl0, "/repos/" + strG6 + "/releases?per_page=" + AbstractC9316yf3.i(jSONObject.optInt("limit", 5), 1, 20), strG6 + " ke releases");
                        if (jSONArrayA2.length() == 0) {
                            jSONObjectR = AbstractC0094Ax.r("success", "message", AbstractC3708dj.j(strG6, " pe koi release nahi hai."), true);
                        } else {
                            ZB0 zb0O3 = AbstractC9316yf3.o(0, jSONArrayA2.length());
                            ArrayList arrayList3 = new ArrayList();
                            YB0 it3 = zb0O3.iterator();
                            while (it3.Q) {
                                JSONObject jSONObjectOptJSONObject11 = jSONArrayA2.optJSONObject(it3.a());
                                if (jSONObjectOptJSONObject11 == null) {
                                    str12 = str20;
                                    str13 = str21;
                                    str11 = str22;
                                    strH2 = null;
                                } else {
                                    JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject11.optJSONArray("assets");
                                    YB0 it4 = AbstractC9316yf3.o(0, jSONArrayOptJSONArray2 != null ? jSONArrayOptJSONArray2.length() : 0).iterator();
                                    int iOptInt3 = 0;
                                    while (it4.Q) {
                                        iOptInt3 += (jSONArrayOptJSONArray2 == null || (jSONObjectOptJSONObject = jSONArrayOptJSONArray2.optJSONObject(it4.a())) == null) ? 0 : jSONObjectOptJSONObject.optInt("download_count");
                                    }
                                    String strOptString13 = jSONObjectOptJSONObject11.optString("tag_name");
                                    String strZ2 = C8289uq0.z("name", jSONObjectOptJSONObject11);
                                    if (strZ2 == null) {
                                        strZ2 = "";
                                    }
                                    String strD4 = C8289uq0.d(C8289uq0.z("published_at", jSONObjectOptJSONObject11));
                                    String str29 = jSONObjectOptJSONObject11.optBoolean("prerelease") ? " [pre-release]" : "";
                                    if (iOptInt3 > 0) {
                                        str11 = str22;
                                        strG = AbstractC1329Mu.g(str11, iOptInt3, " downloads");
                                    } else {
                                        str11 = str22;
                                        strG = "";
                                    }
                                    str12 = str20;
                                    str13 = str21;
                                    strH2 = NK.h(AbstractC2868ab2.c(strOptString13, str13, strZ2, str12, strD4), str29, strG);
                                }
                                if (strH2 != null) {
                                    arrayList3.add(strH2);
                                }
                                str20 = str12;
                                str22 = str11;
                                str21 = str13;
                            }
                            jSONObjectR = AbstractC0094Ax.r("success", "message", NK.g(strG6, " releases:\n", AbstractC6552oM.Q(arrayList3, "\n", null, null, null, 62)), true);
                        }
                        return jSONObjectR;
                    }
                    str = "success";
                    str2 = "message";
                    return AbstractC0094Ax.r(str, str2, AbstractC1329Mu.h("Unknown tool: ", str14), false);
                case -72856216:
                    if (str14.equals("github_my_work")) {
                        Set set5 = C9341yl0.c;
                        c9341yl0.getClass();
                        if (AbstractC8011tn2.o(c0359Dl0.b)) {
                            jSONObjectR = AbstractC0094Ax.r("success", "message", "GitHub username pata nahi chal raha — connector dobara link karo.", false);
                        } else {
                            StringBuilder sb3 = new StringBuilder();
                            StringBuilder sb4 = new StringBuilder("is:open is:pr review-requested:");
                            String str30 = c0359Dl0.b;
                            sb4.append(str30);
                            ?? J = C9341yl0.j(c0359Dl0, sb3, "Tumhara review chahiye", sb4.toString());
                            if (C9341yl0.j(c0359Dl0, sb3, "Tumpe assign", "is:open assignee:" + str30)) {
                                i = 1;
                                i2 = J + 1;
                            } else {
                                i = 1;
                                i2 = J;
                            }
                            int i5 = i2;
                            if (C9341yl0.j(c0359Dl0, sb3, "Tumhare khud ke PR", "is:open is:pr author:" + str30)) {
                                i5 = i2 + i;
                            }
                            if (i5 == 0) {
                                jSONObjectR = AbstractC0094Ax.r("success", "message", "GitHub se jawab nahi aaya (net ya token ka issue lag raha hai), isliye pending kaam ka pata nahi chala — thodi der baad dobara poochho.", false);
                                if (!AbstractC8011tn2.o("unreachable")) {
                                    jSONObjectR.put("_reason", "unreachable");
                                }
                            } else if (sb3.length() == 0) {
                                jSONObjectR = AbstractC0094Ax.r("success", "message", i5 == 3 ? "GitHub pe abhi kuch pending nahi hai — sab clear." : AbstractC1329Mu.g("Jo lists mil payi unme kuch pending nahi; ", 3 - i5, " list GitHub se aayi nahi, isliye poora 'sab clear' nahi keh sakti."), true);
                            } else {
                                String strL = AbstractC6494o8.l(sb3);
                                if (strL.length() > 2500) {
                                    String strP1 = AbstractC5868ln2.p0(2500, strL);
                                    int iP2 = AbstractC5868ln2.P(strP1, '\n', 0, 6);
                                    if (iP2 > 1250) {
                                        strP1 = AbstractC5868ln2.p0(iP2, strP1);
                                    }
                                    strL = strP1.concat("\n…(aur bhi hai)");
                                }
                                jSONObjectR = AbstractC0094Ax.r("success", "message", strL, true);
                            }
                        }
                        return jSONObjectR;
                    }
                    str = "success";
                    str2 = "message";
                    return AbstractC0094Ax.r(str, str2, AbstractC1329Mu.h("Unknown tool: ", str14), false);
                case 618697449:
                    if (str14.equals("github_create_branch")) {
                        Set set6 = C9341yl0.c;
                        c9341yl0.getClass();
                        String strG7 = C0359Dl0.g(c0359Dl0, jSONObject);
                        String strT0 = AbstractC5868ln2.t0(AbstractC0094Ax.j("name", jSONObject), '/');
                        if (AbstractC8011tn2.o(strT0)) {
                            jSONObjectR = AbstractC0094Ax.r("success", "message", "Branch ka naam to batao.", false);
                        } else {
                            String strOptString14 = jSONObject.optString("from");
                            if (AbstractC8011tn2.o(strOptString14)) {
                                strOptString14 = C9341yl0.h(c0359Dl0, strG7);
                            }
                            C0432Ed1 c0432Ed2 = C8537vl0.b;
                            JSONObject jSONObjectOptJSONObject12 = C0359Dl0.d(c0359Dl0, AbstractC1258Mc0.j("/repos/", strG7, "/git/ref/heads/", C0675Gm0.z(strOptString14)), "branch ".concat(strOptString14)).optJSONObject("object");
                            String strOptString15 = jSONObjectOptJSONObject12 != null ? jSONObjectOptJSONObject12.optString("sha") : null;
                            if (strOptString15 == 0) {
                                jSONObjectR = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("'", strOptString14, "' branch ka sha nahi mila."), false);
                            } else {
                                JSONObject jSONObject2 = new JSONObject();
                                jSONObject2.put("ref", "refs/heads/".concat(strT0));
                                jSONObject2.put("sha", strOptString15);
                                c0359Dl0.f(AbstractC6079mb1.e("/repos/", strG7, "/git/refs"), "branch ".concat(strT0), jSONObject2);
                                jSONObjectR = AbstractC0094Ax.r("success", "message", AbstractC1329Mu.i("' se (", AbstractC5868ln2.p0(7, strOptString15), ").", AbstractC2868ab2.c(strG7, " pe branch '", strT0, "' ban gayi, '", strOptString14)), true);
                            }
                        }
                        return jSONObjectR;
                    }
                    str = "success";
                    str2 = "message";
                    return AbstractC0094Ax.r(str, str2, AbstractC1329Mu.h("Unknown tool: ", str14), false);
                case 688993993:
                    if (str14.equals("github_create_pr")) {
                        Set set7 = C9341yl0.c;
                        c9341yl0.getClass();
                        String strG8 = C0359Dl0.g(c0359Dl0, jSONObject);
                        JSONObject jSONObject3 = new JSONObject();
                        jSONObject3.put("title", jSONObject.optString("title"));
                        jSONObject3.put("head", jSONObject.optString("head"));
                        String strOptString16 = jSONObject.optString("base");
                        if (AbstractC8011tn2.o(strOptString16)) {
                            strOptString16 = C9341yl0.h(c0359Dl0, strG8);
                        }
                        jSONObject3.put("base", strOptString16);
                        String strOptString17 = jSONObject.optString("body");
                        if (!(!AbstractC8011tn2.o(strOptString17))) {
                            strOptString17 = null;
                        }
                        if (strOptString17 != null) {
                            jSONObject3.put("body", strOptString17);
                        }
                        if (jSONObject.optBoolean("draft", false)) {
                            jSONObject3.put("draft", true);
                        }
                        JSONObject jSONObjectF = c0359Dl0.f(AbstractC6079mb1.e("/repos/", strG8, "/pulls"), strG8 + " ka pull request", jSONObject3);
                        return AbstractC0094Ax.r("success", "message", AbstractC1329Mu.i(jSONObject3.optString("base"), "\n", jSONObjectF.optString("html_url"), AbstractC0094Ax.k("Pull request #", jSONObjectF.optInt("number"), " khul gaya — ", jSONObject3.optString("head"), " → ")), true);
                    }
                    str = "success";
                    str2 = "message";
                    return AbstractC0094Ax.r(str, str2, AbstractC1329Mu.h("Unknown tool: ", str14), false);
                case 697990602:
                    if (str14.equals("github_create_gist")) {
                        Set set8 = C9341yl0.c;
                        c9341yl0.getClass();
                        String strOptString18 = jSONObject.optString("filename");
                        if (AbstractC8011tn2.o(strOptString18)) {
                            strOptString18 = "maya.txt";
                        }
                        JSONObject jSONObject4 = new JSONObject();
                        String strOptString19 = jSONObject.optString("description");
                        if (AbstractC8011tn2.o(strOptString19)) {
                            strOptString19 = "Maya se bheja gaya";
                        }
                        jSONObject4.put("description", strOptString19);
                        jSONObject4.put("public", jSONObject.optBoolean("public", false));
                        jSONObject4.put("files", new JSONObject().put(strOptString18, new JSONObject().put("content", jSONObject.optString("content"))));
                        return AbstractC0094Ax.r("success", "message", AbstractC1258Mc0.j("Gist ban gaya (", jSONObject4.optBoolean("public") ? "public" : "secret", "):\n", c0359Dl0.f("/gists", "gist", jSONObject4).optString("html_url")), true);
                    }
                    str = "success";
                    str2 = "message";
                    return AbstractC0094Ax.r(str, str2, AbstractC1329Mu.h("Unknown tool: ", str14), false);
                case 1995081797:
                    if (str14.equals("github_merge_pr")) {
                        this.S = 1;
                        objF = C9341yl0.f(c9341yl0, c0359Dl0, jSONObject, this);
                        if (objF == xu) {
                            return xu;
                        }
                    }
                    str = "success";
                    str2 = "message";
                    return AbstractC0094Ax.r(str, str2, AbstractC1329Mu.h("Unknown tool: ", str14), false);
                default:
                    str = "success";
                    str2 = "message";
                    return AbstractC0094Ax.r(str, str2, AbstractC1329Mu.h("Unknown tool: ", str14), false);
            }
        }
        if (i3 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        Gg3.i(obj);
        objF = obj;
        return (JSONObject) objF;
    }
}
