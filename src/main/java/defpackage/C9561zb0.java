package defpackage;

import android.content.Context;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: zb0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9561zb0 {
    public static volatile File i;
    public static volatile boolean k;
    public static volatile boolean l;
    public static final C9561zb0 a = new C9561zb0();
    public static final List b = AbstractC6820pM.i("boss", "family", "friend", "partner", "colleague", "other", "child");
    public static final List c = AbstractC6820pM.i("partner", "wife", "husband", "biwi", "patni", "pati", "girlfriend", "boyfriend", "gf", "bf", "fiance", "jaan");
    public static final List d = AbstractC6820pM.i("colleague", "office", "coworker", "co-worker", "team", "sahkarmi", "staff");
    public static final List e = AbstractC6820pM.i("friend", "dost", "yaar", "buddy");
    public static final List f = AbstractC6820pM.i("family", "mummy", "papa", "maa", "mom", "dad", "bhai", "behen", "sister", "brother", "relative", "rishtedar", "chacha", "mama", "nana", "nani", "dada", "dadi");
    public static final List g = AbstractC6820pM.i("child", "kid", "kids", "son", "daughter", "beta", "beti", "bachcha", "bachchi", "baccha", "bacchi", "munna", "munni", "bitiya");
    public static final Object h = new Object();
    public static volatile List j = Q50.O;

    public static C1404Nm2 a(String str) {
        Object next;
        Iterator it = j.iterator();
        while (it.hasNext()) {
            next = it.next();
            if (AbstractC2894ag3.b(((C1404Nm2) next).a, str)) {
                return (C1404Nm2) next;
            }
        }
        next = null;
        return (C1404Nm2) next;
    }

    public static C1404Nm2 b(String str) {
        Object next;
        List list = j;
        String string = AbstractC5868ln2.s0(str).toString();
        Object obj = null;
        if (string.length() != 0) {
            Iterator it = list.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!AbstractC8011tn2.n(((C1404Nm2) next).b, string));
            if (next == null) {
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : list) {
                    Map map = AbstractC8538vl1.a;
                    if (AbstractC8538vl1.k(AbstractC8538vl1.q(string), AbstractC8538vl1.q(((C1404Nm2) obj2).b), false)) {
                        arrayList.add(obj2);
                    }
                }
                if (arrayList.size() != 1) {
                    for (Object obj3 : list) {
                        String str2 = ((C1404Nm2) obj3).b;
                        if ((!AbstractC8011tn2.o(str2)) && (AbstractC5868ln2.x(str2, string, true) || AbstractC5868ln2.x(string, str2, true))) {
                            obj = obj3;
                            break;
                        }
                    }
                } else {
                    obj = arrayList.get(0);
                }
            } else {
                obj = next;
            }
        }
        return (C1404Nm2) obj;
    }

    public static ArrayList c() {
        List list = j;
        ArrayList<C1404Nm2> arrayList = new ArrayList();
        for (Object obj : list) {
            C1404Nm2 c1404Nm2 = (C1404Nm2) obj;
            if (AbstractC2894ag3.b(c1404Nm2.d, "yunet640-sfacew8-v1") && (!c1404Nm2.f.isEmpty())) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(AbstractC7088qM.r(arrayList, 10));
        for (C1404Nm2 c1404Nm3 : arrayList) {
            arrayList2.add(new C3134bb0(c1404Nm3.a, c1404Nm3.b, c1404Nm3.c, c1404Nm3.f));
        }
        return arrayList2;
    }

    public static boolean d() {
        List<C1404Nm2> list = j;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        for (C1404Nm2 c1404Nm2 : list) {
            if (AbstractC2894ag3.b(c1404Nm2.c, "boss") && AbstractC2894ag3.b(c1404Nm2.d, "yunet640-sfacew8-v1")) {
                return true;
            }
        }
        return false;
    }

    public static void e(Context context) {
        List list;
        if (k) {
            return;
        }
        synchronized (h) {
            try {
                if (k) {
                    return;
                }
                File file = new File(context.getApplicationContext().getFilesDir(), "faces/people.json");
                i = file;
                C3440cj c3440cjK = Bb3.k(file, Z80.X);
                l = c3440cjK.b == 4;
                String str = c3440cjK.a;
                C0007Ab0 c0007Ab0I = str != null ? C7191qj1.i(str) : null;
                if (c0007Ab0I == null || (list = c0007Ab0I.a) == null) {
                    list = Q50.O;
                }
                j = list;
                k = true;
                if (c0007Ab0I != null && c0007Ab0I.b) {
                    g(j);
                }
                File file2 = AbstractC3806e6.a;
                AbstractC3806e6.c("FACE store loaded people=" + j.size() + " source=" + AbstractC3708dj.s(c3440cjK.b));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static boolean f() {
        List list = j;
        if ((list instanceof Collection) && list.isEmpty()) {
            return true;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (AbstractC2894ag3.b(((C1404Nm2) it.next()).d, "yunet640-sfacew8-v1")) {
                return false;
            }
        }
        return true;
    }

    public static void g(List list) throws JSONException {
        File file = i;
        if (file == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("version", 1);
        JSONArray jSONArray = new JSONArray();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C1404Nm2 c1404Nm2 = (C1404Nm2) it.next();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("id", c1404Nm2.a);
            jSONObject2.put("name", c1404Nm2.b);
            jSONObject2.put("role", c1404Nm2.c);
            jSONObject2.put("model", c1404Nm2.d);
            jSONObject2.put("created_at", c1404Nm2.e);
            String str = c1404Nm2.g;
            if (!AbstractC8011tn2.o(str)) {
                jSONObject2.put("contact_name", str);
            }
            String str2 = c1404Nm2.h;
            if (!AbstractC8011tn2.o(str2)) {
                jSONObject2.put("phone", str2);
            }
            JSONArray jSONArray2 = new JSONArray();
            for (float[] fArr : c1404Nm2.f) {
                JSONArray jSONArray3 = new JSONArray();
                for (float f2 : fArr) {
                    jSONArray3.put(f2);
                }
                jSONArray2.put(jSONArray3);
            }
            jSONObject2.put("prints", jSONArray2);
            jSONArray.put(jSONObject2);
        }
        jSONObject.put("people", jSONArray);
        Bb3.o(file, jSONObject.toString());
    }

    public static boolean h(String str) {
        synchronized (h) {
            try {
                List list = j;
                ArrayList arrayList = new ArrayList();
                for (Object obj : list) {
                    if (!AbstractC2894ag3.b(((C1404Nm2) obj).a, str)) {
                        arrayList.add(obj);
                    }
                }
                if (arrayList.size() == j.size()) {
                    return false;
                }
                g(arrayList);
                j = arrayList;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static C1404Nm2 i(String str, String str2, List list) {
        Object next;
        C1404Nm2 c1404Nm2;
        String string;
        synchronized (h) {
            try {
                String strP0 = AbstractC5868ln2.p0(40, AbstractC5868ln2.s0(str).toString());
                List list2 = j;
                ArrayList arrayList = new ArrayList();
                for (Object obj : list2) {
                    C1404Nm2 c1404Nm3 = (C1404Nm2) obj;
                    if (AbstractC8011tn2.n(c1404Nm3.b, strP0) || (str2.equals("boss") && AbstractC2894ag3.b(c1404Nm3.c, "boss"))) {
                        arrayList.add(obj);
                    }
                }
                List listB0 = AbstractC6552oM.b0(j, AbstractC6552oM.t0(arrayList));
                Iterator it = arrayList.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!AbstractC8011tn2.n(((C1404Nm2) next).b, strP0));
                C1404Nm2 c1404Nm4 = (C1404Nm2) next;
                if (c1404Nm4 == null) {
                    c1404Nm4 = (C1404Nm2) AbstractC6552oM.K(arrayList);
                }
                if (c1404Nm4 == null || (string = c1404Nm4.a) == null) {
                    string = UUID.randomUUID().toString();
                }
                String str3 = string;
                long jCurrentTimeMillis = System.currentTimeMillis();
                List listL0 = AbstractC6552oM.l0(list, 8);
                String str4 = c1404Nm4 != null ? c1404Nm4.g : null;
                if (str4 == null) {
                    str4 = "";
                }
                String str5 = str4;
                String str6 = c1404Nm4 != null ? c1404Nm4.h : null;
                c1404Nm2 = new C1404Nm2(str3, strP0, str2, "yunet640-sfacew8-v1", jCurrentTimeMillis, listL0, str5, str6 == null ? "" : str6);
                ArrayList arrayListD0 = AbstractC6552oM.d0(c1404Nm2, listB0);
                g(arrayListD0);
                j = arrayListD0;
            } catch (Throwable th) {
                throw th;
            }
        }
        return c1404Nm2;
    }
}
