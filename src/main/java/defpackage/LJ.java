package defpackage;

import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class LJ {
    public static final H53 b = new H53(23);
    public static final List c = AbstractC6820pM.i("api key", "api_key", "apikey", "secret", "password", "passwd", "token", "bearer", "credential", "private key", "sk-", "aiza", "nvapi-");
    public static volatile LJ d;
    public final File a;

    public LJ(File file) {
        this.a = file;
    }

    public static List a(JSONArray jSONArray) {
        if (jSONArray == null) {
            return Q50.O;
        }
        ArrayList arrayList = new ArrayList(jSONArray.length());
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
            if (jSONObjectOptJSONObject != null) {
                String strOptString = jSONObjectOptJSONObject.optString("text");
                if (!AbstractC8011tn2.o(strOptString)) {
                    arrayList.add(new JJ(jSONObjectOptJSONObject.optLong("at"), strOptString, jSONObjectOptJSONObject.optString("project")));
                }
            }
        }
        return arrayList;
    }

    public static JSONArray d(List list) {
        JSONArray jSONArray = new JSONArray();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            JJ jj = (JJ) it.next();
            jSONArray.put(new JSONObject().put("at", jj.a).put("text", jj.b).put("project", jj.c));
        }
        return jSONArray;
    }

    public final synchronized KJ b() {
        Object nu1;
        if (!this.a.exists()) {
            Q50 q50 = Q50.O;
            return new KJ(q50, q50);
        }
        try {
            JSONObject jSONObject = new JSONObject(AbstractC3946ed0.m(this.a));
            nu1 = new KJ(a(jSONObject.optJSONArray("notes")), a(jSONObject.optJSONArray("edits")));
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        if (OU1.a(nu1) != null) {
            Q50 q51 = Q50.O;
            nu1 = new KJ(q51, q51);
        }
        return (KJ) nu1;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0068 A[DONT_GENERATE] */
    /* JADX WARN: Code duplicated, block: B:23:0x006a A[Catch: all -> 0x007b, TRY_ENTER, TryCatch #0 {all -> 0x007b, blocks: (B:3:0x0001, B:5:0x0022, B:8:0x002c, B:10:0x0039, B:19:0x0058, B:23:0x006a, B:25:0x0074, B:37:0x0097, B:30:0x007d, B:31:0x0081, B:33:0x0087, B:13:0x0040, B:14:0x0044, B:16:0x004a), top: B:44:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:30:0x007d A[Catch: all -> 0x007b, TryCatch #0 {all -> 0x007b, blocks: (B:3:0x0001, B:5:0x0022, B:8:0x002c, B:10:0x0039, B:19:0x0058, B:23:0x006a, B:25:0x0074, B:37:0x0097, B:30:0x007d, B:31:0x0081, B:33:0x0087, B:13:0x0040, B:14:0x0044, B:16:0x004a), top: B:44:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:33:0x0087 A[Catch: all -> 0x007b, TRY_LEAVE, TryCatch #0 {all -> 0x007b, blocks: (B:3:0x0001, B:5:0x0022, B:8:0x002c, B:10:0x0039, B:19:0x0058, B:23:0x006a, B:25:0x0074, B:37:0x0097, B:30:0x007d, B:31:0x0081, B:33:0x0087, B:13:0x0040, B:14:0x0044, B:16:0x004a), top: B:44:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:47:0x0095 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:48:? A[LOOP:0: B:31:0x0081->B:48:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:21:0x0068, please report this as an issue */
    public final synchronized boolean c(String str, String str2) {
        boolean zFind;
        List list;
        Iterator it;
        try {
            String strReplaceAll = Pattern.compile("\\s+").matcher(AbstractC5868ln2.s0(str).toString()).replaceAll(" ");
            if (strReplaceAll.length() >= 8 && strReplaceAll.length() <= 240) {
                String lowerCase = strReplaceAll.toLowerCase(Locale.ROOT);
                List list2 = c;
                if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                    Iterator it2 = list2.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            if (AbstractC5868ln2.x(lowerCase, (String) it2.next(), false)) {
                                zFind = true;
                                break;
                            }
                        }
                    }
                    if (zFind) {
                        return false;
                    }
                    KJ kjB = b();
                    list = kjB.a;
                    if ((list instanceof Collection) || !list.isEmpty()) {
                        it = list.iterator();
                        while (it.hasNext()) {
                            if (AbstractC8011tn2.n(((JJ) it.next()).b, strReplaceAll)) {
                                return false;
                            }
                        }
                    }
                    e(KJ.b(kjB, AbstractC6552oM.d0(new JJ(System.currentTimeMillis(), strReplaceAll, str2), kjB.a), null, 2));
                    return true;
                }
                zFind = Pattern.compile("[A-Za-z0-9_\\-]{28,}").matcher(strReplaceAll).find();
                if (zFind) {
                    return false;
                }
                KJ kjB2 = b();
                list = kjB2.a;
                if (list instanceof Collection) {
                    it = list.iterator();
                    while (it.hasNext()) {
                        if (AbstractC8011tn2.n(((JJ) it.next()).b, strReplaceAll)) {
                            return false;
                        }
                    }
                } else {
                    it = list.iterator();
                    while (it.hasNext()) {
                        if (AbstractC8011tn2.n(((JJ) it.next()).b, strReplaceAll)) {
                            return false;
                        }
                    }
                }
                e(KJ.b(kjB2, AbstractC6552oM.d0(new JJ(System.currentTimeMillis(), strReplaceAll, str2), kjB2.a), null, 2));
                return true;
            }
            return false;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void e(KJ kj) {
        try {
            File parentFile = this.a.getParentFile();
            if (parentFile != null) {
                parentFile.mkdirs();
            }
            File file = this.a;
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("notes", d(AbstractC6552oM.m0(60, kj.a)));
            jSONObject.put("edits", d(AbstractC6552oM.m0(200, kj.b)));
            AbstractC3946ed0.q(file, jSONObject.toString());
        } catch (Throwable unused) {
        }
    }
}
