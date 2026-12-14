package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import com.getmaya.android.automation.MayaAccessibilityService;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: sg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7709sg implements InterfaceC3035bC2 {
    public final Context a;
    public final List b = AbstractC6820pM.i("remember_app_name", "list_installed_apps", "forget_app_name");

    public C7709sg(Context context) {
        this.a = context;
    }

    @Override // defpackage.InterfaceC3035bC2
    public final List a() {
        return this.b;
    }

    @Override // defpackage.InterfaceC3035bC2
    public final Object b(String str, JSONObject jSONObject, InterfaceC4174fU interfaceC4174fU) {
        int iHashCode = str.hashCode();
        if (iHashCode != -1697235109) {
            if (iHashCode != -1177446952) {
                if (iHashCode == -974581765 && str.equals("forget_app_name")) {
                    return d(AbstractC5868ln2.s0(jSONObject.optString("spoken_name")).toString(), interfaceC4174fU);
                }
            } else if (str.equals("list_installed_apps")) {
                return h(AbstractC5868ln2.s0(jSONObject.optString("filter")).toString(), interfaceC4174fU);
            }
        } else if (str.equals("remember_app_name")) {
            return i(AbstractC0094Ax.j("spoken_name", jSONObject), AbstractC5868ln2.s0(jSONObject.optString("app")).toString(), interfaceC4174fU);
        }
        return AbstractC0094Ax.r("success", "message", "Unknown app tool: ".concat(str), false);
    }

    @Override // defpackage.InterfaceC3035bC2
    public final List c() {
        return AbstractC6820pM.i(C7854tC2.a("remember_app_name"), C7854tC2.a("list_installed_apps"), C7854tC2.a("forget_app_name"));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object d(String str, InterfaceC4174fU interfaceC4174fU) {
        C6370ng c6370ng;
        if (interfaceC4174fU instanceof C6370ng) {
            c6370ng = (C6370ng) interfaceC4174fU;
            int i = c6370ng.U;
            if ((i & Integer.MIN_VALUE) != 0) {
                c6370ng.U = i - Integer.MIN_VALUE;
            } else {
                c6370ng = new C6370ng(this, interfaceC4174fU);
            }
        } else {
            c6370ng = new C6370ng(this, interfaceC4174fU);
        }
        Object objH = c6370ng.S;
        XU xu = XU.O;
        int i2 = c6370ng.U;
        if (i2 == 0) {
            Gg3.i(objH);
            if (AbstractC8011tn2.o(str)) {
                return AbstractC0094Ax.r("success", "message", "Kaunsa naam bhoolna hai?", false);
            }
            C6102mg c6102mgG = g();
            c6370ng.R = str;
            c6370ng.U = 1;
            objH = AbstractC5030if3.h(AbstractC5651l00.b, new C3158bg(c6102mgG, null, str), c6370ng);
            if (objH == xu) {
                return xu;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = c6370ng.R;
            Gg3.i(objH);
        }
        return ((Boolean) objH).booleanValue() ? AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("'", str, "' wala naam hata diya. Ab dobara sikha sakte ho."), true) : AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("'", str, "' naam se kuch yaad hi nahi tha."), false);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object e(String str, InterfaceC4174fU interfaceC4174fU) {
        C6638og c6638og;
        if (interfaceC4174fU instanceof C6638og) {
            c6638og = (C6638og) interfaceC4174fU;
            int i = c6638og.U;
            if ((i & Integer.MIN_VALUE) != 0) {
                c6638og.U = i - Integer.MIN_VALUE;
            } else {
                c6638og = new C6638og(this, interfaceC4174fU);
            }
        } else {
            c6638og = new C6638og(this, interfaceC4174fU);
        }
        Object objG = c6638og.S;
        XU xu = XU.O;
        int i2 = c6638og.U;
        if (i2 == 0) {
            Gg3.i(objG);
            C6102mg c6102mgG = g();
            c6638og.R = str;
            c6638og.U = 1;
            objG = c6102mgG.g(str, c6638og);
            if (objG == xu) {
                return xu;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = c6638og.R;
            Gg3.i(objG);
        }
        AbstractC1901Sh abstractC1901Sh = (AbstractC1901Sh) objG;
        if (abstractC1901Sh instanceof C1589Ph) {
            return ((C1589Ph) abstractC1901Sh).a;
        }
        if (abstractC1901Sh instanceof C1485Oh) {
            return new NU1(new IllegalStateException(AbstractC6079mb1.f("'", str, "' se ek se zyada app match ho rahe hain: ", AbstractC6552oM.Q(((C1485Oh) abstractC1901Sh).a, ", ", null, null, C3673dc.Z, 30), ". User se poora naam pucho, phir dobara chalao.")));
        }
        if (abstractC1901Sh instanceof C1797Rh) {
            return new NU1(new IllegalStateException(AbstractC6079mb1.e("'", str, "' naam ka koi installed app nahi mila, isliye kuch yaad nahi rakha. list_installed_apps se dekho ki asli naam kya hai, ya user se app khol ke dikhane bolo aur bina app wale form me remember_app_name chalao.")));
        }
        throw new C6288nN();
    }

    /* JADX WARN: Code duplicated, block: B:102:0x018a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:103:? A[LOOP:0: B:86:0x0175->B:103:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:104:0x013e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:70:0x012e  */
    /* JADX WARN: Code duplicated, block: B:76:0x0143 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:77:0x0144  */
    /* JADX WARN: Code duplicated, block: B:79:0x015b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code duplicated, block: B:80:0x015c  */
    /* JADX WARN: Code duplicated, block: B:83:0x016d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:84:0x016e  */
    /* JADX WARN: Code duplicated, block: B:88:0x017b  */
    /* JADX WARN: Code duplicated, block: B:93:0x018f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:94:0x0190  */
    public final Object f(InterfaceC4174fU interfaceC4174fU) {
        C6906pg c6906pg;
        C7709sg c7709sg;
        String str;
        String str2;
        ActivityInfo activityInfo;
        String str3;
        C7709sg c7709sg2;
        Iterator it;
        Object next;
        C0854If c0854If;
        C6102mg c6102mgG;
        C7709sg c7709sg3;
        String str4;
        C0854If c0854If2;
        if (interfaceC4174fU instanceof C6906pg) {
            c6906pg = (C6906pg) interfaceC4174fU;
            int i = c6906pg.V;
            if ((i & Integer.MIN_VALUE) != 0) {
                c6906pg.V = i - Integer.MIN_VALUE;
            } else {
                c6906pg = new C6906pg(this, interfaceC4174fU);
            }
        } else {
            c6906pg = new C6906pg(this, interfaceC4174fU);
        }
        Object objA = c6906pg.T;
        XU xu = XU.O;
        int i2 = c6906pg.V;
        Object obj = null;
        if (i2 != 0) {
            if (i2 == 1) {
                c7709sg = (C7709sg) c6906pg.R;
                Gg3.i(objA);
            } else if (i2 == 2) {
                str3 = c6906pg.S;
                c7709sg2 = (C7709sg) c6906pg.R;
                Gg3.i(objA);
                it = ((Iterable) objA).iterator();
                do {
                    if (it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!AbstractC2894ag3.b(((C0854If) next).a, str3));
                c0854If = (C0854If) next;
                if (c0854If != null) {
                    return c0854If;
                }
                c6102mgG = c7709sg2.g();
                c6906pg.R = c7709sg2;
                c6906pg.S = str3;
                c6906pg.V = 3;
                if (AbstractC5030if3.h(AbstractC5651l00.b, new C5298jg(c6102mgG, null), c6906pg) == xu) {
                    return xu;
                }
                c7709sg3 = c7709sg2;
                C6102mg c6102mgG2 = c7709sg3.g();
                c6906pg.R = str3;
                c6906pg.S = null;
                c6906pg.V = 4;
                objA = c6102mgG2.b(c6906pg);
                if (objA == xu) {
                    return xu;
                }
                str4 = str3;
            } else if (i2 == 3) {
                str3 = c6906pg.S;
                c7709sg3 = (C7709sg) c6906pg.R;
                Gg3.i(objA);
                C6102mg c6102mgG3 = c7709sg3.g();
                c6906pg.R = str3;
                c6906pg.S = null;
                c6906pg.V = 4;
                objA = c6102mgG3.b(c6906pg);
                if (objA == xu) {
                    return xu;
                }
                str4 = str3;
            } else {
                if (i2 != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str4 = (String) c6906pg.R;
                Gg3.i(objA);
            }
            for (Object obj2 : (Iterable) objA) {
                if (AbstractC2894ag3.b(((C0854If) obj2).a, str4)) {
                    obj = obj2;
                    break;
                }
            }
            c0854If2 = (C0854If) obj;
            if (c0854If2 != null) {
                return c0854If2;
            }
            return new NU1(new IllegalStateException(AbstractC6079mb1.e("Jo screen pe hai (", str4, ") usko alag se khola nahi ja sakta. Wo app kholo jise naam dena hai, phir bolo.")));
        }
        Gg3.i(objA);
        C3775e c3775e = C3775e.a;
        c6906pg.R = this;
        c6906pg.V = 1;
        objA = C3775e.a.a(2500L, c6906pg);
        if (objA == xu) {
            return xu;
        }
        c7709sg = this;
        MayaAccessibilityService mayaAccessibilityService = (MayaAccessibilityService) objA;
        if (mayaAccessibilityService == null) {
            C3775e c3775e2 = C3775e.a;
            return new NU1(new IllegalStateException(C3775e.e(c7709sg.a)));
        }
        if (!AbstractC4510gi3.j(c7709sg.a)) {
            return new NU1(new IllegalStateException("Phone lock/band hai, to screen pe app dikh hi nahi rahi. Phone unlock karke wo app kholo, phir bolo."));
        }
        String strK = mayaAccessibilityService.k();
        String string = strK != null ? AbstractC5868ln2.s0(strK).toString() : null;
        if (string == null || AbstractC8011tn2.o(string)) {
            return new NU1(new IllegalStateException("Screen pe kaunsi app hai ye pata nahi chala. Ek baar app kholo aur phir bolo."));
        }
        Context context = c7709sg.a;
        if (string.equals(context.getPackageName())) {
            str = "Abhi Maya hi screen pe hai. Pehle wo app kholo jise naam dena hai, phir bolo.";
        } else if (string.equals("com.android.systemui") || string.equals("android")) {
            str = "Screen pe koi app nahi, system ka apna screen hai. App kholo phir bolo.";
        } else {
            try {
                ResolveInfo resolveInfoResolveActivity = context.getPackageManager().resolveActivity(new Intent("android.intent.action.MAIN").addCategory("android.intent.category.HOME"), 0);
                str2 = (resolveInfoResolveActivity == null || (activityInfo = resolveInfoResolveActivity.activityInfo) == null) ? null : activityInfo.packageName;
            } catch (Exception unused) {
            }
            str = string.equals(str2) ? "Ye to home screen hai. Wo app khol ke usme rehte hue bolo." : null;
        }
        if (str != null) {
            return new NU1(new IllegalStateException(str));
        }
        C6102mg c6102mgG4 = c7709sg.g();
        c6906pg.R = c7709sg;
        c6906pg.S = string;
        c6906pg.V = 2;
        Object objB = c6102mgG4.b(c6906pg);
        if (objB == xu) {
            return xu;
        }
        C7709sg c7709sg4 = c7709sg;
        str3 = string;
        objA = objB;
        c7709sg2 = c7709sg4;
        it = ((Iterable) objA).iterator();
        do {
            if (it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!AbstractC2894ag3.b(((C0854If) next).a, str3));
        c0854If = (C0854If) next;
        if (c0854If != null) {
            return c0854If;
        }
        c6102mgG = c7709sg2.g();
        c6906pg.R = c7709sg2;
        c6906pg.S = str3;
        c6906pg.V = 3;
        if (AbstractC5030if3.h(AbstractC5651l00.b, new C5298jg(c6102mgG, null), c6906pg) == xu) {
            return xu;
        }
        c7709sg3 = c7709sg2;
        C6102mg c6102mgG5 = c7709sg3.g();
        c6906pg.R = str3;
        c6906pg.S = null;
        c6906pg.V = 4;
        objA = c6102mgG5.b(c6906pg);
        if (objA == xu) {
            return xu;
        }
        str4 = str3;
        while (r12.hasNext()) {
            if (AbstractC2894ag3.b(((C0854If) obj2).a, str4)) {
                obj = obj2;
                break;
            }
        }
        c0854If2 = (C0854If) obj;
        if (c0854If2 != null) {
            return c0854If2;
        }
        return new NU1(new IllegalStateException(AbstractC6079mb1.e("Jo screen pe hai (", str4, ") usko alag se khola nahi ja sakta. Wo app kholo jise naam dena hai, phir bolo.")));
    }

    public final C6102mg g() {
        return C6102mg.m.H(this.a);
    }

    /* JADX WARN: Code duplicated, block: B:47:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:48:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:51:0x0122  */
    /* JADX WARN: Code duplicated, block: B:52:0x0130  */
    /* JADX WARN: Code duplicated, block: B:56:0x0138  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v1, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r13v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r13v3 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Iterable, java.util.List] */
    public final Object h(String str, InterfaceC4174fU interfaceC4174fU) {
        C7174qg c7174qg;
        String str2;
        C7709sg c7709sg;
        ?? arrayList;
        List list;
        String str3;
        String str4;
        ?? r3;
        String strI;
        String strG;
        if (interfaceC4174fU instanceof C7174qg) {
            c7174qg = (C7174qg) interfaceC4174fU;
            int i = c7174qg.X;
            if ((i & Integer.MIN_VALUE) != 0) {
                c7174qg.X = i - Integer.MIN_VALUE;
            } else {
                c7174qg = new C7174qg(this, interfaceC4174fU);
            }
        } else {
            c7174qg = new C7174qg(this, interfaceC4174fU);
        }
        Object objB = c7174qg.V;
        XU xu = XU.O;
        int i2 = c7174qg.X;
        if (i2 != 0) {
            if (i2 == 1) {
                str2 = (String) c7174qg.S;
                c7709sg = (C7709sg) c7174qg.R;
                Gg3.i(objB);
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                List list2 = c7174qg.U;
                str4 = c7174qg.T;
                list = (List) c7174qg.S;
                str3 = (String) c7174qg.R;
                Gg3.i(objB);
                r3 = list2;
            }
            List list3 = (List) objB;
            if (str4.length() == 0) {
                strI = AbstractC0094Ax.e(list.size(), " apps installed hain");
            } else {
                strI = AbstractC0094Ax.i("'", str3, "' se milte ", r3.size(), " app");
            }
            String strQ = AbstractC6552oM.Q(AbstractC6552oM.l0(r3, 60), "\n", null, null, C3673dc.a0, 30);
            if (r3.size() > 60) {
                strG = AbstractC1329Mu.g("\n… aur ", r3.size() - 60, " aur.");
            } else {
                strG = "";
            }
            return AbstractC0094Ax.r("success", "message", AbstractC1258Mc0.k(strI, ":\n", strQ, strG, list3.isEmpty() ? "" : "\n\nTumhare sikhaye naam: ".concat(AbstractC6552oM.Q(list3, ", ", null, null, C3673dc.b0, 30))), true);
        }
        Gg3.i(objB);
        C6102mg c6102mgG = g();
        c7174qg.R = this;
        str2 = str;
        c7174qg.S = str2;
        c7174qg.X = 1;
        objB = c6102mgG.b(c7174qg);
        if (objB == xu) {
            return xu;
        }
        c7709sg = this;
        List list4 = (List) objB;
        if (list4.isEmpty()) {
            return AbstractC0094Ax.r("success", "message", "App list abhi bani nahi hai. Thodi der baad try karo.", false);
        }
        String strA = AbstractC2213Vh.a(str2);
        if (strA.length() == 0) {
            arrayList = list4;
        } else {
            arrayList = new ArrayList();
            for (Object obj : list4) {
                C0854If c0854If = (C0854If) obj;
                Map map = AbstractC2213Vh.a;
                if (AbstractC5868ln2.x(AbstractC2213Vh.a(c0854If.b), strA, false) || AbstractC5868ln2.x(c0854If.a, strA, false)) {
                    arrayList.add(obj);
                }
            }
        }
        if (arrayList.isEmpty()) {
            return AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("'", str2, "' se milta koi app is phone pe nahi hai."), false);
        }
        C6102mg c6102mgG2 = c7709sg.g();
        c7174qg.R = str2;
        c7174qg.S = list4;
        c7174qg.T = strA;
        c7174qg.U = arrayList;
        c7174qg.X = 2;
        Object objH = c6102mgG2.h(c7174qg);
        if (objH == xu) {
            return xu;
        }
        list = list4;
        objB = objH;
        str3 = str2;
        str4 = strA;
        r3 = arrayList;
        List list5 = (List) objB;
        if (str4.length() == 0) {
            strI = AbstractC0094Ax.e(list.size(), " apps installed hain");
        } else {
            strI = AbstractC0094Ax.i("'", str3, "' se milte ", r3.size(), " app");
        }
        String strQ2 = AbstractC6552oM.Q(AbstractC6552oM.l0(r3, 60), "\n", null, null, C3673dc.a0, 30);
        if (r3.size() > 60) {
            strG = AbstractC1329Mu.g("\n… aur ", r3.size() - 60, " aur.");
        } else {
            strG = "";
        }
        return AbstractC0094Ax.r("success", "message", AbstractC1258Mc0.k(strI, ":\n", strQ2, strG, list5.isEmpty() ? "" : "\n\nTumhare sikhaye naam: ".concat(AbstractC6552oM.Q(list5, ", ", null, null, C3673dc.b0, 30))), true);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public final Object i(String str, String str2, InterfaceC4174fU interfaceC4174fU) {
        C7441rg c7441rg;
        Object objF;
        C7709sg c7709sg;
        String str3;
        C0854If c0854If;
        String str4 = str;
        if (interfaceC4174fU instanceof C7441rg) {
            c7441rg = (C7441rg) interfaceC4174fU;
            int i = c7441rg.V;
            if ((i & Integer.MIN_VALUE) != 0) {
                c7441rg.V = i - Integer.MIN_VALUE;
            } else {
                c7441rg = new C7441rg(this, interfaceC4174fU);
            }
        } else {
            c7441rg = new C7441rg(this, interfaceC4174fU);
        }
        Object obj = c7441rg.T;
        XU xu = XU.O;
        int i2 = c7441rg.V;
        if (i2 != 0) {
            if (i2 == 1 || i2 == 2) {
                str4 = (String) c7441rg.S;
                c7709sg = (C7709sg) c7441rg.R;
                Gg3.i(obj);
                objF = ((OU1) obj).O;
            } else {
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                c0854If = (C0854If) c7441rg.S;
                str3 = (String) c7441rg.R;
                Gg3.i(obj);
            }
            return AbstractC0094Ax.r("success", "message", AbstractC6079mb1.f("Yaad rakh liya: '", str3, "' matlab ", c0854If.b, ". Ab jab bhi bologe, seedha khol dungi."), true);
        }
        Gg3.i(obj);
        if (AbstractC8011tn2.o(str)) {
            return AbstractC0094Ax.r("success", "message", "Kaunsa naam yaad rakhna hai? spoken_name khaali hai.", false);
        }
        boolean z = !AbstractC8011tn2.o(str2);
        c7441rg.R = this;
        c7441rg.S = str4;
        if (z) {
            c7441rg.V = 1;
            objF = e(str2, c7441rg);
            if (objF == xu) {
                return xu;
            }
        } else {
            c7441rg.V = 2;
            objF = f(c7441rg);
            if (objF == xu) {
                return xu;
            }
        }
        c7709sg = this;
        Throwable thA = OU1.a(objF);
        if (thA != null) {
            String message = thA.getMessage();
            if (message == null) {
                message = "App pehchan nahi paayi.";
            }
            return AbstractC0094Ax.r("success", "message", message, false);
        }
        C0854If c0854If2 = (C0854If) objF;
        C6102mg c6102mgG = c7709sg.g();
        String str5 = c0854If2.a;
        c7441rg.R = str4;
        c7441rg.S = c0854If2;
        c7441rg.V = 3;
        if (AbstractC5030if3.h(AbstractC5651l00.b, new C4764hg(str4, str5, c6102mgG, c0854If2.b, null), c7441rg) == xu) {
            return xu;
        }
        str3 = str4;
        c0854If = c0854If2;
        return AbstractC0094Ax.r("success", "message", AbstractC6079mb1.f("Yaad rakh liya: '", str3, "' matlab ", c0854If.b, ". Ab jab bhi bologe, seedha khol dungi."), true);
    }
}
