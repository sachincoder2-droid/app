package defpackage;

import android.content.Context;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: Cl0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0255Cl0 extends AbstractC0775Hl0 {
    public static final List d = AbstractC6820pM.i("app/build.gradle", "build.gradle", "build.gradle.kts", "package.json", "pyproject.toml", "requirements.txt", "Cargo.toml", "go.mod", "pom.xml", "composer.json", "Gemfile");
    public static final List e = AbstractC6820pM.i("node_modules/", "/build/", ".gradle/", "vendor/", "dist/", ".git/", "__pycache__/", ".idea/", "Pods/", "target/debug/", "target/release/");
    public final C2240Vn2 b;
    public final List c;

    public C0255Cl0(Context context, C2240Vn2 c2240Vn2) {
        super(context);
        this.b = c2240Vn2;
        this.c = AbstractC6820pM.i("github_repo_overview", "github_explain_repo", "github_browse_tree", "github_recent_commits", "github_read_commit", "github_compare_branches", "github_list_branches", "github_find_repo");
    }

    public static String e(C0359Dl0 c0359Dl0, String str) {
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

    /* JADX WARN: Code duplicated, block: B:27:0x0106  */
    public static String g(C0359Dl0 c0359Dl0, String str, boolean z) {
        Object nu1;
        String strQ;
        Object nu2;
        Object nu3;
        JSONObject jSONObjectD = C0359Dl0.d(c0359Dl0, "/repos/" + str, str);
        String strOptString = jSONObjectD.optString("default_branch");
        if (AbstractC8011tn2.o(strOptString)) {
            strOptString = "main";
        }
        String str2 = strOptString;
        StringBuilder sb = new StringBuilder();
        sb.append("Repo: " + jSONObjectD.optString("full_name"));
        String strZ = C8289uq0.z("description", jSONObjectD);
        if (strZ != null) {
            sb.append("\nDescription: ".concat(strZ));
        }
        sb.append("\nVisibility: ".concat(jSONObjectD.optBoolean("private") ? "private" : "public"));
        String strZ2 = C8289uq0.z("language", jSONObjectD);
        if (strZ2 != null) {
            sb.append("\nMain language: ".concat(strZ2));
        }
        sb.append("\nDefault branch: ".concat(str2));
        sb.append(AbstractC1329Mu.e(jSONObjectD.optInt("size"), jSONObjectD.optInt("stargazers_count"), "\nSize: ", " KB, ", " stars, "));
        sb.append(jSONObjectD.optInt("open_issues_count") + " open issues");
        sb.append("\nLast push: " + C8289uq0.d(C8289uq0.z("pushed_at", jSONObjectD)));
        String strZ3 = C8289uq0.z("homepage", jSONObjectD);
        if (strZ3 != null) {
            sb.append("\nHomepage: ".concat(strZ3));
        }
        try {
            nu1 = C0359Dl0.d(c0359Dl0, "/repos/" + str + "/languages", str);
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        if (nu1 instanceof NU1) {
            nu1 = null;
        }
        JSONObject jSONObject = (JSONObject) nu1;
        if (jSONObject == null) {
            strQ = null;
        } else {
            List listN = Z42.n(Z42.d(jSONObject.keys()));
            if (listN.isEmpty()) {
                strQ = null;
            } else {
                Iterator it = listN.iterator();
                long jOptLong = 0;
                while (it.hasNext()) {
                    jOptLong += jSONObject.optLong((String) it.next());
                }
                strQ = AbstractC6552oM.Q(AbstractC6552oM.l0(AbstractC6552oM.k0(listN, new C1913Sk(2, jSONObject)), 5), ", ", null, null, new C3252c20(jSONObject, AbstractC9316yf3.c(jOptLong, 1L), 3), 30);
            }
        }
        if (strQ != null) {
            sb.append("\nLanguages: ".concat(strQ));
        }
        String strI = i(c0359Dl0, str, str2, "", z, z ? 160 : 40);
        if (!AbstractC8011tn2.o(strI)) {
            sb.append("\n\n" + (z ? "File tree" : "Top level") + ":\n" + strI);
        }
        if (z) {
            try {
                nu2 = C0359Dl0.h(c0359Dl0, "/repos/" + str + "/readme", str);
            } catch (Throwable th2) {
                nu2 = new NU1(th2);
            }
            if (nu2 instanceof NU1) {
                nu2 = null;
            }
            String strG = (String) nu2;
            if (strG != null) {
                if (strG.length() > 3000) {
                    String strP0 = AbstractC5868ln2.p0(3000, strG);
                    int iP = AbstractC5868ln2.P(strP0, '\n', 0, 6);
                    if (iP > 1500) {
                        strP0 = AbstractC5868ln2.p0(iP, strP0);
                    }
                    strG = NK.g(strP0, "\n", "…(aur bhi hai)");
                }
                sb.append("\n\nREADME:\n" + strG);
            }
            for (String str3 : d) {
                try {
                    C0432Ed1 c0432Ed1 = C8537vl0.b;
                    nu3 = C0359Dl0.h(c0359Dl0, "/repos/" + str + "/contents/" + C0675Gm0.A(str3) + "?ref=" + C0675Gm0.z(str2), str3);
                } catch (Throwable th3) {
                    nu3 = new NU1(th3);
                }
                if (nu3 instanceof NU1) {
                    nu3 = null;
                }
                String strG2 = (String) nu3;
                if (strG2 != null) {
                    if (strG2.length() > 900) {
                        String strP1 = AbstractC5868ln2.p0(900, strG2);
                        int iP2 = AbstractC5868ln2.P(strP1, '\n', 0, 6);
                        if (iP2 > 450) {
                            strP1 = AbstractC5868ln2.p0(iP2, strP1);
                        }
                        strG2 = NK.g(strP1, "\n", "…(aur bhi hai)");
                    }
                    sb.append("\n\n" + str3 + ":\n" + strG2);
                    break;
                }
            }
        }
        return sb.toString();
    }

    public static String h(long j) {
        String str;
        if (j < 1024) {
            str = " B";
        } else {
            j /= (long) 1024;
            str = " KB";
        }
        return AbstractC1329Mu.f(j, str);
    }

    /* JADX WARN: Code duplicated, block: B:83:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:84:0x01f0  */
    /* JADX WARN: Instruction removed from duplicated block: B:83:0x01ce, please report this as an issue */
    public static String i(C0359Dl0 c0359Dl0, String str, String str2, String str3, boolean z, int i) {
        Object nu1;
        JSONArray jSONArrayOptJSONArray;
        JSONArray jSONArray;
        int i2;
        String str4;
        int i3;
        String strConcat;
        Object nu2;
        int i4;
        if (!z) {
            if (AbstractC8011tn2.o(str3)) {
                strConcat = "";
            } else {
                C0432Ed1 c0432Ed1 = C8537vl0.b;
                strConcat = "/".concat(C0675Gm0.A(str3));
            }
            try {
                C0432Ed1 c0432Ed2 = C8537vl0.b;
                nu2 = C0359Dl0.a(c0359Dl0, "/repos/" + str + "/contents" + strConcat + "?ref=" + C0675Gm0.z(str2), str + "/" + str3);
            } catch (Throwable th) {
                nu2 = new NU1(th);
            }
            JSONArray jSONArray2 = (JSONArray) (nu2 instanceof NU1 ? null : nu2);
            if (jSONArray2 == null) {
                return "";
            }
            ArrayList arrayList = new ArrayList(i);
            int length = jSONArray2.length();
            int i5 = 0;
            int i6 = 0;
            while (i5 < length) {
                JSONObject jSONObjectOptJSONObject = jSONArray2.optJSONObject(i5);
                if (jSONObjectOptJSONObject == null) {
                    i4 = 1;
                } else if (arrayList.size() < i) {
                    boolean zB = AbstractC2894ag3.b(jSONObjectOptJSONObject.optString("type"), "dir");
                    String strOptString = jSONObjectOptJSONObject.optString("name");
                    arrayList.add(zB ? AbstractC3708dj.j(strOptString, "/") : AbstractC7055qD2.k(strOptString, "  (", h(jSONObjectOptJSONObject.optLong("size")), ")"));
                    i4 = 1;
                } else {
                    i4 = 1;
                    i6++;
                }
                i5 += i4;
            }
            return AbstractC3708dj.j(AbstractC6552oM.Q(AbstractC6552oM.k0(arrayList, B52.b(C3169bi0.b0, C3169bi0.c0)), "\n", null, null, null, 62), i6 > 0 ? AbstractC1329Mu.g("\n…(aur ", i6, ")") : "");
        }
        try {
            nu1 = C0359Dl0.d(c0359Dl0, "/repos/" + str + ("/git/trees/" + str2 + "?recursive=1"), str);
        } catch (Throwable th2) {
            nu1 = new NU1(th2);
        }
        JSONObject jSONObject = (JSONObject) (nu1 instanceof NU1 ? null : nu1);
        if (jSONObject == null || (jSONArrayOptJSONArray = jSONObject.optJSONArray("tree")) == null) {
            return "";
        }
        String strT0 = AbstractC5868ln2.t0(AbstractC5868ln2.s0(str3).toString(), '/');
        ArrayList arrayList2 = new ArrayList(i);
        int length2 = jSONArrayOptJSONArray.length();
        int i7 = 0;
        int i8 = 0;
        while (i7 < length2) {
            JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray.optJSONObject(i7);
            if (jSONObjectOptJSONObject2 == null) {
                jSONArray = jSONArrayOptJSONArray;
                str4 = strT0;
                i2 = length2;
            } else {
                jSONArray = jSONArrayOptJSONArray;
                i2 = length2;
                if (AbstractC2894ag3.b(jSONObjectOptJSONObject2.optString("type"), "blob")) {
                    String strOptString2 = jSONObjectOptJSONObject2.optString("path");
                    if (strT0.length() > 0) {
                        str4 = strT0;
                        if (AbstractC8011tn2.u(strOptString2, strT0.concat("/"), false)) {
                        }
                        i3 = 1;
                        i7 += i3;
                        jSONArrayOptJSONArray = jSONArray;
                        length2 = i2;
                        strT0 = str4;
                    } else {
                        str4 = strT0;
                    }
                    List list = e;
                    if (!(list instanceof Collection) || !list.isEmpty()) {
                        Iterator it = list.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                Iterator it2 = it;
                                if (!AbstractC5868ln2.x(strOptString2, (String) it.next(), false)) {
                                    it = it2;
                                }
                            } else if (arrayList2.size() < i) {
                                arrayList2.add(strOptString2 + "  (" + h(jSONObjectOptJSONObject2.optLong("size")) + ")");
                            } else {
                                i3 = 1;
                                i8++;
                            }
                            i3 = 1;
                        }
                    } else if (arrayList2.size() < i) {
                        arrayList2.add(strOptString2 + "  (" + h(jSONObjectOptJSONObject2.optLong("size")) + ")");
                        i3 = 1;
                    } else {
                        i3 = 1;
                        i8++;
                    }
                    i7 += i3;
                    jSONArrayOptJSONArray = jSONArray;
                    length2 = i2;
                    strT0 = str4;
                } else {
                    str4 = strT0;
                }
            }
            i3 = 1;
            i7 += i3;
            jSONArrayOptJSONArray = jSONArray;
            length2 = i2;
            strT0 = str4;
        }
        if (jSONObject.optBoolean("truncated")) {
            i8++;
        }
        return AbstractC3708dj.j(AbstractC6552oM.Q(arrayList2, "\n", null, null, null, 62), i8 > 0 ? AbstractC1329Mu.g("\n…(aur ", i8, " file)") : "");
    }

    @Override // defpackage.InterfaceC3035bC2
    public final List a() {
        return this.c;
    }

    @Override // defpackage.InterfaceC3035bC2
    public final Object b(String str, JSONObject jSONObject, InterfaceC4174fU interfaceC4174fU) {
        return AbstractC2894ag3.b(str, "github_explain_repo") ? f(jSONObject, interfaceC4174fU) : d(new C9609zl0(str, this, jSONObject, null), interfaceC4174fU);
    }

    @Override // defpackage.InterfaceC3035bC2
    public final List c() {
        return AbstractC6820pM.i(C7854tC2.a("github_repo_overview"), C7854tC2.a("github_explain_repo"), C7854tC2.a("github_browse_tree"), C7854tC2.a("github_recent_commits"), C7854tC2.a("github_read_commit"), C7854tC2.a("github_compare_branches"), C7854tC2.a("github_list_branches"), C7854tC2.a("github_find_repo"));
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:39:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object f(JSONObject jSONObject, InterfaceC4174fU interfaceC4174fU) {
        C0047Al0 c0047Al0;
        C0255Cl0 c0255Cl0;
        String str;
        String str2;
        if (interfaceC4174fU instanceof C0047Al0) {
            c0047Al0 = (C0047Al0) interfaceC4174fU;
            int i = c0047Al0.V;
            if ((i & Integer.MIN_VALUE) != 0) {
                c0047Al0.V = i - Integer.MIN_VALUE;
            } else {
                c0047Al0 = new C0047Al0(this, interfaceC4174fU);
            }
        } else {
            c0047Al0 = new C0047Al0(this, interfaceC4174fU);
        }
        Object obj = c0047Al0.T;
        XU xu = XU.O;
        int i2 = c0047Al0.V;
        if (i2 != 0) {
            if (i2 == 1) {
                str = c0047Al0.S;
                c0255Cl0 = (C0255Cl0) c0047Al0.R;
                Gg3.i(obj);
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str2 = (String) c0047Al0.R;
                Gg3.i(obj);
            }
            String str3 = (String) obj;
            return str3 == null ? AbstractC0094Ax.r("success", "message", AbstractC1329Mu.h("Sub-agent ne jawab nahi diya, to raw jaankari le lo — main khud samjha deti hoon:\n\n", str2), true) : AbstractC0094Ax.r("success", "message", AbstractC5868ln2.s0(str3).toString(), true);
        }
        Gg3.i(obj);
        String strOptString = jSONObject.optString("focus");
        C0151Bl0 c0151Bl0 = new C0151Bl0(jSONObject, this, null);
        c0047Al0.R = this;
        c0047Al0.S = strOptString;
        c0047Al0.V = 1;
        Object objD = d(c0151Bl0, c0047Al0);
        if (objD == xu) {
            return xu;
        }
        c0255Cl0 = this;
        obj = objD;
        str = strOptString;
        JSONObject jSONObject2 = (JSONObject) obj;
        if (!jSONObject2.optBoolean("success")) {
            return jSONObject2;
        }
        String strOptString2 = jSONObject2.optString("message");
        C2240Vn2 c2240Vn2 = c0255Cl0.b;
        if (c2240Vn2 == null || !c2240Vn2.l()) {
            return AbstractC0094Ax.r("success", "message", AbstractC1329Mu.h("Sub-agent chain abhi available nahi hai, isliye maine sirf padha hai — ye raha, apne shabdon me samjha do:\n\n", strOptString2), true);
        }
        String strG = AbstractC6136mn2.g("\n            You explain unfamiliar code repositories to a developer who is LISTENING, not\n            reading. Your answer is going to be spoken aloud by a voice assistant.\n\n            Write in Hinglish (Latin script only — never Devanagari), the way an Indian\n            developer explains a codebase to a colleague. Technical terms stay in English.\n\n            Structure, at most 200 words total:\n            - One line: what this project IS.\n            - Stack and how it runs.\n            - The layout: which folders matter and what lives in each.\n            - Where to start reading, naming a real file from the tree.\n            " + (AbstractC8011tn2.o(str) ? "" : "- Then answer this specifically: ".concat(str)) + "\n\n            Rules:\n            - Use ONLY what is given below. If something is not in there, say you would\n              need to read that file rather than guessing at it.\n            - No bullet characters, no markdown, no headings — this is speech.\n            - No greeting, no sign-off.\n        ");
        c0047Al0.R = strOptString2;
        c0047Al0.S = null;
        c0047Al0.V = 2;
        Object objQ = C2240Vn2.q(c0255Cl0.b, strG, strOptString2, c0047Al0);
        if (objQ == xu) {
            return xu;
        }
        obj = objQ;
        str2 = strOptString2;
        String str4 = (String) obj;
        if (str4 == null) {
        }
    }
}
