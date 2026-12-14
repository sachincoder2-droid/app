package defpackage;

import android.content.Context;
import android.os.Handler;
import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.StringWriter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: eU0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3907eU0 {
    public static final C7057qE0 h = new C7057qE0(2);
    public static volatile C3907eU0 i;
    public boolean a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public Object g;

    public C3907eU0(Context context) {
        this.b = context.getApplicationContext();
        this.c = new File(context.getFilesDir(), "maya_macros.json");
        this.d = new File(context.getFilesDir(), "maya_macro_draft.json");
        this.e = new File(context.getFilesDir(), "maya_macros_seed.json");
        this.f = new Object();
    }

    public static long h(List list, long j) {
        HashSet hashSet = new HashSet();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            hashSet.add(Long.valueOf(((C2837aU0) it.next()).a));
        }
        while (hashSet.contains(Long.valueOf(j))) {
            j++;
        }
        return j;
    }

    public static int l(Set set, C2837aU0 c2837aU0) {
        LQ1 lq1 = AbstractC3372cU0.a;
        StringBuilder sbI = AbstractC6079mb1.i(c2837aU0.b, " ");
        sbI.append(c2837aU0.c);
        Set setA = AbstractC3372cU0.a(sbI.toString());
        Set<String> set2 = set;
        if ((set2 instanceof Collection) && set2.isEmpty()) {
            return 0;
        }
        int i2 = 0;
        for (String str : set2) {
            Set<String> set3 = setA;
            if (!(set3 instanceof Collection) || !set3.isEmpty()) {
                for (String str2 : set3) {
                    if (AbstractC5868ln2.x(str2, str, false) || AbstractC5868ln2.x(str, str2, false)) {
                        i2++;
                        if (i2 >= 0) {
                            break;
                        }
                        AbstractC6820pM.p();
                        throw null;
                    }
                }
            }
        }
        return i2;
    }

    public List a() {
        List listQ0;
        synchronized (this.f) {
            listQ0 = AbstractC6552oM.q0(f());
        }
        return listQ0;
    }

    public C1563Pa1 b() {
        Object c2668Zq2;
        if (this.a) {
            c2668Zq2 = new C2940ar2((KA) this.f, (KA) this.g, (C4561gv1) this.e, (Executor) this.b, (ScheduledExecutorService) this.c, (Handler) this.d);
        } else {
            c2668Zq2 = new C2668Zq2((C4561gv1) this.e, (Executor) this.b, (ScheduledExecutorService) this.c, (Handler) this.d);
        }
        return new C1563Pa1(c2668Zq2, 11);
    }

    public void c() {
        synchronized (this.f) {
            try {
                if (((File) this.d).exists()) {
                    ((File) this.d).delete();
                }
            } catch (Exception unused) {
            }
        }
    }

    public void d(long j) {
        synchronized (this.f) {
            List<C2837aU0> listF = f();
            if (!listF.isEmpty()) {
                for (C2837aU0 c2837aU0 : listF) {
                    if (c2837aU0.a == j && c2837aU0.i) {
                        return;
                    }
                }
            }
            listF.size();
            AbstractC8159uM.w(listF, new C1873Sa(7, j), true);
            j(listF);
            listF.size();
        }
    }

    public C2837aU0 e(String str) {
        Object next;
        synchronized (this.f) {
            try {
                List<C2837aU0> listF = f();
                String string = AbstractC5868ln2.s0(str).toString();
                Iterator it = listF.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!AbstractC8011tn2.n(((C2837aU0) next).b, string));
                C2837aU0 c2837aU0 = (C2837aU0) next;
                if (c2837aU0 != null) {
                    return c2837aU0;
                }
                Set setA = AbstractC3372cU0.a(string);
                if (setA.isEmpty()) {
                    return null;
                }
                ArrayList arrayList = new ArrayList(AbstractC7088qM.r(listF, 10));
                for (C2837aU0 c2837aU1 : listF) {
                    arrayList.add(new C5911ly1(c2837aU1, Integer.valueOf(l(setA, c2837aU1))));
                }
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : arrayList) {
                    if (((Number) ((C5911ly1) obj).P).intValue() > 0) {
                        arrayList2.add(obj);
                    }
                }
                C5911ly1 c5911ly1 = (C5911ly1) AbstractC6552oM.X(arrayList2, new C0002Aa(new C6793pF0(10), 14));
                return c5911ly1 != null ? (C2837aU0) c5911ly1.O : null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:164:0x03d7  */
    public List f() throws IOException {
        Q50 q50;
        int iOptInt;
        boolean z;
        boolean z2;
        JSONArray jSONArray;
        String str;
        Object next;
        int i2;
        boolean z3;
        List list;
        ArrayList arrayList;
        JSONArray jSONArray2;
        List list2;
        Q50 q51 = Q50.O;
        String str2 = "name";
        String str3 = "tool";
        String str4 = "steps";
        List list3 = (List) this.g;
        if (list3 != null) {
            return list3;
        }
        ArrayList arrayList2 = new ArrayList();
        try {
            C3440cj c3440cjB = X53.b((File) this.c, C3640dU0.Q);
            this.a = X53.e(c3440cjB);
            String str5 = c3440cjB.a;
            if (str5 != null) {
                JSONArray jSONArray3 = new JSONArray(str5);
                int length = jSONArray3.length();
                int i3 = 0;
                while (i3 < length) {
                    JSONObject jSONObject = jSONArray3.getJSONObject(i3);
                    JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("steps");
                    if (jSONArrayOptJSONArray == null) {
                        jSONArrayOptJSONArray = new JSONArray();
                    }
                    ArrayList arrayList3 = new ArrayList();
                    int length2 = jSONArrayOptJSONArray.length();
                    q50 = q51;
                    int i4 = 0;
                    while (i4 < length2) {
                        int i5 = length2;
                        try {
                            JSONObject jSONObject2 = jSONArrayOptJSONArray.getJSONObject(i4);
                            int i6 = length;
                            JSONArray jSONArray4 = jSONArray3;
                            String strOptString = jSONObject2.optString("tool");
                            JSONObject jSONObjectOptJSONObject = jSONObject2.optJSONObject("args");
                            if (jSONObjectOptJSONObject == null) {
                                jSONObjectOptJSONObject = new JSONObject();
                            }
                            arrayList3.add(new C4175fU0(strOptString, jSONObjectOptJSONObject));
                            i4++;
                            length2 = i5;
                            length = i6;
                            jSONArray3 = jSONArray4;
                        } catch (Exception unused) {
                        }
                    }
                    int i7 = length;
                    JSONArray jSONArray5 = jSONArray3;
                    long jOptLong = jSONObject.optLong("id");
                    String strOptString2 = jSONObject.optString("name");
                    String strOptString3 = jSONObject.optString("intent");
                    String strOptString4 = jSONObject.optString("paramName");
                    String str6 = strOptString4.length() == 0 ? null : strOptString4;
                    long jOptLong2 = jSONObject.optLong("createdAt");
                    int iOptInt2 = jSONObject.optInt("playCount", 0);
                    JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("params");
                    if (jSONArrayOptJSONArray2 != null) {
                        ZB0 zb0O = AbstractC9316yf3.o(0, jSONArrayOptJSONArray2.length());
                        ArrayList arrayList4 = new ArrayList();
                        YB0 it = zb0O.iterator();
                        while (it.Q) {
                            String strOptString5 = jSONArrayOptJSONArray2.optString(it.a());
                            if (strOptString5.length() == 0) {
                                strOptString5 = null;
                            }
                            if (strOptString5 != null) {
                                arrayList4.add(strOptString5);
                            }
                        }
                        list2 = arrayList4;
                    } else {
                        list2 = q50;
                    }
                    arrayList2.add(new C2837aU0(jOptLong, strOptString2, strOptString3, str6, arrayList3, jOptLong2, iOptInt2, list2, jSONObject.optBoolean("builtin", false)));
                    i3++;
                    q51 = q50;
                    length = i7;
                    jSONArray3 = jSONArray5;
                }
                q50 = q51;
            } else {
                q50 = q51;
            }
        } catch (Exception unused2) {
        }
        ArrayList arrayList5 = new ArrayList(AbstractC7088qM.r(arrayList2, 10));
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            arrayList5.add(Long.valueOf(((C2837aU0) it2.next()).a));
        }
        ArrayList arrayListG = WW.g(System.currentTimeMillis(), arrayList5);
        boolean z4 = !arrayListG.equals(arrayList5);
        if (z4) {
            int size = arrayList2.size();
            for (int i8 = 0; i8 < size; i8++) {
                if (((C2837aU0) arrayList2.get(i8)).a != ((Number) arrayListG.get(i8)).longValue()) {
                    long j = ((C2837aU0) arrayList2.get(i8)).a;
                    Object obj = arrayListG.get(i8);
                    String str7 = ((C2837aU0) arrayList2.get(i8)).b;
                    Objects.toString(obj);
                    arrayList2.set(i8, C2837aU0.a((C2837aU0) arrayList2.get(i8), ((Number) arrayListG.get(i8)).longValue(), 0, false, 510));
                }
            }
        }
        this.g = arrayList2;
        if (this.a) {
            return arrayList2;
        }
        File file = (File) this.e;
        try {
            iOptInt = file.exists() ? new JSONObject(AbstractC3946ed0.m(file)).optInt("version", 0) : 0;
        } catch (Exception unused3) {
        }
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(((Context) this.b).getAssets().open("macros/builtin_macros.json"), SD.a), 8192);
            try {
                StringWriter stringWriter = new StringWriter();
                char[] cArr = new char[8192];
                int i9 = bufferedReader.read(cArr);
                while (i9 >= 0) {
                    z = z4;
                    try {
                        stringWriter.write(cArr, 0, i9);
                        i9 = bufferedReader.read(cArr);
                        z4 = z;
                    } catch (Throwable th) {
                        th = th;
                        Throwable th2 = th;
                        try {
                            throw th2;
                        } catch (Throwable th3) {
                            try {
                                AbstractC8254uh3.a(bufferedReader, th2);
                                throw th3;
                            } catch (Exception unused4) {
                                z2 = false;
                                if (z2) {
                                    j(arrayList2);
                                } else {
                                    j(arrayList2);
                                }
                                return arrayList2;
                            }
                        }
                    }
                }
                z = z4;
                JSONObject jSONObject3 = new JSONObject(stringWriter.toString());
                try {
                    AbstractC8254uh3.a(bufferedReader, null);
                    int iOptInt3 = jSONObject3.optInt("version", 0);
                    boolean z5 = iOptInt3 > iOptInt;
                    JSONArray jSONArrayOptJSONArray3 = jSONObject3.optJSONArray("macros");
                    if (jSONArrayOptJSONArray3 == null) {
                        jSONArrayOptJSONArray3 = new JSONArray();
                    }
                    int length3 = jSONArrayOptJSONArray3.length();
                    int i10 = 0;
                    boolean z6 = false;
                    while (i10 < length3) {
                        JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray3.optJSONObject(i10);
                        if (jSONObjectOptJSONObject2 == null) {
                            str = str2;
                            jSONArray = jSONArrayOptJSONArray3;
                        } else {
                            jSONArray = jSONArrayOptJSONArray3;
                            String strJ = AbstractC0094Ax.j(str2, jSONObjectOptJSONObject2);
                            if (strJ.length() == 0) {
                                str = str2;
                            } else {
                                Iterator it3 = arrayList2.iterator();
                                while (true) {
                                    if (!it3.hasNext()) {
                                        str = str2;
                                        next = null;
                                        break;
                                    }
                                    next = it3.next();
                                    str = str2;
                                    if (AbstractC8011tn2.n(((C2837aU0) next).b, strJ)) {
                                        break;
                                    }
                                    str2 = str;
                                }
                                C2837aU0 c2837aU0 = (C2837aU0) next;
                                if (c2837aU0 == null || z5) {
                                    z5 = z5;
                                    ArrayList arrayList6 = new ArrayList();
                                    JSONArray jSONArrayOptJSONArray4 = jSONObjectOptJSONObject2.optJSONArray(str4);
                                    if (jSONArrayOptJSONArray4 == null) {
                                        jSONArrayOptJSONArray4 = new JSONArray();
                                    }
                                    JSONArray jSONArray6 = jSONArrayOptJSONArray4;
                                    str4 = str4;
                                    int length4 = jSONArray6.length();
                                    i2 = length3;
                                    int i11 = 0;
                                    while (i11 < length4) {
                                        int i12 = length4;
                                        JSONArray jSONArray7 = jSONArray6;
                                        boolean z7 = z6;
                                        JSONObject jSONObjectOptJSONObject3 = jSONArray7.optJSONObject(i11);
                                        if (jSONObjectOptJSONObject3 == null) {
                                            jSONArray2 = jSONArray7;
                                        } else {
                                            jSONArray2 = jSONArray7;
                                            String strJ2 = AbstractC0094Ax.j(str3, jSONObjectOptJSONObject3);
                                            if (strJ2.length() != 0) {
                                                JSONObject jSONObjectOptJSONObject4 = jSONObjectOptJSONObject3.optJSONObject("args");
                                                if (jSONObjectOptJSONObject4 == null) {
                                                    jSONObjectOptJSONObject4 = new JSONObject();
                                                }
                                                arrayList6.add(new C4175fU0(strJ2, jSONObjectOptJSONObject4));
                                            }
                                        }
                                        i11++;
                                        z6 = z7;
                                        length4 = i12;
                                        jSONArray6 = jSONArray2;
                                        str3 = str3;
                                    }
                                    str3 = str3;
                                    z3 = z6;
                                    if (arrayList6.isEmpty()) {
                                        arrayList = arrayList2;
                                        file = file;
                                    } else {
                                        JSONArray jSONArrayOptJSONArray5 = jSONObjectOptJSONObject2.optJSONArray("params");
                                        if (jSONArrayOptJSONArray5 != null) {
                                            ZB0 zb0O2 = AbstractC9316yf3.o(0, jSONArrayOptJSONArray5.length());
                                            ArrayList arrayList7 = new ArrayList();
                                            YB0 it4 = zb0O2.iterator();
                                            while (it4.Q) {
                                                String string = AbstractC5868ln2.s0(jSONArrayOptJSONArray5.optString(it4.a())).toString();
                                                if (string.length() == 0) {
                                                    string = null;
                                                }
                                                if (string != null) {
                                                    arrayList7.add(string);
                                                }
                                            }
                                            list = arrayList7;
                                        } else {
                                            list = q50;
                                        }
                                        AbstractC8159uM.w(arrayList2, new R8(strJ, 29), true);
                                        arrayList = arrayList2;
                                        arrayList.add(new C2837aU0(c2837aU0 != null ? c2837aU0.a : h(arrayList, System.currentTimeMillis() + ((long) i10)), strJ, AbstractC0094Ax.j("intent", jSONObjectOptJSONObject2), (String) AbstractC6552oM.K(list), arrayList6, c2837aU0 != null ? c2837aU0.f : System.currentTimeMillis(), c2837aU0 != null ? c2837aU0.g : 0, list, true));
                                        z3 = true;
                                    }
                                } else if (!c2837aU0.i) {
                                    arrayList2.set(arrayList2.indexOf(c2837aU0), C2837aU0.a(c2837aU0, 0L, 0, true, 255));
                                    z6 = true;
                                }
                                i10++;
                                arrayList2 = arrayList;
                                file = file;
                                jSONArrayOptJSONArray3 = jSONArray;
                                z5 = z5;
                                str4 = str4;
                                str2 = str;
                                z6 = z3;
                                length3 = i2;
                                str3 = str3;
                            }
                        }
                        i2 = length3;
                        z3 = z6;
                        arrayList = arrayList2;
                        file = file;
                        i10++;
                        arrayList2 = arrayList;
                        file = file;
                        jSONArrayOptJSONArray3 = jSONArray;
                        z5 = z5;
                        str4 = str4;
                        str2 = str;
                        z6 = z3;
                        length3 = i2;
                        str3 = str3;
                    }
                    arrayList2 = arrayList2;
                    boolean z8 = z6;
                    try {
                        AbstractC3946ed0.q(file, new JSONObject().put("version", iOptInt3).toString());
                    } catch (Exception unused5) {
                    }
                    z2 = z8;
                } catch (Exception unused6) {
                    arrayList2 = arrayList2;
                    z2 = false;
                }
            } catch (Throwable th4) {
                th = th4;
                z = z4;
            }
        } catch (Exception unused7) {
            arrayList2 = arrayList2;
            z = z4;
        }
        if (z2 || z) {
            j(arrayList2);
        }
        return arrayList2;
    }

    public C3105bU0 g() {
        List list;
        synchronized (this.f) {
            try {
                if (!((File) this.d).exists()) {
                    return null;
                }
                JSONObject jSONObject = new JSONObject(AbstractC3946ed0.m((File) this.d));
                long jOptLong = jSONObject.optLong("startedAt");
                if (System.currentTimeMillis() - jOptLong > 21600000) {
                    ((File) this.d).delete();
                    return null;
                }
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("steps");
                if (jSONArrayOptJSONArray == null) {
                    jSONArrayOptJSONArray = new JSONArray();
                }
                ArrayList arrayList = new ArrayList();
                int length = jSONArrayOptJSONArray.length();
                for (int i2 = 0; i2 < length; i2++) {
                    JSONObject jSONObject2 = jSONArrayOptJSONArray.getJSONObject(i2);
                    String strOptString = jSONObject2.optString("tool");
                    JSONObject jSONObjectOptJSONObject = jSONObject2.optJSONObject("args");
                    if (jSONObjectOptJSONObject == null) {
                        jSONObjectOptJSONObject = new JSONObject();
                    }
                    arrayList.add(new C4175fU0(strOptString, jSONObjectOptJSONObject));
                }
                String strOptString2 = jSONObject.optString("name");
                String strOptString3 = jSONObject.optString("intent");
                String strOptString4 = jSONObject.optString("paramName");
                String str = strOptString4.length() == 0 ? null : strOptString4;
                JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("params");
                if (jSONArrayOptJSONArray2 != null) {
                    ZB0 zb0O = AbstractC9316yf3.o(0, jSONArrayOptJSONArray2.length());
                    ArrayList arrayList2 = new ArrayList();
                    YB0 it = zb0O.iterator();
                    while (it.Q) {
                        String strOptString5 = jSONArrayOptJSONArray2.optString(it.a());
                        if (strOptString5.length() == 0) {
                            strOptString5 = null;
                        }
                        if (strOptString5 != null) {
                            arrayList2.add(strOptString5);
                        }
                    }
                    list = arrayList2;
                } else {
                    list = Q50.O;
                }
                return new C3105bU0(strOptString2, strOptString3, str, arrayList, jOptLong, list);
            } catch (Exception unused) {
                return null;
            }
        }
    }

    public C2837aU0 i(String str, String str2, List list, List list2) {
        C2837aU0 c2837aU0;
        synchronized (this.f) {
            try {
                List listF = f();
                AbstractC8159uM.w(listF, new R8(str, 28), true);
                ArrayList arrayList = new ArrayList();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    String string = AbstractC5868ln2.s0((String) it.next()).toString();
                    if (string.length() == 0) {
                        string = null;
                    }
                    if (string != null) {
                        arrayList.add(string);
                    }
                }
                c2837aU0 = new C2837aU0(h(listF, System.currentTimeMillis()), AbstractC5868ln2.s0(str).toString(), AbstractC5868ln2.s0(str2).toString(), (String) AbstractC6552oM.K(arrayList), list2, System.currentTimeMillis(), 0, arrayList, false);
                listF.add(c2837aU0);
                while (listF.size() > 50) {
                    Iterator it2 = listF.iterator();
                    int i2 = 0;
                    while (true) {
                        if (!it2.hasNext()) {
                            i2 = -1;
                            break;
                        }
                        if (!((C2837aU0) it2.next()).i) {
                            break;
                        }
                        i2++;
                    }
                    if (i2 < 0) {
                        break;
                    }
                    listF.remove(i2);
                }
                j(listF);
            } catch (Throwable th) {
                throw th;
            }
        }
        return c2837aU0;
    }

    public void j(List list) {
        this.g = list;
        try {
            JSONArray jSONArray = new JSONArray();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                C2837aU0 c2837aU0 = (C2837aU0) it.next();
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("id", c2837aU0.a);
                jSONObject.put("name", c2837aU0.b);
                jSONObject.put("intent", c2837aU0.c);
                Object obj = c2837aU0.d;
                if (obj == null) {
                    obj = "";
                }
                jSONObject.put("paramName", obj);
                JSONArray jSONArray2 = new JSONArray();
                Iterator it2 = c2837aU0.h.iterator();
                while (it2.hasNext()) {
                    jSONArray2.put((String) it2.next());
                }
                jSONObject.put("params", jSONArray2);
                jSONObject.put("createdAt", c2837aU0.f);
                jSONObject.put("playCount", c2837aU0.g);
                jSONObject.put("builtin", c2837aU0.i);
                JSONArray jSONArray3 = new JSONArray();
                for (C4175fU0 c4175fU0 : c2837aU0.e) {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("tool", c4175fU0.a);
                    jSONObject2.put("args", c4175fU0.b);
                    jSONArray3.put(jSONObject2);
                }
                jSONObject.put("steps", jSONArray3);
                jSONArray.put(jSONObject);
            }
            boolean z = this.a;
            boolean zIsEmpty = list.isEmpty();
            if (z && zIsEmpty) {
                return;
            }
            Bb3.o((File) this.c, jSONArray.toString());
        } catch (Exception unused) {
        }
    }

    public void k(C3105bU0 c3105bU0) {
        synchronized (this.f) {
            try {
                File file = (File) this.d;
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("name", c3105bU0.a);
                jSONObject.put("intent", c3105bU0.b);
                Object obj = c3105bU0.c;
                if (obj == null) {
                    obj = "";
                }
                jSONObject.put("paramName", obj);
                JSONArray jSONArray = new JSONArray();
                Iterator it = c3105bU0.f.iterator();
                while (it.hasNext()) {
                    jSONArray.put((String) it.next());
                }
                jSONObject.put("params", jSONArray);
                jSONObject.put("startedAt", c3105bU0.e);
                JSONArray jSONArray2 = new JSONArray();
                for (C4175fU0 c4175fU0 : c3105bU0.d) {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("tool", c4175fU0.a);
                    jSONObject2.put("args", c4175fU0.b);
                    jSONArray2.put(jSONObject2);
                }
                jSONObject.put("steps", jSONArray2);
                AbstractC3946ed0.q(file, jSONObject.toString());
            } catch (Exception unused) {
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public C3907eU0(ExecutorC3804e52 executorC3804e52, ScheduledExecutorServiceC8017tp0 scheduledExecutorServiceC8017tp0, Handler handler, C4561gv1 c4561gv1, KA ka, KA ka2) {
        boolean z;
        this.b = executorC3804e52;
        this.c = scheduledExecutorServiceC8017tp0;
        this.d = handler;
        this.e = c4561gv1;
        this.f = ka;
        this.g = ka2;
        boolean zC = ka2.c(AbstractC5439kB2.class);
        boolean zC2 = ka.c(KK1.class);
        boolean zC3 = ka.c(TQ.class);
        if (zC || zC2 || zC3 || new VP2(ka).a) {
            z = true;
        } else {
            z = false;
        }
        this.a = z;
    }
}
