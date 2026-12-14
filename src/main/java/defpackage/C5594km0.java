package defpackage;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import androidx.core.content.FileProvider;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: km0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5594km0 extends AbstractC0775Hl0 {
    public static final List e = AbstractC6820pM.i(".kt", ".java", ".py", ".js", ".ts", ".tsx", ".jsx", ".go", ".rs", ".rb", ".php", ".c", ".cpp", ".h", ".cs", ".swift", ".gradle", ".xml", ".json", ".yml", ".yaml", ".toml", ".md", ".sh", ".html", ".css", ".sql");
    public static final Set f = B52.i("karo", "kare", "karna", "chahiye", "hona", "hoga", "file", "files", "code", "please", "should", "would", "there", "which", "where", "change", "update", "banao", "daalo", "hata", "wala", "wali", "this", "that", "with", "into", "repo", "repository", "project", "function", "method", "value");
    public static final String g = "You are a careful software engineer editing an existing codebase. You are given\nthe project's file list and the full text of a few files. Make the requested\nchange.\n\nReply with ONLY edit blocks, in exactly this format, one per change:\n\npath/to/file.ext\n<<<<<<< SEARCH\nthe exact existing lines, copied character for character\n=======\nthe lines that replace them\n>>>>>>> REPLACE\n\nRules:\n- The SEARCH section must be copied EXACTLY from the file shown, including its\n  indentation. Include 2-3 surrounding lines so it appears only once.\n- Do NOT rewrite a whole file. Make the smallest edit that does the job.\n- Only edit files whose contents you were given above.\n- To create a new file, put the literal text (new file) as the SEARCH section\n  and the file's complete content as the REPLACE section.\n- Several blocks are fine, including several in the same file.\n- Match the surrounding code's style, naming and comment density.\n- No explanation, no markdown prose, no summary before or after the blocks.\n- If the change cannot be made from what you were given, reply with one line\n  starting NOT POSSIBLE: and say what you would need. Never invent file\n  contents you were not shown.";
    public final C2240Vn2 b;
    public final C3208br2 c;
    public final List d;

    public C5594km0(Context context, C2240Vn2 c2240Vn2) {
        super(context);
        this.b = c2240Vn2;
        this.c = new C3208br2(new E0(context, 26));
        this.d = AbstractC6820pM.i("github_clone_repo", "github_local_repos", "github_local_files", "github_local_read", "github_local_changes", "github_agent_edit", "github_push_changes", "github_pull", "github_fetch", "github_share_repo", "github_discard_clone");
    }

    @Override // defpackage.InterfaceC3035bC2
    public final List a() {
        return this.d;
    }

    /* JADX WARN: Code duplicated, block: B:148:0x03e2  */
    /* JADX WARN: Code duplicated, block: B:150:0x03ea  */
    /* JADX WARN: Code duplicated, block: B:151:0x03f0  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // defpackage.InterfaceC3035bC2
    public final Object b(String str, JSONObject jSONObject, InterfaceC4174fU interfaceC4174fU) throws JSONException {
        String strG;
        boolean z;
        Object nu1;
        Object nu2;
        File file = null;
        file = null;
        switch (str.hashCode()) {
            case -1355530681:
                if (str.equals("github_local_files")) {
                    String strH = h(jSONObject);
                    if (strH == null) {
                        return g(jSONObject);
                    }
                    String lowerCase = AbstractC0094Ax.j("query", jSONObject).toLowerCase(Locale.ROOT);
                    List listG = f().g(strH, 800, jSONObject.optString("folder"));
                    if (lowerCase.length() > 0) {
                        ArrayList arrayList = new ArrayList();
                        for (Object obj : listG) {
                            if (AbstractC5868ln2.x(((String) obj).toLowerCase(Locale.ROOT), lowerCase, false)) {
                                arrayList.add(obj);
                            }
                        }
                        listG = arrayList;
                    }
                    if (listG.isEmpty()) {
                        return AbstractC0094Ax.r("success", "message", strH.concat(" me aisi koi file nahi mili."), false);
                    }
                    List listL0 = AbstractC6552oM.l0(listG, 120);
                    return AbstractC0094Ax.r("success", "message", strH + " — " + listG.size() + " files:\n" + AbstractC6552oM.Q(listL0, "\n", null, null, null, 62) + (listG.size() > listL0.size() ? AbstractC1329Mu.g("\n…(aur ", listG.size() - listL0.size(), ")") : ""), true);
                }
                break;
            case -1344563439:
                if (str.equals("github_local_repos")) {
                    List<C2646Zl0> listC = f().c();
                    if (listC.isEmpty()) {
                        return AbstractC0094Ax.r("success", "message", "Abhi koi repo phone pe download nahi hai — github_clone_repo bolo.", false);
                    }
                    ArrayList arrayList2 = new ArrayList(AbstractC7088qM.r(listC, 10));
                    for (C2646Zl0 c2646Zl0 : listC) {
                        C1087Kl0 c1087Kl0A = f().a(c2646Zl0.a);
                        String str2 = c2646Zl0.c;
                        if (str2 == null) {
                            str2 = "";
                        }
                        String strP0 = AbstractC5868ln2.p0(7, str2);
                        String strE = c1087Kl0A.b() ? "koi local badlaav nahi" : AbstractC0094Ax.e(c1087Kl0A.a(), " file badli hui hai");
                        String strD = C8289uq0.d(Instant.ofEpochMilli(c2646Zl0.d).toString());
                        StringBuilder sb = new StringBuilder();
                        sb.append(c2646Zl0.a);
                        sb.append(" (");
                        AbstractC0707Gu0.p(sb, c2646Zl0.b, " @ ", strP0, ") — ");
                        arrayList2.add(AbstractC1329Mu.j(sb, strE, ", ", strD, " download hui"));
                    }
                    return AbstractC0094Ax.r("success", "message", "Phone pe ye repos hain:\n".concat(AbstractC6552oM.Q(arrayList2, "\n", null, null, null, 62)), true);
                }
                break;
            case -1240468102:
                if (str.equals("github_push_changes")) {
                    return d(new C4792hm0(this, jSONObject, null), interfaceC4174fU);
                }
                break;
            case -181920826:
                if (str.equals("github_local_read")) {
                    String strH2 = h(jSONObject);
                    if (strH2 == null) {
                        return g(jSONObject);
                    }
                    String strOptString = jSONObject.optString("path");
                    String strH3 = f().h(strH2, strOptString);
                    if (strH3 == null) {
                        return AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("'", strOptString, "' local copy me nahi mili (ya binary hai)."), false);
                    }
                    List listE0 = AbstractC5868ln2.e0(AbstractC8011tn2.r(strH3, "\r\n", "\n", false), new String[]{"\n"});
                    int iOptInt = jSONObject.optInt("from_line", 1);
                    if (iOptInt < 1) {
                        iOptInt = 1;
                    }
                    int i = AbstractC9316yf3.i(jSONObject.optInt("max_lines", 400), 1, 900);
                    if (iOptInt > listE0.size()) {
                        return AbstractC0094Ax.r("success", "message", AbstractC0094Ax.i("'", strOptString, "' me sirf ", listE0.size(), " line hain."), false);
                    }
                    int i2 = (i + iOptInt) - 1;
                    int size = listE0.size();
                    if (i2 > size) {
                        i2 = size;
                    }
                    String strQ = AbstractC6552oM.Q(new ZB0(iOptInt, i2, 1), "\n", null, null, new C2393Xa(14, listE0), 30);
                    int size2 = listE0.size();
                    strG = i2 < listE0.size() ? AbstractC1329Mu.g("\n…(from_line=", i2 + 1, " se aage)") : "";
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(strH2);
                    sb2.append("/");
                    sb2.append(strOptString);
                    sb2.append(" — ");
                    sb2.append(size2);
                    sb2.append(" lines, ");
                    sb2.append(iOptInt);
                    sb2.append("-");
                    sb2.append(i2);
                    return AbstractC0094Ax.r("success", "message", AbstractC1329Mu.i(":\n\n", strQ, strG, sb2), true);
                }
                break;
            case 304034451:
                if (str.equals("github_local_changes")) {
                    String strH4 = h(jSONObject);
                    if (strH4 == null) {
                        return g(jSONObject);
                    }
                    C1087Kl0 c1087Kl0A2 = f().a(strH4);
                    if (c1087Kl0A2.d) {
                        JSONObject jSONObjectR = AbstractC0094Ax.r("success", "message", strH4.concat(" me itni files hain ki main theek se compare nahi kar paayi — isliye main ye NAHI keh sakti ki kuch badla ya nahi badla. Is repo ka kaam laptop se dekho."), false);
                        if (AbstractC8011tn2.o("error")) {
                            return jSONObjectR;
                        }
                        jSONObjectR.put("_reason", "error");
                        return jSONObjectR;
                    }
                    if (c1087Kl0A2.b()) {
                        return AbstractC0094Ax.r("success", "message", strH4.concat(" me koi local badlaav nahi hai."), true);
                    }
                    StringBuilder sb3 = new StringBuilder(AbstractC0707Gu0.l(c1087Kl0A2.a(), strH4, " me ", " badlaav:"));
                    List list = c1087Kl0A2.a;
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        sb3.append("\nnayi: " + ((String) it.next()));
                    }
                    List list2 = c1087Kl0A2.b;
                    Iterator it2 = list2.iterator();
                    while (it2.hasNext()) {
                        sb3.append("\nbadli: " + ((String) it2.next()));
                    }
                    Iterator it3 = c1087Kl0A2.c.iterator();
                    while (it3.hasNext()) {
                        sb3.append("\nhatai: " + ((String) it3.next()));
                    }
                    if (jSONObject.optBoolean("with_code", true)) {
                        C2646Zl0 c2646Zl0L = f().l(strH4);
                        for (String str3 : AbstractC6552oM.c0(list2, list)) {
                            String strH5 = f().h(strH4, str3);
                            if (strH5 != null) {
                                sb3.append("\n\n--- " + str3 + " ---\n");
                                if (strH5.length() > 900) {
                                    String strP1 = AbstractC5868ln2.p0(900, strH5);
                                    int iP = AbstractC5868ln2.P(strP1, '\n', 0, 6);
                                    if (iP > 450) {
                                        strP1 = AbstractC5868ln2.p0(iP, strP1);
                                    }
                                    strH5 = strP1.concat("\n…(file aur lambi hai)");
                                }
                                sb3.append(strH5);
                                if (sb3.length() > 4500) {
                                    sb3.append("\n…(baaki files chhod di)");
                                    if (c2646Zl0L != null) {
                                        z = true;
                                        if (!list2.isEmpty()) {
                                            sb3.append("\n\n(Ye files ka abhi ka roop hai — poora line-by-line diff GitHub pe push ke baad dikhega.)");
                                        }
                                    } else {
                                        z = true;
                                    }
                                }
                            }
                        }
                        if (c2646Zl0L != null) {
                            z = true;
                            if (!list2.isEmpty()) {
                                sb3.append("\n\n(Ye files ka abhi ka roop hai — poora line-by-line diff GitHub pe push ke baad dikhega.)");
                            }
                        } else {
                            z = true;
                        }
                    } else {
                        z = true;
                    }
                    return AbstractC0094Ax.r("success", "message", sb3.toString(), z);
                }
                break;
            case 589741856:
                if (str.equals("github_discard_clone")) {
                    String strH6 = h(jSONObject);
                    if (strH6 == null) {
                        return g(jSONObject);
                    }
                    C1087Kl0 c1087Kl0A3 = f().a(strH6);
                    strG = c1087Kl0A3.b() ? "" : AbstractC1329Mu.g(" ", c1087Kl0A3.a(), " local badlaav bhi chale gaye.");
                    C3186bm0 c3186bm0F = f();
                    String name = c3186bm0F.d(strH6).getName();
                    new File(c3186bm0F.f(), AbstractC3708dj.j(name, ".zip")).delete();
                    try {
                        AbstractC3946ed0.h(new File(c3186bm0F.f(), name + ".incoming"));
                        break;
                    } catch (Throwable unused) {
                    }
                    try {
                        AbstractC3946ed0.h(new File(c3186bm0F.f(), name + ".previous"));
                        break;
                    } catch (Throwable unused2) {
                    }
                    return AbstractC3946ed0.h(c3186bm0F.d(strH6)) ? AbstractC0094Ax.r("success", "message", NK.g(strH6, " phone se hata diya.", strG), true) : AbstractC0094Ax.r("success", "message", strH6.concat(" hataya nahi ja saka."), false);
                }
                break;
            case 605226736:
                if (str.equals("github_clone_repo")) {
                    return d(new C4524gm0(this, jSONObject, null), interfaceC4174fU);
                }
                break;
            case 1021367726:
                if (str.equals("github_share_repo")) {
                    Context context = this.a;
                    String strH7 = h(jSONObject);
                    if (strH7 == null) {
                        return g(jSONObject);
                    }
                    C3186bm0 c3186bm0F2 = f();
                    C2646Zl0 c2646Zl0L2 = c3186bm0F2.l(strH7);
                    if (c2646Zl0L2 != null) {
                        File fileF = c3186bm0F2.f();
                        File file2 = c2646Zl0L2.f;
                        File file3 = new File(fileF, AbstractC3708dj.j(file2.getName(), ".zip"));
                        if (file3.exists()) {
                            file3.delete();
                        }
                        List<String> list3 = c3186bm0F2.m(strH7).a;
                        if (!list3.isEmpty()) {
                            try {
                                ZipOutputStream zipOutputStream = new ZipOutputStream(new BufferedOutputStream(new FileOutputStream(file3), 8192));
                                try {
                                    for (String str4 : list3) {
                                        File file4 = new File(file2, str4);
                                        if (file4.isFile()) {
                                            zipOutputStream.putNextEntry(new ZipEntry(AbstractC5868ln2.j0(strH7, '/', strH7) + "/" + str4));
                                            FileInputStream fileInputStream = new FileInputStream(file4);
                                            try {
                                                AbstractC9048xf3.e(fileInputStream, zipOutputStream);
                                                AbstractC8254uh3.a(fileInputStream, null);
                                                zipOutputStream.closeEntry();
                                            } catch (Throwable th) {
                                                try {
                                                    throw th;
                                                } catch (Throwable th2) {
                                                    AbstractC8254uh3.a(fileInputStream, th);
                                                    throw th2;
                                                }
                                            }
                                        }
                                    }
                                    AbstractC8254uh3.a(zipOutputStream, null);
                                    nu2 = file3;
                                } catch (Throwable th3) {
                                    try {
                                        throw th3;
                                    } catch (Throwable th4) {
                                        AbstractC8254uh3.a(zipOutputStream, th3);
                                        throw th4;
                                    }
                                }
                            } catch (Throwable th5) {
                                nu2 = new NU1(th5);
                            }
                            file = (File) (nu2 instanceof NU1 ? null : nu2);
                        }
                    }
                    if (file == null) {
                        return AbstractC0094Ax.r("success", "message", strH7.concat(" ka zip nahi ban paya — folder khali to nahi hai?"), false);
                    }
                    try {
                        Uri uriD = FileProvider.d(context, context.getPackageName() + ".fileprovider", file);
                        Intent intent = new Intent("android.intent.action.SEND");
                        intent.setType("application/zip");
                        intent.putExtra("android.intent.extra.STREAM", uriD);
                        intent.putExtra("android.intent.extra.SUBJECT", file.getName());
                        intent.addFlags(1);
                        context.startActivity(Intent.createChooser(intent, strH7 + " bhejo").addFlags(268435456));
                        String str5 = strH7 + " ka zip taiyaar hai (" + (file.length() / ((long) 1024)) + " KB) — share sheet khol diya, jahan bhejna hai chun lo.";
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("success", true);
                        jSONObject2.put("message", str5);
                        nu1 = jSONObject2;
                        break;
                    } catch (Throwable th6) {
                        nu1 = new NU1(th6);
                    }
                    Throwable thA = OU1.a(nu1);
                    Object objR = nu1;
                    if (thA != null) {
                        objR = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("Zip ban gaya hai yahan: ", file.getAbsolutePath(), " — share sheet nahi khul payi."), true);
                    }
                    return (JSONObject) objR;
                }
                break;
            case 1451442465:
                if (str.equals("github_pull")) {
                    return d(new C5059im0(this, jSONObject, null), interfaceC4174fU);
                }
                break;
            case 1626406112:
                if (str.equals("github_agent_edit")) {
                    return e(jSONObject, interfaceC4174fU);
                }
                break;
            case 2035339102:
                if (str.equals("github_fetch")) {
                    return d(new C5326jm0(this, jSONObject, null), interfaceC4174fU);
                }
                break;
        }
        return AbstractC0094Ax.r("success", "message", "Unknown tool: ".concat(str), false);
    }

    @Override // defpackage.InterfaceC3035bC2
    public final List c() {
        return AbstractC6820pM.i(C7854tC2.a("github_pull"), C7854tC2.a("github_fetch"), C7854tC2.a("github_clone_repo"), C7854tC2.a("github_local_repos"), C7854tC2.a("github_local_files"), C7854tC2.a("github_local_read"), C7854tC2.a("github_local_changes"), C7854tC2.a("github_agent_edit"), C7854tC2.a("github_push_changes"), C7854tC2.a("github_share_repo"), C7854tC2.a("github_discard_clone"));
    }

    /* JADX WARN: Code duplicated, block: B:47:0x0125 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:48:0x0126  */
    /* JADX WARN: Code duplicated, block: B:51:0x0130  */
    /* JADX WARN: Code duplicated, block: B:53:0x0137  */
    /* JADX WARN: Code duplicated, block: B:55:0x0141  */
    /* JADX WARN: Code duplicated, block: B:58:0x0152  */
    /* JADX WARN: Code duplicated, block: B:60:0x0161  */
    /* JADX WARN: Code duplicated, block: B:64:0x017b  */
    /* JADX WARN: Code duplicated, block: B:66:0x0195 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r11v4, types: [java.lang.Object, java.lang.String, km0] */
    /* JADX WARN: Type inference failed for: r11v6 */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r11v8 */
    public final Object e(JSONObject jSONObject, InterfaceC4174fU interfaceC4174fU) {
        C3453cm0 c3453cm0;
        C5594km0 c5594km0;
        String str;
        String str2;
        List list;
        C5594km0 c5594km1;
        String str3;
        String str4;
        List list2;
        String str5;
        C5594km0 c5594km2;
        ?? r11;
        String str6;
        ArrayList arrayListB;
        String string;
        String strP0;
        int iP;
        if (interfaceC4174fU instanceof C3453cm0) {
            c3453cm0 = (C3453cm0) interfaceC4174fU;
            int i = c3453cm0.X;
            if ((i & Integer.MIN_VALUE) != 0) {
                c3453cm0.X = i - Integer.MIN_VALUE;
            } else {
                c3453cm0 = new C3453cm0(this, interfaceC4174fU);
            }
        } else {
            c3453cm0 = new C3453cm0(this, interfaceC4174fU);
        }
        C3453cm0 c3453cm1 = c3453cm0;
        Object objQ = c3453cm1.V;
        XU xu = XU.O;
        int i2 = c3453cm1.X;
        Object obj = null;
        if (i2 != 0) {
            if (i2 == 1) {
                str2 = (String) c3453cm1.T;
                str = c3453cm1.S;
                c5594km0 = c3453cm1.R;
                Gg3.i(objQ);
            } else if (i2 == 2) {
                list = c3453cm1.U;
                str4 = (String) c3453cm1.T;
                str3 = c3453cm1.S;
                c5594km1 = c3453cm1.R;
                Gg3.i(objQ);
                obj = obj;
                C2240Vn2 c2240Vn2 = c5594km1.b;
                String strG = NK.g((String) objQ, "\n\n=== KAAM ===\n", str4);
                c3453cm1.R = c5594km1;
                c3453cm1.S = str3;
                c3453cm1.T = list;
                c3453cm1.U = obj;
                c3453cm1.X = 3;
                objQ = C2240Vn2.q(c2240Vn2, g, strG, c3453cm1);
                if (objQ == xu) {
                    return xu;
                }
                list2 = list;
                str5 = str3;
                c5594km2 = c5594km1;
                r11 = obj;
                str6 = (String) objQ;
                if (str6 == null) {
                    return AbstractC0094Ax.r("success", "message", "Sub-agent ne jawab nahi diya — thodi der me phir bolna.", false);
                }
                arrayListB = B5.b(str6);
                if (arrayListB.isEmpty()) {
                    string = AbstractC5868ln2.s0(str6).toString();
                    if (string.length() > 700) {
                        strP0 = AbstractC5868ln2.p0(700, string);
                        iP = AbstractC5868ln2.P(strP0, '\n', 0, 6);
                        if (iP > 350) {
                            strP0 = AbstractC5868ln2.p0(iP, strP0);
                        }
                        string = NK.g(strP0, "\n", "…(aur bhi hai)");
                    }
                    return AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("Sub-agent ne koi edit block nahi bheja. Usne ye kaha:\n", string, "\n\nKaam aur specific batao, ya file ka naam de do."), false);
                }
                ExecutorC8203uX executorC8203uX = AbstractC5651l00.b;
                C3721dm0 c3721dm0 = new C3721dm0(c5594km2, str5, list2, arrayListB, null);
                c3453cm1.R = r11;
                c3453cm1.S = r11;
                c3453cm1.T = r11;
                c3453cm1.X = 4;
                objQ = AbstractC5030if3.h(executorC8203uX, c3721dm0, c3453cm1);
                if (objQ == xu) {
                    return xu;
                }
            } else if (i2 == 3) {
                List list3 = (List) c3453cm1.T;
                String str7 = c3453cm1.S;
                C5594km0 c5594km3 = c3453cm1.R;
                Gg3.i(objQ);
                list2 = list3;
                str5 = str7;
                c5594km2 = c5594km3;
                r11 = obj;
                str6 = (String) objQ;
                if (str6 == null) {
                    return AbstractC0094Ax.r("success", "message", "Sub-agent ne jawab nahi diya — thodi der me phir bolna.", false);
                }
                arrayListB = B5.b(str6);
                if (arrayListB.isEmpty()) {
                    string = AbstractC5868ln2.s0(str6).toString();
                    if (string.length() > 700) {
                        strP0 = AbstractC5868ln2.p0(700, string);
                        iP = AbstractC5868ln2.P(strP0, '\n', 0, 6);
                        if (iP > 350) {
                            strP0 = AbstractC5868ln2.p0(iP, strP0);
                        }
                        string = NK.g(strP0, "\n", "…(aur bhi hai)");
                    }
                    return AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("Sub-agent ne koi edit block nahi bheja. Usne ye kaha:\n", string, "\n\nKaam aur specific batao, ya file ka naam de do."), false);
                }
                ExecutorC8203uX executorC8203uX2 = AbstractC5651l00.b;
                C3721dm0 c3721dm1 = new C3721dm0(c5594km2, str5, list2, arrayListB, null);
                c3453cm1.R = r11;
                c3453cm1.S = r11;
                c3453cm1.T = r11;
                c3453cm1.X = 4;
                objQ = AbstractC5030if3.h(executorC8203uX2, c3721dm1, c3453cm1);
                if (objQ == xu) {
                    return xu;
                }
            } else {
                if (i2 != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(objQ);
            }
            return objQ;
        }
        Gg3.i(objQ);
        String strH = h(jSONObject);
        if (strH == null) {
            return g(jSONObject);
        }
        String strJ = AbstractC0094Ax.j("task", jSONObject);
        if (AbstractC8011tn2.o(strJ)) {
            return AbstractC0094Ax.r("success", "message", "Kaam kya karna hai wo to batao.", false);
        }
        C2240Vn2 c2240Vn3 = this.b;
        if (c2240Vn3 == null || !c2240Vn3.l()) {
            return AbstractC0094Ax.r("success", "message", "Coding sub-agent available nahi hai — Settings → Sub-agents me koi provider chalu karo, ya batao kya likhna hai aur main github_edit_file se khud kar deti hoon.", false);
        }
        ExecutorC8203uX executorC8203uX3 = AbstractC5651l00.b;
        C4256fm0 c4256fm0 = new C4256fm0(this, strH, strJ, jSONObject, null);
        c3453cm1.R = this;
        c3453cm1.S = strH;
        c3453cm1.T = strJ;
        c3453cm1.X = 1;
        Object objH = AbstractC5030if3.h(executorC8203uX3, c4256fm0, c3453cm1);
        if (objH == xu) {
            return xu;
        }
        c5594km0 = this;
        str = strH;
        str2 = strJ;
        objQ = objH;
        List list4 = (List) objQ;
        if (list4.isEmpty()) {
            return AbstractC0094Ax.r("success", "message", "Is kaam ke liye kaunsi file chhedni hai wo pata nahi chala. File ka naam bata do (files parameter me), ya pehle github_local_files se dhoondh lo.", false);
        }
        ExecutorC8203uX executorC8203uX4 = AbstractC5651l00.b;
        C3988em0 c3988em0 = new C3988em0(c5594km0, str, list4, obj);
        c3453cm1.R = c5594km0;
        c3453cm1.S = str;
        c3453cm1.T = str2;
        c3453cm1.U = list4;
        c3453cm1.X = 2;
        Object objH2 = AbstractC5030if3.h(executorC8203uX4, c3988em0, c3453cm1);
        if (objH2 == xu) {
            return xu;
        }
        String str8 = str2;
        list = list4;
        objQ = objH2;
        c5594km1 = c5594km0;
        str3 = str;
        str4 = str8;
        C2240Vn2 c2240Vn4 = c5594km1.b;
        String strG2 = NK.g((String) objQ, "\n\n=== KAAM ===\n", str4);
        c3453cm1.R = c5594km1;
        c3453cm1.S = str3;
        c3453cm1.T = list;
        c3453cm1.U = obj;
        c3453cm1.X = 3;
        objQ = C2240Vn2.q(c2240Vn4, g, strG2, c3453cm1);
        if (objQ == xu) {
            return xu;
        }
        list2 = list;
        str5 = str3;
        c5594km2 = c5594km1;
        r11 = obj;
        str6 = (String) objQ;
        if (str6 == null) {
            return AbstractC0094Ax.r("success", "message", "Sub-agent ne jawab nahi diya — thodi der me phir bolna.", false);
        }
        arrayListB = B5.b(str6);
        if (arrayListB.isEmpty()) {
            string = AbstractC5868ln2.s0(str6).toString();
            if (string.length() > 700) {
                strP0 = AbstractC5868ln2.p0(700, string);
                iP = AbstractC5868ln2.P(strP0, '\n', 0, 6);
                if (iP > 350) {
                    strP0 = AbstractC5868ln2.p0(iP, strP0);
                }
                string = NK.g(strP0, "\n", "…(aur bhi hai)");
            }
            return AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("Sub-agent ne koi edit block nahi bheja. Usne ye kaha:\n", string, "\n\nKaam aur specific batao, ya file ka naam de do."), false);
        }
        ExecutorC8203uX executorC8203uX5 = AbstractC5651l00.b;
        C3721dm0 c3721dm2 = new C3721dm0(c5594km2, str5, list2, arrayListB, null);
        c3453cm1.R = r11;
        c3453cm1.S = r11;
        c3453cm1.T = r11;
        c3453cm1.X = 4;
        objQ = AbstractC5030if3.h(executorC8203uX5, c3721dm2, c3453cm1);
        if (objQ == xu) {
            return xu;
        }
        return objQ;
    }

    public final C3186bm0 f() {
        return (C3186bm0) this.c.getValue();
    }

    public final JSONObject g(JSONObject jSONObject) {
        List listC = f().c();
        return AbstractC0094Ax.r("success", "message", AbstractC1258Mc0.j("'", jSONObject.optString("repo"), "' phone pe download nahi hai. ", listC.isEmpty() ? "Pehle github_clone_repo bolo." : AbstractC6079mb1.e("Abhi ye hain: ", AbstractC6552oM.Q(listC, ", ", null, null, C3169bi0.i0, 30), ".")), false);
    }

    public final String h(JSONObject jSONObject) {
        Object obj;
        Object next;
        String strT0 = AbstractC5868ln2.t0(AbstractC0094Ax.j("repo", jSONObject), '/');
        List listC = f().c();
        ArrayList arrayList = new ArrayList(AbstractC7088qM.r(listC, 10));
        Iterator it = listC.iterator();
        while (it.hasNext()) {
            arrayList.add(((C2646Zl0) it.next()).a);
        }
        if (AbstractC8011tn2.o(strT0)) {
            return (String) AbstractC6552oM.i0(arrayList);
        }
        Iterator it2 = arrayList.iterator();
        do {
            obj = null;
            if (!it2.hasNext()) {
                next = null;
                break;
            }
            next = it2.next();
        } while (!AbstractC8011tn2.n((String) next, strT0));
        String str = (String) next;
        if (str != null) {
            return str;
        }
        String strJ0 = AbstractC5868ln2.j0(strT0, '/', strT0);
        for (Object obj2 : arrayList) {
            String str2 = (String) obj2;
            if (AbstractC5868ln2.j0(str2, '/', str2).equalsIgnoreCase(strJ0)) {
                obj = obj2;
                break;
            }
        }
        return (String) obj;
    }
}
