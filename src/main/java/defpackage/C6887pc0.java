package defpackage;

import android.content.Context;
import java.io.File;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: pc0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6887pc0 {
    public static final C8770wd3 e = new C8770wd3(27);
    public static volatile C6887pc0 f;
    public final File a;
    public final Object b = new Object();
    public List c;
    public boolean d;

    public C6887pc0(Context context) {
        this.a = new File(context.getFilesDir(), "maya_favorites.json");
    }

    public static long d(List list, long j) {
        HashSet hashSet = new HashSet();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            hashSet.add(Long.valueOf(((C5013ic0) it.next()).a));
        }
        while (hashSet.contains(Long.valueOf(j))) {
            j++;
        }
        return j;
    }

    public static boolean e(String str, String str2) {
        String strQ0 = AbstractC5868ln2.q0(10, Pattern.compile("\\D").matcher(str).replaceAll(""));
        return strQ0.length() > 0 && strQ0.equals(AbstractC5868ln2.q0(10, Pattern.compile("\\D").matcher(str2).replaceAll("")));
    }

    public final List a() {
        List listK0;
        synchronized (this.b) {
            listK0 = AbstractC6552oM.k0(c(), B52.b(Z80.a0, Z80.b0));
        }
        return listK0;
    }

    public final C5013ic0 b(InterfaceC0139Bi0 interfaceC0139Bi0, String str) {
        Object next;
        String string = AbstractC5868ln2.s0(str).toString();
        Object obj = null;
        if (string.length() == 0) {
            return null;
        }
        List listA = a();
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : listA) {
            C5013ic0 c5013ic0 = (C5013ic0) obj2;
            if (((Boolean) interfaceC0139Bi0.k(c5013ic0)).booleanValue() && (true ^ AbstractC8011tn2.o(c5013ic0.c))) {
                arrayList.add(obj2);
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        Iterator it = arrayList.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!AbstractC8011tn2.n(((C5013ic0) next).b, string));
        C5013ic0 c5013ic1 = (C5013ic0) next;
        if (c5013ic1 != null) {
            return c5013ic1;
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj3 : arrayList) {
            String str2 = ((C5013ic0) obj3).b;
            if (!R73.e(str2, string)) {
                if (R73.e(string, str2)) {
                    ArrayList arrayListL = R73.l(str2);
                    ArrayList arrayList3 = new ArrayList(AbstractC7088qM.r(arrayListL, 10));
                    Iterator it2 = arrayListL.iterator();
                    while (it2.hasNext()) {
                        arrayList3.add(((String) it2.next()).toLowerCase(Locale.ROOT));
                    }
                    ArrayList arrayListL2 = R73.l(string);
                    if (!arrayListL2.isEmpty()) {
                        Iterator it3 = arrayListL2.iterator();
                        while (true) {
                            if (it3.hasNext()) {
                                String str3 = (String) it3.next();
                                String lowerCase = str3.toLowerCase(Locale.ROOT);
                                if (!arrayList3.contains(lowerCase)) {
                                    int i = 0;
                                    while (true) {
                                        if (i >= lowerCase.length()) {
                                            break;
                                        }
                                        if (!Character.isDigit(lowerCase.charAt(i))) {
                                            if (!AbstractC8535vk2.b.contains(AbstractC8535vk2.a(str3))) {
                                                break;
                                            }
                                            break;
                                        }
                                        i++;
                                    }
                                }
                            }
                        }
                    }
                }
            }
            arrayList2.add(obj3);
        }
        if (!arrayList2.isEmpty()) {
            return (C5013ic0) (arrayList2.size() == 1 ? arrayList2.get(0) : null);
        }
        List listJ = Z93.j(string, arrayList, 0.8f, Z80.c0);
        C5911ly1 c5911ly1 = (C5911ly1) AbstractC6552oM.K(listJ);
        if (c5911ly1 != null) {
            C5911ly1 c5911ly2 = (C5911ly1) AbstractC6552oM.L(1, listJ);
            Object obj4 = c5911ly1.O;
            if (c5911ly2 == null || ((Number) c5911ly1.P).floatValue() - ((Number) c5911ly2.P).floatValue() >= 0.08f) {
                obj = obj4;
            }
        }
        return (C5013ic0) obj;
    }

    public final List c() {
        List list = this.c;
        if (list != null) {
            return list;
        }
        ArrayList arrayList = new ArrayList();
        try {
            C3440cj c3440cjB = X53.b(this.a, Z80.f0);
            this.d = X53.e(c3440cjB);
            String str = c3440cjB.a;
            if (str != null) {
                JSONArray jSONArray = new JSONArray(str);
                int length = jSONArray.length();
                for (int i = 0; i < length; i++) {
                    JSONObject jSONObject = jSONArray.getJSONObject(i);
                    arrayList.add(new C5013ic0(jSONObject.optLong("id", System.currentTimeMillis() + ((long) i)), jSONObject.optString("name"), jSONObject.optString("number"), jSONObject.optInt("priority", 5), jSONObject.optBoolean("isSos", true), jSONObject.optBoolean("sms", true), jSONObject.optBoolean("whatsapp", true), jSONObject.optBoolean("call", true)));
                }
            }
        } catch (Exception unused) {
        }
        ArrayList arrayList2 = new ArrayList(AbstractC7088qM.r(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(Long.valueOf(((C5013ic0) it.next()).a));
        }
        ArrayList arrayListG = WW.g(System.currentTimeMillis(), arrayList2);
        boolean zEquals = true ^ arrayListG.equals(arrayList2);
        if (zEquals) {
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                if (((C5013ic0) arrayList.get(i2)).a != ((Number) arrayListG.get(i2)).longValue()) {
                    C5013ic0 c5013ic0 = (C5013ic0) arrayList.get(i2);
                    arrayList.set(i2, new C5013ic0(((Number) arrayListG.get(i2)).longValue(), c5013ic0.b, c5013ic0.c, c5013ic0.d, c5013ic0.e, c5013ic0.f, c5013ic0.g, c5013ic0.h));
                }
            }
        }
        this.c = arrayList;
        if (zEquals) {
            f(arrayList);
        }
        return arrayList;
    }

    public final void f(List list) {
        this.c = list;
        try {
            JSONArray jSONArray = new JSONArray();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                C5013ic0 c5013ic0 = (C5013ic0) it.next();
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("id", c5013ic0.a);
                jSONObject.put("name", c5013ic0.b);
                jSONObject.put("number", c5013ic0.c);
                jSONObject.put("priority", c5013ic0.d);
                jSONObject.put("isSos", c5013ic0.e);
                jSONObject.put("sms", c5013ic0.f);
                jSONObject.put("whatsapp", c5013ic0.g);
                jSONObject.put("call", c5013ic0.h);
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

    public final List g() {
        List listK0;
        synchronized (this.b) {
            try {
                List listC = c();
                ArrayList arrayList = new ArrayList();
                for (Object obj : listC) {
                    C5013ic0 c5013ic0 = (C5013ic0) obj;
                    if (c5013ic0.e && (!AbstractC8011tn2.o(c5013ic0.c))) {
                        arrayList.add(obj);
                    }
                }
                listK0 = AbstractC6552oM.k0(arrayList, B52.b(Z80.h0, Z80.i0));
            } catch (Throwable th) {
                throw th;
            }
        }
        return listK0;
    }

    public final C5013ic0 h(String str, String str2, int i, boolean z, boolean z2, boolean z3, boolean z4) {
        C5013ic0 c5013ic0;
        synchronized (this.b) {
            try {
                List listC = c();
                String string = AbstractC5868ln2.s0(str).toString();
                String string2 = AbstractC5868ln2.s0(str2).toString();
                Iterator it = listC.iterator();
                int i2 = 0;
                while (true) {
                    if (!it.hasNext()) {
                        i2 = -1;
                        break;
                    }
                    C5013ic0 c5013ic1 = (C5013ic0) it.next();
                    if (AbstractC8011tn2.n(c5013ic1.b, string) || e(c5013ic1.c, string2)) {
                        break;
                        break;
                    }
                    i2++;
                }
                int i3 = i2;
                c5013ic0 = new C5013ic0(i3 >= 0 ? ((C5013ic0) listC.get(i3)).a : d(listC, System.currentTimeMillis()), string, string2, AbstractC9316yf3.i(i, 1, 99), z, z2, z3, z4);
                if (i3 >= 0) {
                    listC.set(i3, c5013ic0);
                } else {
                    listC.add(c5013ic0);
                }
                f(listC);
            } catch (Throwable th) {
                throw th;
            }
        }
        return c5013ic0;
    }
}
