package defpackage;

import android.content.Context;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: xx0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC9121xx0 {
    public static final ConcurrentHashMap.KeySetView a = ConcurrentHashMap.newKeySet();
    public static final Object b = new Object();
    public static volatile C8853wx0 c;
    public static volatile boolean d;

    /* JADX WARN: Code duplicated, block: B:22:0x009a  */
    public static C8853wx0 a(String str) {
        String str2;
        Object next;
        JSONObject jSONObject = new JSONObject(str);
        if (!jSONObject.has("rows")) {
            throw new IllegalArgumentException("not an image history".toString());
        }
        ArrayList arrayList = new ArrayList();
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("rows");
        String str3 = "req";
        String str4 = "at";
        if (jSONArrayOptJSONArray != null) {
            int length = jSONArrayOptJSONArray.length();
            for (int i = 0; i < length; i++) {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                if (jSONObjectOptJSONObject != null) {
                    String strOptString = jSONObjectOptJSONObject.optString("loc");
                    if (strOptString.length() != 0) {
                        arrayList.add(new C8585vx0(jSONObjectOptJSONObject.optString("id"), strOptString, jSONObjectOptJSONObject.optString("prompt"), jSONObjectOptJSONObject.optString("size"), jSONObjectOptJSONObject.optInt("w"), jSONObjectOptJSONObject.optInt("h"), jSONObjectOptJSONObject.optString("src", "other"), jSONObjectOptJSONObject.optLong("at"), jSONObjectOptJSONObject.optLong("exp"), jSONObjectOptJSONObject.optString("rid"), jSONObjectOptJSONObject.optString("req")));
                    }
                }
            }
        }
        ArrayList arrayList2 = new ArrayList();
        JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("pending");
        if (jSONArrayOptJSONArray2 != null) {
            int length2 = jSONArrayOptJSONArray2.length();
            int i2 = 0;
            while (i2 < length2) {
                JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray2.optJSONObject(i2);
                if (jSONObjectOptJSONObject2 == null) {
                    str2 = str4;
                } else {
                    String strOptString2 = jSONObjectOptJSONObject2.optString(str3);
                    if (AbstractC6310nS1.c.e(strOptString2)) {
                        String strOptString3 = jSONObjectOptJSONObject2.optString("prompt");
                        String strOptString4 = jSONObjectOptJSONObject2.optString("aspect");
                        String strOptString5 = jSONObjectOptJSONObject2.optString("size");
                        int iOptInt = jSONObjectOptJSONObject2.optInt("w");
                        int iOptInt2 = jSONObjectOptJSONObject2.optInt("h");
                        long jOptLong = jSONObjectOptJSONObject2.optLong(str4);
                        C7781sx0 c7781sx0 = EnumC8049tx0.P;
                        String strOptString6 = jSONObjectOptJSONObject2.optString("state");
                        c7781sx0.getClass();
                        Iterator it = EnumC8049tx0.T.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                str2 = str4;
                                next = null;
                                break;
                            }
                            next = it.next();
                            str2 = str4;
                            if (AbstractC2894ag3.b(((EnumC8049tx0) next).O, strOptString6)) {
                                break;
                            }
                            str4 = str2;
                        }
                        EnumC8049tx0 enumC8049tx0 = (EnumC8049tx0) next;
                        arrayList2.add(new C7513rx0(strOptString2, strOptString3, strOptString4, strOptString5, iOptInt, iOptInt2, jOptLong, enumC8049tx0 == null ? EnumC8049tx0.SENT : enumC8049tx0));
                    } else {
                        str2 = str4;
                    }
                }
                i2++;
                str3 = str3;
                str4 = str2;
            }
        }
        ArrayList arrayList3 = new ArrayList();
        JSONArray jSONArrayOptJSONArray3 = jSONObject.optJSONArray("saved");
        if (jSONArrayOptJSONArray3 != null) {
            int length3 = jSONArrayOptJSONArray3.length();
            for (int i3 = 0; i3 < length3; i3++) {
                String strOptString7 = jSONArrayOptJSONArray3.optString(i3);
                if (strOptString7.length() <= 0) {
                    strOptString7 = null;
                }
                if (strOptString7 != null) {
                    arrayList3.add(strOptString7);
                }
            }
        }
        return new C8853wx0(arrayList, arrayList2, arrayList3);
    }

    public static void b(Context context, String str) {
        e(context, new R8(str, 22));
    }

    public static String c(C8853wx0 c8853wx0) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("v", 1);
        JSONArray jSONArray = new JSONArray();
        for (C8585vx0 c8585vx0 : c8853wx0.a) {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("id", c8585vx0.a);
            jSONObject2.put("loc", c8585vx0.b);
            jSONObject2.put("prompt", c8585vx0.c);
            jSONObject2.put("size", c8585vx0.d);
            jSONObject2.put("w", c8585vx0.e);
            jSONObject2.put("h", c8585vx0.f);
            jSONObject2.put("src", c8585vx0.g);
            jSONObject2.put("at", c8585vx0.h);
            jSONObject2.put("exp", c8585vx0.i);
            String str = c8585vx0.j;
            if (str.length() > 0) {
                jSONObject2.put("rid", str);
            }
            String str2 = c8585vx0.k;
            if (str2.length() > 0) {
                jSONObject2.put("req", str2);
            }
            jSONArray.put(jSONObject2);
        }
        jSONObject.put("rows", jSONArray);
        JSONArray jSONArray2 = new JSONArray();
        for (C7513rx0 c7513rx0 : c8853wx0.b) {
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("req", c7513rx0.a);
            jSONObject3.put("prompt", c7513rx0.b);
            jSONObject3.put("aspect", c7513rx0.c);
            jSONObject3.put("size", c7513rx0.d);
            jSONObject3.put("w", c7513rx0.e);
            jSONObject3.put("h", c7513rx0.f);
            jSONObject3.put("at", c7513rx0.g);
            jSONObject3.put("state", c7513rx0.h.O);
            jSONArray2.put(jSONObject3);
        }
        jSONObject.put("pending", jSONArray2);
        JSONArray jSONArray3 = new JSONArray();
        Iterator it = c8853wx0.c.iterator();
        while (it.hasNext()) {
            jSONArray3.put((String) it.next());
        }
        jSONObject.put("saved", jSONArray3);
        return jSONObject.toString();
    }

    /* JADX WARN: Code duplicated, block: B:16:0x003a  */
    public static C8853wx0 d(Context context) {
        Object nu1;
        C8853wx0 c8853wx0;
        C8853wx0 c8853wx1 = c;
        if (c8853wx1 != null) {
            return c8853wx1;
        }
        C3440cj c3440cjB = X53.b(new File(context.getApplicationContext().getFilesDir(), "image_history.json"), C0283Cs0.Z);
        d = X53.e(c3440cjB);
        String str = c3440cjB.a;
        if (str != null) {
            try {
                nu1 = a(str);
            } catch (Throwable th) {
                nu1 = new NU1(th);
            }
            if (nu1 instanceof NU1) {
                nu1 = null;
            }
            c8853wx0 = (C8853wx0) nu1;
            if (c8853wx0 == null) {
                c8853wx0 = new C8853wx0();
            }
        } else {
            c8853wx0 = new C8853wx0();
        }
        c = c8853wx0;
        return c8853wx0;
    }

    public static void e(Context context, InterfaceC0139Bi0 interfaceC0139Bi0) {
        synchronized (b) {
            try {
                C8853wx0 c8853wx0G = g((C8853wx0) interfaceC0139Bi0.k(d(context)), System.currentTimeMillis());
                boolean z = d;
                boolean z2 = c8853wx0G.a.isEmpty() && c8853wx0G.b.isEmpty() && c8853wx0G.c.isEmpty();
                if ((!z || !z2) && Bb3.o(new File(context.getApplicationContext().getFilesDir(), "image_history.json"), c(c8853wx0G))) {
                    d = false;
                }
                c = c8853wx0G;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static String f() {
        return AbstractC8011tn2.r(UUID.randomUUID().toString(), "-", "", false);
    }

    public static C8853wx0 g(C8853wx0 c8853wx0, long j) {
        HashSet hashSet = new HashSet();
        ArrayList arrayList = new ArrayList();
        for (Object obj : c8853wx0.a) {
            C8585vx0 c8585vx0 = (C8585vx0) obj;
            if (c8585vx0.i > j) {
                String str = c8585vx0.a;
                if (str.length() > 0 && hashSet.add(str)) {
                    arrayList.add(obj);
                }
            }
        }
        List listL0 = AbstractC6552oM.l0(arrayList, 500);
        HashSet hashSet2 = new HashSet();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : c8853wx0.b) {
            C7513rx0 c7513rx0 = (C7513rx0) obj2;
            if (j - c7513rx0.g < 604800000 && hashSet2.add(c7513rx0.a)) {
                arrayList2.add(obj2);
            }
        }
        return new C8853wx0(listL0, arrayList2, AbstractC6552oM.l0(AbstractC6552oM.C(c8853wx0.c), 2000));
    }

    public static C8317ux0 h(List list, List list2, Collection collection, ConcurrentHashMap.KeySetView keySetView, long j) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C7513rx0 c7513rx0 = (C7513rx0) it.next();
            if (!keySetView.contains(c7513rx0.a)) {
                long j2 = j - c7513rx0.g;
                C6042mS1 c6042mS1 = null;
                Object obj = null;
                String str = c7513rx0.a;
                if (list2 != null) {
                    for (Object obj2 : list2) {
                        if (AbstractC2894ag3.b(((C6042mS1) obj2).b, str)) {
                            obj = obj2;
                            break;
                        }
                    }
                    c6042mS1 = (C6042mS1) obj;
                }
                if (c6042mS1 == null) {
                    EnumC8049tx0 enumC8049tx0 = EnumC8049tx0.SENT;
                    EnumC8049tx0 enumC8049tx1 = c7513rx0.h;
                    if (enumC8049tx1 == enumC8049tx0 && j2 < 21600000) {
                        arrayList2.add(c7513rx0);
                    } else if (list2 != null && (enumC8049tx1 != EnumC8049tx0.FELL_BACK || j2 >= 3600000)) {
                        arrayList3.add(str);
                    }
                } else if (collection.contains(c6042mS1.a)) {
                    arrayList3.add(str);
                } else {
                    arrayList.add(new C5911ly1(c7513rx0, c6042mS1));
                }
            }
        }
        return new C8317ux0(arrayList, arrayList2, arrayList3);
    }

    public static C8853wx0 i(Context context) {
        C8853wx0 c8853wx0G;
        synchronized (b) {
            c8853wx0G = g(d(context), System.currentTimeMillis());
        }
        return c8853wx0G;
    }
}
