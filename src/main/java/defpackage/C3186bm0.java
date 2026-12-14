package defpackage;

import android.content.Context;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: bm0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3186bm0 {
    public static final Set b = B52.i("node_modules", "build", ".gradle", ".idea", "__pycache__", "vendor");
    public final Context a;

    public C3186bm0(Context context) {
        this.a = context;
    }

    public static String e(AbstractC4788hl0 abstractC4788hl0, String str) {
        if (abstractC4788hl0 instanceof C4252fl0) {
            return C6536oI.w(str, 1, 0, null, null, null, 124);
        }
        if (abstractC4788hl0 instanceof C3984el0) {
            C3984el0 c3984el0 = (C3984el0) abstractC4788hl0;
            return C6536oI.w(str, C6536oI.B(c3984el0.b, c3984el0.a, c3984el0.c), c3984el0.a, c3984el0.b, c3984el0.d, c3984el0.e, 64);
        }
        if (abstractC4788hl0 instanceof C4520gl0) {
            return "";
        }
        throw new C6288nN();
    }

    public static C2646Zl0 i(File file) {
        Object nu1;
        Iterator<String> itKeys;
        if (!file.isFile()) {
            return null;
        }
        try {
            nu1 = new JSONObject(AbstractC3946ed0.m(file));
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        if (nu1 instanceof NU1) {
            nu1 = null;
        }
        JSONObject jSONObject = (JSONObject) nu1;
        if (jSONObject == null) {
            return null;
        }
        String strOptString = jSONObject.optString("repo");
        if (AbstractC8011tn2.o(strOptString)) {
            return null;
        }
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("hashes");
        HashMap map = new HashMap();
        if (jSONObjectOptJSONObject != null && (itKeys = jSONObjectOptJSONObject.keys()) != null) {
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                map.put(next, jSONObjectOptJSONObject.optString(next));
            }
        }
        String strOptString2 = jSONObject.optString("branch");
        if (AbstractC8011tn2.o(strOptString2)) {
            strOptString2 = "main";
        }
        String str = strOptString2;
        String strOptString3 = jSONObject.optString("base_sha");
        long jOptLong = jSONObject.optLong("cloned_at");
        File parentFile = file.getParentFile();
        if (parentFile == null) {
            return null;
        }
        return new C2646Zl0(strOptString, str, strOptString3, jOptLong, map, parentFile);
    }

    public static Pa3 j(C8537vl0 c8537vl0, String str, String str2) {
        Object nu1;
        C0432Ed1 c0432Ed1 = C8537vl0.b;
        AbstractC4788hl0 abstractC4788hl0C = c8537vl0.c(AbstractC1258Mc0.j("/repos/", str, "/git/ref/heads/", C0675Gm0.z(str2)), "application/vnd.github+json");
        boolean z = abstractC4788hl0C instanceof C4520gl0;
        C1710Ql0 c1710Ql0 = C1710Ql0.a;
        if (z) {
            try {
                JSONObject jSONObjectOptJSONObject = new JSONObject(((C4520gl0) abstractC4788hl0C).a).optJSONObject("object");
                nu1 = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optString("sha") : null;
            } catch (Throwable th) {
                nu1 = new NU1(th);
            }
            String str3 = (String) (nu1 instanceof NU1 ? null : nu1);
            if (str3 == null) {
                str3 = "";
            }
            return AbstractC8011tn2.o(str3) ? c1710Ql0 : new C1502Ol0(str3);
        }
        if ((abstractC4788hl0C instanceof C3984el0) && ((C3984el0) abstractC4788hl0C).a == 404) {
            return c1710Ql0;
        }
        return new C1606Pl0(e(abstractC4788hl0C, str + " (" + str2 + ")"));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [Q50, java.util.List] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.util.ArrayList] */
    public final C1087Kl0 a(String str) {
        Map map;
        Object nu1;
        C2646Zl0 c2646Zl0L = l(str);
        ?? arrayList = Q50.O;
        if (c2646Zl0L == null) {
            return new C1087Kl0(arrayList, arrayList, arrayList, false);
        }
        C2918am0 c2918am0M = m(str);
        HashMap map2 = new HashMap();
        List<String> list = c2918am0M.a;
        for (String str2 : list) {
            try {
                nu1 = AbstractC3946ed0.k(new File(c2646Zl0L.f, str2));
            } catch (Throwable th) {
                nu1 = new NU1(th);
            }
            if (nu1 instanceof NU1) {
                nu1 = null;
            }
            byte[] bArr = (byte[]) nu1;
            if (bArr != null && C9550zY2.h(bArr)) {
                map2.put(str2, C9550zY2.j(bArr));
            }
        }
        Set setT0 = AbstractC6552oM.t0(list);
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        Iterator it = map2.entrySet().iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            map = c2646Zl0L.e;
            if (!zHasNext) {
                break;
            }
            Map.Entry entry = (Map.Entry) it.next();
            String str3 = (String) entry.getKey();
            String str4 = (String) entry.getValue();
            String str5 = (String) map.get(str3);
            if (str5 == null) {
                arrayList2.add(str3);
            } else if (!str5.equals(str4)) {
                arrayList3.add(str3);
            }
        }
        boolean z = c2918am0M.b;
        if (z) {
            Set setKeySet = map.keySet();
            arrayList = new ArrayList();
            for (Object obj : setKeySet) {
                if (!setT0.contains((String) obj)) {
                    arrayList.add(obj);
                }
            }
        }
        return new C1087Kl0(AbstractC6552oM.j0(arrayList2), AbstractC6552oM.j0(arrayList3), AbstractC6552oM.j0(arrayList), !z);
    }

    /* JADX WARN: Code duplicated, block: B:123:0x016b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:130:0x014c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:89:0x0162  */
    /* JADX WARN: Code duplicated, block: B:95:0x0193  */
    /* JADX WARN: Code duplicated, block: B:97:0x0196  */
    public final Ma3 b(C8537vl0 c8537vl0, String str, String str2, String str3, boolean z) throws JSONException {
        AbstractC4788hl0 c4520gl0;
        Object nu1;
        Object nu2;
        Object nu3;
        Object obj;
        File fileD = d(str);
        if (!z && l(str) != null) {
            C1087Kl0 c1087Kl0A = a(str);
            if (!c1087Kl0A.b() || c1087Kl0A.d) {
                return new C1398Nl0(c1087Kl0A);
            }
        }
        File file = new File(f(), AbstractC3708dj.j(fileD.getName(), ".incoming"));
        try {
            if (file.exists()) {
                AbstractC3946ed0.h(file);
            }
        } catch (Throwable unused) {
        }
        file.mkdirs();
        C5230jQ1 c5230jQ1 = new C5230jQ1();
        C5230jQ1 c5230jQ2 = new C5230jQ1();
        HashMap map = new HashMap();
        String strJ = AbstractC1258Mc0.j("/repos/", str, "/zipball/", str3);
        Q2 q2 = new Q2(this, c5230jQ2, file, c5230jQ1, map, 7);
        c8537vl0.getClass();
        AbstractC4788hl0 abstractC4788hl0E = C8537vl0.e(strJ);
        if (abstractC4788hl0E == null) {
            try {
                C4273fq1 c4273fq1I = C0675Gm0.i();
                KT1 kt1F = c8537vl0.f(strJ, "application/vnd.github+json");
                kt1F.b();
                GU1 gu1F = c4273fq1I.b(kt1F.a()).f();
                try {
                    if (gu1F.c()) {
                        C6026mO1 c6026mO1 = gu1F.U;
                        if (c6026mO1 != null) {
                            InputStream inputStreamC = c6026mO1.c();
                            try {
                                q2.k(inputStreamC);
                                AbstractC8254uh3.a(inputStreamC, null);
                            } catch (Throwable th) {
                                try {
                                    throw th;
                                } catch (Throwable th2) {
                                    AbstractC8254uh3.a(inputStreamC, th);
                                    throw th2;
                                }
                            }
                        }
                        c4520gl0 = new C4520gl0("", null);
                    } else {
                        c4520gl0 = C8537vl0.b(gu1F.R, "", gu1F);
                    }
                    AbstractC8254uh3.a(gu1F, null);
                    abstractC4788hl0E = c4520gl0;
                } catch (Throwable th3) {
                    try {
                        throw th3;
                    } catch (Throwable th4) {
                        AbstractC8254uh3.a(gu1F, th3);
                        throw th4;
                    }
                }
            } catch (IOException e) {
                String message = e.getMessage();
                if (message == null) {
                    message = "network";
                }
                abstractC4788hl0E = new C4252fl0(message);
            }
        }
        if (!(abstractC4788hl0E instanceof C4520gl0)) {
            try {
                AbstractC3946ed0.h(file);
            } catch (Throwable unused2) {
            }
            return new C1294Ml0(e(abstractC4788hl0E, str));
        }
        File file2 = new File(f(), AbstractC3708dj.j(fileD.getName(), ".previous"));
        try {
            if (file2.exists()) {
                AbstractC3946ed0.h(file2);
            }
        } catch (Throwable unused3) {
        }
        boolean zExists = fileD.exists();
        if (zExists) {
            try {
                nu1 = Boolean.valueOf(fileD.renameTo(file2));
            } catch (Throwable th5) {
                nu1 = new NU1(th5);
            }
            Object obj2 = Boolean.FALSE;
            if (nu1 instanceof NU1) {
                nu1 = obj2;
            }
            if (((Boolean) nu1).booleanValue()) {
                nu3 = Boolean.valueOf(file.renameTo(fileD));
                obj = Boolean.FALSE;
                if (nu3 instanceof NU1) {
                    nu3 = obj;
                }
                if (((Boolean) nu3).booleanValue()) {
                    AbstractC3946ed0.h(file2);
                    C2646Zl0 c2646Zl0 = new C2646Zl0(str, str2, str3, System.currentTimeMillis(), map, fileD);
                    o(c2646Zl0);
                    return new C1191Ll0(c2646Zl0, c5230jQ1.O, c5230jQ2.O);
                }
                if (zExists) {
                    file2.renameTo(fileD);
                }
            } else {
                try {
                    nu2 = Boolean.valueOf(AbstractC3946ed0.h(fileD));
                } catch (Throwable th6) {
                    nu2 = new NU1(th6);
                }
                Object obj3 = Boolean.FALSE;
                if (nu2 instanceof NU1) {
                    nu2 = obj3;
                }
                if (((Boolean) nu2).booleanValue()) {
                    try {
                        nu3 = Boolean.valueOf(file.renameTo(fileD));
                    } catch (Throwable th7) {
                        nu3 = new NU1(th7);
                    }
                    obj = Boolean.FALSE;
                    if (nu3 instanceof NU1) {
                        nu3 = obj;
                    }
                    if (((Boolean) nu3).booleanValue()) {
                        try {
                            AbstractC3946ed0.h(file2);
                        } catch (Throwable unused4) {
                        }
                        C2646Zl0 c2646Zl1 = new C2646Zl0(str, str2, str3, System.currentTimeMillis(), map, fileD);
                        o(c2646Zl1);
                        return new C1191Ll0(c2646Zl1, c5230jQ1.O, c5230jQ2.O);
                    }
                    if (zExists && file2.exists() && !fileD.exists()) {
                        try {
                            file2.renameTo(fileD);
                        } catch (Throwable unused5) {
                        }
                    }
                }
            }
        } else {
            nu3 = Boolean.valueOf(file.renameTo(fileD));
            obj = Boolean.FALSE;
            if (nu3 instanceof NU1) {
                nu3 = obj;
            }
            if (((Boolean) nu3).booleanValue()) {
                AbstractC3946ed0.h(file2);
                C2646Zl0 c2646Zl2 = new C2646Zl0(str, str2, str3, System.currentTimeMillis(), map, fileD);
                o(c2646Zl2);
                return new C1191Ll0(c2646Zl2, c5230jQ1.O, c5230jQ2.O);
            }
            if (zExists) {
                file2.renameTo(fileD);
            }
        }
        try {
            AbstractC3946ed0.h(file);
        } catch (Throwable unused6) {
        }
        return new C1294Ml0(str.concat(" download ho gaya par phone pe save nahi ho paya — storage bhara ho sakta hai. Purani copy waise hi hai."));
    }

    public final List c() {
        File[] fileArrListFiles = f().listFiles();
        if (fileArrListFiles == null) {
            fileArrListFiles = new File[0];
        }
        ArrayList arrayList = new ArrayList();
        for (File file : fileArrListFiles) {
            C2646Zl0 c2646Zl0I = (!file.isDirectory() || AbstractC8011tn2.l(file.getName(), ".incoming", false) || AbstractC8011tn2.l(file.getName(), ".previous", false)) ? null : i(new File(file, ".maya-clone.json"));
            if (c2646Zl0I != null) {
                arrayList.add(c2646Zl0I);
            }
        }
        return AbstractC6552oM.k0(arrayList, new BT(25));
    }

    public final File d(String str) {
        return new File(f(), str.replace('/', '~'));
    }

    public final File f() {
        File file = new File(this.a.getExternalFilesDir(null), "repos");
        file.mkdirs();
        return file;
    }

    public final List g(String str, int i, String str2) {
        File fileD = d(str);
        File file = AbstractC8011tn2.o(str2) ? fileD : new File(fileD, str2);
        if (!file.exists()) {
            return Q50.O;
        }
        ArrayList arrayList = new ArrayList(i);
        C2090Uc0 c2090Uc0O = AbstractC3946ed0.o(file, 1);
        C1882Sc0 c1882Sc0 = new C1882Sc0(new C2090Uc0(c2090Uc0O.a, c2090Uc0O.b, C3169bi0.g0, c2090Uc0O.d, c2090Uc0O.e, c2090Uc0O.f));
        while (c1882Sc0.hasNext()) {
            File file2 = (File) c1882Sc0.next();
            if (file2.isFile() && !AbstractC2894ag3.b(file2.getName(), ".maya-clone.json") && arrayList.size() < i) {
                arrayList.add(AbstractC3946ed0.n(file2, fileD).getPath().replace('\\', '/'));
            }
        }
        return AbstractC6552oM.j0(arrayList);
    }

    public final String h(String str, String str2) {
        Object nu1;
        File fileK = k(str, str2);
        if (fileK == null || !fileK.isFile()) {
            return null;
        }
        try {
            nu1 = AbstractC3946ed0.k(fileK);
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        if (nu1 instanceof NU1) {
            nu1 = null;
        }
        byte[] bArr = (byte[]) nu1;
        if (bArr != null && C9550zY2.h(bArr)) {
            return new String(bArr, SD.a);
        }
        return null;
    }

    public final File k(String str, String str2) {
        Object nu1;
        Object nu2;
        File fileD = d(str);
        String strT0 = AbstractC5868ln2.t0(AbstractC5868ln2.s0(str2).toString(), '/');
        if (strT0.length() == 0 || AbstractC5868ln2.x(strT0, "..", false)) {
            return null;
        }
        File file = new File(fileD, strT0);
        try {
            nu1 = fileD.getCanonicalPath();
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        if (nu1 instanceof NU1) {
            nu1 = null;
        }
        String str3 = (String) nu1;
        if (str3 == null) {
            return null;
        }
        try {
            nu2 = file.getCanonicalPath();
        } catch (Throwable th2) {
            nu2 = new NU1(th2);
        }
        if (nu2 instanceof NU1) {
            nu2 = null;
        }
        String str4 = (String) nu2;
        if (str4 != null && AbstractC8011tn2.u(str4, str3, false)) {
            return file;
        }
        return null;
    }

    public final C2646Zl0 l(String str) {
        return i(new File(d(str), ".maya-clone.json"));
    }

    public final C2918am0 m(String str) {
        File fileD = d(str);
        boolean z = true;
        if (!fileD.exists()) {
            return new C2918am0(Q50.O, true);
        }
        ArrayList arrayList = new ArrayList();
        C2090Uc0 c2090Uc0O = AbstractC3946ed0.o(fileD, 1);
        C1882Sc0 c1882Sc0 = new C1882Sc0(new C2090Uc0(c2090Uc0O.a, c2090Uc0O.b, C3169bi0.h0, c2090Uc0O.d, c2090Uc0O.e, c2090Uc0O.f));
        while (c1882Sc0.hasNext()) {
            File file = (File) c1882Sc0.next();
            if (file.isFile() && !AbstractC2894ag3.b(file.getName(), ".maya-clone.json")) {
                if (arrayList.size() >= 4000) {
                    z = false;
                } else {
                    arrayList.add(AbstractC3946ed0.n(file, fileD).getPath().replace('\\', '/'));
                }
            }
        }
        return new C2918am0(AbstractC6552oM.j0(arrayList), z);
    }

    public final boolean n(String str, String str2, String str3) {
        Object nu1;
        File fileK = k(str, str2);
        if (fileK == null) {
            return false;
        }
        File parentFile = fileK.getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
        }
        try {
            AbstractC3946ed0.q(fileK, str3);
            nu1 = Boolean.TRUE;
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        Object obj = Boolean.FALSE;
        if (nu1 instanceof NU1) {
            nu1 = obj;
        }
        return ((Boolean) nu1).booleanValue();
    }

    public final void o(C2646Zl0 c2646Zl0) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        String str = c2646Zl0.a;
        JSONObject jSONObjectPut = jSONObject.put("repo", str).put("branch", c2646Zl0.b).put("base_sha", c2646Zl0.c).put("cloned_at", c2646Zl0.d);
        JSONObject jSONObject2 = new JSONObject();
        for (Map.Entry entry : c2646Zl0.e.entrySet()) {
            jSONObject2.put((String) entry.getKey(), (String) entry.getValue());
        }
        try {
            AbstractC3946ed0.q(new File(d(str), ".maya-clone.json"), jSONObjectPut.put("hashes", jSONObject2).toString());
        } catch (Throwable unused) {
        }
    }
}
