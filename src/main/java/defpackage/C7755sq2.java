package defpackage;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityWindowInfo;
import com.getmaya.android.automation.MayaAccessibilityService;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: sq2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7755sq2 {
    public static final C7755sq2 a = new C7755sq2();
    public static final C0772Hk1 b = AbstractC9162y53.a();

    public static final Object a(MayaAccessibilityService mayaAccessibilityService, AbstractC4710hU abstractC4710hU) {
        Object nu1;
        if (Build.VERSION.SDK_INT >= 31) {
            mayaAccessibilityService.performGlobalAction(15);
        } else {
            try {
                List<AccessibilityWindowInfo> windows = mayaAccessibilityService.getWindows();
                boolean z = false;
                if (!windows.isEmpty()) {
                    for (AccessibilityWindowInfo accessibilityWindowInfo : windows) {
                        if (accessibilityWindowInfo.getType() == 3 && accessibilityWindowInfo.isFocused()) {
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
            if (((Boolean) nu1).booleanValue()) {
                mayaAccessibilityService.performGlobalAction(1);
            }
        }
        Object objB = R03.b(250L, abstractC4710hU);
        return objB == XU.O ? objB : UG2.a;
    }

    public static final boolean b(AccessibilityNodeInfo accessibilityNodeInfo) {
        if (accessibilityNodeInfo.isCheckable()) {
            return true;
        }
        CharSequence className = accessibilityNodeInfo.getClassName();
        String string = className != null ? className.toString() : null;
        if (string == null) {
            string = "";
        }
        return AbstractC8011tn2.l(string, "Switch", false) || AbstractC8011tn2.l(string, "SwitchCompat", false) || AbstractC8011tn2.l(string, "ToggleButton", false) || AbstractC8011tn2.l(string, "CheckBox", false) || AbstractC8011tn2.l(string, "RadioButton", false);
    }

    public static final Q82 c(AccessibilityNodeInfo accessibilityNodeInfo) {
        C9632zr c9632zrE = MayaAccessibilityService.e(accessibilityNodeInfo);
        if (c9632zrE != null) {
            return new Q82(c9632zrE.a, c9632zrE.b, c9632zrE.c, c9632zrE.d);
        }
        return null;
    }

    public static final boolean d(Context context, C0381Dq2 c0381Dq2) {
        Object nu1;
        try {
            context.startActivity((c0381Dq2.d.length() > 0 ? new Intent("android.intent.action.MAIN").setClassName(c0381Dq2.c, c0381Dq2.d) : new Intent(c0381Dq2.b)).addFlags(268435456));
            nu1 = UG2.a;
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        return !(nu1 instanceof NU1);
    }

    public static EnumC0277Cq2 f(AccessibilityNodeInfo accessibilityNodeInfo) {
        if (accessibilityNodeInfo == null || !accessibilityNodeInfo.isCheckable()) {
            return EnumC0277Cq2.Q;
        }
        Boolean boolValueOf = Boolean.valueOf(accessibilityNodeInfo.isChecked());
        if (boolValueOf.equals(Boolean.TRUE)) {
            return EnumC0277Cq2.O;
        }
        if (boolValueOf.equals(Boolean.FALSE)) {
            return EnumC0277Cq2.P;
        }
        throw new C6288nN();
    }

    public static void g(AccessibilityNodeInfo accessibilityNodeInfo, ArrayList arrayList) {
        Object nu1;
        if (accessibilityNodeInfo == null) {
            return;
        }
        arrayList.add(accessibilityNodeInfo);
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
            g((AccessibilityNodeInfo) nu1, arrayList);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object e(Context context, R82 r82, boolean z, String str, InterfaceC4174fU interfaceC4174fU) throws Throwable {
        C7487rq2 c7487rq2;
        C0772Hk1 c0772Hk1;
        InterfaceC0460Ek1 interfaceC0460Ek1;
        if (interfaceC4174fU instanceof C7487rq2) {
            c7487rq2 = (C7487rq2) interfaceC4174fU;
            int i = c7487rq2.Y;
            if ((i & Integer.MIN_VALUE) != 0) {
                c7487rq2.Y = i - Integer.MIN_VALUE;
            } else {
                c7487rq2 = new C7487rq2(this, interfaceC4174fU);
            }
        } else {
            c7487rq2 = new C7487rq2(this, interfaceC4174fU);
        }
        Object obj = c7487rq2.W;
        XU xu = XU.O;
        int i2 = c7487rq2.Y;
        try {
            if (i2 == 0) {
                Gg3.i(obj);
                c7487rq2.R = context;
                c7487rq2.S = r82;
                c7487rq2.T = str;
                c0772Hk1 = b;
                c7487rq2.U = c0772Hk1;
                c7487rq2.V = z;
                c7487rq2.Y = 1;
                if (c0772Hk1.d(c7487rq2, null) == xu) {
                    return xu;
                }
            } else {
                if (i2 != 1) {
                    if (i2 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    interfaceC0460Ek1 = (InterfaceC0460Ek1) c7487rq2.R;
                    try {
                        Gg3.i(obj);
                        AbstractC0069Aq2 abstractC0069Aq2 = (AbstractC0069Aq2) obj;
                        ((C0772Hk1) interfaceC0460Ek1).f(null);
                        return abstractC0069Aq2;
                    } catch (Throwable th) {
                        th = th;
                        ((C0772Hk1) interfaceC0460Ek1).f(null);
                        throw th;
                    }
                }
                z = c7487rq2.V;
                C0772Hk1 c0772Hk2 = c7487rq2.U;
                str = c7487rq2.T;
                r82 = c7487rq2.S;
                Context context2 = (Context) c7487rq2.R;
                Gg3.i(obj);
                c0772Hk1 = c0772Hk2;
                context = context2;
            }
            C7220qq2 c7220qq2 = new C7220qq2(context.getApplicationContext(), r82, z, str);
            c7487rq2.R = c0772Hk1;
            c7487rq2.S = null;
            c7487rq2.T = null;
            c7487rq2.U = null;
            c7487rq2.Y = 2;
            Object objH = c7220qq2.h(c7487rq2);
            if (objH == xu) {
                return xu;
            }
            C0772Hk1 c0772Hk3 = c0772Hk1;
            obj = objH;
            interfaceC0460Ek1 = c0772Hk3;
            AbstractC0069Aq2 abstractC0069Aq3 = (AbstractC0069Aq2) obj;
            ((C0772Hk1) interfaceC0460Ek1).f(null);
            return abstractC0069Aq3;
        } catch (Throwable th2) {
            th = th2;
            interfaceC0460Ek1 = c0772Hk1;
            ((C0772Hk1) interfaceC0460Ek1).f(null);
            throw th;
        }
    }
}
