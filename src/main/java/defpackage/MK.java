package defpackage;

import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class MK {
    public static final LK c;
    public static final HashMap d;
    public final File a;
    public final Object b;

    static {
        Q50 q50 = Q50.O;
        c = new LK(q50, q50, "", "", 0, "", null, "");
        d = new HashMap();
    }

    public MK(File file) {
        Object nu1;
        Object obj;
        this.a = file;
        try {
            nu1 = file.getCanonicalPath();
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        String str = (String) (nu1 instanceof NU1 ? file.getAbsolutePath() : nu1);
        HashMap map = d;
        synchronized (map) {
            obj = map.get(str);
            if (obj == null) {
                obj = new Object();
                map.put(str, obj);
            }
        }
        this.b = obj;
    }

    public final void a(String str) {
        synchronized (this.b) {
            LK lkD = d();
            h(LK.a(lkD, null, null, "run shuru hua tha", str, lkD.e + 1, null, null, "", 99));
        }
        b("run", AbstractC5868ln2.p0(300, str));
    }

    public final void b(String str, String str2) {
        if (AbstractC8011tn2.o(str2)) {
            return;
        }
        synchronized (this.b) {
            LK lkD = d();
            h(LK.a(lkD, null, AbstractC6552oM.d0(new KK(System.currentTimeMillis(), str, AbstractC5868ln2.p0(600, str2)), lkD.b), null, null, 0, null, null, null, 253));
        }
    }

    public final YJ c() {
        LK lkD;
        synchronized (this.b) {
            lkD = d();
        }
        return lkD.g;
    }

    public final LK d() {
        Object nu1;
        C3440cj c3440cjK = Bb3.k(this.a, new C8840wu(1, 1));
        LK lk = c;
        String str = c3440cjK.a;
        if (str == null) {
            return lk;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            List listO = Rg3.o(jSONObject.optJSONArray("notes"));
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("events");
            ArrayList arrayList = new ArrayList();
            int length = jSONArrayOptJSONArray != null ? jSONArrayOptJSONArray.length() : 0;
            for (int i = 0; i < length; i++) {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray != null ? jSONArrayOptJSONArray.optJSONObject(i) : null;
                if (jSONObjectOptJSONObject != null) {
                    arrayList.add(new KK(jSONObjectOptJSONObject.optLong("at"), jSONObjectOptJSONObject.optString("kind"), jSONObjectOptJSONObject.optString("text")));
                }
            }
            String strOptString = jSONObject.optString("resumeHint");
            String strOptString2 = jSONObject.optString("lastRequest");
            int iOptInt = jSONObject.optInt("runs");
            String strOptString3 = jSONObject.optString("pendingAsk");
            List list = YJ.e;
            nu1 = new LK(listO, arrayList, strOptString, strOptString2, iOptInt, strOptString3, C8770wd3.D(jSONObject.optJSONObject("plan")), jSONObject.optString("stoppedBy"));
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        Object obj = lk;
        if (OU1.a(nu1) == null) {
            obj = nu1;
        }
        return (LK) obj;
    }

    public final void e(YJ yj) {
        synchronized (this.b) {
            h(LK.a(d(), null, null, null, null, 0, null, yj, null, 191));
        }
    }

    public final void f(String str) {
        synchronized (this.b) {
            h(LK.a(d(), null, null, str, null, 0, null, null, null, 251));
        }
    }

    public final String g() {
        String str;
        synchronized (this.b) {
            try {
                LK lkD = d();
                if (AbstractC8011tn2.o(lkD.f)) {
                    str = "";
                } else {
                    h(LK.a(lkD, null, null, null, null, 0, "", null, null, 223));
                    str = lkD.f;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return str;
    }

    public final void h(LK lk) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("notes", new JSONArray((Collection) AbstractC6552oM.m0(25, lk.a)));
        JSONArray jSONArray = new JSONArray();
        for (KK kk : AbstractC6552oM.m0(120, lk.b)) {
            jSONArray.put(new JSONObject().put("at", kk.a).put("kind", kk.b).put("text", kk.c));
        }
        jSONObject.put("events", jSONArray);
        jSONObject.put("resumeHint", lk.c);
        jSONObject.put("lastRequest", lk.d);
        jSONObject.put("runs", lk.e);
        jSONObject.put("pendingAsk", lk.f);
        YJ yj = lk.g;
        if (yj != null) {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("forRequest", yj.a);
            jSONObject2.put("createdAt", yj.c);
            jSONObject2.put("revision", yj.d);
            JSONArray jSONArray2 = new JSONArray();
            for (PE1 pe1 : yj.b) {
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("id", pe1.a);
                jSONObject3.put("what", pe1.b);
                jSONObject3.put("files", new JSONArray((Collection) pe1.c));
                jSONObject3.put("status", pe1.d.name());
                jSONObject3.put("note", pe1.e);
                jSONObject3.put("turns", pe1.f);
                jSONArray2.put(jSONObject3);
            }
            jSONObject2.put("steps", jSONArray2);
            jSONObject.put("plan", jSONObject2);
        }
        jSONObject.put("stoppedBy", lk.h);
        Bb3.o(this.a, jSONObject.toString());
    }
}
