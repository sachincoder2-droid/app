package defpackage;

import android.content.Context;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: jc2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5281jc2 {
    public static final GD0 g = new GD0(12);
    public static final List h = Collections.singletonList(new C6718oz0());
    public static volatile C5281jc2 i;
    public final File a;
    public final File b;
    public final File c;
    public final File d;
    public final Object e;
    public List f;

    public C5281jc2(Context context) {
        context.getApplicationContext();
        File file = new File(context.getFilesDir(), "skills");
        file.mkdirs();
        this.a = file;
        this.b = new File(context.getFilesDir(), "skills_meta.json");
        this.c = new File(context.getFilesDir(), "skills_catalog.json");
        this.d = new File(context.getFilesDir(), "skills_seeded");
        this.e = new Object();
        C4005eq1 c4005eq1 = new C4005eq1();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        c4005eq1.b(10L, timeUnit);
        c4005eq1.e(20L, timeUnit);
        new C4273fq1(c4005eq1);
    }

    public static String b(YC yc) {
        String str = AbstractC2873ac2.a;
        String str2 = yc.c;
        return (String) AbstractC2873ac2.b.get(AbstractC5868ln2.j0(str2, '/', str2));
    }

    public static List c() {
        String str = AbstractC2873ac2.a;
        String str2 = AbstractC2873ac2.a;
        int length = str2.length();
        Q50 q50 = Q50.O;
        if (length == 0) {
            return q50;
        }
        try {
            return h(str2);
        } catch (Exception e) {
            e.getMessage();
            return q50;
        }
    }

    public static C2608Zb2 d(String str) {
        Object next;
        String strB;
        C7866tF2 c7866tF2I;
        String string = AbstractC5868ln2.s0(str).toString();
        if (string.length() == 0) {
            return null;
        }
        Iterator it = c().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!AbstractC8011tn2.n(((YC) next).a, string));
        YC yc = (YC) next;
        if (yc == null || (strB = b(yc)) == null || (c7866tF2I = i(strB)) == null) {
            return null;
        }
        return new C2608Zb2((String) c7866tF2I.O, (String) c7866tF2I.P, (String) c7866tF2I.Q, "store", yc.d, true);
    }

    public static List h(String str) {
        try {
            JSONArray jSONArrayOptJSONArray = new JSONObject(str).optJSONArray("skills");
            if (jSONArrayOptJSONArray == null) {
                jSONArrayOptJSONArray = new JSONArray();
            }
            ZB0 zb0O = AbstractC9316yf3.o(0, jSONArrayOptJSONArray.length());
            ArrayList arrayList = new ArrayList();
            Iterator it = zb0O.iterator();
            while (((YB0) it).Q) {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(((TB0) it).a());
                YC yc = null;
                if (jSONObjectOptJSONObject != null) {
                    String string = AbstractC5868ln2.s0(jSONObjectOptJSONObject.optString("name")).toString();
                    if (string.length() != 0) {
                        yc = new YC(string, jSONObjectOptJSONObject.optString("description"), jSONObjectOptJSONObject.optString("file", "skills/" + string + ".md"), jSONObjectOptJSONObject.optString("updated"), jSONObjectOptJSONObject.optBoolean("seed", false));
                    }
                }
                if (yc != null) {
                    arrayList.add(yc);
                }
            }
            return arrayList;
        } catch (Exception e) {
            e.getMessage();
            return Q50.O;
        }
    }

    public static C7866tF2 i(String str) {
        int iL;
        String string = AbstractC5868ln2.s0(str).toString();
        if (!AbstractC8011tn2.u(string, "---", false) || (iL = AbstractC5868ln2.L(string, "\n---", 3, false, 4)) < 0) {
            return null;
        }
        String strSubstring = string.substring(3, iL);
        String string2 = AbstractC5868ln2.s0(string.substring(iL + 4)).toString();
        String strT0 = "";
        String str2 = "";
        for (String str3 : AbstractC5868ln2.S(strSubstring)) {
            int iK = AbstractC5868ln2.K(str3, ':', 0, false, 6);
            if (iK > 0) {
                String string3 = AbstractC5868ln2.s0(str3.substring(0, iK)).toString();
                Locale locale = Locale.ROOT;
                String lowerCase = string3.toLowerCase(locale);
                String string4 = AbstractC5868ln2.s0(str3.substring(iK + 1)).toString();
                if (lowerCase.equals("name")) {
                    strT0 = AbstractC5868ln2.t0(AbstractC2951au1.g("[^a-z0-9._-]+", string4.toLowerCase(locale), "-"), '-');
                } else if (lowerCase.equals("description")) {
                    str2 = string4;
                }
            }
        }
        if (strT0.length() == 0 || str2.length() == 0 || string2.length() == 0) {
            return null;
        }
        return new C7866tF2(strT0, str2, string2);
    }

    public final List a() {
        List listQ0;
        synchronized (this.e) {
            listQ0 = AbstractC6552oM.q0(g());
        }
        return listQ0;
    }

    public final C2608Zb2 e(String str) {
        Object obj;
        Object next;
        C2608Zb2 c2608Zb2;
        synchronized (this.e) {
            try {
                String string = AbstractC5868ln2.s0(str).toString();
                Iterator it = g().iterator();
                do {
                    obj = null;
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!AbstractC8011tn2.n(((C2608Zb2) next).a, string));
                c2608Zb2 = (C2608Zb2) next;
                if (c2608Zb2 == null) {
                    for (Object obj2 : g()) {
                        if (AbstractC5868ln2.x(((C2608Zb2) obj2).a, string, true) && string.length() >= 3) {
                            obj = obj2;
                            break;
                        }
                    }
                    c2608Zb2 = (C2608Zb2) obj;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return c2608Zb2;
    }

    public final String f(String str, String str2, String str3) {
        Object next;
        synchronized (this.e) {
            C7866tF2 c7866tF2I = i(str);
            if (c7866tF2I == null) {
                return "SKILL.md ka format galat hai (frontmatter me name/description chahiye).";
            }
            String str4 = (String) c7866tF2I.O;
            String str5 = (String) c7866tF2I.P;
            String str6 = (String) c7866tF2I.Q;
            List listG = g();
            Iterator it = listG.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!AbstractC8011tn2.n(((C2608Zb2) next).a, str4));
            C2608Zb2 c2608Zb2 = (C2608Zb2) next;
            if (c2608Zb2 == null && listG.size() >= 25) {
                return "Skill limit (25) full hai — pehle koi skill uninstall karo.";
            }
            C2608Zb2 c2608Zb3 = new C2608Zb2(str4, AbstractC5868ln2.p0(140, str5), AbstractC5868ln2.p0(12000, str6), str2, str3, c2608Zb2 != null ? c2608Zb2.f : true);
            AbstractC8159uM.w(listG, new C7419rb2(str4, 1), true);
            listG.add(c2608Zb3);
            j(listG);
            return null;
        }
    }

    public final List g() {
        List list = this.f;
        if (list != null) {
            return list;
        }
        ArrayList arrayList = new ArrayList();
        File file = this.b;
        try {
            if (file.exists()) {
                JSONArray jSONArray = new JSONArray(AbstractC3946ed0.m(file));
                int length = jSONArray.length();
                for (int i2 = 0; i2 < length; i2++) {
                    JSONObject jSONObject = jSONArray.getJSONObject(i2);
                    String strOptString = jSONObject.optString("name");
                    File file2 = new File(this.a, strOptString + ".md");
                    if (file2.exists()) {
                        arrayList.add(new C2608Zb2(strOptString, jSONObject.optString("description"), AbstractC3946ed0.m(file2), jSONObject.optString("source", "custom"), jSONObject.optString("updated"), jSONObject.optBoolean("enabled", true)));
                    }
                }
            }
        } catch (Exception unused) {
        }
        this.f = arrayList;
        return arrayList;
    }

    public final void j(List list) {
        this.f = list;
        try {
            ArrayList arrayList = new ArrayList(AbstractC7088qM.r(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((C2608Zb2) it.next()).a + ".md");
            }
            Set setT0 = AbstractC6552oM.t0(arrayList);
            File file = this.a;
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles != null) {
                for (File file2 : fileArrListFiles) {
                    if (!setT0.contains(file2.getName())) {
                        file2.delete();
                    }
                }
            }
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                C2608Zb2 c2608Zb2 = (C2608Zb2) it2.next();
                AbstractC3946ed0.q(new File(file, c2608Zb2.a + ".md"), c2608Zb2.c);
            }
            JSONArray jSONArray = new JSONArray();
            Iterator it3 = list.iterator();
            while (it3.hasNext()) {
                C2608Zb2 c2608Zb3 = (C2608Zb2) it3.next();
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("name", c2608Zb3.a);
                jSONObject.put("description", c2608Zb3.b);
                jSONObject.put("source", c2608Zb3.d);
                jSONObject.put("updated", c2608Zb3.e);
                jSONObject.put("enabled", c2608Zb3.f);
                jSONArray.put(jSONObject);
            }
            AbstractC3946ed0.q(this.b, jSONArray.toString());
        } catch (Exception unused) {
        }
    }

    public final String k() {
        String strQ;
        synchronized (this.e) {
            try {
                List listG = g();
                ArrayList arrayList = new ArrayList();
                for (Object obj : listG) {
                    if (((C2608Zb2) obj).f) {
                        arrayList.add(obj);
                    }
                }
                strQ = AbstractC6552oM.Q(AbstractC6552oM.l0(arrayList, 15), "\n", null, null, C5395k22.j0, 30);
            } catch (Throwable th) {
                throw th;
            }
        }
        return strQ;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object l(InterfaceC4174fU interfaceC4174fU) {
        C4479gc2 c4479gc2;
        int iIntValue;
        C5281jc2 c5281jc2;
        if (interfaceC4174fU instanceof C4479gc2) {
            c4479gc2 = (C4479gc2) interfaceC4174fU;
            int i2 = c4479gc2.U;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c4479gc2.U = i2 - Integer.MIN_VALUE;
            } else {
                c4479gc2 = new C4479gc2(this, interfaceC4174fU);
            }
        } else {
            c4479gc2 = new C4479gc2(this, interfaceC4174fU);
        }
        Object objH = c4479gc2.S;
        XU xu = XU.O;
        int i3 = c4479gc2.U;
        try {
            if (i3 != 0) {
                if (i3 == 1) {
                    c5281jc2 = c4479gc2.R;
                    Gg3.i(objH);
                } else {
                    if (i3 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Gg3.i(objH);
                }
                iIntValue = ((Number) objH).intValue();
                return new Integer(iIntValue);
            }
            Gg3.i(objH);
            ExecutorC8203uX executorC8203uX = AbstractC5651l00.b;
            C4747hc2 c4747hc2 = new C4747hc2(this, null);
            c4479gc2.R = this;
            c4479gc2.U = 1;
            objH = AbstractC5030if3.h(executorC8203uX, c4747hc2, c4479gc2);
            if (objH == xu) {
                return xu;
            }
            c5281jc2 = this;
            c4479gc2.R = null;
            c4479gc2.U = 2;
            c5281jc2.getClass();
            objH = AbstractC5030if3.h(AbstractC5651l00.b, new C4211fc2(c5281jc2, (List) objH, null), c4479gc2);
            if (objH == xu) {
                return xu;
            }
            iIntValue = ((Number) objH).intValue();
        } catch (Exception e) {
            e.getMessage();
            iIntValue = 0;
        }
        return new Integer(iIntValue);
    }

    /* JADX WARN: Code duplicated, block: B:39:0x0082 A[Catch: Exception -> 0x0032, TryCatch #0 {Exception -> 0x0032, blocks: (B:14:0x002d, B:57:0x00e7, B:21:0x0045, B:37:0x007c, B:39:0x0082, B:42:0x0091, B:44:0x009b, B:46:0x00a5, B:52:0x00c6, B:54:0x00ca, B:50:0x00bf, B:24:0x004c, B:31:0x0066, B:36:0x0073, B:27:0x0053), top: B:63:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:48:0x00bc A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:50:0x00bf A[Catch: Exception -> 0x0032, TryCatch #0 {Exception -> 0x0032, blocks: (B:14:0x002d, B:57:0x00e7, B:21:0x0045, B:37:0x007c, B:39:0x0082, B:42:0x0091, B:44:0x009b, B:46:0x00a5, B:52:0x00c6, B:54:0x00ca, B:50:0x00bf, B:24:0x004c, B:31:0x0066, B:36:0x0073, B:27:0x0053), top: B:63:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:66:0x0091 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:67:0x0090 A[ADDED_TO_REGION, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:47:0x00ba -> B:49:0x00bd). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object m(defpackage.InterfaceC4174fU r15) {
        /*
            Method dump skipped, instruction units count: 249
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.C5281jc2.m(fU):java.lang.Object");
    }

    public final int n() {
        String strB;
        File file = this.d;
        int i2 = 0;
        if (file.exists()) {
            return 0;
        }
        String str = AbstractC2873ac2.a;
        if (AbstractC2873ac2.a.length() > 0 && (!AbstractC2873ac2.b.isEmpty())) {
            try {
                List listC = c();
                ArrayList<YC> arrayList = new ArrayList();
                for (Object obj : listC) {
                    if (((YC) obj).e) {
                        arrayList.add(obj);
                    }
                }
                for (YC yc : arrayList) {
                    if (e(yc.a) == null && (strB = b(yc)) != null && f(strB, "store", yc.d) == null) {
                        i2++;
                    }
                }
            } catch (Exception e) {
                e.getMessage();
            }
            try {
                AbstractC3946ed0.q(file, String.valueOf(System.currentTimeMillis()));
            } catch (Throwable unused) {
            }
        }
        return i2;
    }

    public final boolean o(String str) {
        boolean z;
        synchronized (this.e) {
            try {
                List listG = g();
                int size = listG.size();
                AbstractC8159uM.w(listG, new C7419rb2(str, 2), true);
                if (listG.size() != size) {
                    j(listG);
                }
                z = listG.size() != size;
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }
}
