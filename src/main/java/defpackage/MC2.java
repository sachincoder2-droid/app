package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class MC2 {
    public final InterfaceC0139Bi0 a;
    public final int b = 120;
    public final ArrayList c = new ArrayList();
    public final LinkedHashSet d = new LinkedHashSet();
    public final ArrayList e = new ArrayList();
    public final HashMap f = new HashMap();
    public final HashSet g = new HashSet();
    public final HashMap h = new HashMap();
    public long i;
    public JSONArray j;
    public boolean k;

    public MC2(JSONArray jSONArray, C8091u6 c8091u6) {
        this.a = c8091u6;
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
            if (jSONObjectOptJSONObject != null) {
                String strOptString = jSONObjectOptJSONObject.optString("name");
                if (strOptString.length() > 0 && this.d.add(strOptString)) {
                    this.c.add(jSONObjectOptJSONObject);
                }
            }
        }
    }

    public final synchronized List a(List list, boolean z) {
        Object next;
        Object objPrevious;
        try {
            if (this.k) {
                return Q50.O;
            }
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                String string = AbstractC5868ln2.s0((String) it.next()).toString();
                if (string.length() != 0 && !this.d.contains(string)) {
                    if (this.f.containsKey(string)) {
                        HashMap map = this.h;
                        long j = this.i + 1;
                        this.i = j;
                        map.put(string, Long.valueOf(j));
                        if (z) {
                            this.g.add(string);
                        }
                    } else {
                        JSONObject jSONObject = (JSONObject) this.a.k(string);
                        if (jSONObject != null) {
                            this.f.put(string, jSONObject);
                            this.e.add(string);
                            HashMap map2 = this.h;
                            long j2 = this.i + 1;
                            this.i = j2;
                            map2.put(string, Long.valueOf(j2));
                            if (z) {
                                this.g.add(string);
                            }
                            arrayList.add(string);
                        }
                    }
                }
            }
            if (arrayList.isEmpty()) {
                return arrayList;
            }
            while (this.c.size() + this.e.size() > this.b) {
                ArrayList arrayList2 = this.e;
                ArrayList arrayList3 = new ArrayList();
                for (Object obj : arrayList2) {
                    String str = (String) obj;
                    if (!arrayList.contains(str) && !this.g.contains(str)) {
                        arrayList3.add(obj);
                    }
                }
                Iterator it2 = arrayList3.iterator();
                if (it2.hasNext()) {
                    next = it2.next();
                    if (it2.hasNext()) {
                        Long l = (Long) this.h.get((String) next);
                        if (l == null) {
                            l = 0L;
                        }
                        Long lValueOf = Long.valueOf(l.longValue());
                        do {
                            Object next2 = it2.next();
                            Long l2 = (Long) this.h.get((String) next2);
                            if (l2 == null) {
                                l2 = 0L;
                            }
                            Long lValueOf2 = Long.valueOf(l2.longValue());
                            if (lValueOf.compareTo(lValueOf2) > 0) {
                                next = next2;
                                lValueOf = lValueOf2;
                            }
                        } while (it2.hasNext());
                    }
                } else {
                    next = null;
                }
                String str2 = (String) next;
                if (str2 == null) {
                    ListIterator listIterator = arrayList.listIterator(arrayList.size());
                    do {
                        if (!listIterator.hasPrevious()) {
                            objPrevious = null;
                            break;
                        }
                        objPrevious = listIterator.previous();
                    } while (!this.f.containsKey((String) objPrevious));
                    str2 = (String) objPrevious;
                    if (str2 == null) {
                        break;
                    }
                }
                this.e.remove(str2);
                this.f.remove(str2);
                this.h.remove(str2);
                this.g.remove(str2);
            }
            this.j = null;
            ArrayList arrayList4 = new ArrayList();
            for (Object obj2 : arrayList) {
                if (this.f.containsKey((String) obj2)) {
                    arrayList4.add(obj2);
                }
            }
            return arrayList4;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized ArrayList b(List list) {
        ArrayList arrayList;
        try {
            ArrayList arrayList2 = new ArrayList(AbstractC7088qM.r(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList2.add(AbstractC5868ln2.s0((String) it.next()).toString());
            }
            List listC = AbstractC6552oM.C(arrayList2);
            arrayList = new ArrayList();
            for (Object obj : listC) {
                String str = (String) obj;
                if (str.length() > 0 && !this.d.contains(str) && !this.f.containsKey(str) && this.a.k(str) != null) {
                    arrayList.add(obj);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return arrayList;
    }

    public final synchronized int c() {
        return this.c.size() + this.e.size();
    }

    public final synchronized JSONArray d() {
        try {
            JSONArray jSONArray = this.j;
            if (jSONArray != null) {
                return jSONArray;
            }
            JSONArray jSONArray2 = new JSONArray();
            Iterator it = this.c.iterator();
            while (it.hasNext()) {
                jSONArray2.put((JSONObject) it.next());
            }
            Iterator it2 = this.e.iterator();
            while (it2.hasNext()) {
                JSONObject jSONObject = (JSONObject) this.f.get((String) it2.next());
                if (jSONObject != null) {
                    jSONArray2.put(jSONObject);
                }
            }
            JSONArray jSONArrayN = AbstractC8492vb3.n(jSONArray2);
            this.j = jSONArrayN;
            return jSONArrayN;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void e(String str) {
        if (this.f.containsKey(str)) {
            HashMap map = this.h;
            long j = this.i + 1;
            this.i = j;
            map.put(str, Long.valueOf(j));
        }
    }
}
