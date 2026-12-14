package defpackage;

import android.view.accessibility.AccessibilityNodeInfo;
import com.getmaya.android.automation.MayaAccessibilityService;
import com.getmaya.android.core.MayaForegroundService;
import java.io.File;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class GX2 {
    public static final GX2 a = new GX2();
    public static final Set b = B52.i("com.google.android.youtube", "com.google.android.apps.youtube.music");
    public static final C3639dU c = AbstractC8746wY2.d(AbstractC1743Qt1.b(F63.b(), AbstractC5651l00.a));
    public static volatile C2020Tk2 d;
    public static volatile C2020Tk2 e;

    /* JADX WARN: Code duplicated, block: B:57:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public static final Object a(WU wu, InterfaceC4174fU interfaceC4174fU) {
        CX2 cx2;
        long jCurrentTimeMillis;
        Object nu1;
        Object nu2;
        Object next;
        GX2 gx2 = a;
        if (interfaceC4174fU instanceof CX2) {
            cx2 = (CX2) interfaceC4174fU;
            int i = cx2.V;
            if ((i & Integer.MIN_VALUE) != 0) {
                cx2.V = i - Integer.MIN_VALUE;
            } else {
                cx2 = new CX2(interfaceC4174fU);
            }
        } else {
            cx2 = new CX2(interfaceC4174fU);
        }
        Object obj = cx2.U;
        XU xu = XU.O;
        int i2 = cx2.V;
        if (i2 == 0) {
            Gg3.i(obj);
            jCurrentTimeMillis = System.currentTimeMillis();
        } else {
            if (i2 != 1 && i2 != 2 && i2 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            jCurrentTimeMillis = cx2.T;
            wu = cx2.S;
            gx2 = cx2.R;
            Gg3.i(obj);
        }
        while (AbstractC8746wY2.j(wu)) {
            gx2.getClass();
            List list = AbstractC4635hB0.a;
            if (!AbstractC4635hB0.m((EnumC5004ia1) MayaForegroundService.k6.O.getValue())) {
                synchronized (gx2) {
                    if (d == wu.i().N(Rg3.X)) {
                        d = null;
                    }
                }
                AbstractC3806e6.c("YT ad skipper stopped: Maya is off");
                return UG2.a;
            }
            C3775e c3775e = C3775e.a;
            MayaAccessibilityService mayaAccessibilityService = MayaAccessibilityService.V;
            MayaAccessibilityService mayaAccessibilityService2 = MayaAccessibilityService.V;
            String strK = mayaAccessibilityService2 != null ? mayaAccessibilityService2.k() : null;
            if (mayaAccessibilityService2 != null && AbstractC6552oM.B(b, strK)) {
                jCurrentTimeMillis = System.currentTimeMillis();
                try {
                    AccessibilityNodeInfo rootInActiveWindow = mayaAccessibilityService2.getRootInActiveWindow();
                    if (rootInActiveWindow != null) {
                        List<AccessibilityNodeInfo> listFindAccessibilityNodeInfosByViewId = rootInActiveWindow.findAccessibilityNodeInfosByViewId(strK + ":id/skip_ad_button");
                        if (listFindAccessibilityNodeInfosByViewId != null) {
                            Iterator<T> it = listFindAccessibilityNodeInfosByViewId.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    next = null;
                                    break;
                                }
                                next = it.next();
                                AccessibilityNodeInfo accessibilityNodeInfo = (AccessibilityNodeInfo) next;
                                if (accessibilityNodeInfo.isClickable() && mayaAccessibilityService2.y(accessibilityNodeInfo)) {
                                    break;
                                }
                            }
                            nu1 = (AccessibilityNodeInfo) next;
                        } else {
                            nu1 = null;
                        }
                    } else {
                        nu1 = null;
                    }
                } catch (Throwable th) {
                    nu1 = new NU1(th);
                }
                AccessibilityNodeInfo accessibilityNodeInfo2 = (AccessibilityNodeInfo) (nu1 instanceof NU1 ? null : nu1);
                if (accessibilityNodeInfo2 != null) {
                    try {
                        nu2 = Boolean.valueOf(mayaAccessibilityService2.h(accessibilityNodeInfo2));
                    } catch (Throwable th2) {
                        nu2 = new NU1(th2);
                    }
                    Object obj2 = Boolean.FALSE;
                    if (nu2 instanceof NU1) {
                        nu2 = obj2;
                    }
                    boolean zBooleanValue = ((Boolean) nu2).booleanValue();
                    File file = AbstractC3806e6.a;
                    AbstractC6079mb1.k("YT ad skip pressed ok=", zBooleanValue);
                    cx2.R = gx2;
                    cx2.S = wu;
                    cx2.T = jCurrentTimeMillis;
                    cx2.V = 2;
                    if (R03.b(1500L, cx2) == xu) {
                        return xu;
                    }
                } else {
                    cx2.R = gx2;
                    cx2.S = wu;
                    cx2.T = jCurrentTimeMillis;
                    cx2.V = 3;
                    if (R03.b(500L, cx2) == xu) {
                        return xu;
                    }
                }
            } else {
                if (System.currentTimeMillis() - jCurrentTimeMillis > 60000) {
                    synchronized (gx2) {
                        if (d == wu.i().N(Rg3.X)) {
                            d = null;
                        }
                    }
                    AbstractC3806e6.c("YT ad skipper stopped: YouTube away");
                    return UG2.a;
                }
                cx2.R = gx2;
                cx2.S = wu;
                cx2.T = jCurrentTimeMillis;
                cx2.V = 1;
                if (R03.b(2000L, cx2) == xu) {
                    return xu;
                }
            }
        }
        return UG2.a;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x000e  */
    public final synchronized void b() {
        boolean z;
        C2020Tk2 c2020Tk2 = d;
        if (c2020Tk2 != null) {
            z = true;
            if (!c2020Tk2.c()) {
                z = false;
            }
        } else {
            z = false;
        }
        if (!z) {
            List list = AbstractC4635hB0.a;
            if (AbstractC4635hB0.m((EnumC5004ia1) MayaForegroundService.k6.O.getValue())) {
                d = AbstractC5030if3.f(c, null, 0, new DX2(2, null), 3);
                AbstractC3806e6.c("YT ad skipper started");
            }
        }
    }
}
