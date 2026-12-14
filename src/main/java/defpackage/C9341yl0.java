package defpackage;

import android.content.Context;
import java.io.BufferedReader;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: yl0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9341yl0 extends AbstractC0775Hl0 {
    public static final Set c = B52.i("merge", "squash", "rebase");
    public static final Set d = B52.i("success", "neutral", "skipped");
    public final List b;

    public C9341yl0(Context context) {
        super(context);
        this.b = AbstractC6820pM.i("github_my_work", "github_list_prs", "github_read_pr", "github_create_pr", "github_merge_pr", "github_create_branch", "github_actions_status", "github_actions_log", "github_list_releases", "github_create_gist");
    }

    public static final JSONObject e(C9341yl0 c9341yl0, C0359Dl0 c0359Dl0, JSONObject jSONObject) throws C0463El0 {
        Object next;
        Object next2;
        Object nu1;
        LT1 lt1A;
        Object nu2;
        Throwable th;
        Charset charsetA;
        Object nu3;
        c9341yl0.getClass();
        String strG = C0359Dl0.g(c0359Dl0, jSONObject);
        int i = AbstractC9316yf3.i(jSONObject.optInt("lines", 60), 10, 300);
        String strOptString = jSONObject.optString("run_id");
        if (!(!AbstractC8011tn2.o(strOptString))) {
            strOptString = null;
        }
        if (strOptString == null) {
            JSONObject jSONObjectI = i(C0359Dl0.d(c0359Dl0, AbstractC6079mb1.e("/repos/", strG, "/actions/runs?per_page=15"), strG + " ke builds").optJSONArray("workflow_runs"));
            strOptString = jSONObjectI != null ? Long.valueOf(jSONObjectI.optLong("id")).toString() : null;
            if (strOptString == null) {
                return AbstractC0094Ax.r("success", "message", AbstractC3708dj.j(strG, " pe koi failed build nahi mili — sab paas hai."), true);
            }
        }
        JSONArray jSONArrayOptJSONArray = C0359Dl0.d(c0359Dl0, AbstractC6079mb1.f("/repos/", strG, "/actions/runs/", strOptString, "/jobs"), "run " + strOptString + " ke jobs").optJSONArray("jobs");
        ZB0 zb0O = AbstractC9316yf3.o(0, jSONArrayOptJSONArray != null ? jSONArrayOptJSONArray.length() : 0);
        ArrayList arrayList = new ArrayList();
        YB0 it = zb0O.iterator();
        while (it.Q) {
            JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray != null ? jSONArrayOptJSONArray.optJSONObject(it.a()) : null;
            if (jSONObjectOptJSONObject != null) {
                arrayList.add(jSONObjectOptJSONObject);
            }
        }
        Iterator it2 = arrayList.iterator();
        do {
            if (!it2.hasNext()) {
                next = null;
                break;
            }
            next = it2.next();
        } while (!AbstractC2894ag3.b(((JSONObject) next).optString("conclusion"), "failure"));
        JSONObject jSONObject2 = (JSONObject) next;
        if (jSONObject2 == null) {
            return AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("Run ", strOptString, " me koi failed job nahi mila — ho sakta hai wo cancel hui ho."), false);
        }
        JSONArray jSONArrayOptJSONArray2 = jSONObject2.optJSONArray("steps");
        ZB0 zb0O2 = AbstractC9316yf3.o(0, jSONArrayOptJSONArray2 != null ? jSONArrayOptJSONArray2.length() : 0);
        ArrayList arrayList2 = new ArrayList();
        YB0 it3 = zb0O2.iterator();
        while (it3.Q) {
            int iA = it3.a();
            JSONArray jSONArrayOptJSONArray3 = jSONObject2.optJSONArray("steps");
            JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray3 != null ? jSONArrayOptJSONArray3.optJSONObject(iA) : null;
            if (jSONObjectOptJSONObject2 != null) {
                arrayList2.add(jSONObjectOptJSONObject2);
            }
        }
        Iterator it4 = arrayList2.iterator();
        do {
            if (!it4.hasNext()) {
                next2 = null;
                break;
            }
            next2 = it4.next();
        } while (!AbstractC2894ag3.b(((JSONObject) next2).optString("conclusion"), "failure"));
        JSONObject jSONObject3 = (JSONObject) next2;
        String strOptString2 = jSONObject3 != null ? jSONObject3.optString("name") : null;
        StringBuilder sbM = AbstractC0094Ax.m("/repos/", strG, "/actions/jobs/", jSONObject2.optLong("id"));
        sbM.append("/logs");
        String string = sbM.toString();
        C8537vl0 c8537vl0 = c0359Dl0.a;
        c8537vl0.getClass();
        AbstractC4788hl0 abstractC4788hl0E = C8537vl0.e(string);
        if (abstractC4788hl0E == null) {
            try {
                C4273fq1 c4273fq1 = (C4273fq1) C8537vl0.d.getValue();
                KT1 kt1F = c8537vl0.f(string, "application/vnd.github.raw");
                kt1F.b();
                nu1 = c4273fq1.b(kt1F.a()).f();
            } catch (Throwable th2) {
                nu1 = new NU1(th2);
            }
            Throwable thA = OU1.a(nu1);
            if (thA == null) {
                GU1 gu1 = (GU1) nu1;
                String strD = gu1.T.d("Location");
                if (strD == null) {
                    strD = null;
                }
                int i2 = gu1.R;
                boolean z = 200 <= i2 && i2 < 300;
                if (z || strD != null) {
                    gu1.close();
                    if (z) {
                        KT1 kt1F2 = c8537vl0.f(string, "application/vnd.github.raw");
                        kt1F2.b();
                        lt1A = kt1F2.a();
                    } else {
                        KT1 kt1 = new KT1();
                        kt1.f(strD);
                        kt1.b();
                        lt1A = kt1.a();
                    }
                    try {
                        C0432Ed1 c0432Ed1 = C8537vl0.b;
                        GU1 gu1F = C0675Gm0.i().b(lt1A).f();
                        try {
                            if (gu1F.c()) {
                                C8791wi c8791wi = new C8791wi(i);
                                C5230jQ1 c5230jQ1 = new C5230jQ1();
                                C6026mO1 c6026mO1 = gu1F.U;
                                if (c6026mO1 != null) {
                                    HU1 hu1 = c6026mO1.O;
                                    if (hu1 == null) {
                                        InterfaceC2469Xt interfaceC2469XtW = c6026mO1.w();
                                        C0432Ed1 c0432Ed1M = c6026mO1.m();
                                        if (c0432Ed1M == null || (charsetA = c0432Ed1M.a(SD.a)) == null) {
                                            charsetA = SD.a;
                                        }
                                        hu1 = new HU1(interfaceC2469XtW, charsetA);
                                        c6026mO1.O = hu1;
                                    }
                                    Ta3.a(new BufferedReader(hu1, 8192), new C8269ul0(c5230jQ1, c8791wi, i, 0));
                                }
                                th = null;
                                nu2 = new C4520gl0(AbstractC6552oM.Q(c8791wi, "\n", null, null, null, 62), null);
                            } else {
                                nu2 = C8537vl0.b(gu1F.R, "", gu1F);
                                th = null;
                            }
                            AbstractC8254uh3.a(gu1F, th);
                            Throwable thA2 = OU1.a(nu2);
                            if (thA2 != null) {
                                String message = thA2.getMessage();
                                nu2 = new C4252fl0(message == null ? "network" : message);
                            }
                            abstractC4788hl0E = (AbstractC4788hl0) nu2;
                        } catch (Throwable th3) {
                            try {
                                throw th3;
                            } catch (Throwable th4) {
                                AbstractC8254uh3.a(gu1F, th3);
                                throw th4;
                            }
                        }
                    } catch (Throwable th5) {
                        nu2 = new NU1(th5);
                    }
                } else {
                    try {
                        C6026mO1 c6026mO2 = gu1.U;
                        nu3 = c6026mO2 != null ? c6026mO2.y() : null;
                    } catch (Throwable th6) {
                        nu3 = new NU1(th6);
                    }
                    if (nu3 instanceof NU1) {
                        nu3 = null;
                    }
                    String str = (String) nu3;
                    if (str == null) {
                        str = "";
                    }
                    abstractC4788hl0E = C8537vl0.b(i2, str, gu1);
                    gu1.close();
                }
            } else {
                String message2 = thA.getMessage();
                abstractC4788hl0E = new C4252fl0(message2 == null ? "network" : message2);
            }
        }
        String strB = C0359Dl0.b(abstractC4788hl0E, "job ka log");
        String strOptString3 = jSONObject2.optString("name");
        String strE = strOptString2 != null ? AbstractC6079mb1.e(", step: '", strOptString2, "'") : "";
        if (strB.length() > 4000) {
            String strP0 = AbstractC5868ln2.p0(4000, strB);
            int iP = AbstractC5868ln2.P(strP0, '\n', 0, 6);
            if (iP > 2000) {
                strP0 = AbstractC5868ln2.p0(iP, strP0);
            }
            strB = strP0.concat("\n…(shuruaat kaat di)");
        }
        StringBuilder sbC = AbstractC2868ab2.c(strG, " — job '", strOptString3, "' fail hui", strE);
        sbC.append(".\nLog ke aakhri ");
        sbC.append(i);
        sbC.append(" line:\n\n");
        sbC.append(strB);
        return AbstractC0094Ax.r("success", "message", sbC.toString(), true);
    }

    /* JADX WARN: Code duplicated, block: B:49:0x0220  */
    /* JADX WARN: Code duplicated, block: B:51:0x0224  */
    /* JADX WARN: Code duplicated, block: B:52:0x0233  */
    /* JADX WARN: Code duplicated, block: B:54:0x0239  */
    /* JADX WARN: Code duplicated, block: B:57:0x0249  */
    /* JADX WARN: Code duplicated, block: B:60:0x0258  */
    /* JADX WARN: Code duplicated, block: B:62:0x0273  */
    /* JADX WARN: Code duplicated, block: B:71:0x02f5  */
    /* JADX WARN: Code duplicated, block: B:7:0x001e  */
    /* JADX WARN: Instruction removed from duplicated block: B:62:0x0273, please report this as an issue */
    public static final Object f(C9341yl0 c9341yl0, C0359Dl0 c0359Dl0, JSONObject jSONObject, InterfaceC4174fU interfaceC4174fU) {
        C9073xl0 c9073xl0;
        String strG;
        int iOptInt;
        String lowerCase;
        String str;
        String str2;
        JSONObject jSONObjectD;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String string;
        F42 f42;
        Object obj;
        JSONObject jSONObject2;
        String strOptString;
        C9341yl0 c9341yl1 = c9341yl0;
        C0359Dl0 c0359Dl1 = c0359Dl0;
        c9341yl0.getClass();
        if (interfaceC4174fU instanceof C9073xl0) {
            c9073xl0 = (C9073xl0) interfaceC4174fU;
            int i = c9073xl0.b0;
            if ((i & Integer.MIN_VALUE) != 0) {
                c9073xl0.b0 = i - Integer.MIN_VALUE;
            } else {
                c9073xl0 = new C9073xl0(c9341yl1, interfaceC4174fU);
            }
        } else {
            c9073xl0 = new C9073xl0(c9341yl1, interfaceC4174fU);
        }
        Object obj2 = c9073xl0.Z;
        XU xu = XU.O;
        int i2 = c9073xl0.b0;
        String strOptString2 = null;
        if (i2 == 0) {
            Gg3.i(obj2);
            strG = C0359Dl0.g(c0359Dl0, jSONObject);
            iOptInt = jSONObject.optInt("number");
            String strOptString3 = jSONObject.optString("method");
            if (AbstractC8011tn2.o(strOptString3)) {
                strOptString3 = "squash";
            }
            lowerCase = strOptString3.toLowerCase(Locale.ROOT);
            if (!c.contains(lowerCase)) {
                return AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("Merge method '", lowerCase, "' hota hi nahi — merge, squash ya rebase bolo."), false);
            }
            str = "github-merge:" + strG + "#" + iOptInt;
            str2 = "/pulls/";
            jSONObjectD = C0359Dl0.d(c0359Dl1, "/repos/" + strG + "/pulls/" + iOptInt, strG + "#" + iOptInt);
            if (jSONObjectD.optBoolean("merged")) {
                return AbstractC0094Ax.r("success", "message", AbstractC0707Gu0.l(iOptInt, strG, "#", " pehle se merge ho chuka hai."), false);
            }
            str3 = "/repos/";
            if (!AbstractC2894ag3.b(jSONObjectD.optString("state"), "open")) {
                return AbstractC0094Ax.r("success", "message", AbstractC0707Gu0.l(iOptInt, strG, "#", " band hai, merge nahi ho sakta."), false);
            }
            if (!jSONObjectD.isNull("mergeable") && !jSONObjectD.optBoolean("mergeable")) {
                return AbstractC0094Ax.r("success", "message", AbstractC0707Gu0.l(iOptInt, strG, "#", " me conflict hai — pehle resolve karna padega, tabhi merge hoga."), false);
            }
            StringBuilder sb = new StringBuilder();
            str4 = "title";
            str5 = "success";
            sb.append(AbstractC0094Ax.h("#", iOptInt, " ", jSONObjectD.optString("title"), " — "));
            JSONObject jSONObjectOptJSONObject = jSONObjectD.optJSONObject("head");
            sb.append((jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optString("ref") : null) + " se ");
            JSONObject jSONObjectOptJSONObject2 = jSONObjectD.optJSONObject("base");
            sb.append((jSONObjectOptJSONObject2 != null ? jSONObjectOptJSONObject2.optString("ref") : null) + " me, ");
            sb.append(jSONObjectD.optInt("commits") + " commits, " + jSONObjectD.optInt("changed_files") + " files, ");
            str6 = "#";
            str7 = "head";
            StringBuilder sbK = AbstractC1329Mu.k(jSONObjectD.optInt("additions"), jSONObjectD.optInt("deletions"), "+", " -", ", ");
            sbK.append(lowerCase);
            sb.append(sbK.toString());
            string = sb.toString();
            if (jSONObject.optBoolean("confirmed", false)) {
                K42 k42 = K42.a;
                c9073xl0.R = c9341yl1;
                c9073xl0.S = c0359Dl1;
                c9073xl0.T = strG;
                c9073xl0.U = lowerCase;
                c9073xl0.V = str;
                c9073xl0.W = jSONObjectD;
                c9073xl0.X = string;
                c9073xl0.Y = iOptInt;
                c9073xl0.b0 = 1;
                Enum enumC = K42.a.c(str, string, "github_merge_pr", 1500L, (24 & 16) != 0, c9073xl0);
                if (enumC == xu) {
                    return xu;
                }
                obj = enumC;
                jSONObject2 = jSONObjectD;
            } else {
                f42 = null;
            }
            if (f42 != F42.O) {
                if (f42 == F42.P) {
                    return AbstractC0094Ax.r(str5, "message", K42.q(K42.a, str, string), true);
                }
                String str8 = str5;
                if (f42 != F42.Q) {
                    K42.o(K42.a, str, string, false, 12);
                }
                JSONObject jSONObjectOptJSONObject3 = jSONObjectD.optJSONObject(str7);
                strOptString2 = jSONObjectOptJSONObject3 != null ? jSONObjectOptJSONObject3.optString("sha") : null;
                c9341yl1.getClass();
                String strG2 = g(c0359Dl1, strG, strOptString2);
                String strConcat = strG2 != null ? "\n".concat(strG2) : "";
                K42 k43 = K42.a;
                return AbstractC0094Ax.r(str8, "message", AbstractC6079mb1.f("CONFIRM_REQUIRED — ye merge hone wala hai:\n", string, strConcat, "\n\nUser ko ye padh ke sunao aur haan-na poochho. Haan bole tabhi github_merge_pr ko confirmed=true ke saath dobara call karo.", K42.l(f42)), false);
            }
            String str9 = str5;
            JSONObject jSONObjectJ = AbstractC6079mb1.j("merge_method", lowerCase);
            jSONObjectJ.put("commit_title", AbstractC0707Gu0.l(iOptInt, jSONObjectD.optString(str4), " (#", ")"));
            StringBuilder sb2 = new StringBuilder();
            sb2.append(strG);
            String str10 = str6;
            sb2.append(str10);
            sb2.append(iOptInt);
            sb2.append(" merge");
            String string2 = sb2.toString();
            c0359Dl1.getClass();
            JSONObject jSONObject3 = new JSONObject(C0359Dl0.b(c0359Dl1.a.g("PUT", str3 + strG + str2 + iOptInt + "/merge", jSONObjectJ.toString()), string2));
            strOptString = jSONObject3.optString("sha");
            if (strOptString != null && (!AbstractC8011tn2.o(strOptString)) && !strOptString.equals("null")) {
                strOptString2 = strOptString;
            }
            String strP0 = AbstractC5868ln2.p0(7, strOptString2 != null ? strOptString2 : "");
            String strOptString4 = jSONObject3.optString("message");
            StringBuilder sb3 = new StringBuilder();
            sb3.append(strG);
            sb3.append(str10);
            sb3.append(iOptInt);
            sb3.append(" merge ho gaya (");
            sb3.append(strP0);
            return AbstractC0094Ax.r(str9, "message", NK.h(sb3, ") — ", strOptString4), true);
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        int i3 = c9073xl0.Y;
        String str11 = c9073xl0.X;
        jSONObject2 = c9073xl0.W;
        str = c9073xl0.V;
        lowerCase = c9073xl0.U;
        strG = c9073xl0.T;
        C0359Dl0 c0359Dl2 = c9073xl0.S;
        C9341yl0 c9341yl2 = c9073xl0.R;
        Gg3.i(obj2);
        str7 = "head";
        str4 = "title";
        str2 = "/pulls/";
        str3 = "/repos/";
        str5 = "success";
        str6 = "#";
        string = str11;
        c0359Dl1 = c0359Dl2;
        iOptInt = i3;
        c9341yl1 = c9341yl2;
        obj = obj2;
        f42 = (F42) obj;
        jSONObjectD = jSONObject2;
        if (f42 != F42.O) {
            if (f42 == F42.P) {
                return AbstractC0094Ax.r(str5, "message", K42.q(K42.a, str, string), true);
            }
            String str12 = str5;
            if (f42 != F42.Q) {
                K42.o(K42.a, str, string, false, 12);
            }
            JSONObject jSONObjectOptJSONObject4 = jSONObjectD.optJSONObject(str7);
            if (jSONObjectOptJSONObject4 != null) {
            }
            c9341yl1.getClass();
            String strG3 = g(c0359Dl1, strG, strOptString2);
            if (strG3 != null) {
            }
            K42 k44 = K42.a;
            return AbstractC0094Ax.r(str12, "message", AbstractC6079mb1.f("CONFIRM_REQUIRED — ye merge hone wala hai:\n", string, strConcat, "\n\nUser ko ye padh ke sunao aur haan-na poochho. Haan bole tabhi github_merge_pr ko confirmed=true ke saath dobara call karo.", K42.l(f42)), false);
        }
        String str13 = str5;
        JSONObject jSONObjectJ2 = AbstractC6079mb1.j("merge_method", lowerCase);
        jSONObjectJ2.put("commit_title", AbstractC0707Gu0.l(iOptInt, jSONObjectD.optString(str4), " (#", ")"));
        StringBuilder sb4 = new StringBuilder();
        sb4.append(strG);
        String str14 = str6;
        sb4.append(str14);
        sb4.append(iOptInt);
        sb4.append(" merge");
        String string3 = sb4.toString();
        c0359Dl1.getClass();
        JSONObject jSONObject4 = new JSONObject(C0359Dl0.b(c0359Dl1.a.g("PUT", str3 + strG + str2 + iOptInt + "/merge", jSONObjectJ2.toString()), string3));
        strOptString = jSONObject4.optString("sha");
        if (strOptString != null) {
            strOptString2 = strOptString;
        }
        String strP1 = AbstractC5868ln2.p0(7, strOptString2 != null ? strOptString2 : "");
        String strOptString5 = jSONObject4.optString("message");
        StringBuilder sb5 = new StringBuilder();
        sb5.append(strG);
        sb5.append(str14);
        sb5.append(iOptInt);
        sb5.append(" merge ho gaya (");
        sb5.append(strP1);
        return AbstractC0094Ax.r(str13, "message", NK.h(sb5, ") — ", strOptString5), true);
    }

    public static String g(C0359Dl0 c0359Dl0, String str, String str2) {
        Object nu1;
        JSONArray jSONArrayOptJSONArray;
        if (str2 == null || AbstractC8011tn2.o(str2)) {
            return null;
        }
        try {
            C0432Ed1 c0432Ed1 = C8537vl0.b;
            nu1 = C0359Dl0.d(c0359Dl0, "/repos/" + str + "/commits/" + C0675Gm0.z(str2) + "/check-runs", "checks");
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        if (nu1 instanceof NU1) {
            nu1 = null;
        }
        JSONObject jSONObject = (JSONObject) nu1;
        if (jSONObject == null || (jSONArrayOptJSONArray = jSONObject.optJSONArray("check_runs")) == null || jSONArrayOptJSONArray.length() == 0) {
            return null;
        }
        int length = jSONArrayOptJSONArray.length();
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        for (int i4 = 0; i4 < length; i4++) {
            JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i4);
            if (jSONObjectOptJSONObject != null) {
                if (!AbstractC2894ag3.b(jSONObjectOptJSONObject.optString("status"), "completed")) {
                    i3++;
                } else if (d.contains(jSONObjectOptJSONObject.optString("conclusion"))) {
                    i++;
                } else {
                    i2++;
                }
            }
        }
        StringBuilder sb = new StringBuilder("Checks: ");
        sb.append(i + " paas");
        if (i2 > 0) {
            AbstractC9355yo2.n(", ", i2, " fail", sb);
        }
        if (i3 > 0) {
            AbstractC9355yo2.n(", ", i3, " chal rahe hain", sb);
        }
        return sb.toString();
    }

    public static String h(C0359Dl0 c0359Dl0, String str) {
        Object nu1;
        try {
            nu1 = C0359Dl0.d(c0359Dl0, "/repos/" + str, str).optString("default_branch");
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        if (nu1 instanceof NU1) {
            nu1 = null;
        }
        String str2 = (String) nu1;
        if (str2 != null) {
            String str3 = AbstractC8011tn2.o(str2) ^ true ? str2 : null;
            if (str3 != null) {
                return str3;
            }
        }
        return "main";
    }

    public static JSONObject i(JSONArray jSONArray) {
        int i = 0;
        int length = jSONArray != null ? jSONArray.length() : 0;
        while (true) {
            if (i >= length) {
                return null;
            }
            JSONObject jSONObjectOptJSONObject = jSONArray != null ? jSONArray.optJSONObject(i) : null;
            if (jSONObjectOptJSONObject != null && AbstractC2894ag3.b(jSONObjectOptJSONObject.optString("conclusion"), "failure")) {
                return jSONObjectOptJSONObject;
            }
            i++;
        }
    }

    public static boolean j(C0359Dl0 c0359Dl0, StringBuilder sb, String str, String str2) {
        Object nu1;
        JSONArray jSONArrayOptJSONArray;
        try {
            C0432Ed1 c0432Ed1 = C8537vl0.b;
            nu1 = C0359Dl0.d(c0359Dl0, "/search/issues?q=" + C0675Gm0.z(str2) + "&per_page=8&sort=updated", str);
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        if (nu1 instanceof NU1) {
            nu1 = null;
        }
        JSONObject jSONObject = (JSONObject) nu1;
        if (jSONObject == null || (jSONArrayOptJSONArray = jSONObject.optJSONArray("items")) == null) {
            return false;
        }
        if (jSONArrayOptJSONArray.length() == 0) {
            return true;
        }
        sb.append(str + " (" + jSONObject.optInt("total_count") + "):\n");
        int length = jSONArrayOptJSONArray.length();
        for (int i = 0; i < length; i++) {
            JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
            if (jSONObjectOptJSONObject != null) {
                String strOptString = jSONObjectOptJSONObject.optString("repository_url");
                String strI0 = AbstractC5868ln2.i0(strOptString, "/repos/", "");
                if (!AbstractC8011tn2.o(strI0)) {
                    strOptString = strI0;
                }
                sb.append(AbstractC1329Mu.j(AbstractC1329Mu.l("  ", jSONObjectOptJSONObject.optInt("number"), strOptString, "#", " "), jSONObjectOptJSONObject.optString("title"), " — ", C8289uq0.d(C8289uq0.z("updated_at", jSONObjectOptJSONObject)), "\n"));
            }
        }
        sb.append("\n");
        return true;
    }

    @Override // defpackage.InterfaceC3035bC2
    public final List a() {
        return this.b;
    }

    @Override // defpackage.InterfaceC3035bC2
    public final Object b(String str, JSONObject jSONObject, InterfaceC4174fU interfaceC4174fU) {
        return d(new C8805wl0(str, this, jSONObject, null), interfaceC4174fU);
    }

    @Override // defpackage.InterfaceC3035bC2
    public final List c() {
        return AbstractC6820pM.i(C7854tC2.a("github_my_work"), C7854tC2.a("github_list_prs"), C7854tC2.a("github_read_pr"), C7854tC2.a("github_create_pr"), C7854tC2.a("github_merge_pr"), C7854tC2.a("github_create_branch"), C7854tC2.a("github_actions_status"), C7854tC2.a("github_actions_log"), C7854tC2.a("github_list_releases"), C7854tC2.a("github_create_gist"));
    }
}
