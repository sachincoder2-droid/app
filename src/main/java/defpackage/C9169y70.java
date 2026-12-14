package defpackage;

import android.content.Context;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: y70, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9169y70 {
    public static final C8770wd3 h = new C8770wd3(26);
    public static volatile C9169y70 i;
    public final File a;
    public final C8097u70 b;
    public C2020Tk2 f;
    public final Object c = new Object();
    public final C3639dU d = AbstractC8746wY2.d(AbstractC1743Qt1.b(F63.b(), AbstractC5651l00.b));
    public final ArrayList e = new ArrayList();
    public final AtomicLong g = new AtomicLong(0);

    public C9169y70(Context context) {
        this.a = new File(context.getFilesDir(), "maya_episodes.jsonl");
        this.b = C8097u70.b.l(context);
    }

    public static String c(C6758p70 c6758p70) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("id", c6758p70.a);
        jSONObject.put("at", c6758p70.b);
        jSONObject.put("kind", c6758p70.c.name());
        jSONObject.put("summary", c6758p70.d);
        jSONObject.put("actor", c6758p70.e.name());
        List list = c6758p70.f;
        if (!list.isEmpty()) {
            jSONObject.put("tools", new JSONArray((Collection) list));
        }
        EnumC2167Uv1 enumC2167Uv1 = c6758p70.h;
        if (enumC2167Uv1 != null) {
            jSONObject.put("outcome", enumC2167Uv1.name());
        }
        EnumC2606Zb0 enumC2606Zb0 = c6758p70.i;
        if (enumC2606Zb0 != null) {
            jSONObject.put("fail", enumC2606Zb0.name());
        }
        if (c6758p70.j) {
            jSONObject.put("consumed", true);
        }
        List list2 = c6758p70.k;
        if (!list2.isEmpty()) {
            jSONObject.put("links", new JSONArray((Collection) list2));
        }
        JSONObject jSONObject2 = new JSONObject();
        C7026q70 c7026q70 = c6758p70.g;
        jSONObject2.put("h", c7026q70.a);
        jSONObject2.put("d", c7026q70.b);
        jSONObject2.put("we", c7026q70.c);
        jSONObject2.put("chg", c7026q70.d);
        jSONObject2.put("net", c7026q70.e);
        jSONObject2.put("hp", c7026q70.f);
        jSONObject2.put("scr", c7026q70.g);
        String str = c7026q70.h;
        if (str != null) {
            jSONObject2.put("fg", str);
        }
        jSONObject2.put("reg", c7026q70.i);
        String str2 = c7026q70.j;
        if (str2 != null) {
            jSONObject2.put("loc", str2);
        }
        jSONObject.put("ctx", jSONObject2);
        return jSONObject.toString();
    }

    public static Long h(C9169y70 c9169y70, EnumC7293r70 enumC7293r70, String str, S2 s2, C7026q70 c7026q70, List list, EnumC2167Uv1 enumC2167Uv1, EnumC2606Zb0 enumC2606Zb0, List list2, int i2) {
        AtomicLong atomicLong;
        long j;
        long jMax;
        int i3 = i2 & 16;
        Q50 q50 = Q50.O;
        List list3 = i3 != 0 ? q50 : list;
        EnumC2167Uv1 enumC2167Uv2 = (i2 & 32) != 0 ? null : enumC2167Uv1;
        EnumC2606Zb0 enumC2606Zb1 = (i2 & 64) != 0 ? null : enumC2606Zb0;
        List list4 = (i2 & 128) != 0 ? q50 : list2;
        if (!c9169y70.b.a.getBoolean("enabled", true)) {
            return null;
        }
        do {
            atomicLong = c9169y70.g;
            j = atomicLong.get();
            jMax = Math.max(System.currentTimeMillis(), 1 + j);
        } while (!atomicLong.compareAndSet(j, jMax));
        c9169y70.d(c(new C6758p70(jMax, jMax, enumC7293r70, str, s2, list3, c7026q70, enumC2167Uv2, enumC2606Zb1, list4, 512)));
        return Long.valueOf(jMax);
    }

    public final void a() {
        synchronized (this.c) {
            this.e.clear();
            C2020Tk2 c2020Tk2 = this.f;
            if (c2020Tk2 != null) {
                c2020Tk2.g(null);
            }
            this.f = null;
        }
        try {
            this.a.delete();
        } catch (Throwable unused) {
        }
        AbstractC3806e6.c("EPISODE log cleared");
    }

    public final void b() {
        C7829t70 c7829t70;
        List<C6758p70> listI = i();
        int size = listI.size();
        int i2 = 0;
        if (size <= 20000) {
            c7829t70 = new C7829t70(0, Q50.O);
        } else {
            List listO = Z42.o(new HE2(Z42.m(Z42.f(new C0554Fi(listI, 1), C5120j10.k0), size - 20000), C5120j10.l0));
            ArrayList arrayList = (ArrayList) listO;
            int size2 = size - arrayList.size();
            if (size2 > 30000) {
                int i3 = size2 - 30000;
                HashSet hashSetO0 = AbstractC6552oM.o0(listO);
                for (C6758p70 c6758p70 : listI) {
                    if (i2 >= i3) {
                        break;
                    } else if (!hashSetO0.contains(Long.valueOf(c6758p70.a))) {
                        arrayList.add(Long.valueOf(c6758p70.a));
                        i2++;
                    }
                }
            }
            c7829t70 = new C7829t70(i2, listO);
        }
        List list = c7829t70.a;
        if (list.isEmpty()) {
            return;
        }
        HashSet hashSetO1 = AbstractC6552oM.o0(list);
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : listI) {
            if (!hashSetO1.contains(Long.valueOf(((C6758p70) obj).a))) {
                arrayList2.add(obj);
            }
        }
        try {
            File file = this.a;
            File file2 = new File(file.getParentFile(), "maya_episodes.jsonl.tmp");
            AbstractC3946ed0.q(file2, AbstractC6552oM.Q(arrayList2, "\n", null, "\n", new I(this, 22), 26));
            if (!file2.renameTo(file)) {
                AbstractC3946ed0.q(file, AbstractC3946ed0.m(file2));
                file2.delete();
            }
            int i4 = c7829t70.b;
            if (i4 > 0) {
                File file3 = AbstractC3806e6.a;
                AbstractC3806e6.c("EPISODE compact — dropped " + list.size() + " (" + i4 + " never consolidated)");
            }
        } catch (Exception e) {
            e.getMessage();
        }
    }

    public final void d(String str) {
        boolean z;
        synchronized (this.c) {
            this.e.add(str);
            z = this.e.size() >= 10;
        }
        if (z) {
            AbstractC5030if3.f(this.d, null, 0, new C8365v70(this, null), 3);
            return;
        }
        synchronized (this.c) {
            C2020Tk2 c2020Tk2 = this.f;
            if (c2020Tk2 == null || !c2020Tk2.c()) {
                this.f = AbstractC5030if3.f(this.d, null, 0, new C8901x70(this, null), 3);
            }
        }
    }

    public final void e() {
        synchronized (this.c) {
            if (this.e.isEmpty()) {
                return;
            }
            List listQ0 = AbstractC6552oM.q0(this.e);
            this.e.clear();
            C2020Tk2 c2020Tk2 = this.f;
            if (c2020Tk2 != null) {
                c2020Tk2.g(null);
            }
            this.f = null;
            try {
                AbstractC3946ed0.f(this.a, AbstractC6552oM.Q(listQ0, "\n", null, "\n", null, 58));
            } catch (Exception e) {
                e.getMessage();
            }
        }
    }

    public final void f(Collection collection) {
        if (collection.isEmpty()) {
            return;
        }
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            d(new JSONObject().put("patch", ((Number) it.next()).longValue()).put("consumed", true).toString());
        }
        e();
    }

    public final void g(long j, EnumC2167Uv1 enumC2167Uv1, EnumC2606Zb0 enumC2606Zb0) throws JSONException {
        if (this.b.a.getBoolean("enabled", true)) {
            JSONObject jSONObjectPut = new JSONObject().put("patch", j).put("outcome", enumC2167Uv1.name());
            if (enumC2606Zb0 != null) {
                jSONObjectPut.put("fail", enumC2606Zb0.name());
            }
            d(jSONObjectPut.toString());
        }
    }

    /* JADX WARN: Code duplicated, block: B:32:0x008c  */
    /* JADX WARN: Code duplicated, block: B:49:0x00b8  */
    public final List i() {
        Object nu1;
        EnumC2167Uv1 enumC2167Uv1;
        Object nu2;
        EnumC2606Zb0 enumC2606Zb0;
        e();
        File file = this.a;
        if (!file.exists()) {
            return Q50.O;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        ArrayList<JSONObject> arrayList = new ArrayList();
        try {
            Ta3.a(new BufferedReader(new InputStreamReader(new FileInputStream(file), SD.a)), new A1(this, arrayList, linkedHashMap, 22));
        } catch (Exception e) {
            e.getMessage();
        }
        for (JSONObject jSONObject : arrayList) {
            long jOptLong = jSONObject.optLong("patch");
            C6758p70 c6758p70 = (C6758p70) linkedHashMap.get(Long.valueOf(jOptLong));
            if (c6758p70 != null) {
                Long lValueOf = Long.valueOf(jOptLong);
                String strOptString = jSONObject.optString("outcome");
                if (strOptString.length() <= 0) {
                    strOptString = null;
                }
                if (strOptString != null) {
                    try {
                        nu1 = EnumC2167Uv1.valueOf(strOptString);
                    } catch (Throwable th) {
                        nu1 = new NU1(th);
                    }
                    if (nu1 instanceof NU1) {
                        nu1 = null;
                    }
                    enumC2167Uv1 = (EnumC2167Uv1) nu1;
                    if (enumC2167Uv1 == null) {
                        enumC2167Uv1 = c6758p70.h;
                    }
                } else {
                    enumC2167Uv1 = c6758p70.h;
                }
                EnumC2167Uv1 enumC2167Uv2 = enumC2167Uv1;
                String strOptString2 = jSONObject.optString("fail");
                if (strOptString2.length() <= 0) {
                    strOptString2 = null;
                }
                if (strOptString2 != null) {
                    try {
                        nu2 = EnumC2606Zb0.valueOf(strOptString2);
                    } catch (Throwable th2) {
                        nu2 = new NU1(th2);
                    }
                    EnumC2606Zb0 enumC2606Zb1 = (EnumC2606Zb0) (nu2 instanceof NU1 ? null : nu2);
                    if (enumC2606Zb1 != null) {
                        enumC2606Zb0 = enumC2606Zb1;
                    } else {
                        enumC2606Zb0 = c6758p70.i;
                    }
                } else {
                    enumC2606Zb0 = c6758p70.i;
                }
                linkedHashMap.put(lValueOf, new C6758p70(c6758p70.a, c6758p70.b, c6758p70.c, c6758p70.d, c6758p70.e, c6758p70.f, c6758p70.g, enumC2167Uv2, enumC2606Zb0, c6758p70.j || jSONObject.optBoolean("consumed"), c6758p70.k));
            }
        }
        return AbstractC6552oM.q0(linkedHashMap.values());
    }
}
