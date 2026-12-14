package defpackage;

import android.content.Context;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: yT1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9261yT1 {
    public static final GD0 f = new GD0(10);
    public static volatile C9261yT1 g;
    public final File a;
    public final Object b = new Object();
    public ArrayList c;
    public ArrayList d;
    public boolean e;

    public C9261yT1(Context context) {
        this.a = new File(context.getFilesDir(), "reports.json");
    }

    public final boolean a(String str) {
        boolean z;
        synchronized (this.b) {
            try {
                e();
                int size = this.d.size();
                AbstractC8159uM.w(this.d, new BY0(str, 25), true);
                if (this.d.size() != size) {
                    f();
                }
                z = this.d.size() != size;
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    public final C9529zT1 b(String str) {
        Object obj;
        Object next;
        C9529zT1 c9529zT1;
        C9529zT1 c9529zT2;
        synchronized (this.b) {
            try {
                e();
                ArrayList arrayList = this.d;
                String strD = AbstractC7653sT1.d(str);
                Iterator it = arrayList.iterator();
                do {
                    obj = null;
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    c9529zT2 = (C9529zT1) next;
                    LQ1 lq1 = AbstractC7653sT1.a;
                    if (AbstractC2894ag3.b(AbstractC7653sT1.d(c9529zT2.b), strD)) {
                        break;
                    }
                } while (!AbstractC2894ag3.b(c9529zT2.a, strD));
                c9529zT1 = (C9529zT1) next;
                if (c9529zT1 == null) {
                    for (Object obj2 : arrayList) {
                        if (AbstractC7653sT1.c((C9529zT1) obj2, str)) {
                            obj = obj2;
                            break;
                        }
                    }
                    c9529zT1 = (C9529zT1) obj;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return c9529zT1;
    }

    public final List c() {
        List listQ0;
        synchronized (this.b) {
            e();
            listQ0 = AbstractC6552oM.q0(this.c);
        }
        return listQ0;
    }

    public final boolean d(String str) {
        synchronized (this.b) {
            try {
                e();
                boolean z = true;
                if (this.e) {
                    return true;
                }
                String strD = AbstractC7653sT1.d(str);
                if (strD.length() == 0) {
                    return false;
                }
                ArrayList arrayList = this.c;
                ArrayList arrayList2 = new ArrayList(AbstractC7088qM.r(arrayList, 10));
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    arrayList2.add(AbstractC7653sT1.d((String) it.next()));
                }
                ArrayList arrayList3 = this.d;
                ArrayList<C9529zT1> arrayList4 = new ArrayList();
                for (Object obj : arrayList3) {
                    if (((C9529zT1) obj).d) {
                        arrayList4.add(obj);
                    }
                }
                ArrayList arrayList5 = new ArrayList(AbstractC7088qM.r(arrayList4, 10));
                for (C9529zT1 c9529zT1 : arrayList4) {
                    LQ1 lq1 = AbstractC7653sT1.a;
                    arrayList5.add(AbstractC7653sT1.d(c9529zT1.c));
                }
                ArrayList<String> arrayListC0 = AbstractC6552oM.c0(arrayList5, arrayList2);
                if (arrayListC0.isEmpty()) {
                    z = false;
                } else {
                    for (String str2 : arrayListC0) {
                        if (AbstractC2894ag3.b(str2, strD) || (str2.length() > 0 && (AbstractC5868ln2.x(str2, strD, false) || AbstractC5868ln2.x(strD, str2, false)))) {
                        }
                    }
                    z = false;
                }
                return z;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void e() {
        if (this.c == null || this.d == null) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            try {
                C3440cj c3440cjB = X53.b(this.a, FI1.l0);
                this.e = X53.e(c3440cjB);
                String str = c3440cjB.a;
                if (str != null) {
                    JSONObject jSONObject = new JSONObject(str);
                    JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("groups");
                    if (jSONArrayOptJSONArray == null) {
                        jSONArrayOptJSONArray = new JSONArray();
                    }
                    int length = jSONArrayOptJSONArray.length();
                    int i = 0;
                    for (int i2 = 0; i2 < length; i2++) {
                        String string = AbstractC5868ln2.s0(jSONArrayOptJSONArray.optString(i2)).toString();
                        if (string.length() <= 0) {
                            string = null;
                        }
                        if (string != null) {
                            arrayList.add(string);
                        }
                    }
                    JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("templates");
                    if (jSONArrayOptJSONArray2 == null) {
                        jSONArrayOptJSONArray2 = new JSONArray();
                    }
                    for (int length2 = jSONArrayOptJSONArray2.length(); i < length2; length2 = length2) {
                        JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray2.optJSONObject(i);
                        if (jSONObjectOptJSONObject != null) {
                            String string2 = AbstractC5868ln2.s0(jSONObjectOptJSONObject.optString("id")).toString();
                            if (string2.length() != 0) {
                                LinkedHashMap linkedHashMap = new LinkedHashMap();
                                JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("last_values");
                                if (jSONObjectOptJSONObject2 != null) {
                                    Iterator<String> itKeys = jSONObjectOptJSONObject2.keys();
                                    while (itKeys.hasNext()) {
                                        String next = itKeys.next();
                                        linkedHashMap.put(next, jSONObjectOptJSONObject2.optString(next));
                                    }
                                }
                                arrayList2.add(new C9529zT1(string2, jSONObjectOptJSONObject.optString("title", string2), jSONObjectOptJSONObject.optString("target"), jSONObjectOptJSONObject.optBoolean("is_group", true), jSONObjectOptJSONObject.optString("format"), linkedHashMap, jSONObjectOptJSONObject.optLong("last_sent_at", 0L), jSONObjectOptJSONObject.optString("last_sent_text")));
                            }
                        }
                        i++;
                        jSONArrayOptJSONArray2 = jSONArrayOptJSONArray2;
                    }
                }
            } catch (Exception unused) {
            }
            this.c = arrayList;
            this.d = arrayList2;
        }
    }

    public final void f() {
        try {
            JSONObject jSONObject = new JSONObject();
            boolean z = true;
            jSONObject.put("version", 1);
            JSONArray jSONArray = new JSONArray();
            Iterator it = this.c.iterator();
            while (it.hasNext()) {
                jSONArray.put((String) it.next());
            }
            jSONObject.put("groups", jSONArray);
            JSONArray jSONArray2 = new JSONArray();
            for (C9529zT1 c9529zT1 : this.d) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("id", c9529zT1.a);
                jSONObject2.put("title", c9529zT1.b);
                jSONObject2.put("target", c9529zT1.c);
                jSONObject2.put("is_group", c9529zT1.d);
                jSONObject2.put("format", c9529zT1.e);
                JSONObject jSONObject3 = new JSONObject();
                for (Map.Entry entry : c9529zT1.f.entrySet()) {
                    jSONObject3.put((String) entry.getKey(), (String) entry.getValue());
                }
                jSONObject2.put("last_values", jSONObject3);
                jSONObject2.put("last_sent_at", c9529zT1.g);
                jSONObject2.put("last_sent_text", c9529zT1.h);
                jSONArray2.put(jSONObject2);
            }
            jSONObject.put("templates", jSONArray2);
            if (!this.c.isEmpty() || !this.d.isEmpty()) {
                z = false;
            }
            if (this.e && z) {
                return;
            }
            Bb3.o(this.a, jSONObject.toString());
        } catch (Exception unused) {
        }
    }

    public final C9529zT1 g(C9529zT1 c9529zT1) {
        Object next;
        synchronized (this.b) {
            try {
                e();
                Iterator it = this.d.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!AbstractC2894ag3.b(((C9529zT1) next).a, c9529zT1.a));
                C9529zT1 c9529zT2 = (C9529zT1) next;
                if (c9529zT2 != null) {
                    Map map = c9529zT1.f;
                    if (map.isEmpty()) {
                        map = c9529zT2.f;
                    }
                    Map map2 = map;
                    long j = c9529zT1.g;
                    if (j <= 0) {
                        j = c9529zT2.g;
                    }
                    long j2 = j;
                    String str = c9529zT1.h;
                    if (str.length() == 0) {
                        str = c9529zT2.h;
                    }
                    c9529zT1 = C9529zT1.a(c9529zT1, null, null, null, null, map2, j2, str, 31);
                }
                AbstractC8159uM.w(this.d, new C8006tm1(c9529zT1, 16), true);
                this.d.add(c9529zT1);
                if (c9529zT1.d) {
                    ArrayList arrayList = this.c;
                    if (!arrayList.isEmpty()) {
                        Iterator it2 = arrayList.iterator();
                        do {
                            if (it2.hasNext()) {
                            }
                        } while (!AbstractC8011tn2.n((String) it2.next(), c9529zT1.c));
                    }
                    this.c.add(c9529zT1.c);
                    break;
                }
                f();
            } catch (Throwable th) {
                throw th;
            }
        }
        return c9529zT1;
    }

    public final List h() {
        List listQ0;
        synchronized (this.b) {
            e();
            listQ0 = AbstractC6552oM.q0(this.d);
        }
        return listQ0;
    }
}
