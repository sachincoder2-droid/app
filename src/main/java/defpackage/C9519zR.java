package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: zR, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9519zR {
    public static final C8289uq0 e = new C8289uq0();
    public static volatile C9519zR f;
    public final Context a;
    public final C3208br2 b = new C3208br2(new C8864x(this, 19));
    public final C2544Yl2 c;
    public final ZN1 d;

    public C9519zR(Context context) {
        Object nu1;
        this.a = context;
        C2544Yl2 c2544Yl2A = U63.a(R50.O);
        this.c = c2544Yl2A;
        this.d = new ZN1(c2544Yl2A);
        List list = AbstractC3894eR.a;
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (true) {
            Object obj = null;
            if (!it.hasNext()) {
                break;
            }
            String str = ((C8715wR) it.next()).a;
            String string = c().getString("conn_" + str, null);
            if (string != null) {
                try {
                    nu1 = a(str, new JSONObject(string));
                } catch (Throwable th) {
                    nu1 = new NU1(th);
                }
                obj = (C8447vR) (nu1 instanceof NU1 ? null : nu1);
            }
            if (obj != null) {
                arrayList.add(obj);
            }
        }
        int iF = PU0.f(AbstractC7088qM.r(arrayList, 10));
        LinkedHashMap linkedHashMap = new LinkedHashMap(iF < 16 ? 16 : iF);
        for (Object obj2 : arrayList) {
            linkedHashMap.put(((C8447vR) obj2).a, obj2);
        }
        c2544Yl2A.j(null, linkedHashMap);
    }

    public static C8447vR a(String str, JSONObject jSONObject) {
        Iterator<String> itKeys;
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("extras");
        HashMap map = new HashMap();
        if (jSONObjectOptJSONObject != null && (itKeys = jSONObjectOptJSONObject.keys()) != null) {
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                map.put(next, jSONObjectOptJSONObject.optString(next));
            }
        }
        return new C8447vR(str, jSONObject.optString("access"), jSONObject.optString("refresh"), jSONObject.optLong("expires_at", 0L), jSONObject.optString("label"), jSONObject.optString("scopes"), jSONObject.optLong("linked_at", 0L), jSONObject.optLong("last_used", 0L), map);
    }

    public final C8447vR b(String str) {
        return (C8447vR) ((Map) this.c.getValue()).get(str);
    }

    public final SharedPreferences c() {
        return (SharedPreferences) this.b.getValue();
    }

    public final void d(SharedPreferences sharedPreferences) {
        Object nu1;
        Object nu2;
        Context context = this.a;
        try {
            nu1 = context.getSharedPreferences("maya_connectors_secure_fallback", 0);
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        if (nu1 instanceof NU1) {
            nu1 = null;
        }
        SharedPreferences sharedPreferences2 = (SharedPreferences) nu1;
        if (sharedPreferences2 == null) {
            return;
        }
        try {
            nu2 = sharedPreferences2.getAll();
        } catch (Throwable th2) {
            nu2 = new NU1(th2);
        }
        Map map = (Map) (nu2 instanceof NU1 ? null : nu2);
        if (map == null) {
            map = R50.O;
        }
        if (map.isEmpty()) {
            return;
        }
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            Object value = entry.getValue();
            if (value instanceof String) {
                editorEdit.putString(str, (String) value);
            }
        }
        try {
            editorEdit.apply();
        } catch (Throwable unused) {
        }
        try {
            sharedPreferences2.edit().clear().apply();
        } catch (Throwable unused2) {
        }
        try {
            context.deleteSharedPreferences("maya_connectors_secure_fallback");
        } catch (Throwable unused3) {
        }
    }

    public final void e(C8447vR c8447vR) {
        Map mapSingletonMap;
        SharedPreferences.Editor editorEdit = c().edit();
        StringBuilder sb = new StringBuilder("conn_");
        String str = c8447vR.a;
        sb.append(str);
        String string = sb.toString();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("access", c8447vR.b);
        jSONObject.put("refresh", c8447vR.c);
        jSONObject.put("expires_at", c8447vR.d);
        jSONObject.put("label", c8447vR.e);
        jSONObject.put("scopes", c8447vR.f);
        jSONObject.put("linked_at", c8447vR.g);
        jSONObject.put("last_used", c8447vR.h);
        JSONObject jSONObject2 = new JSONObject();
        for (Map.Entry entry : c8447vR.i.entrySet()) {
            jSONObject2.put((String) entry.getKey(), (String) entry.getValue());
        }
        jSONObject.put("extras", jSONObject2);
        editorEdit.putString(string, jSONObject.toString()).apply();
        C2544Yl2 c2544Yl2 = this.c;
        Map map = (Map) c2544Yl2.getValue();
        if (map.isEmpty()) {
            mapSingletonMap = Collections.singletonMap(str, c8447vR);
        } else {
            LinkedHashMap linkedHashMap = new LinkedHashMap(map);
            linkedHashMap.put(str, c8447vR);
            mapSingletonMap = linkedHashMap;
        }
        c2544Yl2.getClass();
        c2544Yl2.j(null, mapSingletonMap);
    }

    public final void f(String str) {
        c().edit().remove("conn_" + str).apply();
        C2544Yl2 c2544Yl2 = this.c;
        Map mapH = PU0.h(str, (Map) c2544Yl2.getValue());
        c2544Yl2.getClass();
        c2544Yl2.j(null, mapH);
    }
}
