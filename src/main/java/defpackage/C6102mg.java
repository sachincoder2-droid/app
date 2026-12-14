package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import java.io.File;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: mg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6102mg {
    public static final C6536oI m = new C6536oI(19);
    public static volatile C6102mg n;
    public final Context a;
    public final File b;
    public List e;
    public long g;
    public boolean h;
    public String i;
    public String j;
    public long k;
    public AbstractC2525Yh l;
    public final Object c = new Object();
    public final C3639dU d = AbstractC8746wY2.d(AbstractC1743Qt1.b(F63.b(), AbstractC5651l00.b));
    public final LinkedHashMap f = new LinkedHashMap();

    public C6102mg(Context context) {
        this.a = context;
        this.b = new File(context.getFilesDir(), "app_index.json");
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0062  */
    public static final List a(C6102mg c6102mg) {
        List listK0;
        Set setE;
        List list;
        Object nu1;
        String str;
        PackageManager packageManager = c6102mg.a.getPackageManager();
        try {
            List<ResolveInfo> listQueryIntentActivities = packageManager.queryIntentActivities(new Intent("android.intent.action.MAIN").addCategory("android.intent.category.LAUNCHER"), 0);
            ArrayList arrayList = new ArrayList();
            for (ResolveInfo resolveInfo : listQueryIntentActivities) {
                ActivityInfo activityInfo = resolveInfo.activityInfo;
                C0854If c0854If = null;
                String str2 = activityInfo != null ? activityInfo.packageName : null;
                if (str2 != null) {
                    try {
                        nu1 = resolveInfo.loadLabel(packageManager).toString();
                    } catch (Throwable th) {
                        nu1 = new NU1(th);
                    }
                    boolean z = nu1 instanceof NU1;
                    Object obj = nu1;
                    if (z) {
                        obj = null;
                    }
                    String str3 = (String) obj;
                    if (str3 == null) {
                        str = str2;
                    } else {
                        str = AbstractC8011tn2.o(str3) ^ true ? str3 : null;
                        if (str == null) {
                            str = str2;
                        }
                    }
                    c0854If = new C0854If(str2, str);
                }
                if (c0854If != null) {
                    arrayList.add(c0854If);
                }
            }
            HashSet hashSet = new HashSet();
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : arrayList) {
                if (hashSet.add(((C0854If) obj2).a)) {
                    arrayList2.add(obj2);
                }
            }
            listK0 = AbstractC6552oM.k0(arrayList2, new C8751wa(8));
        } catch (Exception e) {
            File file = AbstractC3806e6.a;
            PU1.f("APPS scan failed: ", e.getMessage());
            synchronized (c6102mg.c) {
                c6102mg.e();
                List list2 = c6102mg.e;
                if (list2 != null) {
                    return list2;
                }
                listK0 = Q50.O;
            }
        }
        if (listK0.isEmpty()) {
            synchronized (c6102mg.c) {
                c6102mg.e();
                list = c6102mg.e;
            }
            if (list != null) {
                return list;
            }
        }
        synchronized (c6102mg.c) {
            try {
                c6102mg.e();
                c6102mg.e = listK0;
                c6102mg.g = System.currentTimeMillis();
                Map map = AbstractC2213Vh.a;
                LinkedHashMap linkedHashMap = c6102mg.f;
                LinkedHashMap linkedHashMap2 = new LinkedHashMap(PU0.f(linkedHashMap.size()));
                for (Object obj3 : linkedHashMap.entrySet()) {
                    linkedHashMap2.put(((Map.Entry) obj3).getKey(), ((C2621Zf) ((Map.Entry) obj3).getValue()).b);
                }
                setE = AbstractC2213Vh.e(linkedHashMap2, listK0);
                Iterator it = setE.iterator();
                while (it.hasNext()) {
                    c6102mg.f.remove((String) it.next());
                }
                c6102mg.f();
            } catch (Throwable th2) {
                throw th2;
            }
        }
        File file2 = AbstractC3806e6.a;
        AbstractC3806e6.c("APPS scanned " + listK0.size() + " apps" + (setE.isEmpty() ? "" : AbstractC1329Mu.g(", dropped ", setE.size(), " alias(es) for uninstalled apps")));
        return listK0;
    }

    public final Object b(InterfaceC4174fU interfaceC4174fU) {
        return AbstractC5030if3.h(AbstractC5651l00.b, new C3425cg(this, null), interfaceC4174fU);
    }

    /* JADX WARN: Code duplicated, block: B:31:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:33:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:37:0x010e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:38:0x010f  */
    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    /* JADX WARN: Instruction removed from duplicated block: B:33:0x00c5, please report this as an issue */
    public final Object c(String str, String str2, long j, InterfaceC4174fU interfaceC4174fU) {
        C3693dg c3693dg;
        UH0 uh0;
        XU xu;
        Object objO;
        String str3;
        String str4;
        C6102mg c6102mg;
        long j2;
        Object objH;
        if (interfaceC4174fU instanceof C3693dg) {
            c3693dg = (C3693dg) interfaceC4174fU;
            int i = c3693dg.Y;
            if ((i & Integer.MIN_VALUE) != 0) {
                c3693dg.Y = i - Integer.MIN_VALUE;
            } else {
                c3693dg = new C3693dg(this, interfaceC4174fU);
            }
        } else {
            c3693dg = new C3693dg(this, interfaceC4174fU);
        }
        C3693dg c3693dg2 = c3693dg;
        Object objH2 = c3693dg2.W;
        XU xu2 = XU.O;
        int i2 = c3693dg2.Y;
        if (i2 != 0) {
            if (i2 == 1) {
                Gg3.i(objH2);
            }
            if (i2 != 2) {
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(objH2);
                return objH2;
            }
            j2 = c3693dg2.V;
            uh0 = c3693dg2.U;
            String str5 = c3693dg2.T;
            String str6 = c3693dg2.S;
            C6102mg c6102mg2 = c3693dg2.R;
            Gg3.i(objH2);
            str3 = str6;
            c6102mg = c6102mg2;
            objO = objH2;
            xu = xu2;
            str4 = str5;
            if (((AbstractC2525Yh) objO) instanceof C2421Xh) {
                uh0.getClass();
                if (UH0.c < j2) {
                    File file = AbstractC3806e6.a;
                    AbstractC3806e6.c("APPS gate model=\"" + AbstractC5868ln2.p0(30, str3) + "\" -> kept reason=older_words");
                    return new C2317Wh(1);
                }
            }
            String strD = UH0.d(uh0, 0L, 3);
            c3693dg2.R = null;
            c3693dg2.S = null;
            c3693dg2.T = null;
            c3693dg2.U = null;
            c3693dg2.Y = 3;
            c6102mg.getClass();
            objH = AbstractC5030if3.h(AbstractC5651l00.b, new C4496gg(strD, c6102mg, true, str3, str4, null), c3693dg2);
            if (objH == xu) {
                return xu;
            }
            return objH;
        }
        Gg3.i(objH2);
        uh0 = UH0.a;
        if (!Ki3.f0) {
            String strD2 = UH0.d(uh0, 0L, 3);
            c3693dg2.Y = 1;
            objH2 = AbstractC5030if3.h(AbstractC5651l00.b, new C4496gg(strD2, this, true, str, str2, null), c3693dg2);
            return objH2 == xu2 ? xu2 : objH2;
        }
        C3960eg c3960eg = new C3960eg(this, str, str2, null);
        C3673dc c3673dc = C3673dc.X;
        c3693dg2.R = this;
        c3693dg2.S = str;
        c3693dg2.T = str2;
        c3693dg2.U = uh0;
        c3693dg2.V = j;
        c3693dg2.Y = 2;
        xu = xu2;
        objO = Ki3.e0.O("open_app", j, c3960eg, c3673dc, (496 & 16) != 0 ? C8823wp2.l0 : null, C8823wp2.m0, Ki3.f0, 1500L, QF2.W, c3693dg2);
        if (objO == xu) {
            return xu;
        }
        str3 = str;
        str4 = str2;
        c6102mg = this;
        j2 = j;
        if (((AbstractC2525Yh) objO) instanceof C2421Xh) {
            uh0.getClass();
            if (UH0.c < j2) {
                File file2 = AbstractC3806e6.a;
                AbstractC3806e6.c("APPS gate model=\"" + AbstractC5868ln2.p0(30, str3) + "\" -> kept reason=older_words");
                return new C2317Wh(1);
            }
        }
        String strD3 = UH0.d(uh0, 0L, 3);
        c3693dg2.R = null;
        c3693dg2.S = null;
        c3693dg2.T = null;
        c3693dg2.U = null;
        c3693dg2.Y = 3;
        c6102mg.getClass();
        objH = AbstractC5030if3.h(AbstractC5651l00.b, new C4496gg(strD3, c6102mg, true, str3, str4, null), c3693dg2);
        if (objH == xu) {
            return xu;
        }
        return objH;
    }

    public final void d() {
        synchronized (this.c) {
            e();
            this.g = 0L;
        }
        AbstractC5030if3.f(this.d, null, 0, new C4228fg(this, null), 3);
    }

    public final void e() {
        LinkedHashMap linkedHashMap = this.f;
        if (this.h) {
            return;
        }
        this.h = true;
        try {
            String str = X53.b(this.b, C3673dc.Y).a;
            if (str == null) {
                return;
            }
            JSONObject jSONObject = new JSONObject(str);
            this.g = jSONObject.optLong("scanned_at");
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("apps");
            if (jSONArrayOptJSONArray != null) {
                ArrayList arrayList = new ArrayList(jSONArrayOptJSONArray.length());
                int length = jSONArrayOptJSONArray.length();
                for (int i = 0; i < length; i++) {
                    JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                    if (jSONObjectOptJSONObject != null) {
                        String strOptString = jSONObjectOptJSONObject.optString("p");
                        if (!AbstractC8011tn2.o(strOptString)) {
                            String strOptString2 = jSONObjectOptJSONObject.optString("l");
                            if (AbstractC8011tn2.o(strOptString2)) {
                                strOptString2 = strOptString;
                            }
                            arrayList.add(new C0854If(strOptString, strOptString2));
                        }
                    }
                }
                if (true ^ arrayList.isEmpty()) {
                    this.e = arrayList;
                }
            }
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("aliases");
            if (jSONObjectOptJSONObject2 != null) {
                Iterator<String> itKeys = jSONObjectOptJSONObject2.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject2.optJSONObject(next);
                    if (jSONObjectOptJSONObject3 != null) {
                        String strOptString3 = jSONObjectOptJSONObject3.optString("p");
                        if (!AbstractC8011tn2.o(strOptString3)) {
                            String strOptString4 = jSONObjectOptJSONObject3.optString("l");
                            linkedHashMap.put(next, new C2621Zf(jSONObjectOptJSONObject3.optInt("n"), jSONObjectOptJSONObject3.optLong("at"), next, strOptString3, AbstractC8011tn2.o(strOptString4) ? strOptString3 : strOptString4));
                        }
                    }
                }
            }
        } catch (Exception e) {
            File file = AbstractC3806e6.a;
            PU1.f("APPS index unreadable, starting fresh: ", e.getMessage());
            this.e = null;
            linkedHashMap.clear();
            this.g = 0L;
        }
    }

    public final void f() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("v", 1);
            jSONObject.put("scanned_at", this.g);
            JSONArray jSONArray = new JSONArray();
            List<C0854If> list = this.e;
            if (list != null) {
                for (C0854If c0854If : list) {
                    jSONArray.put(new JSONObject().put("p", c0854If.a).put("l", c0854If.b));
                }
            }
            jSONObject.put("apps", jSONArray);
            JSONObject jSONObject2 = new JSONObject();
            for (C2621Zf c2621Zf : this.f.values()) {
                jSONObject2.put(c2621Zf.a, new JSONObject().put("p", c2621Zf.b).put("l", c2621Zf.c).put("at", c2621Zf.d).put("n", c2621Zf.e));
            }
            jSONObject.put("aliases", jSONObject2);
            if (Bb3.o(this.b, jSONObject.toString())) {
                return;
            }
            AbstractC3806e6.c("APPS index not saved");
        } catch (Exception e) {
            File file = AbstractC3806e6.a;
            PU1.f("APPS index not saved: ", e.getMessage());
        }
    }

    public final Object g(String str, AbstractC4710hU abstractC4710hU) {
        return AbstractC5030if3.h(AbstractC5651l00.b, new C5566kg(this, null, str), abstractC4710hU);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object h(InterfaceC4174fU interfaceC4174fU) {
        C5834lg c5834lg;
        C6102mg c6102mg;
        List listK0;
        if (interfaceC4174fU instanceof C5834lg) {
            c5834lg = (C5834lg) interfaceC4174fU;
            int i = c5834lg.U;
            if ((i & Integer.MIN_VALUE) != 0) {
                c5834lg.U = i - Integer.MIN_VALUE;
            } else {
                c5834lg = new C5834lg(this, interfaceC4174fU);
            }
        } else {
            c5834lg = new C5834lg(this, interfaceC4174fU);
        }
        Object obj = c5834lg.S;
        XU xu = XU.O;
        int i2 = c5834lg.U;
        if (i2 == 0) {
            Gg3.i(obj);
            c5834lg.R = this;
            c5834lg.U = 1;
            if (b(c5834lg) == xu) {
                return xu;
            }
            c6102mg = this;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c6102mg = c5834lg.R;
            Gg3.i(obj);
        }
        synchronized (c6102mg.c) {
            listK0 = AbstractC6552oM.k0(c6102mg.f.values(), new C8751wa(9));
        }
        return listK0;
    }
}
