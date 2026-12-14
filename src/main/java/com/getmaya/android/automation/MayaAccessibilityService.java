package com.getmaya.android.automation;

import android.R;
import android.accessibilityservice.AccessibilityService;
import android.accessibilityservice.AccessibilityServiceInfo;
import android.accessibilityservice.GestureDescription;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.Path;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.provider.Settings;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityWindowInfo;
import android.view.inputmethod.InputMethodInfo;
import android.view.inputmethod.InputMethodManager;
import defpackage.AY0;
import defpackage.AbstractC0546Fg;
import defpackage.AbstractC2894ag3;
import defpackage.AbstractC3162bg3;
import defpackage.AbstractC3806e6;
import defpackage.AbstractC4710hU;
import defpackage.AbstractC5030if3;
import defpackage.AbstractC5868ln2;
import defpackage.AbstractC6494o8;
import defpackage.AbstractC6552oM;
import defpackage.AbstractC7088qM;
import defpackage.AbstractC7837t83;
import defpackage.AbstractC8011tn2;
import defpackage.B52;
import defpackage.C0623Fz0;
import defpackage.C1277Mh;
import defpackage.C2020Tk2;
import defpackage.C2181Uz;
import defpackage.C2413Xf;
import defpackage.C2493Xz;
import defpackage.C3090bQ1;
import defpackage.C3208br2;
import defpackage.C3640dU0;
import defpackage.C3878eN;
import defpackage.C4428gQ1;
import defpackage.C4643hD0;
import defpackage.C5230jQ1;
import defpackage.C5624kt2;
import defpackage.C5705lB0;
import defpackage.C5766lQ1;
import defpackage.C5911ly1;
import defpackage.C7677sZ1;
import defpackage.C8208uY0;
import defpackage.C8476vY0;
import defpackage.C8711wQ;
import defpackage.C8744wY0;
import defpackage.C9012xY0;
import defpackage.C9632zr;
import defpackage.Cf3;
import defpackage.DY0;
import defpackage.FX2;
import defpackage.FY0;
import defpackage.GX2;
import defpackage.GY0;
import defpackage.Gg3;
import defpackage.IY0;
import defpackage.InterfaceC0035Ai0;
import defpackage.InterfaceC0139Bi0;
import defpackage.InterfaceC4174fU;
import defpackage.JY0;
import defpackage.LY0;
import defpackage.MZ1;
import defpackage.NU1;
import defpackage.OU1;
import defpackage.Q50;
import defpackage.R03;
import defpackage.RunnableC4554gt2;
import defpackage.RunnableC4822ht2;
import defpackage.S02;
import defpackage.UG2;
import defpackage.V50;
import defpackage.X93;
import defpackage.XU;
import java.io.File;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\b"}, d2 = {"Lcom/getmaya/android/automation/MayaAccessibilityService;", "Landroid/accessibilityservice/AccessibilityService;", "<init>", "()V", "uY0", "vY0", "wY0", "xY0", "app_release"}, k = 1, mv = {1, 9, 0})
public final class MayaAccessibilityService extends AccessibilityService {
    public static volatile MayaAccessibilityService V;
    public static volatile String W;
    public static final CopyOnWriteArrayList X = new CopyOnWriteArrayList();
    public volatile boolean R;
    public volatile long T;
    public final C3208br2 O = new C3208br2(C4643hD0.q0);
    public final C3208br2 P = new C3208br2(new C2413Xf(this, 3));
    public final C1277Mh Q = new C1277Mh(1);
    public volatile Set S = V50.O;
    public final C3208br2 U = new C3208br2(new C2413Xf(this, 2));

    public static String A(AccessibilityNodeInfo accessibilityNodeInfo) {
        String string;
        String string2;
        String string3;
        String string4;
        if (accessibilityNodeInfo == null) {
            return "(no label)";
        }
        CharSequence text = accessibilityNodeInfo.getText();
        String str = null;
        if (text != null && (string3 = text.toString()) != null && (string4 = AbstractC5868ln2.s0(string3).toString()) != null) {
            if (string4.length() == 0) {
                string4 = null;
            }
            if (string4 != null) {
                return string4;
            }
        }
        CharSequence contentDescription = accessibilityNodeInfo.getContentDescription();
        if (contentDescription != null && (string = contentDescription.toString()) != null && (string2 = AbstractC5868ln2.s0(string).toString()) != null && string2.length() != 0) {
            str = string2;
        }
        return str == null ? "(no label)" : str;
    }

    public static String C(AccessibilityNodeInfo accessibilityNodeInfo) {
        boolean zRefresh;
        String string;
        String string2;
        if (accessibilityNodeInfo == null) {
            return null;
        }
        try {
            zRefresh = accessibilityNodeInfo.refresh();
        } catch (Exception unused) {
            zRefresh = false;
        }
        if (!zRefresh) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(accessibilityNodeInfo.isChecked());
        sb.append('|');
        sb.append(accessibilityNodeInfo.isSelected());
        sb.append('|');
        sb.append(accessibilityNodeInfo.isFocused());
        sb.append('|');
        sb.append(accessibilityNodeInfo.isEnabled());
        sb.append('|');
        CharSequence text = accessibilityNodeInfo.getText();
        if (text == null || (string2 = text.toString()) == null || (string = AbstractC5868ln2.s0(string2).toString()) == null) {
            string = "-";
        }
        sb.append(string);
        return sb.toString();
    }

    public static final void G(C5766lQ1 c5766lQ1, StringBuilder sb, CharSequence charSequence) {
        String string;
        String string2 = (charSequence == null || (string = charSequence.toString()) == null) ? null : AbstractC5868ln2.s0(string).toString();
        if (string2 == null) {
            string2 = "";
        }
        if (string2.length() == 0 || string2.equals(c5766lQ1.O)) {
            return;
        }
        c5766lQ1.O = string2;
        sb.append(string2);
        sb.append('\n');
    }

    public static final void H(C5230jQ1 c5230jQ1, MayaAccessibilityService mayaAccessibilityService, C5230jQ1 c5230jQ2, C5766lQ1 c5766lQ1, StringBuilder sb, AccessibilityNodeInfo accessibilityNodeInfo) {
        if (accessibilityNodeInfo == null) {
            return;
        }
        c5230jQ1.O++;
        if (mayaAccessibilityService.y(accessibilityNodeInfo)) {
            c5230jQ2.O++;
            CharSequence text = accessibilityNodeInfo.getText();
            G(c5766lQ1, sb, (text == null || text.length() == 0) ? accessibilityNodeInfo.getContentDescription() : accessibilityNodeInfo.getText());
        }
        int childCount = accessibilityNodeInfo.getChildCount();
        for (int i = 0; i < childCount; i++) {
            H(c5230jQ1, mayaAccessibilityService, c5230jQ2, c5766lQ1, sb, accessibilityNodeInfo.getChild(i));
        }
    }

    public static final void M(C5230jQ1 c5230jQ1, MayaAccessibilityService mayaAccessibilityService, StringBuilder sb, AccessibilityNodeInfo accessibilityNodeInfo) {
        String string;
        String string2;
        if (accessibilityNodeInfo != null && c5230jQ1.O <= 400) {
            CharSequence text = accessibilityNodeInfo.getText();
            String string3 = null;
            String string4 = (text == null || (string2 = text.toString()) == null) ? null : AbstractC5868ln2.s0(string2).toString();
            if (string4 == null) {
                string4 = "";
            }
            CharSequence contentDescription = accessibilityNodeInfo.getContentDescription();
            if (contentDescription != null && (string = contentDescription.toString()) != null) {
                string3 = AbstractC5868ln2.s0(string).toString();
            }
            String str = string3 != null ? string3 : "";
            if ((string4.length() > 0 || str.length() > 0) && mayaAccessibilityService.y(accessibilityNodeInfo)) {
                Rect rect = new Rect();
                accessibilityNodeInfo.getBoundsInScreen(rect);
                sb.append(string4);
                sb.append('|');
                sb.append(str);
                sb.append('|');
                sb.append(rect.left);
                sb.append(',');
                sb.append(rect.top);
                sb.append(';');
                c5230jQ1.O++;
            }
            int childCount = accessibilityNodeInfo.getChildCount();
            for (int i = 0; i < childCount; i++) {
                M(c5230jQ1, mayaAccessibilityService, sb, accessibilityNodeInfo.getChild(i));
            }
        }
    }

    public static Object N(MayaAccessibilityService mayaAccessibilityService, AbstractC4710hU abstractC4710hU) {
        mayaAccessibilityService.getClass();
        if (Build.VERSION.SDK_INT < 30) {
            return null;
        }
        C2181Uz c2181Uz = new C2181Uz(1, AbstractC3162bg3.d(abstractC4710hU));
        c2181Uz.w();
        try {
            mayaAccessibilityService.takeScreenshot(0, (ExecutorService) mayaAccessibilityService.O.getValue(), new DY0(c2181Uz, 70));
        } catch (Exception unused) {
            if (c2181Uz.c()) {
                c2181Uz.l(null);
            }
        }
        return c2181Uz.u();
    }

    public static boolean Q(AccessibilityNodeInfo accessibilityNodeInfo, String str) {
        if (accessibilityNodeInfo == null) {
            return false;
        }
        Bundle bundle = new Bundle();
        bundle.putCharSequence("ACTION_ARGUMENT_SET_TEXT_CHARSEQUENCE", str);
        accessibilityNodeInfo.performAction(1);
        return accessibilityNodeInfo.performAction(2097152, bundle);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0050  */
    /* JADX WARN: Code duplicated, block: B:19:0x0064 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:22:0x006f  */
    /* JADX WARN: Code duplicated, block: B:24:0x0072  */
    /* JADX WARN: Code duplicated, block: B:30:0x0081  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x0062 -> B:20:0x0065). Please report as a decompilation issue!!! */
    public static final Object V(long j, MayaAccessibilityService mayaAccessibilityService, String str, AccessibilityNodeInfo accessibilityNodeInfo, String str2, InterfaceC4174fU interfaceC4174fU) {
        JY0 jy0;
        long jCurrentTimeMillis;
        if (interfaceC4174fU instanceof JY0) {
            jy0 = (JY0) interfaceC4174fU;
            int i = jy0.X;
            if ((i & Integer.MIN_VALUE) != 0) {
                jy0.X = i - Integer.MIN_VALUE;
            } else {
                jy0 = new JY0(interfaceC4174fU);
            }
        } else {
            jy0 = new JY0(interfaceC4174fU);
        }
        Object obj = jy0.W;
        XU xu = XU.O;
        int i2 = jy0.X;
        if (i2 == 0) {
            Gg3.i(obj);
            jCurrentTimeMillis = System.currentTimeMillis() + j;
            if (System.currentTimeMillis() < jCurrentTimeMillis) {
                return Boolean.FALSE;
            }
            jy0.R = mayaAccessibilityService;
            jy0.S = str;
            jy0.T = accessibilityNodeInfo;
            jy0.U = str2;
            jy0.V = jCurrentTimeMillis;
            jy0.X = 1;
            if (R03.b(120L, jy0) == xu) {
                return xu;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            jCurrentTimeMillis = jy0.V;
            String str3 = jy0.U;
            AccessibilityNodeInfo accessibilityNodeInfo2 = jy0.T;
            String str4 = jy0.S;
            MayaAccessibilityService mayaAccessibilityService2 = jy0.R;
            Gg3.i(obj);
            str2 = str3;
            mayaAccessibilityService = mayaAccessibilityService2;
            accessibilityNodeInfo = accessibilityNodeInfo2;
            str = str4;
        }
        if (mayaAccessibilityService.L().equals(str)) {
            return Boolean.TRUE;
        }
        String strC = C(accessibilityNodeInfo);
        if (strC != null || !strC.equals(str2)) {
            return Boolean.TRUE;
        }
        if (System.currentTimeMillis() < jCurrentTimeMillis) {
            return Boolean.FALSE;
        }
        jy0.R = mayaAccessibilityService;
        jy0.S = str;
        jy0.T = accessibilityNodeInfo;
        jy0.U = str2;
        jy0.V = jCurrentTimeMillis;
        jy0.X = 1;
        if (R03.b(120L, jy0) == xu) {
            return xu;
        }
        if (mayaAccessibilityService.L().equals(str)) {
            return Boolean.TRUE;
        }
        String strC2 = C(accessibilityNodeInfo);
        if (strC2 != null) {
        }
        return Boolean.TRUE;
    }

    public static int Y(MayaAccessibilityService mayaAccessibilityService) {
        mayaAccessibilityService.getClass();
        C5230jQ1 c5230jQ1 = new C5230jQ1();
        try {
            Z(c5230jQ1, 64, mayaAccessibilityService.getRootInActiveWindow());
        } catch (Throwable unused) {
        }
        return c5230jQ1.O;
    }

    public static final void Z(C5230jQ1 c5230jQ1, int i, AccessibilityNodeInfo accessibilityNodeInfo) {
        int i2;
        if (accessibilityNodeInfo != null && (i2 = c5230jQ1.O) < i) {
            c5230jQ1.O = i2 + 1;
            int childCount = accessibilityNodeInfo.getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                Z(c5230jQ1, i, accessibilityNodeInfo.getChild(i3));
            }
        }
    }

    public static final boolean a(MayaAccessibilityService mayaAccessibilityService, AccessibilityNodeInfo accessibilityNodeInfo) {
        CharSequence contentDescription;
        mayaAccessibilityService.getClass();
        CharSequence text = accessibilityNodeInfo.getText();
        return ((text == null || AbstractC8011tn2.o(text)) && ((contentDescription = accessibilityNodeInfo.getContentDescription()) == null || AbstractC8011tn2.o(contentDescription))) ? false : true;
    }

    public static Rect d(AccessibilityNodeInfo accessibilityNodeInfo) {
        if (accessibilityNodeInfo == null) {
            return null;
        }
        Rect rect = new Rect();
        accessibilityNodeInfo.getBoundsInScreen(rect);
        return rect;
    }

    public static C9632zr e(AccessibilityNodeInfo accessibilityNodeInfo) {
        if (accessibilityNodeInfo == null) {
            return null;
        }
        Rect rect = new Rect();
        accessibilityNodeInfo.getBoundsInScreen(rect);
        if (rect.width() <= 0 || rect.height() <= 0) {
            return null;
        }
        return new C9632zr(rect.left, rect.top, rect.right, rect.bottom);
    }

    public static final void j(InterfaceC0139Bi0 interfaceC0139Bi0, ArrayList arrayList, AccessibilityNodeInfo accessibilityNodeInfo) {
        if (accessibilityNodeInfo == null) {
            return;
        }
        if (((Boolean) interfaceC0139Bi0.k(accessibilityNodeInfo)).booleanValue()) {
            arrayList.add(accessibilityNodeInfo);
        }
        int childCount = accessibilityNodeInfo.getChildCount();
        for (int i = 0; i < childCount; i++) {
            j(interfaceC0139Bi0, arrayList, accessibilityNodeInfo.getChild(i));
        }
    }

    public static final void p(C5766lQ1 c5766lQ1, String str, MayaAccessibilityService mayaAccessibilityService, C5766lQ1 c5766lQ2, C5766lQ1 c5766lQ3, C5766lQ1 c5766lQ4, AccessibilityNodeInfo accessibilityNodeInfo) {
        boolean zEqualsIgnoreCase;
        String string;
        if (accessibilityNodeInfo != null && c5766lQ1.O == null) {
            CharSequence contentDescription = accessibilityNodeInfo.getContentDescription();
            String string2 = (contentDescription == null || (string = contentDescription.toString()) == null) ? null : AbstractC5868ln2.s0(string).toString();
            if (string2 != null && ((zEqualsIgnoreCase = string2.equalsIgnoreCase(str)) || AbstractC5868ln2.x(string2, str, true))) {
                boolean zY = mayaAccessibilityService.y(accessibilityNodeInfo);
                if (zEqualsIgnoreCase && zY) {
                    c5766lQ1.O = accessibilityNodeInfo;
                    return;
                }
                if (zEqualsIgnoreCase) {
                    if (c5766lQ2.O == null) {
                        c5766lQ2.O = accessibilityNodeInfo;
                    }
                } else if (zY) {
                    if (c5766lQ3.O == null) {
                        c5766lQ3.O = accessibilityNodeInfo;
                    }
                } else if (c5766lQ4.O == null) {
                    c5766lQ4.O = accessibilityNodeInfo;
                }
            }
            int childCount = accessibilityNodeInfo.getChildCount();
            for (int i = 0; i < childCount; i++) {
                p(c5766lQ1, str, mayaAccessibilityService, c5766lQ2, c5766lQ3, c5766lQ4, accessibilityNodeInfo.getChild(i));
            }
        }
    }

    public static String u(AccessibilityNodeInfo accessibilityNodeInfo) {
        String viewIdResourceName;
        String string;
        if (accessibilityNodeInfo == null || (viewIdResourceName = accessibilityNodeInfo.getViewIdResourceName()) == null || (string = AbstractC5868ln2.s0(AbstractC5868ln2.j0(viewIdResourceName, '/', viewIdResourceName)).toString()) == null || string.length() <= 0 || string.equals("0")) {
            return null;
        }
        return string;
    }

    public static boolean v(AccessibilityNodeInfo accessibilityNodeInfo) {
        Object nu1;
        if (accessibilityNodeInfo == null || Build.VERSION.SDK_INT < 30) {
            return false;
        }
        AccessibilityNodeInfo.AccessibilityAction accessibilityAction = AccessibilityNodeInfo.AccessibilityAction.ACTION_IME_ENTER;
        if (!w(accessibilityNodeInfo, accessibilityAction)) {
            try {
                accessibilityNodeInfo.performAction(1);
            } catch (Throwable unused) {
            }
            if (!w(accessibilityNodeInfo, accessibilityAction)) {
                return false;
            }
        }
        try {
            nu1 = Boolean.valueOf(accessibilityNodeInfo.performAction(accessibilityAction.getId()));
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        Object obj = Boolean.FALSE;
        if (nu1 instanceof NU1) {
            nu1 = obj;
        }
        return ((Boolean) nu1).booleanValue();
    }

    public static final boolean w(AccessibilityNodeInfo accessibilityNodeInfo, AccessibilityNodeInfo.AccessibilityAction accessibilityAction) {
        Object nu1;
        try {
            accessibilityNodeInfo.refresh();
            List<AccessibilityNodeInfo.AccessibilityAction> actionList = accessibilityNodeInfo.getActionList();
            boolean z = false;
            if (!actionList.isEmpty()) {
                Iterator<T> it = actionList.iterator();
                while (it.hasNext()) {
                    if (((AccessibilityNodeInfo.AccessibilityAction) it.next()).getId() == accessibilityAction.getId()) {
                        z = true;
                        break;
                    }
                }
            }
            nu1 = Boolean.valueOf(z);
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        Object obj = Boolean.FALSE;
        if (nu1 instanceof NU1) {
            nu1 = obj;
        }
        return ((Boolean) nu1).booleanValue();
    }

    public final void B(AccessibilityNodeInfo accessibilityNodeInfo) {
        C9632zr c9632zrE;
        if (C8711wQ.l && (c9632zrE = e(accessibilityNodeInfo)) != null) {
            C9632zr c9632zrA = c9632zrE.a(K());
            if (c9632zrA.i()) {
                return;
            }
            C5624kt2 c5624kt2 = (C5624kt2) this.P.getValue();
            float fD = c9632zrA.d();
            float fE = c9632zrA.e();
            if (C8711wQ.l) {
                c5624kt2.b.post(new RunnableC4822ht2(c5624kt2, fD, fE));
            } else {
                c5624kt2.getClass();
            }
        }
    }

    public final List D(List list) {
        if (list == null) {
            return Q50.O;
        }
        if (list.size() <= 1) {
            return list;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (y((AccessibilityNodeInfo) obj)) {
                arrayList.add(obj);
            }
        }
        return arrayList.isEmpty() ? list : arrayList;
    }

    public final ArrayList E(String str, boolean z) {
        ArrayList arrayList = new ArrayList();
        for (AccessibilityNodeInfo accessibilityNodeInfo : i(new C5705lB0(this, 1))) {
            if (!z || y(accessibilityNodeInfo)) {
                C2493Xz c2493XzF = f(accessibilityNodeInfo, arrayList.size());
                if (c2493XzF != null) {
                    arrayList.add(new C8208uY0(accessibilityNodeInfo, c2493XzF));
                }
            }
        }
        ArrayList arrayList2 = new ArrayList(AbstractC7088qM.r(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((C8208uY0) it.next()).b);
        }
        List listE = AbstractC7837t83.e(str, arrayList2);
        ArrayList arrayList3 = new ArrayList();
        Iterator it2 = listE.iterator();
        while (it2.hasNext()) {
            C8208uY0 c8208uY0 = (C8208uY0) AbstractC6552oM.L(((MZ1) it2.next()).a.a, arrayList);
            if (c8208uY0 != null) {
                arrayList3.add(c8208uY0);
            }
        }
        return arrayList3;
    }

    public final C8476vY0 F() {
        StringBuilder sb = new StringBuilder();
        C5230jQ1 c5230jQ1 = new C5230jQ1();
        C5230jQ1 c5230jQ2 = new C5230jQ1();
        C5766lQ1 c5766lQ1 = new C5766lQ1();
        c5766lQ1.O = "";
        H(c5230jQ2, this, c5230jQ1, c5766lQ1, sb, getRootInActiveWindow());
        return new C8476vY0(AbstractC6494o8.l(sb), c5230jQ1.O, c5230jQ2.O);
    }

    public final boolean I(AccessibilityNodeInfo accessibilityNodeInfo, String str) {
        boolean zRefresh;
        AccessibilityNodeInfo accessibilityNodeInfoR;
        if (accessibilityNodeInfo != null) {
            try {
                zRefresh = accessibilityNodeInfo.refresh();
            } catch (Exception unused) {
                zRefresh = false;
            }
            if (zRefresh) {
                CharSequence text = accessibilityNodeInfo.getText();
                String string = text != null ? text.toString() : null;
                if (string == null) {
                    string = "";
                }
                if (X93.d(string, str, accessibilityNodeInfo.isPassword())) {
                    return true;
                }
            }
        }
        try {
            AccessibilityNodeInfo rootInActiveWindow = getRootInActiveWindow();
            if (rootInActiveWindow == null || (accessibilityNodeInfoR = rootInActiveWindow.findFocus(1)) == null || !accessibilityNodeInfoR.isEditable()) {
                accessibilityNodeInfoR = null;
            }
        } catch (Exception unused2) {
        }
        if (accessibilityNodeInfoR == null) {
            accessibilityNodeInfoR = r();
        }
        if (accessibilityNodeInfoR == null) {
            return false;
        }
        CharSequence text2 = accessibilityNodeInfoR.getText();
        String string2 = text2 != null ? text2.toString() : null;
        return X93.d(string2 != null ? string2 : "", str, accessibilityNodeInfoR.isPassword());
    }

    public final String J() {
        CharSequence packageName;
        try {
            AccessibilityNodeInfo rootInActiveWindow = getRootInActiveWindow();
            if (rootInActiveWindow == null || (packageName = rootInActiveWindow.getPackageName()) == null) {
                return null;
            }
            return packageName.toString();
        } catch (Exception unused) {
            return null;
        }
    }

    public final C9632zr K() {
        Point pointB = Cf3.b(this);
        return new C9632zr(0, 0, pointB.x, pointB.y);
    }

    public final String L() {
        StringBuilder sb = new StringBuilder();
        M(new C5230jQ1(), this, sb, getRootInActiveWindow());
        return sb.toString();
    }

    /* JADX WARN: Code duplicated, block: B:186:0x032e  */
    /* JADX WARN: Code duplicated, block: B:205:0x0360  */
    /* JADX WARN: Code duplicated, block: B:232:0x03c3  */
    /* JADX WARN: Code duplicated, block: B:240:0x03d9  */
    /* JADX WARN: Code duplicated, block: B:241:0x03e1  */
    /* JADX WARN: Code duplicated, block: B:244:0x03f2  */
    /* JADX WARN: Code duplicated, block: B:246:0x03f7  */
    /* JADX WARN: Code duplicated, block: B:248:0x03fc A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:250:0x040d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:251:0x040f  */
    /* JADX WARN: Code duplicated, block: B:252:0x041e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:253:0x0420  */
    /* JADX WARN: Code duplicated, block: B:254:0x042f  */
    /* JADX WARN: Code duplicated, block: B:256:0x043f  */
    /* JADX WARN: Code duplicated, block: B:258:0x0455 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:259:0x0456  */
    /* JADX WARN: Code duplicated, block: B:262:0x045f  */
    /* JADX WARN: Code duplicated, block: B:263:0x0461  */
    /* JADX WARN: Code duplicated, block: B:264:0x0462 A[PHI: r5 r7 r10
  0x0462: PHI (r5v30 java.lang.String) = (r5v28 java.lang.String), (r5v33 java.lang.String) binds: [B:255:0x043d, B:263:0x0461] A[DONT_GENERATE, DONT_INLINE]
  0x0462: PHI (r7v21 int) = (r7v19 int), (r7v23 int) binds: [B:255:0x043d, B:263:0x0461] A[DONT_GENERATE, DONT_INLINE]
  0x0462: PHI (r10v20 int) = (r10v18 int), (r10v21 int) binds: [B:255:0x043d, B:263:0x0461] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:267:0x0468  */
    /* JADX WARN: Code duplicated, block: B:268:0x046a  */
    /* JADX WARN: Code duplicated, block: B:71:0x0153  */
    /* JADX WARN: Code duplicated, block: B:74:0x0159  */
    /* JADX WARN: Code duplicated, block: B:7:0x001f  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v10 */
    /* JADX WARN: Type inference failed for: r15v12 */
    /* JADX WARN: Type inference failed for: r15v13, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r15v20 */
    /* JADX WARN: Type inference failed for: r15v8, types: [NU1] */
    /* JADX WARN: Type inference failed for: r15v9 */
    public final Object O(boolean z, boolean z2, Float f, InterfaceC4174fU interfaceC4174fU) {
        FY0 fy0;
        C9632zr c9632zrK;
        int i;
        Object next;
        S02 s02;
        C9012xY0 c9012xY0;
        String strU;
        String strL;
        int i2;
        int i3;
        MayaAccessibilityService mayaAccessibilityService;
        Float f2;
        Object nu1;
        String str;
        AccessibilityNodeInfo accessibilityNodeInfo;
        String string;
        Object next2;
        C9632zr c9632zrE;
        ?? nu2;
        Object nu3;
        int i4;
        float fD;
        float fE;
        float fFloatValue;
        float fG;
        float f3;
        long j;
        long j2;
        boolean zS;
        String str2;
        S02 s03;
        C9632zr c9632zr;
        int i5;
        int i6;
        boolean z3 = z;
        boolean z4 = z2;
        int i7 = 1;
        if (interfaceC4174fU instanceof FY0) {
            fy0 = (FY0) interfaceC4174fU;
            int i8 = fy0.b0;
            if ((i8 & Integer.MIN_VALUE) != 0) {
                fy0.b0 = i8 - Integer.MIN_VALUE;
            } else {
                fy0 = new FY0(this, interfaceC4174fU);
            }
        } else {
            fy0 = new FY0(this, interfaceC4174fU);
        }
        Object objC = fy0.Z;
        XU xu = XU.O;
        int i9 = fy0.b0;
        if (i9 != 0) {
            if (i9 == 1) {
                boolean z5 = fy0.Y;
                boolean z6 = fy0.X;
                str = fy0.W;
                String str3 = fy0.V;
                c9012xY0 = fy0.U;
                c9632zrK = fy0.T;
                f2 = fy0.S;
                mayaAccessibilityService = (MayaAccessibilityService) fy0.R;
                Gg3.i(objC);
                i3 = 1;
                strU = str3;
                i = 0;
                z4 = z5;
                z3 = z6;
            } else {
                if (i9 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str2 = (String) fy0.R;
                Gg3.i(objC);
                i3 = 1;
                i = 0;
            }
            if (((Boolean) objC).booleanValue()) {
                i5 = i3;
            } else {
                strU = str2;
                str2 = strU;
                i5 = i;
            }
            if (i5 != 0) {
                i6 = i3;
            } else {
                i6 = 3;
            }
            return new C8744wY0("swipe", i6, str2);
        }
        Gg3.i(objC);
        c9632zrK = K();
        C9632zr c9632zrK2 = K();
        ArrayList arrayList = new ArrayList();
        Iterator it = i(C3640dU0.o0).iterator();
        while (it.hasNext()) {
            AccessibilityNodeInfo accessibilityNodeInfo2 = (AccessibilityNodeInfo) it.next();
            if (y(accessibilityNodeInfo2) && (c9632zrE = e(accessibilityNodeInfo2)) != null) {
                C9632zr c9632zrA = c9632zrE.a(c9632zrK2);
                try {
                    List<AccessibilityNodeInfo.AccessibilityAction> actionList = accessibilityNodeInfo2.getActionList();
                    nu2 = new ArrayList(AbstractC7088qM.r(actionList, 10));
                    Iterator it2 = actionList.iterator();
                    while (it2.hasNext()) {
                        nu2.add(Integer.valueOf(((AccessibilityNodeInfo.AccessibilityAction) it2.next()).getId()));
                    }
                } catch (Throwable th) {
                    nu2 = new NU1(th);
                }
                Q50 q50 = Q50.O;
                boolean z7 = nu2 instanceof NU1;
                ?? r15 = nu2;
                if (z7) {
                    r15 = q50;
                }
                List list = (List) r15;
                try {
                    nu3 = accessibilityNodeInfo2.getCollectionInfo();
                } catch (Throwable th2) {
                    nu3 = new NU1(th2);
                }
                if (nu3 instanceof NU1) {
                    nu3 = null;
                }
                AccessibilityNodeInfo.CollectionInfo collectionInfo = (AccessibilityNodeInfo.CollectionInfo) nu3;
                int i10 = (list.contains(Integer.valueOf(R.id.accessibilityActionScrollUp)) || list.contains(Integer.valueOf(R.id.accessibilityActionScrollDown))) ? i7 : 0;
                int i11 = (list.contains(Integer.valueOf(R.id.accessibilityActionScrollLeft)) || list.contains(Integer.valueOf(R.id.accessibilityActionScrollRight))) ? i7 : 0;
                int rowCount = collectionInfo != null ? collectionInfo.getRowCount() : 0;
                int columnCount = collectionInfo != null ? collectionInfo.getColumnCount() : 0;
                CharSequence className = accessibilityNodeInfo2.getClassName();
                String string2 = className != null ? className.toString() : null;
                if (string2 == null) {
                    string2 = "";
                }
                String str4 = string2;
                if (i10 != 0 && i11 == 0) {
                    i4 = i7;
                } else if (i11 != 0 && i10 == 0) {
                    i4 = 2;
                } else if (rowCount > i7 && columnCount <= i7) {
                    i4 = i7;
                } else if (columnCount > i7 && rowCount <= i7) {
                    i4 = 2;
                } else if (rowCount <= i7 || columnCount <= i7) {
                    if (AbstractC8011tn2.l(str4, "HorizontalScrollView", false) || AbstractC8011tn2.l(str4, "ViewPager", false)) {
                        i4 = 2;
                    } else if (AbstractC8011tn2.l(str4, "ScrollView", false) || AbstractC8011tn2.l(str4, "ListView", false)) {
                        i4 = i7;
                    } else {
                        i4 = 3;
                    }
                } else if (rowCount >= columnCount) {
                    i4 = i7;
                } else {
                    i4 = 2;
                }
                arrayList.add(new C9012xY0(accessibilityNodeInfo2, new S02(arrayList.size(), c9632zrA, i4, list.contains(4096) || list.contains(Integer.valueOf(R.id.accessibilityActionScrollDown)) || list.contains(Integer.valueOf(R.id.accessibilityActionScrollRight)), list.contains(8192) || list.contains(Integer.valueOf(R.id.accessibilityActionScrollUp)) || list.contains(Integer.valueOf(R.id.accessibilityActionScrollLeft)))));
                c9632zrK2 = c9632zrK2;
                it = it;
                i7 = 1;
            }
        }
        ArrayList arrayList2 = new ArrayList(AbstractC7088qM.r(arrayList, 10));
        Iterator it3 = arrayList.iterator();
        while (it3.hasNext()) {
            arrayList2.add(((C9012xY0) it3.next()).b);
        }
        int i12 = z4 ? 2 : 1;
        int i13 = z4 ? 1 : 2;
        long jC = (long) (c9632zrK.c() * 0.08d);
        ArrayList arrayList3 = new ArrayList();
        Iterator it4 = arrayList2.iterator();
        while (it4.hasNext()) {
            Object next3 = it4.next();
            S02 s04 = (S02) next3;
            Iterator it5 = it4;
            if (s04.c != i13) {
                C9632zr c9632zr2 = s04.b;
                if (!c9632zr2.i() && c9632zr2.c() >= jC) {
                    arrayList3.add(next3);
                }
            }
            it4 = it5;
        }
        if (arrayList3.isEmpty()) {
            s02 = null;
            i = 0;
        } else {
            ArrayList arrayList4 = new ArrayList();
            for (Object obj : arrayList3) {
                if (((S02) obj).c == i12) {
                    arrayList4.add(obj);
                }
            }
            if (!arrayList4.isEmpty()) {
                arrayList3 = arrayList4;
            }
            if (z4) {
                i = 0;
                s02 = (S02) AbstractC6552oM.X(arrayList3, B52.b(C7677sZ1.Y, C7677sZ1.Z));
            } else {
                i = 0;
                C3878eN c3878eNB = B52.b(C7677sZ1.a0, C7677sZ1.b0);
                Iterator it6 = arrayList3.iterator();
                if (it6.hasNext()) {
                    next = it6.next();
                    while (it6.hasNext()) {
                        Object next4 = it6.next();
                        if (c3878eNB.compare(next, next4) > 0) {
                            next = next4;
                        }
                    }
                } else {
                    next = null;
                }
                s02 = (S02) next;
            }
        }
        if (s02 != null) {
            Iterator it7 = arrayList.iterator();
            do {
                if (!it7.hasNext()) {
                    next2 = null;
                    break;
                }
                next2 = it7.next();
            } while (((C9012xY0) next2).b != s02);
            c9012xY0 = (C9012xY0) next2;
        } else {
            c9012xY0 = null;
        }
        if (c9012xY0 == null || (accessibilityNodeInfo = c9012xY0.a) == null) {
            strU = "screen";
        } else {
            strU = u(accessibilityNodeInfo);
            if (strU == null) {
                CharSequence className2 = accessibilityNodeInfo.getClassName();
                strU = (className2 == null || (string = className2.toString()) == null) ? null : AbstractC5868ln2.j0(string, '.', string);
            }
            if (strU == null) {
                strU = "screen";
            }
        }
        if (c9012xY0 != null) {
            S02 s05 = c9012xY0.b;
            boolean z8 = s05.e;
            boolean z9 = s05.d;
            if (!z3 ? !(z8 || !z9) : !(z9 || !z8)) {
                return new C8744wY0("none", 2, strU);
            }
        }
        strL = L();
        if (c9012xY0 == null) {
            i2 = i;
        } else if (c9012xY0.b.c == (z4 ? 2 : 1)) {
            i2 = 1;
        } else {
            i2 = i;
        }
        if (c9012xY0 != null && i2 != 0 && f == null) {
            try {
                nu1 = Boolean.valueOf(c9012xY0.a.performAction(z3 ? 4096 : 8192));
            } catch (Throwable th3) {
                nu1 = new NU1(th3);
            }
            Object obj2 = Boolean.FALSE;
            if (nu1 instanceof NU1) {
                nu1 = obj2;
            }
            if (((Boolean) nu1).booleanValue()) {
                fy0.R = this;
                fy0.S = f;
                fy0.T = c9632zrK;
                fy0.U = c9012xY0;
                fy0.V = strU;
                fy0.W = strL;
                fy0.X = z3;
                fy0.Y = z4;
                i3 = 1;
                fy0.b0 = 1;
                objC = c(strL, fy0);
                if (objC == xu) {
                    return xu;
                }
                mayaAccessibilityService = this;
                f2 = f;
                str = strL;
            }
            if (c9012xY0 != null && (s03 = c9012xY0.b) != null && (c9632zr = s03.b) != null) {
                c9632zrK = c9632zr;
            }
            fD = c9632zrK.d();
            fE = c9632zrK.e();
            if (f2 != null) {
                fFloatValue = f2.floatValue() / 2.0f;
            } else {
                fFloatValue = 0.22f;
            }
            fG = c9632zrK.g() * fFloatValue;
            f3 = c9632zrK.f() * fFloatValue;
            if (f2 != null) {
                j = 600;
            } else {
                j = 300;
            }
            j2 = j;
            if (z4 && z3) {
                zS = mayaAccessibilityService.S(fD, fE + f3, fD, fE - f3, j2);
            } else if (!z4) {
                zS = mayaAccessibilityService.S(fD, fE - f3, fD, fE + f3, j2);
            } else if (z3) {
                zS = mayaAccessibilityService.S(fD + fG, fE, fD - fG, fE, j2);
            } else {
                zS = mayaAccessibilityService.S(fD - fG, fE, fD + fG, fE, j2);
            }
            if (zS) {
                fy0.R = strU;
                fy0.S = null;
                fy0.T = null;
                fy0.U = null;
                fy0.V = null;
                fy0.W = null;
                fy0.b0 = 2;
                objC = mayaAccessibilityService.c(strL, fy0);
                if (objC == xu) {
                    return xu;
                }
                str2 = strU;
                if (((Boolean) objC).booleanValue()) {
                    i5 = i3;
                } else {
                    strU = str2;
                    str2 = strU;
                    i5 = i;
                }
            } else {
                str2 = strU;
                i5 = i;
            }
            if (i5 != 0) {
                i6 = i3;
            } else {
                i6 = 3;
            }
            return new C8744wY0("swipe", i6, str2);
        }
        i3 = 1;
        mayaAccessibilityService = this;
        f2 = f;
        if (c9012xY0 != null) {
            c9632zrK = c9632zr;
        }
        fD = c9632zrK.d();
        fE = c9632zrK.e();
        if (f2 != null) {
            fFloatValue = f2.floatValue() / 2.0f;
        } else {
            fFloatValue = 0.22f;
        }
        fG = c9632zrK.g() * fFloatValue;
        f3 = c9632zrK.f() * fFloatValue;
        if (f2 != null) {
            j = 600;
        } else {
            j = 300;
        }
        j2 = j;
        if (z4) {
            if (!z4) {
                zS = mayaAccessibilityService.S(fD, fE - f3, fD, fE + f3, j2);
            } else if (z3) {
                zS = mayaAccessibilityService.S(fD + fG, fE, fD - fG, fE, j2);
            } else {
                zS = mayaAccessibilityService.S(fD - fG, fE, fD + fG, fE, j2);
            }
        } else if (!z4) {
            zS = mayaAccessibilityService.S(fD, fE - f3, fD, fE + f3, j2);
        } else if (z3) {
            zS = mayaAccessibilityService.S(fD + fG, fE, fD - fG, fE, j2);
        } else {
            zS = mayaAccessibilityService.S(fD - fG, fE, fD + fG, fE, j2);
        }
        if (zS) {
            fy0.R = strU;
            fy0.S = null;
            fy0.T = null;
            fy0.U = null;
            fy0.V = null;
            fy0.W = null;
            fy0.b0 = 2;
            objC = mayaAccessibilityService.c(strL, fy0);
            if (objC == xu) {
                return xu;
            }
            str2 = strU;
            if (((Boolean) objC).booleanValue()) {
                i5 = i3;
            } else {
                strU = str2;
                str2 = strU;
                i5 = i;
            }
        } else {
            str2 = strU;
            i5 = i;
        }
        if (i5 != 0) {
            i6 = i3;
        } else {
            i6 = 3;
        }
        return new C8744wY0("swipe", i6, str2);
        if (((Boolean) objC).booleanValue()) {
            return new C8744wY0("action", i3, strU);
        }
        strL = str;
        if (c9012xY0 != null) {
            c9632zrK = c9632zr;
        }
        fD = c9632zrK.d();
        fE = c9632zrK.e();
        if (f2 != null) {
            fFloatValue = f2.floatValue() / 2.0f;
        } else {
            fFloatValue = 0.22f;
        }
        fG = c9632zrK.g() * fFloatValue;
        f3 = c9632zrK.f() * fFloatValue;
        if (f2 != null) {
            j = 600;
        } else {
            j = 300;
        }
        j2 = j;
        if (z4) {
            if (!z4) {
                zS = mayaAccessibilityService.S(fD, fE - f3, fD, fE + f3, j2);
            } else if (z3) {
                zS = mayaAccessibilityService.S(fD + fG, fE, fD - fG, fE, j2);
            } else {
                zS = mayaAccessibilityService.S(fD - fG, fE, fD + fG, fE, j2);
            }
        } else if (!z4) {
            zS = mayaAccessibilityService.S(fD, fE - f3, fD, fE + f3, j2);
        } else if (z3) {
            zS = mayaAccessibilityService.S(fD + fG, fE, fD - fG, fE, j2);
        } else {
            zS = mayaAccessibilityService.S(fD - fG, fE, fD + fG, fE, j2);
        }
        if (zS) {
            fy0.R = strU;
            fy0.S = null;
            fy0.T = null;
            fy0.U = null;
            fy0.V = null;
            fy0.W = null;
            fy0.b0 = 2;
            objC = mayaAccessibilityService.c(strL, fy0);
            if (objC == xu) {
                return xu;
            }
            str2 = strU;
            if (((Boolean) objC).booleanValue()) {
                i5 = i3;
            } else {
                strU = str2;
                str2 = strU;
                i5 = i;
            }
        } else {
            str2 = strU;
            i5 = i;
        }
        if (i5 != 0) {
            i6 = i3;
        } else {
            i6 = 3;
        }
        return new C8744wY0("swipe", i6, str2);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object P(boolean z, InterfaceC4174fU interfaceC4174fU) {
        GY0 gy0;
        if (interfaceC4174fU instanceof GY0) {
            gy0 = (GY0) interfaceC4174fU;
            int i = gy0.T;
            if ((i & Integer.MIN_VALUE) != 0) {
                gy0.T = i - Integer.MIN_VALUE;
            } else {
                gy0 = new GY0(this, interfaceC4174fU);
            }
        } else {
            gy0 = new GY0(this, interfaceC4174fU);
        }
        Object objO = gy0.R;
        Object obj = XU.O;
        int i2 = gy0.T;
        if (i2 == 0) {
            Gg3.i(objO);
            gy0.T = 1;
            objO = O(z, false, null, gy0);
            if (objO == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(objO);
        }
        return Boolean.valueOf(((C8744wY0) objO).a == 1);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x005c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:27:0x005e  */
    /* JADX WARN: Code duplicated, block: B:29:0x0072 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:30:0x0073  */
    /* JADX WARN: Code duplicated, block: B:34:0x0087  */
    /* JADX WARN: Code duplicated, block: B:35:0x008c  */
    /* JADX WARN: Code duplicated, block: B:37:0x008f  */
    /* JADX WARN: Code duplicated, block: B:40:0x009e  */
    /* JADX WARN: Code duplicated, block: B:42:0x00ac A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:44:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:45:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x005c -> B:32:0x007d). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x0073 -> B:31:0x0078). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object R(android.view.accessibility.AccessibilityNodeInfo r11, java.lang.String r12, defpackage.InterfaceC4174fU r13) {
        /*
            r10 = this;
            boolean r0 = r13 instanceof defpackage.HY0
            if (r0 == 0) goto L13
            r0 = r13
            HY0 r0 = (defpackage.HY0) r0
            int r1 = r0.Y
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.Y = r1
            goto L18
        L13:
            HY0 r0 = new HY0
            r0.<init>(r10, r13)
        L18:
            java.lang.Object r13 = r0.W
            XU r1 = defpackage.XU.O
            int r2 = r0.Y
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L41
            if (r2 == r4) goto L33
            if (r2 != r3) goto L2b
            defpackage.Gg3.i(r13)
            goto Lad
        L2b:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L33:
            int r11 = r0.V
            int r12 = r0.U
            java.lang.String r2 = r0.T
            android.view.accessibility.AccessibilityNodeInfo r5 = r0.S
            com.getmaya.android.automation.MayaAccessibilityService r6 = r0.R
            defpackage.Gg3.i(r13)
            goto L78
        L41:
            defpackage.Gg3.i(r13)
            if (r11 != 0) goto L49
            java.lang.Boolean r11 = java.lang.Boolean.FALSE
            return r11
        L49:
            boolean r13 = Q(r11, r12)
            if (r13 != 0) goto L52
            java.lang.Boolean r11 = java.lang.Boolean.FALSE
            return r11
        L52:
            r13 = 4
            r2 = 0
            r6 = r10
            r9 = r12
            r12 = r11
            r11 = r2
            r2 = r0
            r0 = r9
        L5a:
            if (r11 >= r13) goto Lb0
            if (r11 <= 0) goto L7d
            r2.R = r6
            r2.S = r12
            r2.T = r0
            r2.U = r13
            r2.V = r11
            r2.Y = r4
            r7 = 150(0x96, double:7.4E-322)
            java.lang.Object r5 = defpackage.R03.b(r7, r2)
            if (r5 != r1) goto L73
            return r1
        L73:
            r5 = r12
            r12 = r13
            r9 = r2
            r2 = r0
            r0 = r9
        L78:
            r13 = r12
            r12 = r5
            r9 = r2
            r2 = r0
            r0 = r9
        L7d:
            r12.refresh()
            java.lang.CharSequence r5 = r12.getText()
            r7 = 0
            if (r5 == 0) goto L8c
            java.lang.String r5 = r5.toString()
            goto L8d
        L8c:
            r5 = r7
        L8d:
            if (r5 != 0) goto L91
            java.lang.String r5 = ""
        L91:
            boolean r8 = r12.isPassword()
            r6.getClass()
            boolean r5 = defpackage.X93.d(r5, r0, r8)
            if (r5 == 0) goto Lae
            r2.R = r7
            r2.S = r7
            r2.T = r7
            r2.Y = r3
            java.lang.Object r13 = r6.t(r12, r0, r2)
            if (r13 != r1) goto Lad
            return r1
        Lad:
            return r13
        Lae:
            int r11 = r11 + r4
            goto L5a
        Lb0:
            java.lang.Boolean r11 = java.lang.Boolean.FALSE
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.getmaya.android.automation.MayaAccessibilityService.R(android.view.accessibility.AccessibilityNodeInfo, java.lang.String, fU):java.lang.Object");
    }

    public final boolean S(float f, float f2, float f3, float f4, long j) {
        Path path = new Path();
        path.moveTo(f, f2);
        path.lineTo(f3, f4);
        return dispatchGesture(new GestureDescription.Builder().addStroke(new GestureDescription.StrokeDescription(path, 0L, j)).build(), null, null);
    }

    public final boolean T(float f, float f2) {
        Path path = new Path();
        path.moveTo(f, f2);
        boolean zDispatchGesture = dispatchGesture(new GestureDescription.Builder().addStroke(new GestureDescription.StrokeDescription(path, 0L, 60L)).build(), null, null);
        if (zDispatchGesture) {
            C5624kt2 c5624kt2 = (C5624kt2) this.P.getValue();
            if (C8711wQ.l) {
                c5624kt2.b.post(new RunnableC4822ht2(c5624kt2, f, f2));
            } else {
                c5624kt2.getClass();
            }
        }
        return zDispatchGesture;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    public final Object U(AccessibilityNodeInfo accessibilityNodeInfo, long j, InterfaceC4174fU interfaceC4174fU) {
        IY0 iy0;
        String strL;
        long j2;
        MayaAccessibilityService mayaAccessibilityService;
        boolean z;
        String str;
        AccessibilityNodeInfo accessibilityNodeInfo2;
        if (interfaceC4174fU instanceof IY0) {
            iy0 = (IY0) interfaceC4174fU;
            int i = iy0.Z;
            if ((i & Integer.MIN_VALUE) != 0) {
                iy0.Z = i - Integer.MIN_VALUE;
            } else {
                iy0 = new IY0(this, interfaceC4174fU);
            }
        } else {
            iy0 = new IY0(this, interfaceC4174fU);
        }
        IY0 iy1 = iy0;
        Object objV = iy1.X;
        XU xu = XU.O;
        int i2 = iy1.Z;
        if (i2 != 0) {
            if (i2 == 1) {
                z = iy1.W;
                j2 = iy1.V;
                String str2 = iy1.U;
                String str3 = iy1.T;
                AccessibilityNodeInfo accessibilityNodeInfo3 = iy1.S;
                MayaAccessibilityService mayaAccessibilityService2 = iy1.R;
                Gg3.i(objV);
                str = str2;
                strL = str3;
                accessibilityNodeInfo2 = accessibilityNodeInfo3;
                mayaAccessibilityService = mayaAccessibilityService2;
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(objV);
            }
        }
        Gg3.i(objV);
        if (accessibilityNodeInfo == null) {
            return Boolean.FALSE;
        }
        strL = L();
        String strC = C(accessibilityNodeInfo);
        boolean zG = g(accessibilityNodeInfo);
        if (!zG && !W(accessibilityNodeInfo)) {
            return Boolean.FALSE;
        }
        iy1.R = this;
        iy1.S = accessibilityNodeInfo;
        iy1.T = strL;
        iy1.U = strC;
        iy1.V = j;
        iy1.W = zG;
        iy1.Z = 1;
        objV = V(j, this, strL, accessibilityNodeInfo, strC, iy1);
        if (objV == xu) {
            return xu;
        }
        j2 = j;
        mayaAccessibilityService = this;
        z = zG;
        str = strC;
        accessibilityNodeInfo2 = accessibilityNodeInfo;
        if (((Boolean) objV).booleanValue()) {
            return Boolean.TRUE;
        }
        if (z) {
            mayaAccessibilityService.getClass();
            if ((accessibilityNodeInfo2 == null || !accessibilityNodeInfo2.isCheckable()) && mayaAccessibilityService.W(accessibilityNodeInfo2)) {
                iy1.R = null;
                iy1.S = null;
                iy1.T = null;
                iy1.U = null;
                iy1.Z = 2;
                objV = V(j2, mayaAccessibilityService, strL, accessibilityNodeInfo2, str, iy1);
                return objV == xu ? xu : objV;
            }
        }
        return Boolean.FALSE;
    }

    public final boolean W(AccessibilityNodeInfo accessibilityNodeInfo) {
        boolean zRefresh;
        C9632zr c9632zrE;
        if (accessibilityNodeInfo == null) {
            return false;
        }
        try {
            zRefresh = accessibilityNodeInfo.refresh();
        } catch (Exception unused) {
            zRefresh = false;
        }
        if (!zRefresh || (c9632zrE = e(accessibilityNodeInfo)) == null) {
            return false;
        }
        C9632zr c9632zrA = c9632zrE.a(K());
        if (c9632zrA.i()) {
            return false;
        }
        return T(c9632zrA.d(), c9632zrA.e());
    }

    public final void X(String str) {
        try {
            File file = AbstractC3806e6.a;
            AbstractC3806e6.b(getApplicationContext());
            AbstractC3806e6.c(str);
        } catch (Throwable unused) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:57:0x014b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:58:0x014d  */
    /* JADX WARN: Code duplicated, block: B:60:0x0167 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:61:0x0168  */
    /* JADX WARN: Code duplicated, block: B:65:0x0174  */
    /* JADX WARN: Code duplicated, block: B:66:0x0179  */
    /* JADX WARN: Code duplicated, block: B:68:0x017c  */
    /* JADX WARN: Code duplicated, block: B:71:0x018b  */
    /* JADX WARN: Code duplicated, block: B:73:0x019f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:75:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:76:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Type inference failed for: r13v0 */
    /* JADX WARN: Type inference failed for: r13v1, types: [android.view.accessibility.AccessibilityNodeInfo, com.getmaya.android.automation.MayaAccessibilityService, java.lang.String, java.lang.StringBuilder, qG2] */
    /* JADX WARN: Type inference failed for: r13v11 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:53:0x013a -> B:54:0x013d). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:59:0x0165 -> B:63:0x016b). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:61:0x0168 -> B:62:0x0169). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object a0(android.view.accessibility.AccessibilityNodeInfo r17, java.lang.String r18, defpackage.EnumC7067qG2 r19, defpackage.InterfaceC4174fU r20) {
        /*
            Method dump skipped, instruction units count: 424
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.getmaya.android.automation.MayaAccessibilityService.a0(android.view.accessibility.AccessibilityNodeInfo, java.lang.String, qG2, fU):java.lang.Object");
    }

    public final ArrayList b() {
        C2493Xz c2493XzF;
        ArrayList<AccessibilityNodeInfo> arrayListI = i(C3640dU0.m0);
        ArrayList arrayList = new ArrayList();
        for (AccessibilityNodeInfo accessibilityNodeInfo : arrayListI) {
            C8208uY0 c8208uY0 = null;
            if (y(accessibilityNodeInfo) && (c2493XzF = f(accessibilityNodeInfo, 0)) != null) {
                c8208uY0 = new C8208uY0(accessibilityNodeInfo, c2493XzF);
            }
            if (c8208uY0 != null) {
                arrayList.add(c8208uY0);
            }
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b0(long j, long j2, InterfaceC0035Ai0 interfaceC0035Ai0, InterfaceC4174fU interfaceC4174fU) {
        LY0 ly0;
        long jCurrentTimeMillis;
        if (interfaceC4174fU instanceof LY0) {
            ly0 = (LY0) interfaceC4174fU;
            int i = ly0.W;
            if ((i & Integer.MIN_VALUE) != 0) {
                ly0.W = i - Integer.MIN_VALUE;
            } else {
                ly0 = new LY0(this, interfaceC4174fU);
            }
        } else {
            ly0 = new LY0(this, interfaceC4174fU);
        }
        Object obj = ly0.U;
        XU xu = XU.O;
        int i2 = ly0.W;
        if (i2 == 0) {
            Gg3.i(obj);
            jCurrentTimeMillis = System.currentTimeMillis() + j;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            jCurrentTimeMillis = ly0.S;
            j2 = ly0.R;
            interfaceC0035Ai0 = ly0.T;
            Gg3.i(obj);
        }
        while (System.currentTimeMillis() < jCurrentTimeMillis) {
            Object objA = interfaceC0035Ai0.a();
            if (objA != null) {
                return objA;
            }
            ly0.T = interfaceC0035Ai0;
            ly0.R = j2;
            ly0.S = jCurrentTimeMillis;
            ly0.W = 1;
            if (R03.b(j2, ly0) == xu) {
                return xu;
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0048  */
    /* JADX WARN: Code duplicated, block: B:19:0x0058 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:22:0x0063  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x0056 -> B:20:0x0059). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object c(java.lang.String r9, defpackage.InterfaceC4174fU r10) {
        /*
            r8 = this;
            boolean r0 = r10 instanceof defpackage.C9280yY0
            if (r0 == 0) goto L13
            r0 = r10
            yY0 r0 = (defpackage.C9280yY0) r0
            int r1 = r0.W
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.W = r1
            goto L18
        L13:
            yY0 r0 = new yY0
            r0.<init>(r8, r10)
        L18:
            java.lang.Object r10 = r0.U
            XU r1 = defpackage.XU.O
            int r2 = r0.W
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            long r4 = r0.T
            java.lang.String r9 = r0.S
            com.getmaya.android.automation.MayaAccessibilityService r2 = r0.R
            defpackage.Gg3.i(r10)
            goto L59
        L2d:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L35:
            defpackage.Gg3.i(r10)
            long r4 = java.lang.System.currentTimeMillis()
            r6 = 900(0x384, double:4.447E-321)
            long r4 = r4 + r6
            r2 = r8
        L40:
            long r6 = java.lang.System.currentTimeMillis()
            int r10 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r10 >= 0) goto L66
            r0.R = r2
            r0.S = r9
            r0.T = r4
            r0.W = r3
            r6 = 120(0x78, double:5.93E-322)
            java.lang.Object r10 = defpackage.R03.b(r6, r0)
            if (r10 != r1) goto L59
            return r1
        L59:
            java.lang.String r10 = r2.L()
            boolean r10 = r10.equals(r9)
            if (r10 != 0) goto L40
            java.lang.Boolean r9 = java.lang.Boolean.TRUE
            return r9
        L66:
            java.lang.Boolean r9 = java.lang.Boolean.FALSE
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.getmaya.android.automation.MayaAccessibilityService.c(java.lang.String, fU):java.lang.Object");
    }

    public final C2493Xz f(AccessibilityNodeInfo accessibilityNodeInfo, int i) {
        C9632zr c9632zrE = e(accessibilityNodeInfo);
        if (c9632zrE == null) {
            return null;
        }
        CharSequence text = accessibilityNodeInfo.getText();
        String string = text != null ? text.toString() : null;
        CharSequence contentDescription = accessibilityNodeInfo.getContentDescription();
        return new C2493Xz(i, string, contentDescription != null ? contentDescription.toString() : null, u(accessibilityNodeInfo), c9632zrE.a(K()), accessibilityNodeInfo.isClickable(), accessibilityNodeInfo.isEditable(), accessibilityNodeInfo.isEnabled(), accessibilityNodeInfo.isCheckable(), accessibilityNodeInfo.isChecked());
    }

    public final boolean g(AccessibilityNodeInfo accessibilityNodeInfo) {
        if (accessibilityNodeInfo == null) {
            return false;
        }
        if (accessibilityNodeInfo.isClickable() && accessibilityNodeInfo.isEnabled()) {
            boolean zPerformAction = accessibilityNodeInfo.performAction(16);
            if (zPerformAction) {
                B(accessibilityNodeInfo);
            }
            return zPerformAction;
        }
        C9632zr c9632zrE = e(accessibilityNodeInfo);
        C9632zr c9632zrK = K();
        int i = 0;
        for (AccessibilityNodeInfo parent = accessibilityNodeInfo.getParent(); parent != null && i < 5; parent = parent.getParent()) {
            i++;
            if (parent.isClickable() && parent.isEnabled()) {
                C9632zr c9632zrE2 = e(parent);
                if (c9632zrE != null && c9632zrE2 != null && (c9632zrE2.i() || !c9632zrE2.b(c9632zrE.d(), c9632zrE.e()) || (c9632zrK.c() > 0 && (c9632zrE2.c() > c9632zrK.c() * 0.5d || (c9632zrK.f() > 0 && c9632zrE2.f() > ((double) c9632zrK.f()) * 0.6d))))) {
                    return false;
                }
                boolean zPerformAction2 = parent.performAction(16);
                if (zPerformAction2) {
                    B(parent);
                }
                return zPerformAction2;
            }
        }
        return false;
    }

    public final boolean h(AccessibilityNodeInfo accessibilityNodeInfo) {
        if (g(accessibilityNodeInfo)) {
            return true;
        }
        return W(accessibilityNodeInfo);
    }

    public final ArrayList i(InterfaceC0139Bi0 interfaceC0139Bi0) {
        ArrayList arrayList = new ArrayList();
        j(interfaceC0139Bi0, arrayList, getRootInActiveWindow());
        return arrayList;
    }

    public final String k() {
        String string;
        Object next;
        CharSequence packageName;
        Object next2;
        try {
            List<AccessibilityWindowInfo> windows = getWindows();
            ArrayList arrayList = new ArrayList();
            for (Object obj : windows) {
                if (((AccessibilityWindowInfo) obj).getType() == 1) {
                    arrayList.add(obj);
                }
            }
            Iterator it = arrayList.iterator();
            do {
                string = null;
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!((AccessibilityWindowInfo) next).isFocused());
            AccessibilityWindowInfo accessibilityWindowInfo = (AccessibilityWindowInfo) next;
            if (accessibilityWindowInfo == null) {
                Iterator it2 = arrayList.iterator();
                do {
                    if (!it2.hasNext()) {
                        next2 = null;
                        break;
                    }
                    next2 = it2.next();
                } while (!((AccessibilityWindowInfo) next2).isActive());
                accessibilityWindowInfo = (AccessibilityWindowInfo) next2;
            }
            if (accessibilityWindowInfo != null) {
                try {
                    AccessibilityNodeInfo root = accessibilityWindowInfo.getRoot();
                    if (root != null && (packageName = root.getPackageName()) != null) {
                        string = packageName.toString();
                    }
                } catch (Exception unused) {
                }
            }
            if (string != null && !AbstractC8011tn2.o(string) && !AbstractC5868ln2.x(string, "inputmethod", true) && !AbstractC8011tn2.l(string, ".ime", false) && !AbstractC5868ln2.x(string, ".ime.", false) && !x().contains(string)) {
                return string;
            }
            return W;
        } catch (Exception unused2) {
            return W;
        }
    }

    public final boolean l(List list, long j, InterfaceC0139Bi0 interfaceC0139Bi0) {
        Object nu1;
        if (list.size() < 2) {
            return false;
        }
        Path path = new Path();
        path.moveTo(((Number) ((C5911ly1) AbstractC6552oM.I(list)).O).floatValue(), ((Number) ((C5911ly1) AbstractC6552oM.I(list)).P).floatValue());
        for (C5911ly1 c5911ly1 : AbstractC6552oM.D(list, 1)) {
            path.lineTo(((Number) c5911ly1.O).floatValue(), ((Number) c5911ly1.P).floatValue());
        }
        try {
            nu1 = Boolean.valueOf(dispatchGesture(new GestureDescription.Builder().addStroke(new GestureDescription.StrokeDescription(path, 0L, j)).build(), new AY0(interfaceC0139Bi0), null));
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        Object obj = Boolean.FALSE;
        if (nu1 instanceof NU1) {
            nu1 = obj;
        }
        return ((Boolean) nu1).booleanValue();
    }

    public final List m(String str) {
        AccessibilityNodeInfo rootInActiveWindow = getRootInActiveWindow();
        return D(rootInActiveWindow != null ? rootInActiveWindow.findAccessibilityNodeInfosByText(str) : null);
    }

    public final List n(String str) {
        AccessibilityNodeInfo rootInActiveWindow = getRootInActiveWindow();
        return D(rootInActiveWindow != null ? rootInActiveWindow.findAccessibilityNodeInfosByViewId(str) : null);
    }

    public final AccessibilityNodeInfo o(String str) {
        C5766lQ1 c5766lQ1 = new C5766lQ1();
        C5766lQ1 c5766lQ2 = new C5766lQ1();
        C5766lQ1 c5766lQ3 = new C5766lQ1();
        C5766lQ1 c5766lQ4 = new C5766lQ1();
        p(c5766lQ1, str, this, c5766lQ3, c5766lQ2, c5766lQ4, getRootInActiveWindow());
        AccessibilityNodeInfo accessibilityNodeInfo = (AccessibilityNodeInfo) c5766lQ1.O;
        if (accessibilityNodeInfo != null) {
            return accessibilityNodeInfo;
        }
        AccessibilityNodeInfo accessibilityNodeInfo2 = (AccessibilityNodeInfo) c5766lQ2.O;
        if (accessibilityNodeInfo2 != null) {
            return accessibilityNodeInfo2;
        }
        AccessibilityNodeInfo accessibilityNodeInfo3 = (AccessibilityNodeInfo) c5766lQ3.O;
        return accessibilityNodeInfo3 == null ? (AccessibilityNodeInfo) c5766lQ4.O : accessibilityNodeInfo3;
    }

    /* JADX WARN: Code duplicated, block: B:54:0x00ab  */
    @Override // android.accessibilityservice.AccessibilityService
    public final void onAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        CharSequence packageName;
        String string;
        boolean z;
        Object nu1;
        boolean zBooleanValue;
        Object next;
        if (accessibilityEvent == null || accessibilityEvent.getEventType() != 32 || (packageName = accessibilityEvent.getPackageName()) == null || (string = packageName.toString()) == null) {
            return;
        }
        if (!(!AbstractC8011tn2.o(string))) {
            string = null;
        }
        if (string != null) {
            int windowId = accessibilityEvent.getWindowId();
            String packageName2 = getPackageName();
            Set setX = x();
            if (string.equals(packageName2) || string.equals("com.android.systemui") || setX.contains(string) || AbstractC5868ln2.x(string, "inputmethod", true) || AbstractC8011tn2.l(string, ".ime", false) || AbstractC5868ln2.x(string, ".ime.", false)) {
                z = true;
            } else {
                if (windowId < 0) {
                    zBooleanValue = false;
                } else {
                    try {
                        Iterator<T> it = getWindows().iterator();
                        do {
                            if (!it.hasNext()) {
                                next = null;
                                break;
                            }
                            next = it.next();
                        } while (((AccessibilityWindowInfo) next).getId() != windowId);
                        AccessibilityWindowInfo accessibilityWindowInfo = (AccessibilityWindowInfo) next;
                        nu1 = Boolean.valueOf(accessibilityWindowInfo != null && accessibilityWindowInfo.getType() == 2);
                    } catch (Throwable th) {
                        nu1 = new NU1(th);
                    }
                    Object obj = Boolean.FALSE;
                    if (nu1 instanceof NU1) {
                        nu1 = obj;
                    }
                    zBooleanValue = ((Boolean) nu1).booleanValue();
                }
                if (zBooleanValue) {
                    z = true;
                } else {
                    z = false;
                }
            }
            if (!z) {
                boolean z2 = !AbstractC2894ag3.b(W, string);
                W = string;
                if (z2) {
                    Iterator it2 = X.iterator();
                    while (it2.hasNext()) {
                        ((InterfaceC0139Bi0) it2.next()).k(string);
                    }
                }
            }
            try {
                String str = AbstractC0546Fg.a;
                AbstractC0546Fg.a(this, string, z && !string.equals(getPackageName()));
            } catch (Throwable unused) {
            }
            if (string.equals("com.instagram.android")) {
                C4428gQ1 c4428gQ1 = C4428gQ1.a;
                C2020Tk2 c2020Tk2 = C4428gQ1.c;
                if (!(c2020Tk2 != null && c2020Tk2.c())) {
                    Context applicationContext = getApplicationContext();
                    c4428gQ1.j(applicationContext);
                    if (C4428gQ1.f()) {
                        AbstractC5030if3.f(C4428gQ1.b, null, 0, new C3090bQ1(applicationContext, null), 3);
                    }
                }
            }
            GX2 gx2 = GX2.a;
            if (GX2.b.contains(string)) {
                C2020Tk2 c2020Tk3 = GX2.d;
                if (c2020Tk3 != null && c2020Tk3.c()) {
                    return;
                }
                getApplicationContext();
                synchronized (gx2) {
                    C2020Tk2 c2020Tk4 = GX2.e;
                    if (c2020Tk4 == null || !c2020Tk4.c()) {
                        GX2.e = AbstractC5030if3.f(GX2.c, null, 0, new FX2(2, null), 3);
                    }
                }
                gx2.b();
            }
        }
    }

    @Override // android.app.Service
    public final void onDestroy() {
        try {
            C5624kt2 c5624kt2 = (C5624kt2) this.P.getValue();
            c5624kt2.b.post(new RunnableC4554gt2(c5624kt2, 0));
        } catch (Throwable unused) {
        }
        if (V == this) {
            V = null;
        }
        try {
            ((ExecutorService) this.O.getValue()).shutdown();
        } catch (Throwable unused2) {
        }
        super.onDestroy();
    }

    @Override // android.accessibilityservice.AccessibilityService
    public final void onInterrupt() {
    }

    @Override // android.accessibilityservice.AccessibilityService
    public final void onServiceConnected() {
        Object nu1;
        super.onServiceConnected();
        V = this;
        X("A11Y connected");
        try {
            getApplicationContext().getSharedPreferences("maya_a11y", 0).edit().putLong("connected_at", System.currentTimeMillis()).apply();
        } catch (Throwable unused) {
        }
        int i = Build.VERSION.SDK_INT;
        if (i >= 34) {
            try {
                AccessibilityServiceInfo serviceInfo = getServiceInfo();
                if (serviceInfo != null) {
                    int i2 = serviceInfo.flags;
                    if ((i2 & 32768) == 0) {
                        serviceInfo.flags = i2 | 32768;
                        setServiceInfo(serviceInfo);
                        X("A11Y input method asked for sdk=" + i + " made=" + (getInputMethod() != null));
                    }
                }
                nu1 = UG2.a;
            } catch (Throwable th) {
                nu1 = new NU1(th);
            }
            Throwable thA = OU1.a(nu1);
            if (thA != null) {
                X("A11Y input method could not be asked for: ".concat(thA.getClass().getSimpleName()));
            }
        } else if (i >= 33) {
            X("A11Y input method not asked for sdk=" + i + " - Android 13 crashes with it");
        }
        if (!this.R) {
            try {
                IntentFilter intentFilter = new IntentFilter("android.intent.action.SCREEN_OFF");
                if (Build.VERSION.SDK_INT >= 33) {
                    registerReceiver(this.Q, intentFilter, 4);
                } else {
                    registerReceiver(this.Q, intentFilter);
                }
                this.R = true;
            } catch (Throwable unused2) {
            }
        }
        C4428gQ1.a.j(this);
    }

    @Override // android.app.Service
    public final boolean onUnbind(Intent intent) {
        X("A11Y unbound");
        if (this.R) {
            try {
                unregisterReceiver(this.Q);
            } catch (Throwable unused) {
            }
        }
        this.R = false;
        try {
            C5624kt2 c5624kt2 = (C5624kt2) this.P.getValue();
            c5624kt2.b.post(new RunnableC4554gt2(c5624kt2, 0));
        } catch (Throwable unused2) {
        }
        if (V == this) {
            V = null;
        }
        return super.onUnbind(intent);
    }

    public final AccessibilityNodeInfo q(String str) {
        List<AccessibilityNodeInfo> listFindAccessibilityNodeInfosByViewId;
        AccessibilityNodeInfo rootInActiveWindow = getRootInActiveWindow();
        Object obj = null;
        if (rootInActiveWindow == null || (listFindAccessibilityNodeInfosByViewId = rootInActiveWindow.findAccessibilityNodeInfosByViewId(str)) == null) {
            return null;
        }
        for (Object obj2 : listFindAccessibilityNodeInfosByViewId) {
            if (y((AccessibilityNodeInfo) obj2)) {
                obj = obj2;
                break;
            }
        }
        AccessibilityNodeInfo accessibilityNodeInfo = (AccessibilityNodeInfo) obj;
        return accessibilityNodeInfo == null ? (AccessibilityNodeInfo) AbstractC6552oM.K(listFindAccessibilityNodeInfosByViewId) : accessibilityNodeInfo;
    }

    public final AccessibilityNodeInfo r() {
        Object next;
        AccessibilityNodeInfo rootInActiveWindow = getRootInActiveWindow();
        Object next2 = null;
        if (rootInActiveWindow == null) {
            return null;
        }
        try {
            AccessibilityNodeInfo accessibilityNodeInfoFindFocus = rootInActiveWindow.findFocus(1);
            if (accessibilityNodeInfoFindFocus != null) {
                if (!accessibilityNodeInfoFindFocus.isEditable() || !y(accessibilityNodeInfoFindFocus)) {
                    accessibilityNodeInfoFindFocus = null;
                }
                if (accessibilityNodeInfoFindFocus != null) {
                    return accessibilityNodeInfoFindFocus;
                }
            }
        } catch (Exception unused) {
        }
        ArrayList arrayListI = i(C3640dU0.n0);
        ArrayList arrayList = new ArrayList();
        for (Object obj : arrayListI) {
            if (y((AccessibilityNodeInfo) obj)) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!((AccessibilityNodeInfo) next).isFocused());
        AccessibilityNodeInfo accessibilityNodeInfo = (AccessibilityNodeInfo) next;
        if (accessibilityNodeInfo != null) {
            return accessibilityNodeInfo;
        }
        Iterator it2 = arrayList.iterator();
        if (it2.hasNext()) {
            next2 = it2.next();
            if (it2.hasNext()) {
                C9632zr c9632zrE = e((AccessibilityNodeInfo) next2);
                int iE = c9632zrE != null ? c9632zrE.e() : 0;
                do {
                    Object next3 = it2.next();
                    C9632zr c9632zrE2 = e((AccessibilityNodeInfo) next3);
                    int iE2 = c9632zrE2 != null ? c9632zrE2.e() : 0;
                    if (iE < iE2) {
                        next2 = next3;
                        iE = iE2;
                    }
                } while (it2.hasNext());
            }
        }
        AccessibilityNodeInfo accessibilityNodeInfo2 = (AccessibilityNodeInfo) next2;
        return accessibilityNodeInfo2 != null ? accessibilityNodeInfo2 : (AccessibilityNodeInfo) AbstractC6552oM.K(arrayListI);
    }

    public final C0623Fz0 s() {
        return (C0623Fz0) this.U.getValue();
    }

    /* JADX WARN: Code duplicated, block: B:36:0x009f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:37:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:39:0x00b5 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:42:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:43:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:45:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:48:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:50:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:51:0x00da  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:36:0x009f -> B:40:0x00b6). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:38:0x00b3 -> B:40:0x00b6). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object t(android.view.accessibility.AccessibilityNodeInfo r13, java.lang.String r14, defpackage.InterfaceC4174fU r15) {
        /*
            Method dump skipped, instruction units count: 221
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.getmaya.android.automation.MayaAccessibilityService.t(android.view.accessibility.AccessibilityNodeInfo, java.lang.String, fU):java.lang.Object");
    }

    public final Set x() {
        String string;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (jElapsedRealtime - this.T < 60000 && this.T != 0) {
            return this.S;
        }
        HashSet hashSet = new HashSet();
        try {
            String string2 = Settings.Secure.getString(getContentResolver(), "default_input_method");
            String str = null;
            if (string2 != null && (string = AbstractC5868ln2.s0(string2).toString()) != null) {
                String strL0 = AbstractC5868ln2.l0(string, '/', string);
                if (strL0.length() > 0) {
                    str = strL0;
                }
            }
            if (str != null) {
                hashSet.add(str);
            }
        } catch (Throwable unused) {
        }
        try {
            Iterator<T> it = ((InputMethodManager) getSystemService("input_method")).getEnabledInputMethodList().iterator();
            while (it.hasNext()) {
                hashSet.add(((InputMethodInfo) it.next()).getPackageName());
            }
        } catch (Throwable unused2) {
        }
        hashSet.remove(getPackageName());
        this.S = hashSet;
        this.T = jElapsedRealtime;
        return hashSet;
    }

    public final boolean y(AccessibilityNodeInfo accessibilityNodeInfo) {
        C9632zr c9632zrE;
        if (accessibilityNodeInfo == null || !accessibilityNodeInfo.isVisibleToUser() || (c9632zrE = e(accessibilityNodeInfo)) == null) {
            return false;
        }
        return c9632zrE.h(K());
    }

    public final ArrayList z(String str) {
        ArrayList arrayListE = E(str, true);
        return true ^ arrayListE.isEmpty() ? arrayListE : E(str, false);
    }
}
