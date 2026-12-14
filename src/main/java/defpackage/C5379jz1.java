package defpackage;

import android.app.KeyguardManager;
import android.content.Context;
import android.content.SharedPreferences;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityWindowInfo;
import com.getmaya.android.automation.MayaAccessibilityService;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: renamed from: jz1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5379jz1 {
    public static final C5379jz1 a = new C5379jz1();
    public static final List b = AbstractC6820pM.i("lockpatternview", "lockpattern", "pattern_view", "patternview");
    public static final List c = AbstractC6820pM.i("systemui", "keyguard");

    /* JADX WARN: Code duplicated, block: B:54:0x00bd A[EDGE_INSN: B:54:0x00bd->B:55:0x00be BREAK  A[LOOP:2: B:49:0x00a9->B:140:?]] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18, types: [java.util.ArrayList] */
    public static C3773dz1 a(MayaAccessibilityService mayaAccessibilityService) {
        Object nu1;
        Object nu2;
        ArrayList arrayList;
        Object nu3;
        CharSequence packageName;
        boolean z;
        Object next;
        String string;
        ?? arrayList2;
        Object nu4;
        Q50 q50 = Q50.O;
        C9632zr c9632zrK = mayaAccessibilityService.K();
        if (c9632zrK.i()) {
            return null;
        }
        try {
            List<AccessibilityWindowInfo> windows = mayaAccessibilityService.getWindows();
            if (windows != null) {
                arrayList2 = new ArrayList();
                Iterator it = windows.iterator();
                while (it.hasNext()) {
                    try {
                        nu4 = ((AccessibilityWindowInfo) it.next()).getRoot();
                    } catch (Throwable th) {
                        nu4 = new NU1(th);
                    }
                    if (nu4 instanceof NU1) {
                        nu4 = null;
                    }
                    AccessibilityNodeInfo accessibilityNodeInfo = (AccessibilityNodeInfo) nu4;
                    if (accessibilityNodeInfo != null) {
                        arrayList2.add(accessibilityNodeInfo);
                    }
                }
            } else {
                arrayList2 = 0;
            }
            if (arrayList2 == 0) {
                arrayList2 = q50;
            }
            nu1 = AbstractC6552oM.C(AbstractC6552oM.c0(AbstractC6820pM.j(mayaAccessibilityService.getRootInActiveWindow()), arrayList2));
        } catch (Throwable th2) {
            nu1 = new NU1(th2);
        }
        if (nu1 instanceof NU1) {
            nu1 = q50;
        }
        List<AccessibilityNodeInfo> list = (List) nu1;
        if (list.isEmpty()) {
            return null;
        }
        ArrayList arrayList3 = new ArrayList(1);
        for (AccessibilityNodeInfo accessibilityNodeInfo2 : list) {
            CharSequence packageName2 = accessibilityNodeInfo2.getPackageName();
            if (packageName2 != null && (string = packageName2.toString()) != null) {
                String lowerCase = string.toLowerCase(Locale.ROOT);
                List list2 = c;
                if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                    Iterator it2 = list2.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            z = false;
                            break;
                        }
                        if (AbstractC5868ln2.x(lowerCase, (String) it2.next(), false)) {
                            z = true;
                            break;
                        }
                    }
                } else {
                    z = false;
                    break;
                }
            } else {
                z = false;
                break;
            }
            ArrayList arrayList4 = new ArrayList(1);
            d(accessibilityNodeInfo2, new BS(mayaAccessibilityService, c9632zrK, arrayList4, z, arrayList3, 3));
            ArrayList arrayList5 = new ArrayList();
            for (Object obj : arrayList4) {
                C3773dz1 c3773dz1 = (C3773dz1) obj;
                if (c3773dz1.c() && c3773dz1.a() <= 0.75f) {
                    arrayList5.add(obj);
                }
            }
            Iterator it3 = arrayList5.iterator();
            if (it3.hasNext()) {
                next = it3.next();
                if (it3.hasNext()) {
                    C3773dz1 c3773dz2 = (C3773dz1) next;
                    float fA = c3773dz2.a() * c3773dz2.b();
                    do {
                        Object next2 = it3.next();
                        C3773dz1 c3773dz3 = (C3773dz1) next2;
                        float fA2 = c3773dz3.a() * c3773dz3.b();
                        if (Float.compare(fA, fA2) > 0) {
                            next = next2;
                            fA = fA2;
                        }
                    } while (it3.hasNext());
                }
            } else {
                next = null;
            }
            C3773dz1 c3773dz4 = (C3773dz1) next;
            if (c3773dz4 != null) {
                return c3773dz4;
            }
        }
        C3773dz1 c3773dz5 = (C3773dz1) AbstractC6552oM.K(arrayList3);
        if (c3773dz5 != null) {
            AbstractC3806e6.c("PATTERN grid guessed from shape");
            return c3773dz5;
        }
        File file = AbstractC3806e6.a;
        try {
            List<AccessibilityWindowInfo> windows2 = mayaAccessibilityService.getWindows();
            if (windows2 != null) {
                arrayList = new ArrayList();
                Iterator it4 = windows2.iterator();
                while (it4.hasNext()) {
                    try {
                        AccessibilityNodeInfo root = ((AccessibilityWindowInfo) it4.next()).getRoot();
                        nu3 = (root == null || (packageName = root.getPackageName()) == null) ? null : packageName.toString();
                    } catch (Throwable th3) {
                        nu3 = new NU1(th3);
                    }
                    if (nu3 instanceof NU1) {
                        nu3 = null;
                    }
                    String str = (String) nu3;
                    if (str != null) {
                        arrayList.add(str);
                    }
                }
            } else {
                arrayList = null;
            }
            List list3 = arrayList == null ? q50 : arrayList;
            nu2 = list3.isEmpty() ? "none" : AbstractC6552oM.Q(list3, ", ", null, null, null, 62);
        } catch (Throwable th4) {
            nu2 = new NU1(th4);
        }
        if (nu2 instanceof NU1) {
            nu2 = "unreadable";
        }
        AbstractC3806e6.c("PATTERN no grid — windows: ".concat((String) nu2));
        return null;
    }

    public static void d(AccessibilityNodeInfo accessibilityNodeInfo, BS bs) {
        Object nu1;
        if (accessibilityNodeInfo == null) {
            return;
        }
        bs.k(accessibilityNodeInfo);
        int childCount = accessibilityNodeInfo.getChildCount();
        for (int i = 0; i < childCount; i++) {
            try {
                nu1 = accessibilityNodeInfo.getChild(i);
            } catch (Throwable th) {
                nu1 = new NU1(th);
            }
            if (nu1 instanceof NU1) {
                nu1 = null;
            }
            d((AccessibilityNodeInfo) nu1, bs);
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0019  */
    public final Object b(MayaAccessibilityService mayaAccessibilityService, ArrayList arrayList, long j, InterfaceC4174fU interfaceC4174fU) {
        C4577gz1 c4577gz1;
        long j2;
        boolean zBooleanValue;
        if (interfaceC4174fU instanceof C4577gz1) {
            c4577gz1 = (C4577gz1) interfaceC4174fU;
            int i = c4577gz1.U;
            if ((i & Integer.MIN_VALUE) != 0) {
                c4577gz1.U = i - Integer.MIN_VALUE;
            } else {
                c4577gz1 = new C4577gz1(this, interfaceC4174fU);
            }
        } else {
            c4577gz1 = new C4577gz1(this, interfaceC4174fU);
        }
        C4577gz1 c4577gz2 = c4577gz1;
        Object objQ = c4577gz2.S;
        XU xu = XU.O;
        int i2 = c4577gz2.U;
        if (i2 == 0) {
            Gg3.i(objQ);
            C4845hz1 c4845hz1 = new C4845hz1(mayaAccessibilityService, arrayList, j, null);
            c4577gz2.getClass();
            c4577gz2.R = j;
            c4577gz2.U = 1;
            objQ = AbstractC6885pb3.q(j + 3000, c4845hz1, c4577gz2);
            if (objQ == xu) {
                return xu;
            }
            j2 = j;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j2 = c4577gz2.R;
            Gg3.i(objQ);
        }
        Boolean bool = (Boolean) objQ;
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            File file = AbstractC3806e6.a;
            AbstractC0094Ax.t(j2, "PATTERN gesture callback never came (", "ms stroke)");
            zBooleanValue = false;
        }
        return Boolean.valueOf(zBooleanValue);
    }

    /* JADX WARN: Code duplicated, block: B:78:0x01ef  */
    /* JADX WARN: Code duplicated, block: B:7:0x001a  */
    /* JADX WARN: Code duplicated, block: B:80:0x01f7  */
    /* JADX WARN: Code duplicated, block: B:82:0x0204 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:85:0x020f A[Catch: Exception -> 0x0223, TryCatch #0 {Exception -> 0x0223, blocks: (B:83:0x0205, B:85:0x020f, B:88:0x0216), top: B:96:0x0205 }] */
    /* JADX WARN: Code duplicated, block: B:86:0x0213  */
    public final Enum c(Context context, InterfaceC4174fU interfaceC4174fU) {
        C5111iz1 c5111iz1;
        C5379jz1 c5379jz1;
        C3773dz1 c3773dz1E;
        KeyguardManager keyguardManager;
        Object systemService;
        KeyguardManager keyguardManager2;
        Context context2 = context;
        if (interfaceC4174fU instanceof C5111iz1) {
            c5111iz1 = (C5111iz1) interfaceC4174fU;
            int i = c5111iz1.V;
            if ((i & Integer.MIN_VALUE) != 0) {
                c5111iz1.V = i - Integer.MIN_VALUE;
            } else {
                c5111iz1 = new C5111iz1(this, interfaceC4174fU);
            }
        } else {
            c5111iz1 = new C5111iz1(this, interfaceC4174fU);
        }
        Object objA = c5111iz1.T;
        XU xu = XU.O;
        int i2 = c5111iz1.V;
        EG0 eg0 = EG0.P;
        C4309fz1 c4309fz1 = C4309fz1.a;
        if (i2 == 0) {
            Gg3.i(objA);
            if (C4309fz1.i(context) && c4309fz1.a(context2) && c4309fz1.k(context2) && c4309fz1.f(context2)) {
                if (c4309fz1.j(context2)) {
                    return EG0.Q;
                }
                C3775e c3775e = C3775e.a;
                c5111iz1.R = this;
                c5111iz1.S = context2;
                c5111iz1.V = 1;
                objA = C3775e.a.a(2500L, c5111iz1);
                if (objA == xu) {
                    return xu;
                }
                c5379jz1 = this;
            }
            return eg0;
        }
        if (i2 == 1) {
            context2 = c5111iz1.S;
            c5379jz1 = (C5379jz1) c5111iz1.R;
            Gg3.i(objA);
        } else if (i2 == 2) {
            context2 = (Context) c5111iz1.R;
            Gg3.i(objA);
            keyguardManager = null;
            if (!((Boolean) objA).booleanValue()) {
                AbstractC3806e6.c("PATTERN gesture not delivered");
                return EG0.T;
            }
            c5111iz1.R = context2;
            c5111iz1.V = 3;
            if (R03.b(900L, c5111iz1) == xu) {
                return xu;
            }
        } else {
            if (i2 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            context2 = (Context) c5111iz1.R;
            Gg3.i(objA);
            keyguardManager = null;
        }
        try {
            systemService = context2.getSystemService("keyguard");
            if (systemService instanceof KeyguardManager) {
                keyguardManager2 = (KeyguardManager) systemService;
            } else {
                keyguardManager2 = keyguardManager;
            }
            if (keyguardManager2 != null && keyguardManager2.isKeyguardLocked()) {
                c4309fz1.m(context2);
                return EG0.U;
            }
        } catch (Exception unused) {
        }
        c4309fz1.n(context2);
        AbstractC3806e6.c("PATTERN unlocked");
        return EG0.O;
        MayaAccessibilityService mayaAccessibilityService = (MayaAccessibilityService) objA;
        if (mayaAccessibilityService == null) {
            return EG0.R;
        }
        C9632zr c9632zrK = mayaAccessibilityService.K();
        boolean zI = c9632zrK.i();
        EG0 eg1 = EG0.S;
        if (zI) {
            return eg1;
        }
        c5379jz1.getClass();
        SharedPreferences sharedPreferencesR = c4309fz1.r(context2);
        if (!(!((sharedPreferencesR == null || sharedPreferencesR.getBoolean("auto_grid", true)) ? false : true)) || (c3773dz1E = a(mayaAccessibilityService)) == null) {
            c3773dz1E = c4309fz1.e(context2);
            if (!c3773dz1E.c()) {
                c3773dz1E = null;
            }
        } else {
            File file = AbstractC3806e6.a;
            AbstractC3806e6.c("PATTERN grid detected " + c3773dz1E);
        }
        if (c3773dz1E == null) {
            return eg1;
        }
        List listO = c4309fz1.o(context2);
        if (P53.c(listO) == null) {
            int iG = c9632zrK.g();
            int iF = c9632zrK.f();
            ArrayList<C4041ez1> arrayList = new ArrayList(AbstractC7088qM.r(listO, 10));
            Iterator it = listO.iterator();
            while (it.hasNext()) {
                int iIntValue = ((Number) it.next()).intValue();
                arrayList.add(new C4041ez1(((((((iIntValue % 3) * 2) + 1) / 6.0f) * c3773dz1E.b()) + c3773dz1E.a) * iG, ((((((iIntValue / 3) * 2) + 1) / 6.0f) * c3773dz1E.a()) + c3773dz1E.b) * iF));
            }
            ArrayList arrayList2 = new ArrayList(AbstractC7088qM.r(arrayList, 10));
            for (C4041ez1 c4041ez1 : arrayList) {
                arrayList2.add(new C5911ly1(new Float(c4041ez1.a), new Float(c4041ez1.b)));
            }
            SharedPreferences sharedPreferencesR2 = c4309fz1.r(context2);
            long jF = AbstractC9316yf3.f(Math.max(420L, ((long) Math.max(listO.size() - 1, 1)) * ((long) AbstractC9316yf3.i(AbstractC9316yf3.i(sharedPreferencesR2 != null ? sharedPreferencesR2.getInt("segment_ms", 150) : 150, 80, 400), 80, 400))), 6000L);
            File file2 = AbstractC3806e6.a;
            int size = listO.size();
            StringBuilder sb = new StringBuilder("PATTERN draw ");
            sb.append(size);
            sb.append(" dots in ");
            sb.append(jF);
            AbstractC0094Ax.y(sb, "ms");
            c5111iz1.R = context2;
            keyguardManager = null;
            c5111iz1.S = null;
            c5111iz1.V = 2;
            objA = c5379jz1.b(mayaAccessibilityService, arrayList2, jF, c5111iz1);
            if (objA == xu) {
                return xu;
            }
            if (!((Boolean) objA).booleanValue()) {
                AbstractC3806e6.c("PATTERN gesture not delivered");
                return EG0.T;
            }
            c5111iz1.R = context2;
            c5111iz1.V = 3;
            if (R03.b(900L, c5111iz1) == xu) {
                return xu;
            }
            systemService = context2.getSystemService("keyguard");
            if (systemService instanceof KeyguardManager) {
                keyguardManager2 = (KeyguardManager) systemService;
            } else {
                keyguardManager2 = keyguardManager;
            }
            if (keyguardManager2 != null) {
                c4309fz1.m(context2);
                return EG0.U;
            }
            c4309fz1.n(context2);
            AbstractC3806e6.c("PATTERN unlocked");
            return EG0.O;
        }
        return eg0;
    }
}
