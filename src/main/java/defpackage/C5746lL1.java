package defpackage;

import android.content.Context;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: lL1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5746lL1 {
    public static volatile C5746lL1 g;
    public static volatile C5746lL1 i;
    public final /* synthetic */ int a;
    public final File b;
    public final Object c;
    public LinkedHashMap d;
    public final C3639dU e;
    public static final C6718oz0 f = new C6718oz0();
    public static final C0715Gw0 h = new C0715Gw0(15);

    public C5746lL1(Context context, int i2) {
        this.a = i2;
        switch (i2) {
            case 1:
                this.b = new File(context.getFilesDir(), "tool_usage.json");
                this.c = new Object();
                this.e = AbstractC8746wY2.d(AbstractC1743Qt1.b(F63.b(), AbstractC5651l00.b));
                break;
            default:
                this.b = new File(context.getFilesDir(), "procedures.json");
                this.c = new Object();
                this.e = AbstractC8746wY2.d(AbstractC1743Qt1.b(F63.b(), AbstractC5651l00.b));
                break;
        }
    }

    public static final void a(C5746lL1 c5746lL1) {
        List<C4408gL1> listQ0;
        synchronized (c5746lL1.c) {
            listQ0 = AbstractC6552oM.q0(((LinkedHashMap) c5746lL1.c()).values());
        }
        try {
            JSONArray jSONArray = new JSONArray();
            for (C4408gL1 c4408gL1 : listQ0) {
                jSONArray.put(new JSONObject().put("id", c4408gL1.a).put("goal", c4408gL1.b).put("shape", c4408gL1.c).put("steps", new JSONArray((Collection) c4408gL1.d)).put("ok", c4408gL1.e).put("fail", c4408gL1.f).put("streak", c4408gL1.g).put("at", c4408gL1.h));
            }
            AbstractC3946ed0.q(c5746lL1.b, jSONArray.toString());
        } catch (Exception e) {
            e.getMessage();
        }
    }

    public List b() {
        List listK0;
        synchronized (this.c) {
            listK0 = AbstractC6552oM.k0(c().values(), new C9086xo1(15));
        }
        return listK0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0 */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v2, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r12v8, types: [Q50] */
    /* JADX WARN: Type inference failed for: r12v9, types: [java.util.ArrayList] */
    public final Map c() {
        ?? arrayList;
        switch (this.a) {
            case 0:
                LinkedHashMap linkedHashMap = this.d;
                if (linkedHashMap != null) {
                    return linkedHashMap;
                }
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                File file = this.b;
                try {
                    if (file.exists() && file.length() > 0) {
                        JSONArray jSONArray = new JSONArray(AbstractC3946ed0.m(file));
                        int length = jSONArray.length();
                        for (int i2 = 0; i2 < length; i2++) {
                            JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i2);
                            if (jSONObjectOptJSONObject != null) {
                                String strOptString = jSONObjectOptJSONObject.optString("id");
                                if (!AbstractC8011tn2.o(strOptString)) {
                                    String strOptString2 = jSONObjectOptJSONObject.optString("goal");
                                    String strOptString3 = jSONObjectOptJSONObject.optString("shape");
                                    JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("steps");
                                    if (jSONArrayOptJSONArray != null) {
                                        ZB0 zb0O = AbstractC9316yf3.o(0, jSONArrayOptJSONArray.length());
                                        arrayList = new ArrayList(AbstractC7088qM.r(zb0O, 10));
                                        YB0 it = zb0O.iterator();
                                        while (it.Q) {
                                            arrayList.add(jSONArrayOptJSONArray.optString(it.a()));
                                        }
                                    } else {
                                        arrayList = 0;
                                    }
                                    if (arrayList == 0) {
                                        arrayList = Q50.O;
                                    }
                                    ArrayList arrayList2 = new ArrayList();
                                    for (Object obj : arrayList) {
                                        if (!AbstractC8011tn2.o((String) obj)) {
                                            arrayList2.add(obj);
                                        }
                                    }
                                    linkedHashMap2.put(strOptString, new C4408gL1(strOptString, strOptString2, strOptString3, arrayList2, jSONObjectOptJSONObject.optInt("ok"), jSONObjectOptJSONObject.optInt("fail"), jSONObjectOptJSONObject.optInt("streak"), jSONObjectOptJSONObject.optLong("at")));
                                }
                            }
                        }
                    }
                } catch (Exception e) {
                    e.getMessage();
                    linkedHashMap2.clear();
                }
                this.d = linkedHashMap2;
                return linkedHashMap2;
            default:
                LinkedHashMap linkedHashMap3 = this.d;
                if (linkedHashMap3 == null) {
                    linkedHashMap3 = new LinkedHashMap();
                    File file2 = this.b;
                    try {
                        if (file2.exists() && file2.length() > 0) {
                            JSONObject jSONObject = new JSONObject(AbstractC3946ed0.m(file2));
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            Iterator<String> itKeys = jSONObject.keys();
                            while (itKeys.hasNext()) {
                                String next = itKeys.next();
                                JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject(next);
                                if (jSONObjectOptJSONObject2 != null) {
                                    int iOptInt = jSONObjectOptJSONObject2.optInt("n");
                                    linkedHashMap3.put(next, new DC2(iOptInt, jSONObjectOptJSONObject2.has("g") ? jSONObjectOptJSONObject2.optInt("g") : iOptInt, jSONObjectOptJSONObject2.optInt("f"), jSONObjectOptJSONObject2.optLong("at"), next));
                                }
                            }
                            List listQ0 = AbstractC6552oM.q0(linkedHashMap3.values());
                            ArrayList arrayList3 = new ArrayList();
                            for (Object obj2 : listQ0) {
                                if (jCurrentTimeMillis - ((DC2) obj2).c <= 5184000000L) {
                                    arrayList3.add(obj2);
                                }
                            }
                            int iF = PU0.f(AbstractC7088qM.r(arrayList3, 10));
                            if (iF < 16) {
                                iF = 16;
                            }
                            LinkedHashMap linkedHashMap4 = new LinkedHashMap(iF);
                            for (Object obj3 : arrayList3) {
                                linkedHashMap4.put(((DC2) obj3).a, obj3);
                            }
                            if (linkedHashMap4.size() != linkedHashMap3.size()) {
                                linkedHashMap3.keySet().retainAll(linkedHashMap4.keySet());
                            }
                        }
                    } catch (Exception e2) {
                        e2.getMessage();
                        linkedHashMap3.clear();
                    }
                    this.d = linkedHashMap3;
                    break;
                }
                return linkedHashMap3;
        }
    }

    public C4408gL1 d(String str) {
        C4408gL1 c4408gL1A;
        synchronized (this.c) {
            Set set = AbstractC4676hL1.a;
            c4408gL1A = AbstractC4676hL1.a(str, AbstractC6552oM.q0(((LinkedHashMap) c()).values()));
        }
        return c4408gL1A;
    }

    public void e(String str, List list, boolean z) {
        Object next;
        String str2;
        C4408gL1 c4408gL1;
        if (AbstractC8011tn2.o(str)) {
            return;
        }
        String strD = AbstractC4676hL1.d(str);
        if (AbstractC8011tn2.o(strD)) {
            return;
        }
        synchronized (this.c) {
            try {
                Map mapC = c();
                LinkedHashMap linkedHashMap = (LinkedHashMap) mapC;
                Iterator it = linkedHashMap.values().iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    } else {
                        next = it.next();
                        Set set = AbstractC4676hL1.a;
                    }
                } while (!AbstractC4676hL1.c(strD, ((C4408gL1) next).c));
                C4408gL1 c4408gL2 = (C4408gL1) next;
                Set set2 = AbstractC4676hL1.a;
                C4408gL1 c4408gL1B = AbstractC4676hL1.b(c4408gL2, str, list, z, System.currentTimeMillis());
                if (c4408gL2 == null || (str2 = c4408gL2.a) == null) {
                    str2 = c4408gL1B.a;
                }
                mapC.put(str2, c4408gL1B);
                if (mapC.size() > 60 && (c4408gL1 = (C4408gL1) AbstractC6552oM.K(AbstractC6552oM.k0(linkedHashMap.values(), new C0002Aa(new C9086xo1(16), 22)))) != null) {
                    mapC.remove(c4408gL1.a);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        AbstractC5030if3.f(this.e, null, 0, new C5478kL1(this, null), 3);
    }

    public void f(String str) {
        if (AbstractC8011tn2.o(str)) {
            return;
        }
        synchronized (this.c) {
            Map mapC = c();
            DC2 dc2 = (DC2) ((LinkedHashMap) mapC).get(str);
            mapC.put(str, new DC2(dc2 != null ? dc2.b : 0, dc2 != null ? dc2.d : 0, (dc2 != null ? dc2.e : 0) + 1, dc2 != null ? dc2.c : System.currentTimeMillis(), str));
        }
        AbstractC5030if3.f(this.e, null, 0, new EC2(this, null), 3);
    }
}
