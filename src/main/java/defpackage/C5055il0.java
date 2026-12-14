package defpackage;

import java.time.ZoneId;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: il0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5055il0 {
    public static final C5055il0 b = new C5055il0(R50.O);
    public final Map a;

    public C5055il0(Map map) {
        this.a = map;
    }

    public final C5055il0 a(C8001tl0 c8001tl0, long j, ZoneId zoneId) {
        long jC = Ka3.c(j, zoneId);
        Map map = this.a;
        HashMap map2 = new HashMap(map);
        Long lValueOf = Long.valueOf(jC);
        C5322jl0 c5322jl0 = (C5322jl0) map.get(Long.valueOf(jC));
        if (c5322jl0 == null) {
            c5322jl0 = new C5322jl0();
        }
        long jC2 = AbstractC9316yf3.c(c8001tl0.b, 0L);
        map2.put(lValueOf, new C5322jl0(c5322jl0.c + jC2, c5322jl0.a + (c8001tl0.a ? 1 : 0), c5322jl0.b + 1));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : map2.entrySet()) {
            if (((Number) entry.getKey()).longValue() > jC - 21) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        return new C5055il0(linkedHashMap);
    }

    public final String b() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry entry : this.a.entrySet()) {
            long jLongValue = ((Number) entry.getKey()).longValue();
            C5322jl0 c5322jl0 = (C5322jl0) entry.getValue();
            jSONObject.put(String.valueOf(jLongValue), new JSONObject().put("k", c5322jl0.a).put("t", c5322jl0.b).put("ms", c5322jl0.c));
        }
        return new JSONObject().put("v", 1).put("days", jSONObject).toString();
    }
}
