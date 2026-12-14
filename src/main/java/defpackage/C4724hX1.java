package defpackage;

import android.content.Context;
import java.io.File;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: hX1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4724hX1 {
    public static final C7781sx0 e = new C7781sx0();
    public static volatile C4724hX1 f;
    public final File a;
    public final Object b = new Object();
    public List c;
    public boolean d;

    public C4724hX1(Context context) {
        this.a = new File(context.getFilesDir(), "maya_rules.json");
    }

    public static void f(C4724hX1 c4724hX1, long j, String str, Boolean bool, int i) {
        String string;
        if ((i & 2) != 0) {
            str = null;
        }
        if ((i & 4) != 0) {
            bool = null;
        }
        synchronized (c4724hX1.b) {
            List listD = c4724hX1.d();
            Iterator it = listD.iterator();
            int i2 = 0;
            while (true) {
                if (!it.hasNext()) {
                    i2 = -1;
                    break;
                } else if (((J91) it.next()).a == j) {
                    break;
                } else {
                    i2++;
                }
            }
            if (i2 < 0) {
                return;
            }
            J91 j91 = (J91) listD.get(i2);
            if (str == null || (string = AbstractC5868ln2.s0(str).toString()) == null) {
                string = j91.b;
            } else {
                if (string.length() == 0) {
                    string = j91.b;
                }
                if (string == null) {
                    string = j91.b;
                }
            }
            listD.set(i2, J91.a(j91, 0L, string, bool != null ? bool.booleanValue() : j91.c, 9));
            c4724hX1.e(listD);
        }
    }

    public final J91 a(String str) {
        J91 j91;
        Long l;
        synchronized (this.b) {
            try {
                List listD = d();
                String string = AbstractC5868ln2.s0(str).toString();
                AbstractC8159uM.w(listD, new BY0(string, 27), true);
                long jCurrentTimeMillis = System.currentTimeMillis();
                Iterator it = listD.iterator();
                if (it.hasNext()) {
                    Long lValueOf = Long.valueOf(((J91) it.next()).a);
                    while (it.hasNext()) {
                        Long lValueOf2 = Long.valueOf(((J91) it.next()).a);
                        if (lValueOf.compareTo(lValueOf2) < 0) {
                            lValueOf = lValueOf2;
                        }
                    }
                    l = lValueOf;
                } else {
                    l = null;
                }
                long jLongValue = l != null ? l.longValue() : 0L;
                j91 = new J91(jCurrentTimeMillis > jLongValue ? jCurrentTimeMillis : jLongValue + 1, jCurrentTimeMillis, string, true);
                listD.add(j91);
                while (listD.size() > 60) {
                    listD.remove(0);
                }
                e(listD);
            } catch (Throwable th) {
                throw th;
            }
        }
        return j91;
    }

    public final List b() {
        List listQ0;
        synchronized (this.b) {
            listQ0 = AbstractC6552oM.q0(d());
        }
        return listQ0;
    }

    public final J91 c(String str) {
        Object next;
        Object next2;
        J91 j91;
        String string = AbstractC5868ln2.s0(str).toString();
        if (string.length() == 0) {
            return null;
        }
        List listB = b();
        if (listB.isEmpty()) {
            return null;
        }
        Iterator it = listB.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!AbstractC8011tn2.n(((J91) next).b, string));
        J91 j92 = (J91) next;
        if (j92 != null) {
            return j92;
        }
        Iterator it2 = listB.iterator();
        do {
            if (!it2.hasNext()) {
                next2 = null;
                break;
            }
            next2 = it2.next();
            j91 = (J91) next2;
            if (AbstractC5868ln2.x(j91.b, string, true)) {
                break;
            }
        } while (!AbstractC5868ln2.x(string, j91.b, true));
        J91 j93 = (J91) next2;
        if (j93 != null) {
            return j93;
        }
        C5911ly1 c5911ly1 = (C5911ly1) AbstractC6552oM.K(Z93.j(string, listB, 0.6f, C4456gX1.Q));
        if (c5911ly1 != null) {
            return (J91) c5911ly1.O;
        }
        return null;
    }

    public final List d() {
        List list = this.c;
        if (list != null) {
            return list;
        }
        ArrayList arrayList = new ArrayList();
        long j = 0;
        try {
            C3440cj c3440cjB = X53.b(this.a, C4456gX1.R);
            this.d = X53.e(c3440cjB);
            String str = c3440cjB.a;
            if (str != null) {
                JSONArray jSONArray = new JSONArray(str);
                int length = jSONArray.length();
                for (int i = 0; i < length; i++) {
                    JSONObject jSONObject = jSONArray.getJSONObject(i);
                    String strOptString = jSONObject.optString("text");
                    if (!AbstractC8011tn2.o(strOptString)) {
                        arrayList.add(new J91(jSONObject.optLong("id", System.currentTimeMillis() + ((long) i)), jSONObject.optLong("createdAt", 0L), strOptString, jSONObject.optBoolean("enabled", true)));
                    }
                }
            }
        } catch (Exception unused) {
        }
        HashSet hashSet = new HashSet(arrayList.size());
        int size = arrayList.size();
        boolean z = false;
        for (int i2 = 0; i2 < size; i2++) {
            J91 j91 = (J91) arrayList.get(i2);
            if (hashSet.add(Long.valueOf(j91.a))) {
                long j2 = j91.a;
                if (j2 > j) {
                    j = j2;
                }
            } else {
                j++;
                arrayList.set(i2, J91.a(j91, j, null, false, 14));
                hashSet.add(Long.valueOf(j));
                z = true;
            }
        }
        this.c = arrayList;
        if (z) {
            e(arrayList);
        }
        return arrayList;
    }

    public final void e(List list) {
        this.c = list;
        try {
            JSONArray jSONArray = new JSONArray();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                J91 j91 = (J91) it.next();
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("id", j91.a);
                jSONObject.put("text", j91.b);
                jSONObject.put("enabled", j91.c);
                jSONObject.put("createdAt", j91.d);
                jSONArray.put(jSONObject);
            }
            boolean z = this.d;
            boolean zIsEmpty = list.isEmpty();
            if (z && zIsEmpty) {
                return;
            }
            Bb3.o(this.a, jSONArray.toString());
        } catch (Exception unused) {
        }
    }
}
