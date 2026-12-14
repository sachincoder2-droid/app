package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class I7 {
    public final C7398rW2 a;
    public final int b;
    public final int c;
    public final int d;
    public int e;
    public final ArrayList f;
    public volatile InterfaceC0139Bi0 g;
    public JSONObject h;

    public I7(C7398rW2 c7398rW2, int i, int i2, int i3) {
        i = (i3 & 2) != 0 ? 60000 : i;
        i2 = (i3 & 4) != 0 ? 120 : i2;
        this.a = c7398rW2;
        this.b = i;
        this.c = i2;
        this.d = 3;
        this.f = new ArrayList();
    }

    public final synchronized void a(String str) {
        try {
            if (AbstractC8011tn2.o(str)) {
                return;
            }
            this.f.add(new JSONObject().put("role", "assistant").put("content", str));
            if (e()) {
                int i = this.e + 1;
                this.e = i;
                if (i >= this.d) {
                    d();
                }
            }
            InterfaceC0139Bi0 interfaceC0139Bi0 = this.g;
            if (interfaceC0139Bi0 != null) {
                interfaceC0139Bi0.k(str);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void b(String str, List list) {
        InterfaceC0139Bi0 interfaceC0139Bi0;
        try {
            JSONArray jSONArray = new JSONArray();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                C5984mE c5984mE = (C5984mE) it.next();
                JSONObject jSONObjectPut = new JSONObject().put("id", c5984mE.a).put("type", "function").put("function", new JSONObject().put("name", c5984mE.b).put("arguments", c5984mE.c));
                if (c5984mE.d.length() > 0) {
                    try {
                        jSONObjectPut.put("extra_content", new JSONObject(c5984mE.d));
                    } catch (Throwable unused) {
                    }
                }
                jSONArray.put(jSONObjectPut);
            }
            this.f.add(new JSONObject().put("role", "assistant").put("content", AbstractC8011tn2.o(str) ? JSONObject.NULL : str).put("tool_calls", jSONArray));
            if ((!AbstractC8011tn2.o(str)) && (interfaceC0139Bi0 = this.g) != null) {
                interfaceC0139Bi0.k(str);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final int c() {
        String string;
        int length = 0;
        for (JSONObject jSONObject : this.f) {
            Object objOpt = jSONObject.opt("content");
            int length2 = objOpt instanceof String ? ((String) objOpt).length() : objOpt instanceof JSONArray ? 2000 : 0;
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("tool_calls");
            length += length2 + ((jSONArrayOptJSONArray == null || (string = jSONArrayOptJSONArray.toString()) == null) ? 0 : string.length());
        }
        return length;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x005b  */
    public final void d() {
        String strOptString;
        ArrayList arrayList = this.f;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            Object objOpt = ((JSONObject) arrayList.get(i)).opt("content");
            JSONArray jSONArray = objOpt instanceof JSONArray ? (JSONArray) objOpt : null;
            if (jSONArray != null) {
                ZB0 zb0O = AbstractC9316yf3.o(0, jSONArray.length());
                ArrayList arrayList2 = new ArrayList();
                YB0 it = zb0O.iterator();
                while (it.Q) {
                    JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(it.a());
                    if (jSONObjectOptJSONObject == null) {
                        strOptString = null;
                    } else {
                        if (!AbstractC2894ag3.b(jSONObjectOptJSONObject.optString("type"), "text")) {
                            jSONObjectOptJSONObject = null;
                        }
                        if (jSONObjectOptJSONObject != null) {
                            strOptString = jSONObjectOptJSONObject.optString("text");
                        } else {
                            strOptString = null;
                        }
                    }
                    if (strOptString != null) {
                        arrayList2.add(strOptString);
                    }
                }
                String strQ = AbstractC6552oM.Q(arrayList2, " ", null, null, null, 62);
                arrayList.set(i, AbstractC0094Ax.p("role", "user").put("content", AbstractC5868ln2.s0(strQ + " " + ((String) this.a.R)).toString()));
            }
        }
    }

    public final synchronized boolean e() {
        boolean z;
        try {
            ArrayList arrayList = this.f;
            z = false;
            if (!(arrayList instanceof Collection) || !arrayList.isEmpty()) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    if (((JSONObject) it.next()).opt("content") instanceof JSONArray) {
                        z = true;
                        break;
                    }
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return z;
    }

    public final synchronized JSONArray f(String str, String str2, boolean z) {
        JSONArray jSONArray;
        try {
            jSONArray = new JSONArray();
            JSONObject jSONObjectPut = new JSONObject().put("role", "system");
            if (!z || str.length() < 4000) {
                jSONObjectPut.put("content", str);
            } else {
                jSONObjectPut.put("content", new JSONArray().put(new JSONObject().put("type", "text").put("text", str).put("cache_control", new JSONObject().put("type", "ephemeral"))));
            }
            jSONArray.put(jSONObjectPut);
            JSONObject jSONObject = this.h;
            if (jSONObject != null) {
                jSONArray.put(jSONObject);
            }
            ArrayList<JSONObject> arrayListD0 = (str2 == null || AbstractC8011tn2.o(str2)) ? this.f : AbstractC6552oM.d0(new JSONObject().put("role", "user").put("content", str2), this.f);
            JSONObject jSONObjectPut2 = null;
            for (JSONObject jSONObject2 : arrayListD0) {
                if (jSONObjectPut2 != null) {
                    boolean z2 = false;
                    if (AbstractC2894ag3.b(jSONObjectPut2.optString("role"), "user") && (jSONObjectPut2.opt("content") instanceof String)) {
                        if (AbstractC2894ag3.b(jSONObject2.optString("role"), "user") && (jSONObject2.opt("content") instanceof String)) {
                            z2 = true;
                        }
                        if (z2) {
                            jSONObjectPut2 = new JSONObject().put("role", "user").put("content", jSONObjectPut2.optString("content") + "\n\n" + jSONObject2.optString("content"));
                            jSONArray.put(jSONArray.length() - 1, jSONObjectPut2);
                        }
                    }
                }
                jSONArray.put(jSONObject2);
                jSONObjectPut2 = jSONObject2;
            }
        } catch (Throwable th) {
            throw th;
        }
        return jSONArray;
    }

    public final synchronized JSONArray g(ArrayList arrayList, String str, String str2, boolean z, String str3) {
        I7 i7;
        try {
            i7 = new I7(this.a, this.b, this.c, 8);
            i7.f.addAll(this.f);
            i7.h = this.h;
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                i7.m((String) it.next(), null);
            }
            i7.m(str, null);
        } catch (Throwable th) {
            throw th;
        }
        return i7.f(str2, str3, z);
    }

    public final synchronized void h(String str) {
        if (this.h == null && !AbstractC8011tn2.o(str)) {
            this.h = new JSONObject().put("role", "user").put("content", str);
        }
    }

    public final void i() {
        int iC = c();
        int i = this.b;
        if (iC <= i * 2) {
            return;
        }
        ArrayList arrayList = this.f;
        int size = arrayList.size() - 8;
        for (int i2 = 0; i2 < size && iC > i; i2++) {
            JSONObject jSONObject = (JSONObject) arrayList.get(i2);
            String strOptString = jSONObject.optString("content");
            if (AbstractC2894ag3.b(jSONObject.optString("role"), "tool")) {
                int length = strOptString.length();
                C7398rW2 c7398rW2 = this.a;
                if (length > ((String) c7398rW2.Q).length() + 400) {
                    String strJ = AbstractC3708dj.j(AbstractC5868ln2.p0(400, strOptString), (String) c7398rW2.Q);
                    arrayList.set(i2, AbstractC0094Ax.p("role", "tool").put("tool_call_id", jSONObject.optString("tool_call_id")).put("content", strJ));
                    iC -= strOptString.length() - strJ.length();
                }
            }
        }
    }

    public final synchronized boolean j(JSONObject jSONObject) {
        Iterator it = this.f.iterator();
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                i = -1;
                break;
            }
            if (((JSONObject) it.next()) == jSONObject) {
                break;
            }
            i++;
        }
        if (i < 0) {
            return false;
        }
        while (this.f.size() > i) {
            ArrayList arrayList = this.f;
            arrayList.remove(arrayList.size() - 1);
        }
        return true;
    }

    public final synchronized boolean k(String str, String str2) {
        int iNextIndex;
        try {
            if (str2.length() > 6000) {
                str2 = AbstractC5868ln2.p0(6000, str2) + ((String) this.a.P);
            }
            JSONObject jSONObjectPut = new JSONObject().put("role", "tool").put("tool_call_id", str).put("content", str2);
            Iterator it = this.f.iterator();
            int i = 0;
            while (true) {
                iNextIndex = -1;
                if (!it.hasNext()) {
                    i = -1;
                    break;
                }
                JSONObject jSONObject = (JSONObject) it.next();
                if (AbstractC2894ag3.b(jSONObject.optString("role"), "tool") && AbstractC2894ag3.b(jSONObject.optString("tool_call_id"), str)) {
                    break;
                }
                i++;
            }
            if (i >= 0) {
                this.f.set(i, jSONObjectPut);
                i();
                return true;
            }
            ArrayList arrayList = this.f;
            ListIterator listIterator = arrayList.listIterator(arrayList.size());
            loop1: while (listIterator.hasPrevious()) {
                JSONArray jSONArrayOptJSONArray = ((JSONObject) listIterator.previous()).optJSONArray("tool_calls");
                if (jSONArrayOptJSONArray != null) {
                    Iterable iterableO = AbstractC9316yf3.o(0, jSONArrayOptJSONArray.length());
                    if (!(iterableO instanceof Collection) || !((Collection) iterableO).isEmpty()) {
                        Iterator it2 = iterableO.iterator();
                        while (it2.hasNext()) {
                            JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(((TB0) it2).a());
                            if (AbstractC2894ag3.b(jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optString("id") : null, str)) {
                                iNextIndex = listIterator.nextIndex();
                                break loop1;
                            }
                        }
                    }
                }
            }
            if (iNextIndex < 0) {
                return false;
            }
            int i2 = iNextIndex + 1;
            while (i2 < this.f.size() && AbstractC2894ag3.b(((JSONObject) this.f.get(i2)).optString("role"), "tool")) {
                i2++;
            }
            this.f.add(i2, jSONObjectPut);
            i();
            return true;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void l() {
        ArrayList arrayList = this.f;
        int size = arrayList.size();
        int i = this.b;
        int i2 = this.c;
        if (size <= i2 && c() <= i) {
            return;
        }
        int i3 = (i2 * 60) / 100;
        int i4 = (i * 60) / 100;
        while (true) {
            if (arrayList.size() <= i3 && c() <= i4) {
                return;
            }
            int size2 = arrayList.size();
            int i5 = 1;
            while (true) {
                if (i5 >= size2) {
                    i5 = -1;
                    break;
                } else if (AbstractC2894ag3.b(((JSONObject) arrayList.get(i5)).optString("role"), "user") && !AbstractC2894ag3.b(((JSONObject) arrayList.get(i5 - 1)).optString("role"), "user")) {
                    break;
                } else {
                    i5++;
                }
            }
            if (i5 <= 0) {
                return;
            }
            for (int i6 = 0; i6 < i5; i6++) {
                arrayList.remove(0);
            }
        }
    }

    public final synchronized JSONObject m(String str, String str2) {
        JSONObject jSONObjectPut;
        try {
            if (str2 == null) {
                jSONObjectPut = new JSONObject().put("role", "user").put("content", str);
                this.f.add(jSONObjectPut);
            } else {
                d();
                this.e = 0;
                jSONObjectPut = new JSONObject().put("role", "user").put("content", new JSONArray().put(new JSONObject().put("type", "text").put("text", str)).put(new JSONObject().put("type", "image_url").put("image_url", new JSONObject().put("url", "data:image/jpeg;base64,".concat(str2)))));
                this.f.add(jSONObjectPut);
            }
            l();
        } catch (Throwable th) {
            throw th;
        }
        return jSONObjectPut;
    }
}
