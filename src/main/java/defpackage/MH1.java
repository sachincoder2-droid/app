package defpackage;

import android.content.Context;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class MH1 {
    public static volatile MH1 g;
    public static volatile MH1 i;
    public static volatile MH1 k;
    public final /* synthetic */ int a;
    public final File b;
    public final Object c;
    public List d;
    public boolean e;
    public static final C8128uE0 f = new C8128uE0();
    public static final C0715Gw0 h = new C0715Gw0(10);
    public static final C7324rE0 j = new C7324rE0();

    public MH1(Context context, int i2) {
        this.a = i2;
        switch (i2) {
            case 1:
                this.b = new File(context.getFilesDir(), "maya_reminders.json");
                this.c = new Object();
                break;
            case 2:
                this.b = new File(context.getFilesDir(), "maya_smarthome.json");
                this.c = new Object();
                break;
            default:
                this.b = new File(context.getFilesDir(), "maya_play_history.json");
                this.c = new Object();
                break;
        }
    }

    public static C5286jd2 c(JSONObject jSONObject) throws JSONException {
        String strOptString = jSONObject.optString("deviceId");
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("channels");
        C3348cO0 c3348cO0 = new C3348cO0();
        if (jSONArrayOptJSONArray != null) {
            int length = jSONArrayOptJSONArray.length();
            int i2 = 0;
            while (i2 < length) {
                JSONObject jSONObject2 = jSONArrayOptJSONArray.getJSONObject(i2);
                c3348cO0.add(new C5020id2(jSONObject2.optInt("ch"), strOptString, jSONObject2.optString("type", "relay"), jSONObject2.optString("label", ""), jSONObject2.optString("room", ""), jSONObject2.optString("lastState", "off"), jSONObject2.optBoolean("enabled", true)));
                i2++;
                jSONArrayOptJSONArray = jSONArrayOptJSONArray;
            }
        }
        return new C5286jd2(strOptString, jSONObject.optString("name", ""), jSONObject.optString("customName", ""), jSONObject.optString("room", ""), jSONObject.optString("lastKnownIp", ""), jSONObject.optString("firmware", ""), jSONObject.optString("model", "esp32"), jSONObject.optString("accessKey", ""), jSONObject.optBoolean("keyRefused", false), jSONObject.optInt("protocol", 0), jSONObject.optBoolean("passwordDefault", false), jSONObject.optString("bleAddress", ""), AbstractC6820pM.c(c3348cO0), jSONObject.has("genuine") ? Boolean.valueOf(jSONObject.optBoolean("genuine")) : null, jSONObject.optLong("genuineCheckedAt", 0L));
    }

    public static JSONObject d(C5286jd2 c5286jd2) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("deviceId", c5286jd2.a);
        jSONObject.put("name", c5286jd2.b);
        jSONObject.put("customName", c5286jd2.c);
        jSONObject.put("room", c5286jd2.d);
        jSONObject.put("lastKnownIp", c5286jd2.e);
        jSONObject.put("firmware", c5286jd2.f);
        jSONObject.put("model", c5286jd2.g);
        jSONObject.put("accessKey", c5286jd2.h);
        jSONObject.put("keyRefused", c5286jd2.i);
        jSONObject.put("protocol", c5286jd2.j);
        jSONObject.put("passwordDefault", c5286jd2.k);
        jSONObject.put("bleAddress", c5286jd2.l);
        Boolean bool = c5286jd2.n;
        if (bool != null) {
            jSONObject.put("genuine", bool.booleanValue());
        }
        jSONObject.put("genuineCheckedAt", c5286jd2.o);
        JSONArray jSONArray = new JSONArray();
        for (C5020id2 c5020id2 : c5286jd2.m) {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("ch", c5020id2.b);
            jSONObject2.put("type", c5020id2.c);
            jSONObject2.put("label", c5020id2.d);
            jSONObject2.put("room", c5020id2.e);
            jSONObject2.put("lastState", c5020id2.f);
            jSONObject2.put("enabled", c5020id2.g);
            jSONArray.put(jSONObject2);
        }
        jSONObject.put("channels", jSONArray);
        return jSONObject;
    }

    public void a(String str, String str2, String str3) {
        String string = AbstractC5868ln2.s0(str).toString();
        if (AbstractC8011tn2.o(string)) {
            return;
        }
        synchronized (this.c) {
            List listF = f();
            WI1 wi1 = (WI1) AbstractC6552oM.S(listF);
            if (wi1 != null && AbstractC8011tn2.n(wi1.a, string) && AbstractC8011tn2.n(wi1.b, AbstractC5868ln2.s0(str2).toString())) {
                return;
            }
            String string2 = AbstractC5868ln2.s0(str2).toString();
            String string3 = AbstractC5868ln2.s0(str3).toString();
            if (string3.length() == 0) {
                string3 = "unknown";
            }
            listF.add(new WI1(string, System.currentTimeMillis(), string2, string3));
            while (listF.size() > 500) {
                listF.remove(0);
            }
            j(listF);
        }
    }

    public List b() {
        List listQ0;
        synchronized (this.c) {
            listQ0 = AbstractC6552oM.q0(f());
        }
        return listQ0;
    }

    public C5286jd2 e(String str) {
        Object next;
        C5286jd2 c5286jd2;
        synchronized (this.c) {
            try {
                Iterator it = f().iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!AbstractC8011tn2.n(((C5286jd2) next).a, str));
                c5286jd2 = (C5286jd2) next;
            } catch (Throwable th) {
                throw th;
            }
        }
        return c5286jd2;
    }

    public final List f() {
        switch (this.a) {
            case 0:
                List list = this.d;
                List list2 = list;
                if (list == null) {
                    ArrayList arrayList = new ArrayList();
                    try {
                        C3440cj c3440cjB = X53.b(this.b, C3836eC1.n0);
                        this.e = X53.e(c3440cjB);
                        String str = c3440cjB.a;
                        if (str != null) {
                            JSONArray jSONArray = new JSONArray(str);
                            int length = jSONArray.length();
                            for (int i2 = 0; i2 < length; i2++) {
                                JSONObject jSONObject = jSONArray.getJSONObject(i2);
                                arrayList.add(new WI1(jSONObject.optString("title"), jSONObject.optLong("playedAt"), jSONObject.optString("artist"), jSONObject.optString("source", "unknown")));
                            }
                        }
                    } catch (Exception unused) {
                    }
                    this.d = arrayList;
                    list2 = arrayList;
                }
                return list2;
            case 1:
                List list3 = this.d;
                List list4 = list3;
                if (list3 == null) {
                    ArrayList arrayList2 = new ArrayList();
                    try {
                        C3440cj c3440cjB2 = X53.b(this.b, FI1.j0);
                        this.e = X53.e(c3440cjB2);
                        String str2 = c3440cjB2.a;
                        if (str2 != null) {
                            JSONArray jSONArray2 = new JSONArray(str2);
                            int length2 = jSONArray2.length();
                            int i3 = 0;
                            while (i3 < length2) {
                                JSONObject jSONObject2 = jSONArray2.getJSONObject(i3);
                                int i4 = length2;
                                arrayList2.add(new C8453vS1(jSONObject2.optLong("id"), jSONObject2.optString("text"), jSONObject2.optLong("dueAt"), jSONObject2.optBoolean("done"), jSONObject2.optLong("repeatMinutes", 0L)));
                                i3++;
                                length2 = i4;
                            }
                        }
                    } catch (Exception unused2) {
                    }
                    ArrayList arrayList3 = new ArrayList(AbstractC7088qM.r(arrayList2, 10));
                    Iterator it = arrayList2.iterator();
                    while (it.hasNext()) {
                        arrayList3.add(Long.valueOf(((C8453vS1) it.next()).a));
                    }
                    ArrayList arrayListG = WW.g(System.currentTimeMillis(), arrayList3);
                    boolean z = !arrayListG.equals(arrayList3);
                    if (z) {
                        int size = arrayList2.size();
                        for (int i5 = 0; i5 < size; i5++) {
                            if (((C8453vS1) arrayList2.get(i5)).a != ((Number) arrayListG.get(i5)).longValue()) {
                                arrayList2.set(i5, C8453vS1.a((C8453vS1) arrayList2.get(i5), ((Number) arrayListG.get(i5)).longValue(), 0L, false, 30));
                            }
                        }
                    }
                    this.d = arrayList2;
                    list4 = arrayList2;
                    if (z) {
                        j(arrayList2);
                        list4 = arrayList2;
                    }
                }
                return list4;
            default:
                List list5 = this.d;
                List list6 = list5;
                if (list5 == null) {
                    ArrayList arrayList4 = new ArrayList();
                    try {
                        C3440cj c3440cjB3 = X53.b(this.b, C5395k22.n0);
                        this.e = X53.e(c3440cjB3);
                        String str3 = c3440cjB3.a;
                        if (str3 != null) {
                            JSONArray jSONArray3 = new JSONArray(str3);
                            int length3 = jSONArray3.length();
                            for (int i6 = 0; i6 < length3; i6++) {
                                arrayList4.add(c(jSONArray3.getJSONObject(i6)));
                            }
                        }
                    } catch (Exception unused3) {
                    }
                    this.d = arrayList4;
                    list6 = arrayList4;
                }
                return list6;
        }
    }

    public void g(InterfaceC0139Bi0 interfaceC0139Bi0, String str) {
        synchronized (this.c) {
            List listF = f();
            Iterator it = listF.iterator();
            int i2 = 0;
            while (true) {
                if (!it.hasNext()) {
                    i2 = -1;
                    break;
                } else if (AbstractC8011tn2.n(((C5286jd2) it.next()).a, str)) {
                    break;
                } else {
                    i2++;
                }
            }
            if (i2 < 0) {
                return;
            }
            C5286jd2 c5286jd2 = (C5286jd2) interfaceC0139Bi0.k(listF.get(i2));
            if (AbstractC2894ag3.b(c5286jd2, listF.get(i2))) {
                return;
            }
            listF.set(i2, c5286jd2);
            j(listF);
        }
    }

    public List h() {
        List listK0;
        synchronized (this.c) {
            try {
                List listF = f();
                ArrayList arrayList = new ArrayList();
                for (Object obj : listF) {
                    if (!((C8453vS1) obj).d) {
                        arrayList.add(obj);
                    }
                }
                listK0 = AbstractC6552oM.k0(arrayList, new C9086xo1(20));
            } catch (Throwable th) {
                throw th;
            }
        }
        return listK0;
    }

    public void i(long j2, long j3) {
        synchronized (this.c) {
            List listF = f();
            Iterator it = listF.iterator();
            int i2 = 0;
            while (true) {
                if (!it.hasNext()) {
                    i2 = -1;
                    break;
                }
                C8453vS1 c8453vS1 = (C8453vS1) it.next();
                if (c8453vS1.a == j2 && !c8453vS1.d) {
                    break;
                } else {
                    i2++;
                }
            }
            if (i2 < 0) {
                return;
            }
            if (((C8453vS1) listF.get(i2)).c == j3) {
                return;
            }
            listF.set(i2, C8453vS1.a((C8453vS1) listF.get(i2), 0L, j3, false, 27));
            j(listF);
        }
    }

    public final void j(List list) {
        switch (this.a) {
            case 0:
                this.d = list;
                try {
                    JSONArray jSONArray = new JSONArray();
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        WI1 wi1 = (WI1) it.next();
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("title", wi1.a);
                        jSONObject.put("artist", wi1.b);
                        jSONObject.put("source", wi1.c);
                        jSONObject.put("playedAt", wi1.d);
                        jSONArray.put(jSONObject);
                    }
                    boolean z = this.e;
                    boolean zIsEmpty = list.isEmpty();
                    if (!z || !zIsEmpty) {
                        Bb3.o(this.b, jSONArray.toString());
                    }
                } catch (Exception unused) {
                    return;
                }
                break;
            case 1:
                this.d = list;
                try {
                    JSONArray jSONArray2 = new JSONArray();
                    Iterator it2 = list.iterator();
                    while (it2.hasNext()) {
                        C8453vS1 c8453vS1 = (C8453vS1) it2.next();
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("id", c8453vS1.a);
                        jSONObject2.put("text", c8453vS1.b);
                        jSONObject2.put("dueAt", c8453vS1.c);
                        jSONObject2.put("done", c8453vS1.d);
                        jSONObject2.put("repeatMinutes", c8453vS1.e);
                        jSONArray2.put(jSONObject2);
                    }
                    boolean z2 = this.e;
                    boolean zIsEmpty2 = list.isEmpty();
                    if (!z2 || !zIsEmpty2) {
                        Bb3.o(this.b, jSONArray2.toString());
                    }
                } catch (Exception unused2) {
                    return;
                }
                break;
            default:
                this.d = list;
                try {
                    JSONArray jSONArray3 = new JSONArray();
                    Iterator it3 = list.iterator();
                    while (it3.hasNext()) {
                        jSONArray3.put(d((C5286jd2) it3.next()));
                    }
                    boolean z3 = this.e;
                    boolean zIsEmpty3 = list.isEmpty();
                    if ((!z3 || !zIsEmpty3) && Bb3.o(this.b, jSONArray3.toString()) && (!list.isEmpty())) {
                        this.e = false;
                    }
                } catch (Exception unused3) {
                    return;
                }
                break;
        }
    }

    public void k(C5286jd2 c5286jd2) {
        synchronized (this.c) {
            List listF = f();
            AbstractC8159uM.w(listF, new C8006tm1(c5286jd2, 29), true);
            listF.add(c5286jd2);
            j(listF);
        }
    }
}
