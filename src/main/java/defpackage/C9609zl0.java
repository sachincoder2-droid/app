package defpackage;

import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: zl0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9609zl0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public /* synthetic */ Object S;
    public final /* synthetic */ String T;
    public final /* synthetic */ C0255Cl0 U;
    public final /* synthetic */ JSONObject V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9609zl0(String str, C0255Cl0 c0255Cl0, JSONObject jSONObject, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = str;
        this.U = c0255Cl0;
        this.V = jSONObject;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C9609zl0) r((InterfaceC4174fU) obj2, (C0359Dl0) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C9609zl0 c9609zl0 = new C9609zl0(this.T, this.U, this.V, interfaceC4174fU);
        c9609zl0.S = obj;
        return c9609zl0;
    }

    /* JADX WARN: Code duplicated, block: B:50:0x0208  */
    /* JADX WARN: Code duplicated, block: B:53:0x0217  */
    /* JADX WARN: Code duplicated, block: B:54:0x021c  */
    /* JADX WARN: Code duplicated, block: B:56:0x0220  */
    /* JADX WARN: Code duplicated, block: B:59:0x022e  */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        String str;
        String str2;
        String str3;
        String strH;
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        String strZ;
        JSONObject jSONObjectOptJSONObject3;
        JSONObject jSONObjectOptJSONObject4;
        String str10;
        String string;
        String strConcat;
        String strConcat2;
        String str11;
        String string2;
        String str12;
        Object obj2;
        String str13;
        JSONObject jSONObjectOptJSONObject5;
        String strOptString;
        String str14;
        String str15;
        String str16;
        String str17;
        String str18;
        String str19;
        String str20;
        int i;
        Gg3.i(obj);
        C0359Dl0 c0359Dl0 = (C0359Dl0) this.S;
        String str21 = this.T;
        int iHashCode = str21.hashCode();
        String str22 = "status";
        String str23 = ": ";
        String str24 = "name";
        String str25 = " — ";
        String str26 = "commit";
        Object obj3 = "null";
        String str27 = "sha";
        String str28 = ")";
        String str29 = " -";
        JSONObject jSONObject = this.V;
        String str30 = "(+";
        C0255Cl0 c0255Cl0 = this.U;
        String str31 = "deletions";
        switch (iHashCode) {
            case 24317972:
                str = "success";
                String str32 = ", ";
                if (str21.equals("github_recent_commits")) {
                    List list = C0255Cl0.d;
                    c0255Cl0.getClass();
                    String strG = C0359Dl0.g(c0359Dl0, jSONObject);
                    String str33 = " ";
                    StringBuilder sb = new StringBuilder("/repos/" + strG + "/commits?per_page=" + AbstractC9316yf3.i(jSONObject.optInt("limit", 10), 1, 30));
                    String strOptString2 = jSONObject.optString("branch");
                    if (!(!AbstractC8011tn2.o(strOptString2))) {
                        strOptString2 = null;
                    }
                    if (strOptString2 != null) {
                        C0432Ed1 c0432Ed1 = C8537vl0.b;
                        sb.append("&sha=".concat(C0675Gm0.z(strOptString2)));
                    }
                    String strOptString3 = jSONObject.optString("path");
                    if (!(!AbstractC8011tn2.o(strOptString3))) {
                        strOptString3 = null;
                    }
                    if (strOptString3 != null) {
                        C0432Ed1 c0432Ed2 = C8537vl0.b;
                        sb.append("&path=".concat(C0675Gm0.z(strOptString3)));
                    }
                    String strOptString4 = jSONObject.optString("author");
                    if (!(!AbstractC8011tn2.o(strOptString4))) {
                        strOptString4 = null;
                    }
                    if (strOptString4 != null) {
                        C0432Ed1 c0432Ed3 = C8537vl0.b;
                        sb.append("&author=".concat(C0675Gm0.z(strOptString4)));
                    }
                    JSONArray jSONArrayA = C0359Dl0.a(c0359Dl0, sb.toString(), strG + " ke commits");
                    if (jSONArrayA.length() == 0) {
                        return AbstractC0094Ax.r(str, "message", AbstractC3708dj.j(strG, " pe koi commit nahi mila."), true);
                    }
                    ZB0 zb0O = AbstractC9316yf3.o(0, jSONArrayA.length());
                    ArrayList arrayList = new ArrayList();
                    YB0 it = zb0O.iterator();
                    while (it.Q) {
                        JSONObject jSONObjectOptJSONObject6 = jSONArrayA.optJSONObject(it.a());
                        if (jSONObjectOptJSONObject6 == null) {
                            str3 = str32;
                            strH = null;
                            str2 = str33;
                        } else {
                            JSONObject jSONObjectOptJSONObject7 = jSONObjectOptJSONObject6.optJSONObject(str26);
                            String strOptString5 = (jSONObjectOptJSONObject7 == null || (jSONObjectOptJSONObject2 = jSONObjectOptJSONObject7.optJSONObject("author")) == null) ? null : jSONObjectOptJSONObject2.optString(str24);
                            if (strOptString5 == null) {
                                strOptString5 = "";
                            }
                            String strZ2 = C8289uq0.z(str27, jSONObjectOptJSONObject6);
                            if (strZ2 == null) {
                                strZ2 = "";
                            }
                            String strP0 = AbstractC5868ln2.p0(7, strZ2);
                            String strOptString6 = jSONObjectOptJSONObject7 != null ? jSONObjectOptJSONObject7.optString("message") : null;
                            if (strOptString6 == null) {
                                strOptString6 = "";
                            }
                            String str34 = (String) Z42.g(AbstractC5868ln2.R(strOptString6));
                            if (str34 == null) {
                                str34 = "";
                            }
                            String string3 = AbstractC5868ln2.s0(str34).toString();
                            String strD = C8289uq0.d((jSONObjectOptJSONObject7 == null || (jSONObjectOptJSONObject = jSONObjectOptJSONObject7.optJSONObject("author")) == null) ? null : jSONObjectOptJSONObject.optString("date"));
                            str2 = str33;
                            StringBuilder sbC = AbstractC2868ab2.c(strP0, str2, string3, str25, strOptString5);
                            str3 = str32;
                            strH = NK.h(sbC, str3, strD);
                        }
                        if (strH != null) {
                            arrayList.add(strH);
                        }
                        str33 = str2;
                        str32 = str3;
                        jSONArrayA = jSONArrayA;
                    }
                    return AbstractC0094Ax.r(str, "message", NK.g(strG, " ke latest commits:\n", AbstractC6552oM.Q(arrayList, "\n", null, null, null, 62)), true);
                }
                break;
            case 141538724:
                String str35 = "filename";
                String str36 = str28;
                String str37 = "status";
                if (str21.equals("github_read_commit")) {
                    List list2 = C0255Cl0.d;
                    c0255Cl0.getClass();
                    String strG2 = C0359Dl0.g(c0359Dl0, jSONObject);
                    String strOptString7 = jSONObject.optString(str27);
                    boolean zOptBoolean = jSONObject.optBoolean("with_code", true);
                    C0432Ed1 c0432Ed4 = C8537vl0.b;
                    JSONObject jSONObjectD = C0359Dl0.d(c0359Dl0, AbstractC1258Mc0.j("/repos/", strG2, "/commits/", C0675Gm0.z(strOptString7)), "commit ".concat(strOptString7));
                    JSONObject jSONObjectOptJSONObject8 = jSONObjectD.optJSONObject(str26);
                    JSONObject jSONObjectOptJSONObject9 = jSONObjectD.optJSONObject("stats");
                    StringBuilder sb2 = new StringBuilder();
                    String strZ3 = C8289uq0.z(str27, jSONObjectD);
                    if (strZ3 == null) {
                        strZ3 = "";
                    }
                    String strP1 = AbstractC5868ln2.p0(7, strZ3);
                    String strOptString8 = jSONObjectOptJSONObject8 != null ? jSONObjectOptJSONObject8.optString("message") : null;
                    if (strOptString8 == null) {
                        strOptString8 = "";
                    }
                    String str38 = (String) Z42.g(AbstractC5868ln2.R(strOptString8));
                    if (str38 == null) {
                        str38 = "";
                    }
                    sb2.append(strP1 + str25 + AbstractC5868ln2.s0(str38).toString() + "\n");
                    sb2.append(((jSONObjectOptJSONObject8 == null || (jSONObjectOptJSONObject4 = jSONObjectOptJSONObject8.optJSONObject("author")) == null) ? null : jSONObjectOptJSONObject4.optString(str24)) + ", ");
                    sb2.append(C8289uq0.d((jSONObjectOptJSONObject8 == null || (jSONObjectOptJSONObject3 = jSONObjectOptJSONObject8.optJSONObject("author")) == null) ? null : jSONObjectOptJSONObject3.optString("date")) + "\n");
                    sb2.append(AbstractC1329Mu.e(jSONObjectOptJSONObject9 != null ? jSONObjectOptJSONObject9.optInt("additions") : 0, jSONObjectOptJSONObject9 != null ? jSONObjectOptJSONObject9.optInt(str31) : 0, "+", str29, " "));
                    JSONArray jSONArrayOptJSONArray = jSONObjectD.optJSONArray("files");
                    AbstractC9355yo2.n("across ", jSONArrayOptJSONArray != null ? jSONArrayOptJSONArray.length() : 0, " files\n", sb2);
                    String strOptString9 = jSONObjectOptJSONObject8 != null ? jSONObjectOptJSONObject8.optString("message") : null;
                    if (strOptString9 == null) {
                        str5 = "";
                        str4 = str5;
                    } else {
                        str4 = "";
                        str5 = strOptString9;
                    }
                    String string4 = AbstractC5868ln2.s0(AbstractC5868ln2.i0(str5, "\n", str4)).toString();
                    if (string4.length() > 0) {
                        AbstractC2951au1.i("\n", C8289uq0.g(string4, 600, "…(aur bhi hai)"), "\n", sb2);
                    }
                    if (jSONArrayOptJSONArray != null) {
                        int length = jSONArrayOptJSONArray.length();
                        int i2 = 0;
                        while (i2 < length) {
                            JSONObject jSONObjectOptJSONObject10 = jSONArrayOptJSONArray.optJSONObject(i2);
                            if (jSONObjectOptJSONObject10 == null) {
                                str8 = str36;
                                str6 = str37;
                                str9 = str30;
                                str7 = str35;
                            } else {
                                str6 = str37;
                                str7 = str35;
                                sb2.append(AbstractC6079mb1.f("\n", jSONObjectOptJSONObject10.optString(str6), ": ", jSONObjectOptJSONObject10.optString(str7), " "));
                                str8 = str36;
                                str9 = str30;
                                sb2.append(AbstractC1329Mu.e(jSONObjectOptJSONObject10.optInt("additions"), jSONObjectOptJSONObject10.optInt(str31), str9, str29, str8));
                                if (zOptBoolean && (strZ = C8289uq0.z("patch", jSONObjectOptJSONObject10)) != null) {
                                    sb2.append("\n" + C8289uq0.g(strZ, 1200, "…(patch aur bhi hai)"));
                                }
                                if (sb2.length() > 6000) {
                                    sb2.append("\n…(baaki files chhod di, bahut badi commit hai)");
                                }
                            }
                            i2++;
                            str36 = str8;
                            str30 = str9;
                            str37 = str6;
                            str35 = str7;
                            length = length;
                            jSONArrayOptJSONArray = jSONArrayOptJSONArray;
                        }
                    }
                    return AbstractC0094Ax.r("success", "message", sb2.toString(), true);
                }
                str = "success";
                break;
            case 303794421:
                if (str21.equals("github_list_branches")) {
                    List list3 = C0255Cl0.d;
                    c0255Cl0.getClass();
                    String strG3 = C0359Dl0.g(c0359Dl0, jSONObject);
                    String strE = C0255Cl0.e(c0359Dl0, strG3);
                    JSONArray jSONArrayA2 = C0359Dl0.a(c0359Dl0, AbstractC6079mb1.e("/repos/", strG3, "/branches?per_page=50"), strG3 + " ki branches");
                    if (jSONArrayA2.length() == 0) {
                        return AbstractC0094Ax.r("success", "message", AbstractC3708dj.j(strG3, " pe koi branch nahi mili."), false);
                    }
                    ZB0 zb0O2 = AbstractC9316yf3.o(0, jSONArrayA2.length());
                    ArrayList arrayList2 = new ArrayList();
                    YB0 it2 = zb0O2.iterator();
                    while (it2.Q) {
                        JSONObject jSONObjectOptJSONObject11 = jSONArrayA2.optJSONObject(it2.a());
                        if (jSONObjectOptJSONObject11 == null) {
                            str10 = str24;
                            string = null;
                        } else {
                            str10 = str24;
                            String strOptString10 = jSONObjectOptJSONObject11.optString(str10);
                            StringBuilder sb3 = new StringBuilder();
                            sb3.append(strOptString10);
                            if (AbstractC2894ag3.b(strOptString10, strE)) {
                                sb3.append("  (default)");
                            }
                            if (jSONObjectOptJSONObject11.optBoolean("protected")) {
                                sb3.append("  (protected)");
                            }
                            string = sb3.toString();
                        }
                        if (string != null) {
                            arrayList2.add(string);
                        }
                        str24 = str10;
                    }
                    return AbstractC0094Ax.r("success", "message", NK.g(strG3, " ki branches:\n", AbstractC6552oM.Q(arrayList2, "\n", null, null, null, 62)), true);
                }
                str = "success";
                break;
            case 400280023:
                if (str21.equals("github_browse_tree")) {
                    List list4 = C0255Cl0.d;
                    c0255Cl0.getClass();
                    String strG4 = C0359Dl0.g(c0359Dl0, jSONObject);
                    String strOptString11 = jSONObject.optString("path");
                    String strOptString12 = jSONObject.optString("ref");
                    if (AbstractC8011tn2.o(strOptString12)) {
                        strOptString12 = C0255Cl0.e(c0359Dl0, strG4);
                    }
                    String str39 = strOptString12;
                    String strI = C0255Cl0.i(c0359Dl0, strG4, str39, strOptString11, jSONObject.optBoolean("recursive", false), 200);
                    if (AbstractC8011tn2.o(strI)) {
                        return AbstractC0094Ax.r("success", "message", AbstractC1258Mc0.j("'", strG4, AbstractC8011tn2.o(strOptString11) ? "" : "/".concat(strOptString11), "' me kuch nahi mila."), false);
                    }
                    StringBuilder sbC2 = AbstractC2868ab2.c(strG4, AbstractC8011tn2.o(strOptString11) ? "" : "/".concat(strOptString11), " @", str39, ":\n");
                    sbC2.append(strI);
                    return AbstractC0094Ax.r("success", "message", sbC2.toString(), true);
                }
                str = "success";
                break;
            case 520659164:
                if (str21.equals("github_find_repo")) {
                    List list5 = C0255Cl0.d;
                    c0255Cl0.getClass();
                    String strOptString13 = jSONObject.optString("query");
                    String strOptString14 = jSONObject.optString("language");
                    String strG5 = AbstractC8011tn2.o(strOptString14) ? strOptString13 : NK.g(strOptString13, " language:", strOptString14);
                    C0432Ed1 c0432Ed5 = C8537vl0.b;
                    JSONArray jSONArrayOptJSONArray2 = C0359Dl0.d(c0359Dl0, AbstractC6079mb1.e("/search/repositories?q=", C0675Gm0.z(strG5), "&per_page=10&sort=stars"), "'" + strOptString13 + "'").optJSONArray("items");
                    if (jSONArrayOptJSONArray2 == null || jSONArrayOptJSONArray2.length() == 0) {
                        return AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("'", strOptString13, "' se koi repo nahi mila."), false);
                    }
                    ZB0 zb0O3 = AbstractC9316yf3.o(0, jSONArrayOptJSONArray2.length());
                    ArrayList arrayList3 = new ArrayList();
                    YB0 it3 = zb0O3.iterator();
                    while (it3.Q) {
                        JSONObject jSONObjectOptJSONObject12 = jSONArrayOptJSONArray2.optJSONObject(it3.a());
                        if (jSONObjectOptJSONObject12 == null) {
                            str11 = str25;
                            string2 = null;
                        } else {
                            String strOptString15 = jSONObjectOptJSONObject12.optString("full_name");
                            int iOptInt = jSONObjectOptJSONObject12.optInt("stargazers_count");
                            String strOptString16 = jSONObjectOptJSONObject12.optString("language");
                            if (strOptString16 == null || !(!AbstractC8011tn2.o(strOptString16)) || strOptString16.equals(obj3)) {
                                strOptString16 = null;
                            }
                            if (strOptString16 == null || (strConcat = ", ".concat(strOptString16)) == null) {
                                strConcat = "";
                            }
                            String strOptString17 = jSONObjectOptJSONObject12.optString("description");
                            if (strOptString17 == null || !(!AbstractC8011tn2.o(strOptString17)) || strOptString17.equals(obj3)) {
                                strOptString17 = null;
                            }
                            if (strOptString17 == null || (strConcat2 = "\n    ".concat(AbstractC5868ln2.p0(110, strOptString17))) == null) {
                                strConcat2 = "";
                            }
                            StringBuilder sb4 = new StringBuilder();
                            sb4.append(strOptString15);
                            str11 = str25;
                            sb4.append(str11);
                            sb4.append(iOptInt);
                            sb4.append(" stars");
                            sb4.append(strConcat);
                            sb4.append(strConcat2);
                            string2 = sb4.toString();
                        }
                        if (string2 != null) {
                            arrayList3.add(string2);
                        }
                        str25 = str11;
                    }
                    return AbstractC0094Ax.r("success", "message", AbstractC1258Mc0.j("'", strOptString13, "' ke liye:\n", AbstractC6552oM.Q(arrayList3, "\n", null, null, null, 62)), true);
                }
                str = "success";
                break;
            case 661022794:
                if (str21.equals("github_repo_overview")) {
                    List list6 = C0255Cl0.d;
                    c0255Cl0.getClass();
                    return AbstractC0094Ax.r("success", "message", C0255Cl0.g(c0359Dl0, C0359Dl0.g(c0359Dl0, jSONObject), false), true);
                }
                str = "success";
                break;
            case 1458380998:
                if (str21.equals("github_compare_branches")) {
                    List list7 = C0255Cl0.d;
                    c0255Cl0.getClass();
                    String strG6 = C0359Dl0.g(c0359Dl0, jSONObject);
                    String strOptString18 = jSONObject.optString("base");
                    String strOptString19 = jSONObject.optString("head");
                    C0432Ed1 c0432Ed6 = C8537vl0.b;
                    String strZ4 = C0675Gm0.z(strOptString18);
                    String str40 = "additions";
                    String strZ5 = C0675Gm0.z(strOptString19);
                    String str41 = " ";
                    StringBuilder sbN = AbstractC0094Ax.n("/repos/", strG6, "/compare/", strZ4, "...");
                    sbN.append(strZ5);
                    JSONObject jSONObjectD2 = C0359Dl0.d(c0359Dl0, sbN.toString(), strOptString18 + "..." + strOptString19);
                    int iOptInt2 = jSONObjectD2.optInt("ahead_by");
                    int iOptInt3 = jSONObjectD2.optInt("behind_by");
                    JSONArray jSONArrayOptJSONArray3 = jSONObjectD2.optJSONArray("files");
                    StringBuilder sbC3 = AbstractC2868ab2.c(strG6, ": ", strOptString19, ", ", strOptString18);
                    sbC3.append(" se ");
                    sbC3.append(iOptInt2);
                    sbC3.append(" commit aage");
                    StringBuilder sb5 = new StringBuilder(sbC3.toString());
                    if (iOptInt3 > 0) {
                        AbstractC9355yo2.n(" aur ", iOptInt3, " commit peeche", sb5);
                    }
                    sb5.append(".\nStatus: " + jSONObjectD2.optString("status"));
                    if (iOptInt2 == 0) {
                        return AbstractC0094Ax.r("success", "message", ((Object) sb5) + "\n" + strOptString19 + " me " + strOptString18 + " ke muqable kuch naya nahi hai.", true);
                    }
                    if (jSONArrayOptJSONArray3 != null && jSONArrayOptJSONArray3.length() > 0) {
                        sb5.append("\n\n" + jSONArrayOptJSONArray3.length() + " file badli:");
                        int length2 = jSONArrayOptJSONArray3.length();
                        if (length2 > 30) {
                            length2 = 30;
                        }
                        int i3 = 0;
                        while (i3 < length2) {
                            JSONObject jSONObjectOptJSONObject13 = jSONArrayOptJSONArray3.optJSONObject(i3);
                            if (jSONObjectOptJSONObject13 == null) {
                                str19 = str29;
                                str17 = str31;
                                str16 = str40;
                                str15 = str41;
                                i = 1;
                                str18 = str28;
                                str20 = str30;
                            } else {
                                str15 = str41;
                                sb5.append(AbstractC6079mb1.f("\n", jSONObjectOptJSONObject13.optString(str22), str23, jSONObjectOptJSONObject13.optString("filename"), str15));
                                str16 = str40;
                                str17 = str31;
                                str18 = str28;
                                str19 = str29;
                                str20 = str30;
                                sb5.append(AbstractC1329Mu.e(jSONObjectOptJSONObject13.optInt(str16), jSONObjectOptJSONObject13.optInt(str17), str20, str19, str18));
                                i = 1;
                            }
                            i3 += i;
                            str30 = str20;
                            str40 = str16;
                            str29 = str19;
                            str41 = str15;
                            str22 = str22;
                            str28 = str18;
                            str23 = str23;
                            str31 = str17;
                        }
                    }
                    String str42 = str41;
                    JSONArray jSONArrayOptJSONArray4 = jSONObjectD2.optJSONArray("commits");
                    if (jSONArrayOptJSONArray4 != null && jSONArrayOptJSONArray4.length() > 0) {
                        sb5.append("\n\nCommits:");
                        int length3 = jSONArrayOptJSONArray4.length();
                        if (length3 > 15) {
                            length3 = 15;
                        }
                        int i4 = 0;
                        while (i4 < length3) {
                            JSONObject jSONObjectOptJSONObject14 = jSONArrayOptJSONArray4.optJSONObject(i4);
                            if (jSONObjectOptJSONObject14 == null) {
                                str13 = str26;
                                obj2 = obj3;
                                str12 = str27;
                            } else {
                                str12 = str27;
                                String strOptString20 = jSONObjectOptJSONObject14.optString(str12);
                                if (strOptString20 == null || !(!AbstractC8011tn2.o(strOptString20))) {
                                    obj2 = obj3;
                                } else {
                                    obj2 = obj3;
                                    if (strOptString20.equals(obj2)) {
                                    }
                                    if (strOptString20 == null) {
                                        strOptString20 = "";
                                    }
                                    String strP2 = AbstractC5868ln2.p0(7, strOptString20);
                                    str13 = str26;
                                    jSONObjectOptJSONObject5 = jSONObjectOptJSONObject14.optJSONObject(str13);
                                    if (jSONObjectOptJSONObject5 != null) {
                                        strOptString = jSONObjectOptJSONObject5.optString("message");
                                    } else {
                                        strOptString = null;
                                    }
                                    if (strOptString == null) {
                                        strOptString = "";
                                    }
                                    str14 = (String) Z42.g(AbstractC5868ln2.R(strOptString));
                                    if (str14 == null) {
                                        str14 = "";
                                    }
                                    sb5.append("\n" + strP2 + str42 + AbstractC5868ln2.s0(str14).toString());
                                }
                                strOptString20 = null;
                                if (strOptString20 == null) {
                                    strOptString20 = "";
                                }
                                String strP3 = AbstractC5868ln2.p0(7, strOptString20);
                                str13 = str26;
                                jSONObjectOptJSONObject5 = jSONObjectOptJSONObject14.optJSONObject(str13);
                                if (jSONObjectOptJSONObject5 != null) {
                                    strOptString = jSONObjectOptJSONObject5.optString("message");
                                } else {
                                    strOptString = null;
                                }
                                if (strOptString == null) {
                                    strOptString = "";
                                }
                                str14 = (String) Z42.g(AbstractC5868ln2.R(strOptString));
                                if (str14 == null) {
                                    str14 = "";
                                }
                                sb5.append("\n" + strP3 + str42 + AbstractC5868ln2.s0(str14).toString());
                            }
                            i4++;
                            obj3 = obj2;
                            str27 = str12;
                            str26 = str13;
                        }
                    }
                    String string5 = sb5.toString();
                    if (string5.length() > 3500) {
                        String strP4 = AbstractC5868ln2.p0(3500, string5);
                        int iP = AbstractC5868ln2.P(strP4, '\n', 0, 6);
                        if (iP > 1750) {
                            strP4 = AbstractC5868ln2.p0(iP, strP4);
                        }
                        string5 = strP4.concat("\n…(aur bhi hai)");
                    }
                    return AbstractC0094Ax.r("success", "message", string5, true);
                }
                str = "success";
                break;
            default:
                str = "success";
                break;
        }
        return AbstractC0094Ax.r(str, "message", "Unknown tool: ".concat(str21), false);
    }
}
