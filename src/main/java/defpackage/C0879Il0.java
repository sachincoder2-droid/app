package defpackage;

import java.util.ArrayList;
import java.util.Base64;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: Il0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0879Il0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public /* synthetic */ Object S;
    public final /* synthetic */ String T;
    public final /* synthetic */ C0983Jl0 U;
    public final /* synthetic */ JSONObject V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0879Il0(String str, C0983Jl0 c0983Jl0, JSONObject jSONObject, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = str;
        this.U = c0983Jl0;
        this.V = jSONObject;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C0879Il0) r((InterfaceC4174fU) obj2, (C0359Dl0) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C0879Il0 c0879Il0 = new C0879Il0(this.T, this.U, this.V, interfaceC4174fU);
        c0879Il0.S = obj;
        return c0879Il0;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:286:0x088d  */
    /* JADX WARN: Code duplicated, block: B:288:0x0893  */
    /* JADX WARN: Code duplicated, block: B:290:0x0899  */
    /* JADX WARN: Code duplicated, block: B:292:0x08aa  */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) throws JSONException, C0463El0 {
        String str;
        String str2;
        String strOptString;
        Object nu1;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        int i;
        String strL;
        String str8;
        List listSingletonList;
        ArrayList arrayList;
        String str9;
        int i2;
        String strE;
        Iterator it;
        String strH;
        String str10;
        String str11;
        String str12;
        JSONArray jSONArray;
        int i3;
        Object obj2;
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        JSONObject jSONObjectOptJSONObject3;
        String str13 = "title";
        String str14 = "message";
        Gg3.i(obj);
        C0359Dl0 c0359Dl0 = (C0359Dl0) this.S;
        String str15 = this.T;
        int iHashCode = str15.hashCode();
        String str16 = "\n";
        String str17 = "full_name";
        String str18 = "/";
        String str19 = "path";
        String str20 = "number";
        JSONObject jSONObject = this.V;
        C0983Jl0 c0983Jl0 = this.U;
        switch (iHashCode) {
            case -2122094664:
                str = "message";
                str2 = "success";
                if (str15.equals("github_write_file")) {
                    c0983Jl0.getClass();
                    String strG = C0359Dl0.g(c0359Dl0, jSONObject);
                    String strOptString2 = jSONObject.optString(str19);
                    String strOptString3 = jSONObject.optString("branch");
                    String strOptString4 = jSONObject.optString("content");
                    if (AbstractC8011tn2.o(strOptString2)) {
                        JSONObject jSONObjectR = AbstractC0094Ax.r(str2, str, "File ka path batao — kaunsi file likhni hai?", false);
                        if (AbstractC8011tn2.o("needs_input")) {
                            return jSONObjectR;
                        }
                        jSONObjectR.put("_reason", "needs_input");
                        return jSONObjectR;
                    }
                    JSONObject jSONObjectE = C0359Dl0.e(c0359Dl0, C0983Jl0.g(strG, strOptString2, strOptString3));
                    String str21 = (jSONObjectE == null || (strOptString = jSONObjectE.optString("sha")) == null || !(AbstractC8011tn2.o(strOptString) ^ true) || strOptString.equals("null")) ? null : strOptString;
                    if (strOptString4.length() != 0 || str21 == null) {
                        String strOptString5 = jSONObject.optString(str);
                        if (AbstractC8011tn2.o(strOptString5)) {
                            strOptString5 = AbstractC6079mb1.e(str21 == null ? "Add " : "Update ", strOptString2, " via Maya");
                        }
                        return AbstractC0094Ax.r(str2, str, NK.h(AbstractC2868ab2.c(strG, str18, strOptString2, " ", str21 == null ? "ban gayi" : "update ho gayi"), " — ", C0983Jl0.f(C0983Jl0.e(c0359Dl0, strG, strOptString2, strOptString4, str21, strOptString3, strOptString5))), true);
                    }
                    JSONObject jSONObjectR2 = AbstractC0094Ax.r(str2, str, AbstractC6079mb1.f("'", strG, str18, strOptString2, "' pehle se hai aur call me 'content' khaali aaya — isko khaali karke overwrite nahi karungi. Poora naya content bhejo (multi-line ho to run_tool me text_arg='content' + text), ya thoda badalna ho to github_edit_file."), false);
                    if (AbstractC8011tn2.o("needs_input")) {
                        return jSONObjectR2;
                    }
                    jSONObjectR2.put("_reason", "needs_input");
                    return jSONObjectR2;
                }
                return AbstractC0094Ax.r(str2, str, "Unknown tool: ".concat(str15), false);
            case -1775809227:
                str = "message";
                str2 = "success";
                if (str15.equals("github_edit_file")) {
                    c0983Jl0.getClass();
                    String strG2 = C0359Dl0.g(c0359Dl0, jSONObject);
                    String strOptString6 = jSONObject.optString("path");
                    String strOptString7 = jSONObject.optString("branch");
                    String strG3 = NK.g(strG2, "/", strOptString6);
                    JSONObject jSONObjectE2 = C0359Dl0.e(c0359Dl0, C0983Jl0.g(strG2, strOptString6, strOptString7));
                    if (jSONObjectE2 == null) {
                        return AbstractC0094Ax.r(str2, str, AbstractC6079mb1.e("'", strG3, "' abhi hai hi nahi — edit kis cheez me karun? Nayi file banani hai to github_write_file use karo."), false);
                    }
                    String strOptString8 = jSONObjectE2.optString("sha");
                    String str22 = (strOptString8 == null || !(AbstractC8011tn2.o(strOptString8) ^ true) || strOptString8.equals("null")) ? null : strOptString8;
                    String strOptString9 = jSONObjectE2.optString("content");
                    if (strOptString9 == null) {
                        strOptString9 = "";
                    }
                    if (!AbstractC8011tn2.o(strOptString9)) {
                        try {
                            nu1 = new String(Base64.getMimeDecoder().decode(strOptString9), SD.a);
                        } catch (Throwable th) {
                            nu1 = new NU1(th);
                        }
                        if (nu1 instanceof NU1) {
                            nu1 = null;
                        }
                        str3 = (String) nu1;
                        break;
                    } else {
                        str3 = null;
                    }
                    if (str3 == null) {
                        return AbstractC0094Ax.r(str2, str, AbstractC6079mb1.e("'", strG3, "' padhi nahi ja rahi — binary ya bahut badi ho sakti hai."), false);
                    }
                    S53 s53F = Ki3.f(str3, jSONObject.optString("old_text"), jSONObject.optString("new_text"), jSONObject.optBoolean("replace_all", false));
                    if (s53F instanceof B40) {
                        return AbstractC0094Ax.r(str2, str, AbstractC6079mb1.e("Jo text tumne diya wo '", strOptString6, "' me mila hi nahi — file dobara padho aur bilkul waise hi quote karo jaise likha hai (spacing samet)."), false);
                    }
                    if (s53F instanceof C9422z40) {
                        return AbstractC0094Ax.r(str2, str, AbstractC3708dj.l(AbstractC2868ab2.b("Ye snippet '", strOptString6, "' me "), ((C9422z40) s53F).c, " jagah hai, isliye maine kuch nahi badla — galat jagah badal deti to pata bhi nahi chalta. Aage-peeche ki do line aur quote karo, ya replace_all=true bolo."), false);
                    }
                    if (s53F instanceof C40) {
                        return AbstractC0094Ax.r(str2, str, "old_text aur new_text bilkul same hain — badalne ko kuch hai hi nahi.", false);
                    }
                    if (!(s53F instanceof A40)) {
                        throw new C6288nN();
                    }
                    A40 a40 = (A40) s53F;
                    String strOptString10 = jSONObject.optString(str);
                    JSONObject jSONObjectE3 = C0983Jl0.e(c0359Dl0, strG2, strOptString6, a40.c, str22, strOptString7, AbstractC8011tn2.o(strOptString10) ? AbstractC6079mb1.e("Update ", strOptString6, " via Maya") : strOptString10);
                    int iC = AbstractC0094Ax.C(a40.f);
                    if (iC == 0) {
                        str4 = "";
                    } else if (iC == 1) {
                        str4 = " (spacing thodi alag thi, file ke hisaab se adjust kar di)";
                    } else {
                        if (iC != 2) {
                            throw new C6288nN();
                        }
                        str4 = " (tumhare snippet me newline escape ho gaye the, maine theek kiye)";
                    }
                    int i4 = a40.d;
                    String strG4 = i4 > 1 ? AbstractC1329Mu.g(", ", i4, " jagah") : "";
                    String strF = C0983Jl0.f(jSONObjectE3);
                    List listE0 = AbstractC5868ln2.e0(AbstractC8011tn2.r(a40.c, "\r\n", str16, false), new String[]{str16});
                    int i5 = a40.e;
                    int i6 = i5 - 3;
                    int i7 = i6 < 0 ? 0 : i6;
                    int i8 = i5 + 1;
                    int size = listE0.size() - 1;
                    if (i8 > size) {
                        i8 = size;
                    }
                    String strQ = i7 > i8 ? "" : AbstractC6552oM.Q(new ZB0(i7, i8, 1), "\n", null, null, new C2393Xa(12, listE0), 30);
                    StringBuilder sb = new StringBuilder();
                    sb.append(strG3);
                    sb.append(" me line ");
                    sb.append(i5);
                    sb.append(" pe badlaav ho gaya");
                    sb.append(strG4);
                    AbstractC0707Gu0.p(sb, str4, " — ", strF, "\n\n");
                    sb.append(strQ);
                    return AbstractC0094Ax.r(str2, str, sb.toString(), true);
                }
                return AbstractC0094Ax.r(str2, str, "Unknown tool: ".concat(str15), false);
            case -1652335924:
                if (!str15.equals("github_read_issue")) {
                    str2 = "success";
                    str = "message";
                    return AbstractC0094Ax.r(str2, str, "Unknown tool: ".concat(str15), false);
                }
                c0983Jl0.getClass();
                String strG5 = C0359Dl0.g(c0359Dl0, jSONObject);
                int iOptInt = jSONObject.optInt("number");
                JSONObject jSONObjectD = C0359Dl0.d(c0359Dl0, "/repos/" + strG5 + "/issues/" + iOptInt, strG5 + "#" + iOptInt);
                String strH2 = C0983Jl0.h(jSONObjectD);
                StringBuilder sb2 = new StringBuilder();
                String strOptString11 = jSONObjectD.optString("title");
                String strOptString12 = jSONObjectD.optString("state");
                String str23 = " (";
                StringBuilder sbK = AbstractC0094Ax.k("#", iOptInt, " ", strOptString11, " (");
                sbK.append(strOptString12);
                sbK.append(")");
                sb2.append(sbK.toString());
                if (!AbstractC8011tn2.o(strH2)) {
                    sb2.append("\nLabels: ".concat(strH2));
                }
                String str24 = "user";
                C8289uq0.z("user", jSONObjectD);
                sb2.append(str16.concat(""));
                JSONObject jSONObjectOptJSONObject4 = jSONObjectD.optJSONObject("user");
                String strOptString13 = jSONObjectOptJSONObject4 != null ? jSONObjectOptJSONObject4.optString("login") : null;
                String str25 = " ";
                String str26 = str16;
                Object obj3 = "created_at";
                sb2.append("Khola: " + strOptString13 + " — " + C8289uq0.d(C8289uq0.z("created_at", jSONObjectD)));
                String strZ = C8289uq0.z("body", jSONObjectD);
                if (strZ != null) {
                    sb2.append("\n\n" + C8289uq0.g(strZ, 1800, "…(aur bhi hai)"));
                }
                if (jSONObjectD.optInt("comments") > 0) {
                    JSONArray jSONArrayA = C0359Dl0.a(c0359Dl0, AbstractC0094Ax.i("/repos/", strG5, "/issues/", iOptInt, "/comments?per_page=10"), AbstractC0707Gu0.l(iOptInt, strG5, "#", " comments"));
                    sb2.append("\n\nBaat-cheet:");
                    int length = jSONArrayA.length();
                    int i9 = 0;
                    while (i9 < length) {
                        JSONObject jSONObjectOptJSONObject5 = jSONArrayA.optJSONObject(i9);
                        if (jSONObjectOptJSONObject5 == null) {
                            str5 = str26;
                            obj3 = obj3;
                            str6 = str25;
                            i = 1;
                            str7 = str23;
                        } else {
                            JSONObject jSONObjectOptJSONObject6 = jSONObjectOptJSONObject5.optJSONObject(str24);
                            String strOptString14 = jSONObjectOptJSONObject6 != null ? jSONObjectOptJSONObject6.optString("login") : null;
                            String strD = C8289uq0.d(C8289uq0.z(obj3, jSONObjectOptJSONObject5));
                            str5 = str26;
                            str6 = str25;
                            String strG6 = C8289uq0.g(AbstractC8011tn2.r(jSONObjectOptJSONObject5.optString("body"), str5, str6, false), 300, "…(aur bhi hai)");
                            str7 = str23;
                            StringBuilder sbN = AbstractC0094Ax.n("\n— ", strOptString14, str7, strD, "): ");
                            sbN.append(strG6);
                            sb2.append(sbN.toString());
                            i = 1;
                        }
                        i9 += i;
                        str23 = str7;
                        str25 = str6;
                        jSONArrayA = jSONArrayA;
                        str24 = str24;
                        obj3 = obj3;
                        str26 = str5;
                    }
                }
                sb2.append(str26 + jSONObjectD.optString("html_url"));
                String string = sb2.toString();
                if (string.length() > 4000) {
                    String strP0 = AbstractC5868ln2.p0(4000, string);
                    int iP = AbstractC5868ln2.P(strP0, '\n', 0, 6);
                    if (iP > 2000) {
                        strP0 = AbstractC5868ln2.p0(iP, strP0);
                    }
                    string = strP0.concat("\n…(aur bhi hai)");
                }
                return AbstractC0094Ax.r("success", "message", string, true);
            case -1023231703:
                if (str15.equals("github_read_file")) {
                    c0983Jl0.getClass();
                    String strG7 = C0359Dl0.g(c0359Dl0, jSONObject);
                    String strOptString15 = jSONObject.optString(str19);
                    String strOptString16 = jSONObject.optString("ref");
                    String strG8 = NK.g(strG7, str18, strOptString15);
                    String strH3 = C0359Dl0.h(c0359Dl0, C0983Jl0.g(strG7, strOptString15, strOptString16), strG8);
                    for (int i10 = 0; i10 < strH3.length(); i10++) {
                        if (strH3.charAt(i10) == 0) {
                            return AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("'", strOptString15, "' binary file lag rahi hai — text nahi hai."), false);
                        }
                    }
                    List listE1 = AbstractC5868ln2.e0(AbstractC8011tn2.r(strH3, "\r\n", str16, false), new String[]{str16});
                    int iOptInt2 = jSONObject.optInt("from_line", 1);
                    if (iOptInt2 < 1) {
                        iOptInt2 = 1;
                    }
                    int i11 = (AbstractC9316yf3.i(jSONObject.optInt("max_lines", 400), 1, 900) + iOptInt2) - 1;
                    int size2 = listE1.size();
                    if (i11 > size2) {
                        i11 = size2;
                    }
                    if (iOptInt2 > listE1.size()) {
                        return AbstractC0094Ax.r("success", "message", AbstractC3708dj.l(AbstractC1329Mu.l("'", listE1.size(), strOptString15, "' me sirf ", " line hain, line "), iOptInt2, " hai hi nahi."), false);
                    }
                    String strQ2 = AbstractC6552oM.Q(new ZB0(iOptInt2, i11, 1), "\n", null, null, new C2393Xa(13, listE1), 30);
                    String strConcat = AbstractC8011tn2.o(strOptString16) ^ true ? " @".concat(strOptString16) : "";
                    String str27 = strG8 + strConcat + " — " + listE1.size() + " lines";
                    if (i11 < listE1.size()) {
                        int i12 = i11 + 1;
                        strL = AbstractC3708dj.l(AbstractC1329Mu.k(i12, listE1.size(), "\n…(line ", " se ", " tak baaki hai — from_line="), i12, " bolo)");
                    } else {
                        strL = "";
                    }
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append(str27);
                    sb3.append(", dikha rahi hoon ");
                    sb3.append(iOptInt2);
                    sb3.append("-");
                    sb3.append(i11);
                    return AbstractC0094Ax.r("success", "message", AbstractC1329Mu.i(":\n\n", strQ2, strL, sb3), true);
                }
                str = "message";
                str2 = "success";
                return AbstractC0094Ax.r(str2, str, "Unknown tool: ".concat(str15), false);
            case -779241924:
                if (str15.equals("github_list_repos")) {
                    c0983Jl0.getClass();
                    String lowerCase = AbstractC5868ln2.s0(jSONObject.optString("query")).toString().toLowerCase(Locale.ROOT);
                    int i13 = AbstractC9316yf3.i(jSONObject.optInt("limit", 20), 1, 60);
                    c0359Dl0.getClass();
                    ArrayList arrayList2 = new ArrayList(2);
                    C8537vl0 c8537vl0 = c0359Dl0.a;
                    c8537vl0.getClass();
                    C3984el0 c3984el0E = C8537vl0.e("/user/repos?sort=pushed&per_page=50&affiliation=owner,collaborator");
                    if (c3984el0E != null) {
                        listSingletonList = Collections.singletonList(c3984el0E);
                        str8 = "message";
                    } else {
                        ArrayList arrayList3 = new ArrayList(2);
                        String strConcat2 = AbstractC8011tn2.u("/user/repos?sort=pushed&per_page=50&affiliation=owner,collaborator", "http", false) ? "/user/repos?sort=pushed&per_page=50&affiliation=owner,collaborator" : "https://api.github.com".concat("/user/repos?sort=pushed&per_page=50&affiliation=owner,collaborator");
                        int i14 = 0;
                        for (int i15 = 2; strConcat2 != null && i14 < i15; i15 = 2) {
                            KT1 kt1F = AbstractC6494o8.f(strConcat2);
                            kt1F.c = c8537vl0.d("application/vnd.github+json").f();
                            kt1F.b();
                            AbstractC4788hl0 abstractC4788hl0A = C8537vl0.a(kt1F.a());
                            arrayList3.add(abstractC4788hl0A);
                            if (abstractC4788hl0A instanceof C4520gl0) {
                                String str28 = ((C4520gl0) abstractC4788hl0A).b;
                                if (str28 == null) {
                                    str9 = str14;
                                    c8537vl0 = c8537vl0;
                                    arrayList = arrayList3;
                                    i2 = 1;
                                    strConcat2 = null;
                                }
                                Iterator it2 = AbstractC5868ln2.e0(str28, new String[]{","}).iterator();
                                while (true) {
                                    if (!it2.hasNext()) {
                                        str9 = str14;
                                        c8537vl0 = c8537vl0;
                                        arrayList = arrayList3;
                                        i2 = 1;
                                        strConcat2 = null;
                                    }
                                    String str29 = (String) it2.next();
                                    c8537vl0 = c8537vl0;
                                    if (AbstractC5868ln2.x(str29, "rel=\"next\"", false)) {
                                        Iterator it3 = it2;
                                        arrayList = arrayList3;
                                        int iK = AbstractC5868ln2.K(str29, '<', 0, false, 6);
                                        int i16 = iK + 1;
                                        str9 = str14;
                                        int iK2 = AbstractC5868ln2.K(str29, '>', i16, false, 4);
                                        if (iK >= 0 && iK2 > iK) {
                                            strConcat2 = str29.substring(i16, iK2);
                                            i2 = 1;
                                        }
                                        it2 = it3;
                                        arrayList3 = arrayList;
                                        str14 = str9;
                                        break;
                                    }
                                    break;
                                }
                                break;
                                i14 += i2;
                                c8537vl0 = c8537vl0;
                                arrayList3 = arrayList;
                                str14 = str9;
                            } else {
                                str8 = str14;
                                listSingletonList = arrayList3;
                            }
                        }
                        str8 = str14;
                        listSingletonList = arrayList3;
                    }
                    Iterator it4 = listSingletonList.iterator();
                    while (it4.hasNext()) {
                        arrayList2.add(new JSONArray(C0359Dl0.b((AbstractC4788hl0) it4.next(), "repos")));
                    }
                    ArrayList arrayList4 = new ArrayList(i13);
                    Iterator it5 = arrayList2.iterator();
                    while (it5.hasNext()) {
                        JSONArray jSONArray2 = (JSONArray) it5.next();
                        int length2 = jSONArray2.length();
                        int i17 = 0;
                        while (true) {
                            if (i17 >= length2) {
                                it = it5;
                            } else {
                                JSONObject jSONObjectOptJSONObject7 = jSONArray2.optJSONObject(i17);
                                if (jSONObjectOptJSONObject7 == null) {
                                    it = it5;
                                } else {
                                    String strOptString17 = jSONObjectOptJSONObject7.optString(str17);
                                    if (lowerCase.length() > 0) {
                                        it = it5;
                                        if (AbstractC5868ln2.x(strOptString17.toLowerCase(Locale.ROOT), lowerCase, false)) {
                                        }
                                    } else {
                                        it = it5;
                                    }
                                    ArrayList arrayList5 = new ArrayList(3);
                                    arrayList5.add(jSONObjectOptJSONObject7.optBoolean("private") ? "private" : "public");
                                    String strZ2 = C8289uq0.z("language", jSONObjectOptJSONObject7);
                                    if (strZ2 != null) {
                                        arrayList5.add(strZ2);
                                    }
                                    String strD2 = C8289uq0.d(C8289uq0.z("pushed_at", jSONObjectOptJSONObject7));
                                    if (!(!AbstractC8011tn2.o(strD2))) {
                                        strD2 = null;
                                    }
                                    if (strD2 != null) {
                                        arrayList5.add(strD2);
                                    }
                                    arrayList4.add(strOptString17 + " (" + AbstractC6552oM.Q(arrayList5, ", ", null, null, null, 62) + ")");
                                    if (arrayList4.size() >= i13) {
                                    }
                                }
                                i17++;
                                it5 = it;
                            }
                        }
                        if (arrayList4.size() >= i13) {
                            if (arrayList4.isEmpty()) {
                                return AbstractC0094Ax.r("success", str8, "Repos:\n".concat(AbstractC6552oM.Q(arrayList4, "\n", null, null, null, 62)), true);
                            }
                            if (lowerCase.length() == 0) {
                                strE = "Koi repo nahi mila.";
                            } else {
                                strE = AbstractC6079mb1.e("'", jSONObject.optString("query"), "' se koi repo match nahi hua.");
                            }
                            return AbstractC0094Ax.r("success", str8, strE, false);
                        }
                        it5 = it;
                    }
                    if (arrayList4.isEmpty()) {
                        return AbstractC0094Ax.r("success", str8, "Repos:\n".concat(AbstractC6552oM.Q(arrayList4, "\n", null, null, null, 62)), true);
                    }
                    if (lowerCase.length() == 0) {
                        strE = "Koi repo nahi mila.";
                    } else {
                        strE = AbstractC6079mb1.e("'", jSONObject.optString("query"), "' se koi repo match nahi hua.");
                    }
                    return AbstractC0094Ax.r("success", str8, strE, false);
                }
                str = "message";
                str2 = "success";
                return AbstractC0094Ax.r(str2, str, "Unknown tool: ".concat(str15), false);
            case 69712180:
                if (str15.equals("github_delete_file")) {
                    c0983Jl0.getClass();
                    String strG9 = C0359Dl0.g(c0359Dl0, jSONObject);
                    String strOptString18 = jSONObject.optString(str19);
                    String strOptString19 = jSONObject.optString("branch");
                    JSONObject jSONObjectE4 = C0359Dl0.e(c0359Dl0, C0983Jl0.g(strG9, strOptString18, strOptString19));
                    if (jSONObjectE4 == null) {
                        return AbstractC0094Ax.r("success", "message", AbstractC6079mb1.f("'", strG9, str18, strOptString18, "' pehle se hi nahi hai — delete karne ko kuch nahi."), false);
                    }
                    String strOptString20 = jSONObjectE4.optString("sha");
                    if (strOptString20 == null || !(!AbstractC8011tn2.o(strOptString20)) || strOptString20.equals("null")) {
                        strOptString20 = null;
                    }
                    if (strOptString20 == null) {
                        return AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("'", strOptString18, "' ka sha nahi mila — folder to nahi hai ye?"), false);
                    }
                    JSONObject jSONObject2 = new JSONObject();
                    String strOptString21 = jSONObject.optString("message");
                    if (AbstractC8011tn2.o(strOptString21)) {
                        strOptString21 = AbstractC6079mb1.e("Delete ", strOptString18, " via Maya");
                    }
                    jSONObject2.put("message", strOptString21);
                    jSONObject2.put("sha", strOptString20);
                    if (!AbstractC8011tn2.o(strOptString19)) {
                        jSONObject2.put("branch", strOptString19);
                    }
                    C0432Ed1 c0432Ed1 = C8537vl0.b;
                    StringBuilder sbC = AbstractC2868ab2.c(strG9, str18, strOptString18, " delete ho gayi — ", C0983Jl0.f(new JSONObject(C0359Dl0.b(c0359Dl0.a.g("DELETE", AbstractC1258Mc0.j("/repos/", strG9, "/contents/", C0675Gm0.A(strOptString18)), jSONObject2.toString()), NK.g(strG9, str18, strOptString18)))));
                    sbC.append(". History me abhi bhi hai, wapas chahiye to nikal sakte hain.");
                    return AbstractC0094Ax.r("success", "message", sbC.toString(), true);
                }
                str = "message";
                str2 = "success";
                return AbstractC0094Ax.r(str2, str, "Unknown tool: ".concat(str15), false);
            case 165017266:
                if (str15.equals("github_create_issue")) {
                    c0983Jl0.getClass();
                    String strG10 = C0359Dl0.g(c0359Dl0, jSONObject);
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.put("title", jSONObject.optString("title"));
                    String strOptString22 = jSONObject.optString("body");
                    if (!(!AbstractC8011tn2.o(strOptString22))) {
                        strOptString22 = null;
                    }
                    if (strOptString22 != null) {
                        jSONObject3.put("body", strOptString22);
                    }
                    String strOptString23 = jSONObject.optString("labels");
                    if (!(!AbstractC8011tn2.o(strOptString23))) {
                        strOptString23 = null;
                    }
                    if (strOptString23 != null) {
                        JSONArray jSONArray3 = new JSONArray();
                        List listE2 = AbstractC5868ln2.e0(strOptString23, new String[]{","});
                        ArrayList arrayList6 = new ArrayList(AbstractC7088qM.r(listE2, 10));
                        Iterator it6 = listE2.iterator();
                        while (it6.hasNext()) {
                            AbstractC0094Ax.w((String) it6.next(), arrayList6);
                        }
                        ArrayList arrayList7 = new ArrayList();
                        for (Object obj4 : arrayList6) {
                            if (((String) obj4).length() > 0) {
                                arrayList7.add(obj4);
                            }
                        }
                        Iterator it7 = arrayList7.iterator();
                        while (it7.hasNext()) {
                            jSONArray3.put((String) it7.next());
                        }
                        jSONObject3.put("labels", jSONArray3);
                    }
                    JSONObject jSONObjectF = c0359Dl0.f(AbstractC6079mb1.e("/repos/", strG10, "/issues"), strG10 + " ka issue", jSONObject3);
                    return AbstractC0094Ax.r("success", "message", AbstractC6079mb1.c(jSONObjectF.optInt("number"), "Issue #", " ban gaya\n", jSONObjectF.optString("html_url")), true);
                }
                str = "message";
                str2 = "success";
                return AbstractC0094Ax.r(str2, str, "Unknown tool: ".concat(str15), false);
            case 652216264:
                if (str15.equals("github_search_code")) {
                    c0983Jl0.getClass();
                    String strOptString24 = jSONObject.optString("query");
                    String strOptString25 = jSONObject.optString("repo");
                    String strOptString26 = jSONObject.optString("language");
                    if (!AbstractC8011tn2.o(strOptString25)) {
                        C0432Ed1 c0432Ed2 = C8537vl0.b;
                        strH = AbstractC1329Mu.h("repo:", C0675Gm0.G(strOptString25, c0359Dl0.b));
                    } else if (!AbstractC8011tn2.o(c0359Dl0.b)) {
                        strH = "user:" + c0359Dl0.b;
                    } else {
                        strH = "";
                    }
                    List listI = AbstractC6820pM.i(strOptString24, strH, AbstractC8011tn2.o(strOptString26) ? "" : "language:".concat(strOptString26));
                    ArrayList arrayList8 = new ArrayList();
                    for (Object obj5 : listI) {
                        if (!AbstractC8011tn2.o((String) obj5)) {
                            arrayList8.add(obj5);
                        }
                    }
                    String strQ3 = AbstractC6552oM.Q(arrayList8, " ", null, null, null, 62);
                    C0432Ed1 c0432Ed3 = C8537vl0.b;
                    String strE2 = AbstractC6079mb1.e("/search/code?q=", C0675Gm0.z(strQ3), "&per_page=15");
                    c0359Dl0.getClass();
                    JSONObject jSONObject4 = new JSONObject(C0359Dl0.b(c0359Dl0.a.c(strE2, "application/vnd.github.text-match+json"), "'" + strOptString24 + "'"));
                    JSONArray jSONArrayOptJSONArray = jSONObject4.optJSONArray("items");
                    if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() == 0) {
                        return AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("'", strOptString24, "' kahin nahi mila."), false);
                    }
                    StringBuilder sb4 = new StringBuilder(AbstractC0094Ax.i("'", strOptString24, "' — ", jSONObject4.optInt("total_count"), " jagah mila:\n"));
                    int length3 = jSONArrayOptJSONArray.length();
                    int i18 = 0;
                    while (i18 < length3) {
                        JSONObject jSONObjectOptJSONObject8 = jSONArrayOptJSONArray.optJSONObject(i18);
                        if (jSONObjectOptJSONObject8 == null) {
                            str10 = str17;
                            jSONArray = jSONArrayOptJSONArray;
                            i3 = length3;
                            str19 = str19;
                            str12 = str16;
                            str11 = str18;
                        } else {
                            JSONObject jSONObjectOptJSONObject9 = jSONObjectOptJSONObject8.optJSONObject("repository");
                            str10 = str17;
                            str11 = str18;
                            str12 = str16;
                            sb4.append(str12 + NK.g(jSONObjectOptJSONObject9 != null ? jSONObjectOptJSONObject9.optString(str10) : null, str11, jSONObjectOptJSONObject8.optString(str19)));
                            JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject8.optJSONArray("text_matches");
                            String strOptString27 = (jSONArrayOptJSONArray2 == null || (jSONObjectOptJSONObject2 = jSONArrayOptJSONArray2.optJSONObject(0)) == null) ? null : jSONObjectOptJSONObject2.optString("fragment");
                            if (strOptString27 == null) {
                                strOptString27 = "";
                            }
                            jSONArray = jSONArrayOptJSONArray;
                            C8767wd0 c8767wd0 = new C8767wd0(Z42.f(new HE2(AbstractC5868ln2.R(strOptString27), C3169bi0.d0), C3169bi0.e0));
                            while (true) {
                                if (c8767wd0.hasNext()) {
                                    Object next = c8767wd0.next();
                                    i3 = length3;
                                    if (AbstractC5868ln2.x((String) next, AbstractC5868ln2.s0(strOptString24).toString(), true)) {
                                        obj2 = next;
                                    } else {
                                        length3 = i3;
                                    }
                                } else {
                                    i3 = length3;
                                    obj2 = null;
                                }
                            }
                            String str30 = (String) obj2;
                            if (str30 == null) {
                                String strOptString28 = (jSONArrayOptJSONArray2 == null || (jSONObjectOptJSONObject = jSONArrayOptJSONArray2.optJSONObject(0)) == null) ? null : jSONObjectOptJSONObject.optString("fragment");
                                if (strOptString28 == null) {
                                    strOptString28 = "";
                                }
                                HE2 he2R = AbstractC5868ln2.R(strOptString28);
                                Iterator it8 = he2R.a.iterator();
                                while (true) {
                                    if (it8.hasNext()) {
                                        String string2 = AbstractC5868ln2.s0((String) he2R.b.k(it8.next())).toString();
                                        if (string2.length() > 0) {
                                            str30 = string2;
                                        }
                                    } else {
                                        str30 = null;
                                    }
                                }
                            }
                            if (str30 != null && !AbstractC8011tn2.o(str30)) {
                                sb4.append("\n    ".concat(AbstractC5868ln2.p0(140, str30)));
                            }
                        }
                        i18++;
                        jSONArrayOptJSONArray = jSONArray;
                        str17 = str10;
                        str18 = str11;
                        str16 = str12;
                        str19 = str19;
                        length3 = i3;
                    }
                    String string3 = sb4.toString();
                    if (string3.length() > 3500) {
                        String strP1 = AbstractC5868ln2.p0(3500, string3);
                        int iP2 = AbstractC5868ln2.P(strP1, '\n', 0, 6);
                        if (iP2 > 1750) {
                            strP1 = AbstractC5868ln2.p0(iP2, strP1);
                        }
                        string3 = strP1.concat("\n…(aur bhi hai)");
                    }
                    return AbstractC0094Ax.r("success", "message", string3, true);
                }
                str = "message";
                str2 = "success";
                return AbstractC0094Ax.r(str2, str, "Unknown tool: ".concat(str15), false);
            case 1368665887:
                if (str15.equals("github_list_issues")) {
                    c0983Jl0.getClass();
                    String strG11 = C0359Dl0.g(c0359Dl0, jSONObject);
                    String strOptString29 = jSONObject.optString("state");
                    if (AbstractC8011tn2.o(strOptString29)) {
                        strOptString29 = "open";
                    }
                    String strOptString30 = jSONObject.optString("label");
                    String strOptString31 = jSONObject.optString("assignee");
                    StringBuilder sb5 = new StringBuilder(AbstractC6079mb1.f("/repos/", strG11, "/issues?state=", strOptString29, "&per_page=30"));
                    if (!AbstractC8011tn2.o(strOptString30)) {
                        C0432Ed1 c0432Ed4 = C8537vl0.b;
                        sb5.append("&labels=".concat(C0675Gm0.z(strOptString30)));
                    }
                    if (!AbstractC8011tn2.o(strOptString31)) {
                        C0432Ed1 c0432Ed5 = C8537vl0.b;
                        sb5.append("&assignee=".concat(C0675Gm0.z(strOptString31)));
                    }
                    JSONArray jSONArrayA2 = C0359Dl0.a(c0359Dl0, sb5.toString(), strG11 + " ke issues");
                    ArrayList arrayList9 = new ArrayList();
                    int length4 = jSONArrayA2.length();
                    int i19 = 0;
                    while (i19 < length4) {
                        JSONObject jSONObjectOptJSONObject10 = jSONArrayA2.optJSONObject(i19);
                        if (jSONObjectOptJSONObject10 == null || jSONObjectOptJSONObject10.has("pull_request")) {
                            str13 = str13;
                            str20 = str20;
                        } else {
                            String strH4 = C0983Jl0.h(jSONObjectOptJSONObject10);
                            JSONArray jSONArrayOptJSONArray3 = jSONObjectOptJSONObject10.optJSONArray("assignees");
                            String strOptString32 = (jSONArrayOptJSONArray3 == null || (jSONObjectOptJSONObject3 = jSONArrayOptJSONArray3.optJSONObject(0)) == null) ? null : jSONObjectOptJSONObject3.optString("login");
                            int iOptInt3 = jSONObjectOptJSONObject10.optInt(str20);
                            String strOptString33 = jSONObjectOptJSONObject10.optString(str13);
                            String strE3 = AbstractC8011tn2.o(strH4) ^ true ? AbstractC6079mb1.e(" [", strH4, "]") : "";
                            String strConcat3 = (strOptString32 == null || AbstractC8011tn2.o(strOptString32)) ? "" : " → ".concat(strOptString32);
                            String strD3 = C8289uq0.d(C8289uq0.z("updated_at", jSONObjectOptJSONObject10));
                            StringBuilder sbK2 = AbstractC0094Ax.k("#", iOptInt3, " ", strOptString33, strE3);
                            sbK2.append(strConcat3);
                            sbK2.append(" — ");
                            sbK2.append(strD3);
                            arrayList9.add(sbK2.toString());
                        }
                        i19++;
                        jSONArrayA2 = jSONArrayA2;
                        length4 = length4;
                        str20 = str20;
                        str13 = str13;
                    }
                    if (arrayList9.isEmpty()) {
                        return AbstractC0094Ax.r("success", "message", AbstractC7055qD2.k(strG11, " me koi ", strOptString29, " issue nahi hai."), true);
                    }
                    String strG12 = NK.g(strG11, " issues:\n", AbstractC6552oM.Q(arrayList9, "\n", null, null, null, 62));
                    if (strG12.length() > 2500) {
                        String strP2 = AbstractC5868ln2.p0(2500, strG12);
                        int iP3 = AbstractC5868ln2.P(strP2, '\n', 0, 6);
                        if (iP3 > 1250) {
                            strP2 = AbstractC5868ln2.p0(iP3, strP2);
                        }
                        strG12 = strP2.concat("\n…(aur bhi hai)");
                    }
                    return AbstractC0094Ax.r("success", "message", strG12, true);
                }
                str = "message";
                str2 = "success";
                return AbstractC0094Ax.r(str2, str, "Unknown tool: ".concat(str15), false);
            case 1698385270:
                if (str15.equals("github_close_issue")) {
                    c0983Jl0.getClass();
                    String strG13 = C0359Dl0.g(c0359Dl0, jSONObject);
                    int iOptInt4 = jSONObject.optInt("number");
                    boolean zOptBoolean = jSONObject.optBoolean("reopen", false);
                    JSONObject jSONObject5 = new JSONObject();
                    jSONObject5.put("state", zOptBoolean ? "open" : "closed");
                    if (!zOptBoolean) {
                        String strOptString34 = jSONObject.optString("reason");
                        if (AbstractC8011tn2.o(strOptString34)) {
                            strOptString34 = "completed";
                        }
                        jSONObject5.put("state_reason", strOptString34);
                    }
                    JSONObject jSONObject6 = new JSONObject(C0359Dl0.b(c0359Dl0.a.g("PATCH", "/repos/" + strG13 + "/issues/" + iOptInt4, jSONObject5.toString()), AbstractC6494o8.k(strG13, iOptInt4, "#")));
                    String str31 = zOptBoolean ? "phir se khol diya" : "band kar diya";
                    String strOptString35 = jSONObject6.optString("title");
                    StringBuilder sb6 = new StringBuilder();
                    sb6.append(strG13);
                    sb6.append("#");
                    sb6.append(iOptInt4);
                    sb6.append(" ");
                    sb6.append(strOptString35);
                    return AbstractC0094Ax.r("success", "message", NK.h(sb6, " — ", str31), true);
                }
                str = "message";
                str2 = "success";
                return AbstractC0094Ax.r(str2, str, "Unknown tool: ".concat(str15), false);
            case 1889033117:
                if (str15.equals("github_comment_issue")) {
                    c0983Jl0.getClass();
                    String strG14 = C0359Dl0.g(c0359Dl0, jSONObject);
                    int iOptInt5 = jSONObject.optInt("number");
                    return AbstractC0094Ax.r("success", "message", AbstractC1258Mc0.i(strG14, iOptInt5, "#", " pe comment daal diya\n", c0359Dl0.f(AbstractC0094Ax.i("/repos/", strG14, "/issues/", iOptInt5, "/comments"), AbstractC6494o8.k(strG14, iOptInt5, "#"), new JSONObject().put("body", jSONObject.optString("body"))).optString("html_url")), true);
                }
                str = "message";
                str2 = "success";
                return AbstractC0094Ax.r(str2, str, "Unknown tool: ".concat(str15), false);
            default:
                str = "message";
                str2 = "success";
                return AbstractC0094Ax.r(str2, str, "Unknown tool: ".concat(str15), false);
        }
    }
}
