package defpackage;

import java.io.File;
import java.util.LinkedHashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class DU1 {
    public final File a;
    public final int b;
    public final InterfaceC0035Ai0 c;
    public final Object d;
    public boolean e;
    public boolean f;
    public final LinkedHashMap g;
    public final LinkedHashMap h;

    public DU1(File file) {
        CU1 cu1 = CU1.W;
        this.a = file;
        this.b = 400;
        this.c = cu1;
        this.d = new Object();
        this.g = new LinkedHashMap(64, 0.75f, true);
        this.h = new LinkedHashMap(16, 0.75f, true);
    }

    public static LinkedHashMap c(String str) {
        if (AbstractC8011tn2.o(str)) {
            return null;
        }
        try {
            JSONArray jSONArray = new JSONObject(str).getJSONArray("words");
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                if (jSONObjectOptJSONObject != null) {
                    String strOptString = jSONObjectOptJSONObject.optString("k");
                    String strOptString2 = jSONObjectOptJSONObject.optString("d");
                    if (strOptString.length() > 0 && strOptString2.length() > 0) {
                        linkedHashMap.put(strOptString, strOptString2);
                    }
                }
            }
            return linkedHashMap;
        } catch (Exception unused) {
            return null;
        }
    }

    public final String a(String str) {
        String str2;
        synchronized (this.d) {
            b();
            str2 = (String) this.g.get(str);
            if (str2 == null) {
                str2 = (String) this.h.get(str);
            }
        }
        return str2;
    }

    public final void b() {
        if (this.e) {
            return;
        }
        this.e = true;
        C3440cj c3440cjB = X53.b(this.a, new C8006tm1(this, 17));
        this.f = X53.e(c3440cjB);
        String str = c3440cjB.a;
        if (str == null) {
            str = "";
        }
        LinkedHashMap linkedHashMapC = c(str);
        if (linkedHashMapC != null) {
            this.g.putAll(linkedHashMapC);
        }
    }

    public final void d(String str, String str2) {
        if (str.length() == 0 || str2.length() == 0) {
            return;
        }
        synchronized (this.d) {
            b();
            if (str.length() > 80) {
                this.h.put(str, str2);
                while (this.h.size() > 16) {
                    LinkedHashMap linkedHashMap = this.h;
                    linkedHashMap.remove(AbstractC6552oM.H(linkedHashMap.keySet()));
                }
                return;
            }
            if (AbstractC2894ag3.b(this.g.get(str), str2)) {
                return;
            }
            this.g.put(str, str2);
            while (this.g.size() > this.b) {
                LinkedHashMap linkedHashMap2 = this.g;
                linkedHashMap2.remove(AbstractC6552oM.H(linkedHashMap2.keySet()));
            }
            e();
        }
    }

    public final void e() {
        boolean z = this.f;
        LinkedHashMap linkedHashMap = this.g;
        boolean zIsEmpty = linkedHashMap.isEmpty();
        if (z && zIsEmpty) {
            return;
        }
        JSONArray jSONArray = new JSONArray();
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            String str = (String) entry.getKey();
            jSONArray.put(new JSONObject().put("k", str).put("d", (String) entry.getValue()));
        }
        if (Bb3.o(this.a, new JSONObject().put("v", 1).put("at", ((Number) this.c.a()).longValue()).put("words", jSONArray).toString())) {
            this.f = false;
        }
    }
}
