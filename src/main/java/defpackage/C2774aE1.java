package defpackage;

import android.app.KeyguardManager;
import android.content.Context;
import android.view.accessibility.AccessibilityNodeInfo;
import com.getmaya.android.automation.MayaAccessibilityService;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: renamed from: aE1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2774aE1 {
    public static final C2774aE1 a = new C2774aE1();

    public static AccessibilityNodeInfo a(MayaAccessibilityService mayaAccessibilityService, int i) {
        List list = BD1.a;
        List listI = AbstractC6820pM.i(AbstractC6494o8.j("com.android.systemui:id/key", i), AbstractC6494o8.j("id/key", i));
        Y42 y42C = AbstractC2734a52.c(new XD1(mayaAccessibilityService, null));
        while (y42C.hasNext()) {
            AccessibilityNodeInfo accessibilityNodeInfo = (AccessibilityNodeInfo) y42C.next();
            String viewIdResourceName = accessibilityNodeInfo.getViewIdResourceName();
            if (viewIdResourceName != null && !listI.isEmpty()) {
                Iterator it = listI.iterator();
                while (it.hasNext()) {
                    if (AbstractC8011tn2.l(viewIdResourceName, (String) it.next(), true)) {
                        return accessibilityNodeInfo;
                    }
                }
            }
        }
        Y42 y42C2 = AbstractC2734a52.c(new XD1(mayaAccessibilityService, null));
        while (y42C2.hasNext()) {
            AccessibilityNodeInfo accessibilityNodeInfo2 = (AccessibilityNodeInfo) y42C2.next();
            if (accessibilityNodeInfo2.isClickable()) {
                List list2 = BD1.a;
                mayaAccessibilityService.getClass();
                String strA = MayaAccessibilityService.A(accessibilityNodeInfo2);
                if (i >= 0 && i < 10) {
                    String string = AbstractC5868ln2.s0(strA).toString();
                    if (string == null) {
                        string = "";
                    }
                    if (string.length() != 0 && Character.digit(string.charAt(0), 10) == i && (string.length() == 1 || Qg3.j(string.charAt(1)))) {
                        return accessibilityNodeInfo2;
                    }
                }
            }
        }
        return null;
    }

    public static boolean b(MayaAccessibilityService mayaAccessibilityService, AccessibilityNodeInfo accessibilityNodeInfo) {
        Object nu1;
        Object next;
        Object nu2;
        try {
            accessibilityNodeInfo.refresh();
        } catch (Throwable unused) {
        }
        try {
            nu1 = Boolean.valueOf(accessibilityNodeInfo.performAction(16));
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        Object obj = Boolean.FALSE;
        if (nu1 instanceof NU1) {
            nu1 = obj;
        }
        if (((Boolean) nu1).booleanValue()) {
            return true;
        }
        Iterator it = Z42.m(Z42.h(accessibilityNodeInfo, C3836eC1.i0), 3).iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!((AccessibilityNodeInfo) next).isClickable());
        AccessibilityNodeInfo accessibilityNodeInfo2 = (AccessibilityNodeInfo) next;
        if (accessibilityNodeInfo2 != null) {
            try {
                nu2 = Boolean.valueOf(accessibilityNodeInfo2.performAction(16));
            } catch (Throwable th2) {
                nu2 = new NU1(th2);
            }
            Object obj2 = Boolean.FALSE;
            if (nu2 instanceof NU1) {
                nu2 = obj2;
            }
            if (((Boolean) nu2).booleanValue()) {
                return true;
            }
        }
        return mayaAccessibilityService.W(accessibilityNodeInfo);
    }

    /* JADX WARN: Code duplicated, block: B:104:0x0228  */
    /* JADX WARN: Code duplicated, block: B:108:0x0247  */
    /* JADX WARN: Code duplicated, block: B:109:0x024e  */
    /* JADX WARN: Code duplicated, block: B:111:0x0251  */
    /* JADX WARN: Code duplicated, block: B:119:0x0265  */
    /* JADX WARN: Code duplicated, block: B:121:0x026b  */
    /* JADX WARN: Code duplicated, block: B:123:0x0280 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:126:0x0289 A[Catch: Exception -> 0x029d, TryCatch #0 {Exception -> 0x029d, blocks: (B:124:0x0281, B:126:0x0289, B:129:0x0290), top: B:142:0x0281 }] */
    /* JADX WARN: Code duplicated, block: B:127:0x028d  */
    /* JADX WARN: Code duplicated, block: B:146:0x0218 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:147:0x01f3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:148:0x0200 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:150:0x0263 A[EDGE_INSN: B:150:0x0263->B:118:0x0263 BREAK  A[LOOP:0: B:86:0x01e1->B:151:0x01e1, LOOP_LABEL: LOOP:0: B:86:0x01e1->B:151:0x01e1], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:152:0x01e1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:155:? A[LOOP:1: B:96:0x0204->B:155:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:156:0x0262 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:157:0x0234 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:158:0x0259 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:161:0x0222 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:162:0x0222 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:164:0x0188 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:165:0x01a5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:167:0x0163 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:61:0x014b  */
    /* JADX WARN: Code duplicated, block: B:65:0x0182  */
    /* JADX WARN: Code duplicated, block: B:69:0x0190  */
    /* JADX WARN: Code duplicated, block: B:72:0x01a6 A[LOOP:3: B:59:0x0145->B:72:0x01a6, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:75:0x01bc A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:76:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:79:0x01c7 A[Catch: Exception -> 0x02a6, TryCatch #1 {Exception -> 0x02a6, blocks: (B:77:0x01bf, B:79:0x01c7, B:82:0x01cd), top: B:144:0x01bf }] */
    /* JADX WARN: Code duplicated, block: B:7:0x001a  */
    /* JADX WARN: Code duplicated, block: B:80:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:82:0x01cd A[Catch: Exception -> 0x02a6, TRY_LEAVE, TryCatch #1 {Exception -> 0x02a6, blocks: (B:77:0x01bf, B:79:0x01c7, B:82:0x01cd), top: B:144:0x01bf }] */
    /* JADX WARN: Code duplicated, block: B:88:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:92:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:98:0x020a  */
    public final Enum c(Context context, InterfaceC4174fU interfaceC4174fU) {
        YD1 yd1;
        C2774aE1 c2774aE1;
        Context context2;
        MayaAccessibilityService mayaAccessibilityService;
        C2774aE1 c2774aE2;
        int i;
        Iterator it;
        MayaAccessibilityService mayaAccessibilityService2;
        Context context3;
        int i2;
        int iIntValue;
        AccessibilityNodeInfo accessibilityNodeInfoA;
        Object systemService;
        KeyguardManager keyguardManager;
        Y42 y42C;
        Y42 y42C2;
        AccessibilityNodeInfo accessibilityNodeInfo;
        String string;
        String lowerCase;
        KeyguardManager keyguardManager2;
        String viewIdResourceName;
        List list;
        Iterator it2;
        Object systemService2;
        KeyguardManager keyguardManager3;
        Context context4 = context;
        if (interfaceC4174fU instanceof YD1) {
            yd1 = (YD1) interfaceC4174fU;
            int i3 = yd1.Y;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                yd1.Y = i3 - Integer.MIN_VALUE;
            } else {
                yd1 = new YD1(this, interfaceC4174fU);
            }
        } else {
            yd1 = new YD1(this, interfaceC4174fU);
        }
        Object objA = yd1.W;
        XU xu = XU.O;
        int i4 = yd1.Y;
        EG0 eg0 = EG0.O;
        EG0 eg1 = EG0.T;
        EG0 eg2 = EG0.P;
        C4309fz1 c4309fz1 = C4309fz1.a;
        if (i4 != 0) {
            if (i4 == 1) {
                context4 = yd1.S;
                c2774aE1 = (C2774aE1) yd1.R;
                Gg3.i(objA);
            } else {
                if (i4 == 2) {
                    int i5 = yd1.V;
                    it = yd1.U;
                    MayaAccessibilityService mayaAccessibilityService3 = yd1.T;
                    context2 = yd1.S;
                    C2774aE1 c2774aE3 = (C2774aE1) yd1.R;
                    Gg3.i(objA);
                    i = i5;
                    mayaAccessibilityService = mayaAccessibilityService3;
                    c2774aE2 = c2774aE3;
                    while (it.hasNext()) {
                        i2 = i + 1;
                        iIntValue = ((Number) it.next()).intValue();
                        c2774aE2.getClass();
                        accessibilityNodeInfoA = a(mayaAccessibilityService, iIntValue);
                        if (accessibilityNodeInfoA == null) {
                            File file = AbstractC3806e6.a;
                            AbstractC3806e6.c("PIN key " + iIntValue + " not found at position " + i2 + " — aborting");
                            return eg1;
                        }
                        if (!b(mayaAccessibilityService, accessibilityNodeInfoA)) {
                            File file2 = AbstractC3806e6.a;
                            AbstractC0094Ax.u("PIN key ", iIntValue, " would not press — aborting");
                            return eg1;
                        }
                        yd1.R = c2774aE2;
                        yd1.S = context2;
                        yd1.T = mayaAccessibilityService;
                        yd1.U = it;
                        yd1.V = i2;
                        yd1.Y = 2;
                        if (R03.b(90L, yd1) == xu) {
                            return xu;
                        }
                        i = i2;
                    }
                    yd1.R = c2774aE2;
                    yd1.S = context2;
                    yd1.T = mayaAccessibilityService;
                    yd1.U = null;
                    yd1.Y = 3;
                    if (R03.b(600L, yd1) == xu) {
                        return xu;
                    }
                    mayaAccessibilityService2 = mayaAccessibilityService;
                    context3 = context2;
                    systemService = context3.getSystemService("keyguard");
                    if (systemService instanceof KeyguardManager) {
                        keyguardManager = (KeyguardManager) systemService;
                    } else {
                        keyguardManager = null;
                    }
                    if (keyguardManager != null) {
                        c2774aE2.getClass();
                        y42C = AbstractC2734a52.c(new XD1(mayaAccessibilityService2, null));
                        loop0: while (true) {
                            if (!y42C.hasNext()) {
                                y42C2 = AbstractC2734a52.c(new XD1(mayaAccessibilityService2, null));
                                while (true) {
                                    if (!y42C2.hasNext()) {
                                        accessibilityNodeInfo = null;
                                        break;
                                    }
                                    accessibilityNodeInfo = (AccessibilityNodeInfo) y42C2.next();
                                    if (accessibilityNodeInfo.isClickable()) {
                                        List list2 = BD1.a;
                                        mayaAccessibilityService2.getClass();
                                        string = AbstractC5868ln2.s0(MayaAccessibilityService.A(accessibilityNodeInfo)).toString();
                                        if (string != null) {
                                            lowerCase = string.toLowerCase(Locale.ROOT);
                                        } else {
                                            lowerCase = null;
                                        }
                                        if (lowerCase == null) {
                                            lowerCase = "";
                                        }
                                        if (lowerCase.length() <= 0) {
                                            continue;
                                        }
                                    }
                                }
                            } else {
                                accessibilityNodeInfo = (AccessibilityNodeInfo) y42C.next();
                                viewIdResourceName = accessibilityNodeInfo.getViewIdResourceName();
                                if (viewIdResourceName != null) {
                                    list = BD1.a;
                                    if (list instanceof Collection) {
                                    }
                                    it2 = list.iterator();
                                    while (it2.hasNext()) {
                                        if (AbstractC8011tn2.l(viewIdResourceName, (String) it2.next(), true)) {
                                            break loop0;
                                            break loop0;
                                        }
                                    }
                                }
                            }
                        }
                        if (accessibilityNodeInfo == null) {
                            AbstractC3806e6.c("PIN entered but no confirm key found");
                            return eg1;
                        }
                        b(mayaAccessibilityService2, accessibilityNodeInfo);
                        yd1.R = context3;
                        keyguardManager2 = null;
                        yd1.S = null;
                        yd1.T = null;
                        yd1.Y = 4;
                        if (R03.b(900L, yd1) == xu) {
                            return xu;
                        }
                    }
                    c4309fz1.n(context3);
                    AbstractC3806e6.c("PIN unlocked (auto-confirm)");
                    return eg0;
                }
                if (i4 == 3) {
                    MayaAccessibilityService mayaAccessibilityService4 = yd1.T;
                    Context context5 = yd1.S;
                    c2774aE2 = (C2774aE1) yd1.R;
                    Gg3.i(objA);
                    mayaAccessibilityService2 = mayaAccessibilityService4;
                    context3 = context5;
                    try {
                        systemService = context3.getSystemService("keyguard");
                        if (systemService instanceof KeyguardManager) {
                            keyguardManager = (KeyguardManager) systemService;
                        } else {
                            keyguardManager = null;
                        }
                        if (keyguardManager != null && keyguardManager.isKeyguardLocked()) {
                            c2774aE2.getClass();
                            y42C = AbstractC2734a52.c(new XD1(mayaAccessibilityService2, null));
                            loop0: while (true) {
                                if (!y42C.hasNext()) {
                                    y42C2 = AbstractC2734a52.c(new XD1(mayaAccessibilityService2, null));
                                    while (true) {
                                        if (!y42C2.hasNext()) {
                                            accessibilityNodeInfo = null;
                                            break;
                                        }
                                        accessibilityNodeInfo = (AccessibilityNodeInfo) y42C2.next();
                                        if (accessibilityNodeInfo.isClickable()) {
                                            List list3 = BD1.a;
                                            mayaAccessibilityService2.getClass();
                                            string = AbstractC5868ln2.s0(MayaAccessibilityService.A(accessibilityNodeInfo)).toString();
                                            if (string != null) {
                                                lowerCase = string.toLowerCase(Locale.ROOT);
                                            } else {
                                                lowerCase = null;
                                            }
                                            if (lowerCase == null) {
                                                lowerCase = "";
                                            }
                                            if (lowerCase.length() <= 0 && BD1.b.contains(lowerCase)) {
                                                break;
                                            }
                                        }
                                    }
                                } else {
                                    accessibilityNodeInfo = (AccessibilityNodeInfo) y42C.next();
                                    viewIdResourceName = accessibilityNodeInfo.getViewIdResourceName();
                                    if (viewIdResourceName != null) {
                                        list = BD1.a;
                                        if ((list instanceof Collection) || !list.isEmpty()) {
                                            it2 = list.iterator();
                                            while (it2.hasNext()) {
                                                if (AbstractC8011tn2.l(viewIdResourceName, (String) it2.next(), true)) {
                                                    break loop0;
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                            if (accessibilityNodeInfo == null) {
                                AbstractC3806e6.c("PIN entered but no confirm key found");
                                return eg1;
                            }
                            b(mayaAccessibilityService2, accessibilityNodeInfo);
                            yd1.R = context3;
                            keyguardManager2 = null;
                            yd1.S = null;
                            yd1.T = null;
                            yd1.Y = 4;
                            if (R03.b(900L, yd1) == xu) {
                                return xu;
                            }
                        }
                    } catch (Exception unused) {
                    }
                    c4309fz1.n(context3);
                    AbstractC3806e6.c("PIN unlocked (auto-confirm)");
                    return eg0;
                }
                if (i4 != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                context3 = (Context) yd1.R;
                Gg3.i(objA);
                keyguardManager2 = null;
            }
            try {
                systemService2 = context3.getSystemService("keyguard");
                if (systemService2 instanceof KeyguardManager) {
                    keyguardManager3 = (KeyguardManager) systemService2;
                } else {
                    keyguardManager3 = keyguardManager2;
                }
                if (keyguardManager3 != null && keyguardManager3.isKeyguardLocked()) {
                    c4309fz1.m(context3);
                    return EG0.U;
                }
            } catch (Exception unused2) {
            }
            c4309fz1.n(context3);
            AbstractC3806e6.c("PIN unlocked");
            return eg0;
        }
        Gg3.i(objA);
        if (!C4309fz1.i(context) || !c4309fz1.a(context4) || !c4309fz1.k(context4) || !c4309fz1.g(context4)) {
            return eg2;
        }
        if (c4309fz1.j(context4)) {
            return EG0.Q;
        }
        C3775e c3775e = C3775e.a;
        yd1.R = this;
        yd1.S = context4;
        yd1.Y = 1;
        objA = C3775e.a.a(2500L, yd1);
        if (objA == xu) {
            return xu;
        }
        c2774aE1 = this;
        MayaAccessibilityService mayaAccessibilityService5 = (MayaAccessibilityService) objA;
        if (mayaAccessibilityService5 == null) {
            return EG0.R;
        }
        List list4 = BD1.a;
        String string2 = AbstractC5868ln2.s0(c4309fz1.q(context4)).toString();
        ArrayList arrayList = new ArrayList(string2.length());
        for (int i6 = 0; i6 < string2.length(); i6++) {
            arrayList.add(Integer.valueOf(Character.digit(string2.charAt(i6), 10)));
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            int iIntValue2 = ((Number) obj).intValue();
            if (iIntValue2 >= 0 && iIntValue2 < 10) {
                arrayList2.add(obj);
            }
        }
        if (arrayList2.size() < 4) {
            return eg2;
        }
        c2774aE1.getClass();
        if (a(mayaAccessibilityService5, 1) == null) {
            AbstractC3806e6.c("PIN pad not on screen");
            return EG0.S;
        }
        File file3 = AbstractC3806e6.a;
        AbstractC3806e6.c("PIN typing " + arrayList2.size() + " digits");
        context2 = context4;
        mayaAccessibilityService = mayaAccessibilityService5;
        c2774aE2 = c2774aE1;
        i = 0;
        it = arrayList2.iterator();
        while (it.hasNext()) {
            i2 = i + 1;
            iIntValue = ((Number) it.next()).intValue();
            c2774aE2.getClass();
            accessibilityNodeInfoA = a(mayaAccessibilityService, iIntValue);
            if (accessibilityNodeInfoA == null) {
                File file4 = AbstractC3806e6.a;
                AbstractC3806e6.c("PIN key " + iIntValue + " not found at position " + i2 + " — aborting");
                return eg1;
            }
            if (!b(mayaAccessibilityService, accessibilityNodeInfoA)) {
                File file5 = AbstractC3806e6.a;
                AbstractC0094Ax.u("PIN key ", iIntValue, " would not press — aborting");
                return eg1;
            }
            yd1.R = c2774aE2;
            yd1.S = context2;
            yd1.T = mayaAccessibilityService;
            yd1.U = it;
            yd1.V = i2;
            yd1.Y = 2;
            if (R03.b(90L, yd1) == xu) {
                return xu;
            }
            i = i2;
        }
        yd1.R = c2774aE2;
        yd1.S = context2;
        yd1.T = mayaAccessibilityService;
        yd1.U = null;
        yd1.Y = 3;
        if (R03.b(600L, yd1) == xu) {
            return xu;
        }
        mayaAccessibilityService2 = mayaAccessibilityService;
        context3 = context2;
        systemService = context3.getSystemService("keyguard");
        if (systemService instanceof KeyguardManager) {
            keyguardManager = (KeyguardManager) systemService;
        } else {
            keyguardManager = null;
        }
        if (keyguardManager != null) {
            c2774aE2.getClass();
            y42C = AbstractC2734a52.c(new XD1(mayaAccessibilityService2, null));
            loop0: while (true) {
                if (!y42C.hasNext()) {
                    y42C2 = AbstractC2734a52.c(new XD1(mayaAccessibilityService2, null));
                    while (true) {
                        if (!y42C2.hasNext()) {
                            accessibilityNodeInfo = null;
                            break;
                        }
                        accessibilityNodeInfo = (AccessibilityNodeInfo) y42C2.next();
                        if (accessibilityNodeInfo.isClickable()) {
                            List list5 = BD1.a;
                            mayaAccessibilityService2.getClass();
                            string = AbstractC5868ln2.s0(MayaAccessibilityService.A(accessibilityNodeInfo)).toString();
                            if (string != null) {
                                lowerCase = string.toLowerCase(Locale.ROOT);
                            } else {
                                lowerCase = null;
                            }
                            if (lowerCase == null) {
                                lowerCase = "";
                            }
                            if (lowerCase.length() <= 0) {
                                continue;
                            }
                        }
                    }
                } else {
                    accessibilityNodeInfo = (AccessibilityNodeInfo) y42C.next();
                    viewIdResourceName = accessibilityNodeInfo.getViewIdResourceName();
                    if (viewIdResourceName != null) {
                        list = BD1.a;
                        if (list instanceof Collection) {
                        }
                        it2 = list.iterator();
                        while (it2.hasNext()) {
                            if (AbstractC8011tn2.l(viewIdResourceName, (String) it2.next(), true)) {
                                break loop0;
                                break loop0;
                            }
                        }
                    }
                }
            }
            if (accessibilityNodeInfo == null) {
                AbstractC3806e6.c("PIN entered but no confirm key found");
                return eg1;
            }
            b(mayaAccessibilityService2, accessibilityNodeInfo);
            yd1.R = context3;
            keyguardManager2 = null;
            yd1.S = null;
            yd1.T = null;
            yd1.Y = 4;
            if (R03.b(900L, yd1) == xu) {
                return xu;
            }
            systemService2 = context3.getSystemService("keyguard");
            if (systemService2 instanceof KeyguardManager) {
                keyguardManager3 = (KeyguardManager) systemService2;
            } else {
                keyguardManager3 = keyguardManager2;
            }
            if (keyguardManager3 != null) {
                c4309fz1.m(context3);
                return EG0.U;
            }
            c4309fz1.n(context3);
            AbstractC3806e6.c("PIN unlocked");
            return eg0;
        }
        c4309fz1.n(context3);
        AbstractC3806e6.c("PIN unlocked (auto-confirm)");
        return eg0;
    }
}
