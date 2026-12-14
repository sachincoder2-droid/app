package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityWindowInfo;
import com.getmaya.android.automation.MayaAccessibilityService;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class ZP1 {
    public static volatile ZP1 i;
    public static final Object j = new Object();
    public static final List k = AbstractC6820pM.i("Start over", "Discard", "Discard reel", "Discard video");
    public final Context a;
    public final List b;
    public final IP1 c;
    public final ArrayList d;
    public final C9062xi2 e;
    public final LinkedHashMap f;
    public EnumC2778aF1 g;
    public final HashSet h;

    public ZP1(Context context, List list, IP1 ip1) {
        this.a = context;
        this.b = list;
        this.c = ip1;
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            AbstractC8159uM.u(AbstractC2894ag3.d((EnumC2778aF1) it.next()), arrayList);
        }
        this.d = arrayList;
        this.e = new C9062xi2(context);
        this.f = new LinkedHashMap();
        this.h = new HashSet();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Object a(ZP1 zp1, C9513zP1 c9513zP1, String str, InterfaceC4174fU interfaceC4174fU) {
        QP1 qp1;
        CancellationException cancellationException;
        C8977xP1 c8977xP1E;
        ZP1 zp2;
        Object objM;
        Object objO;
        Object objF;
        Object objT;
        Object objG;
        AbstractC8811wm2 abstractC8811wm2;
        zp1.getClass();
        if (interfaceC4174fU instanceof QP1) {
            qp1 = (QP1) interfaceC4174fU;
            int i2 = qp1.W;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                qp1.W = i2 - Integer.MIN_VALUE;
            } else {
                qp1 = new QP1(zp1, interfaceC4174fU);
            }
        } else {
            qp1 = new QP1(zp1, interfaceC4174fU);
        }
        Object obj = qp1.U;
        XU xu = XU.O;
        try {
            switch (qp1.W) {
                case 0:
                    Gg3.i(obj);
                    if (i != zp1) {
                        return new C8275um2("This reel job is no longer current.");
                    }
                    C8977xP1 c8977xP1 = C8977xP1.h;
                    c8977xP1E = Zf3.e(c9513zP1.a);
                    if (zp1.f.containsKey(c9513zP1.a)) {
                        return c9513zP1.b == 5 ? zp1.h(c9513zP1.a) : new C8007tm2(AbstractC3708dj.j(c9513zP1.a.P, ": skipped — this app's reel already has its result."));
                    }
                    try {
                        int iC = AbstractC0094Ax.C(c9513zP1.b);
                        if (iC == 0) {
                            qp1.R = zp1;
                            qp1.S = c9513zP1;
                            qp1.T = c8977xP1E;
                            qp1.W = 1;
                            objM = zp1.m(c8977xP1E, qp1);
                            if (objM == xu) {
                                return xu;
                            }
                            abstractC8811wm2 = (AbstractC8811wm2) objM;
                            return abstractC8811wm2;
                        }
                        if (iC == 1) {
                            qp1.R = zp1;
                            qp1.S = c9513zP1;
                            qp1.T = c8977xP1E;
                            qp1.W = 2;
                            objO = zp1.o(c8977xP1E, qp1);
                            if (objO == xu) {
                                return xu;
                            }
                            abstractC8811wm2 = (AbstractC8811wm2) objO;
                            return abstractC8811wm2;
                        }
                        if (iC == 2) {
                            qp1.R = zp1;
                            qp1.S = c9513zP1;
                            qp1.T = c8977xP1E;
                            qp1.W = 3;
                            objF = zp1.f(c8977xP1E, str, qp1);
                            if (objF == xu) {
                                return xu;
                            }
                            abstractC8811wm2 = (AbstractC8811wm2) objF;
                            return abstractC8811wm2;
                        }
                        if (iC == 3) {
                            qp1.R = zp1;
                            qp1.S = c9513zP1;
                            qp1.T = c8977xP1E;
                            qp1.W = 4;
                            objT = zp1.t(c8977xP1E, qp1);
                            if (objT == xu) {
                                return xu;
                            }
                            abstractC8811wm2 = (AbstractC8811wm2) objT;
                            return abstractC8811wm2;
                        }
                        if (iC != 4) {
                            throw new C6288nN();
                        }
                        qp1.R = zp1;
                        qp1.S = c9513zP1;
                        qp1.T = c8977xP1E;
                        qp1.W = 5;
                        objG = zp1.g(c8977xP1E, qp1);
                        if (objG == xu) {
                            return xu;
                        }
                        abstractC8811wm2 = (AbstractC8811wm2) objG;
                        return abstractC8811wm2;
                    } catch (CancellationException e) {
                        cancellationException = e;
                        zp2 = zp1;
                        CancellationException cancellationException2 = cancellationException;
                        EnumC2778aF1 enumC2778aF1 = zp2.g;
                        EnumC2778aF1 enumC2778aF2 = c9513zP1.a;
                        if (enumC2778aF1 != enumC2778aF2 || zp2.h.contains(enumC2778aF2)) {
                            throw cancellationException2;
                        }
                        C1303Mn1 c1303Mn1 = C1303Mn1.P;
                        RP1 rp1 = new RP1(zp2, c8977xP1E, null);
                        qp1.R = cancellationException2;
                        qp1.S = null;
                        qp1.T = null;
                        qp1.W = 6;
                        if (AbstractC5030if3.h(c1303Mn1, rp1, qp1) == xu) {
                            return xu;
                        }
                        throw cancellationException2;
                    }
                case 1:
                    C8977xP1 c8977xP2 = qp1.T;
                    C9513zP1 c9513zP2 = qp1.S;
                    Gg3.i(obj);
                    objM = obj;
                    abstractC8811wm2 = (AbstractC8811wm2) objM;
                    return abstractC8811wm2;
                case 2:
                    C8977xP1 c8977xP3 = qp1.T;
                    C9513zP1 c9513zP3 = qp1.S;
                    Gg3.i(obj);
                    objO = obj;
                    abstractC8811wm2 = (AbstractC8811wm2) objO;
                    return abstractC8811wm2;
                case 3:
                    C8977xP1 c8977xP4 = qp1.T;
                    C9513zP1 c9513zP4 = qp1.S;
                    Gg3.i(obj);
                    objF = obj;
                    abstractC8811wm2 = (AbstractC8811wm2) objF;
                    return abstractC8811wm2;
                case 4:
                    C8977xP1 c8977xP5 = qp1.T;
                    C9513zP1 c9513zP5 = qp1.S;
                    Gg3.i(obj);
                    objT = obj;
                    abstractC8811wm2 = (AbstractC8811wm2) objT;
                    return abstractC8811wm2;
                case 5:
                    C8977xP1 c8977xP6 = qp1.T;
                    C9513zP1 c9513zP6 = qp1.S;
                    Gg3.i(obj);
                    objG = obj;
                    abstractC8811wm2 = (AbstractC8811wm2) objG;
                    return abstractC8811wm2;
                case 6:
                    CancellationException cancellationException3 = (CancellationException) qp1.R;
                    Gg3.i(obj);
                    throw cancellationException3;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } catch (CancellationException e2) {
            cancellationException = e2;
            c8977xP1E = zp1;
            zp2 = str;
        }
    }

    public static AccessibilityNodeInfo i(MayaAccessibilityService mayaAccessibilityService, C8977xP1 c8977xP1, String str, String str2) {
        Object next;
        Object next2;
        String str3 = c8977xP1.a.a.O;
        if (str.length() > 0) {
            Iterator it = mayaAccessibilityService.n(str3 + ":id/" + str).iterator();
            do {
                if (!it.hasNext()) {
                    next2 = null;
                    break;
                }
                next2 = it.next();
            } while (!mayaAccessibilityService.y((AccessibilityNodeInfo) next2));
            AccessibilityNodeInfo accessibilityNodeInfo = (AccessibilityNodeInfo) next2;
            if (accessibilityNodeInfo != null) {
                return accessibilityNodeInfo;
            }
        }
        if (str2.length() != 0) {
            List list = C3973ei2.j;
            if (!AbstractC3518d13.b(str2)) {
                Iterator it2 = mayaAccessibilityService.z(str2).iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it2.next();
                    C8208uY0 c8208uY0 = (C8208uY0) next;
                    if (mayaAccessibilityService.y(c8208uY0.a)) {
                        AccessibilityNodeInfo accessibilityNodeInfo2 = c8208uY0.a;
                        CharSequence packageName = accessibilityNodeInfo2.getPackageName();
                        if (AbstractC2894ag3.b(packageName != null ? packageName.toString() : null, str3) && n(accessibilityNodeInfo2, str2)) {
                            break;
                        }
                    }
                }
                C8208uY0 c8208uY1 = (C8208uY0) next;
                if (c8208uY1 != null) {
                    return c8208uY1.a;
                }
                return null;
            }
        }
        return null;
    }

    public static final Intent k(ZP1 zp1) {
        Intent intent = new Intent("android.intent.action.SEND");
        intent.setType(zp1.c.c);
        intent.putExtra("android.intent.extra.STREAM", zp1.c.a);
        intent.addFlags(268435457);
        return intent;
    }

    public static boolean n(AccessibilityNodeInfo accessibilityNodeInfo, String str) {
        String string;
        String string2;
        CharSequence text = accessibilityNodeInfo.getText();
        String string3 = null;
        if (!AbstractC8011tn2.n((text == null || (string2 = text.toString()) == null) ? null : AbstractC5868ln2.s0(string2).toString(), str)) {
            CharSequence contentDescription = accessibilityNodeInfo.getContentDescription();
            if (contentDescription != null && (string = contentDescription.toString()) != null) {
                string3 = AbstractC5868ln2.s0(string).toString();
            }
            if (!AbstractC8011tn2.n(string3, str)) {
                return false;
            }
        }
        return true;
    }

    public static boolean p(MayaAccessibilityService mayaAccessibilityService, C8977xP1 c8977xP1) {
        return (i(mayaAccessibilityService, c8977xP1, c8977xP1.f, "") == null && i(mayaAccessibilityService, c8977xP1, c8977xP1.d, "") == null) ? false : true;
    }

    public static String v(C8977xP1 c8977xP1) {
        return AbstractC3708dj.j(c8977xP1.a.a.P, "'s reel composer is open with the video already loaded; its screens were never measured, so read the screen (need_vision if labels are missing) and do exactly this step. Never choose another video, and press the publish button at most once.");
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object b(MayaAccessibilityService mayaAccessibilityService, C8977xP1 c8977xP1, InterfaceC4174fU interfaceC4174fU) {
        JP1 jp1;
        if (interfaceC4174fU instanceof JP1) {
            jp1 = (JP1) interfaceC4174fU;
            int i2 = jp1.U;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                jp1.U = i2 - Integer.MIN_VALUE;
            } else {
                jp1 = new JP1(this, interfaceC4174fU);
            }
        } else {
            jp1 = new JP1(this, interfaceC4174fU);
        }
        JP1 jp2 = jp1;
        Object objB0 = jp2.S;
        XU xu = XU.O;
        int i3 = jp2.U;
        if (i3 == 0) {
            Gg3.i(objB0);
            KP1 kp1 = new KP1(mayaAccessibilityService, c8977xP1.a.a.O, c8977xP1, this);
            jp2.R = mayaAccessibilityService;
            jp2.U = 1;
            objB0 = mayaAccessibilityService.b0(6000L, 400L, kp1, jp2);
            if (objB0 == xu) {
                return xu;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            mayaAccessibilityService = jp2.R;
            Gg3.i(objB0);
        }
        if (objB0 == null) {
            return Boolean.FALSE;
        }
        return objB0 == j ? Boolean.TRUE : Boolean.valueOf(mayaAccessibilityService.h((AccessibilityNodeInfo) objB0));
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0060  */
    /* JADX WARN: Code duplicated, block: B:32:0x0088  */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object c(MayaAccessibilityService mayaAccessibilityService, C8977xP1 c8977xP1, InterfaceC4174fU interfaceC4174fU) {
        LP1 lp1;
        if (interfaceC4174fU instanceof LP1) {
            lp1 = (LP1) interfaceC4174fU;
            int i2 = lp1.T;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                lp1.T = i2 - Integer.MIN_VALUE;
            } else {
                lp1 = new LP1(this, interfaceC4174fU);
            }
        } else {
            lp1 = new LP1(this, interfaceC4174fU);
        }
        LP1 lp2 = lp1;
        Object objB0 = lp2.R;
        Object obj = XU.O;
        int i3 = lp2.T;
        if (i3 != 0) {
            if (i3 == 1) {
                Gg3.i(objB0);
                Boolean bool = (Boolean) objB0;
                return Boolean.valueOf(bool != null ? bool.booleanValue() : false);
            }
            if (i3 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(objB0);
            Boolean bool2 = (Boolean) objB0;
            return Boolean.valueOf(bool2 != null ? bool2.booleanValue() : false);
        }
        Gg3.i(objB0);
        String str = c8977xP1.a.a.O;
        if (c8977xP1.a()) {
            InterfaceC0035Ai0 kp1 = new KP1(mayaAccessibilityService, str, this, c8977xP1);
            lp2.T = 1;
            objB0 = mayaAccessibilityService.b0(45000L, 400L, kp1, lp2);
            if (objB0 == obj) {
                return obj;
            }
            Boolean bool3 = (Boolean) objB0;
            return Boolean.valueOf(bool3 != null ? bool3.booleanValue() : false);
        }
        InterfaceC0035Ai0 tw0 = new TW0(mayaAccessibilityService, str, new C5230jQ1(), 18);
        lp2.T = 2;
        objB0 = mayaAccessibilityService.b0(45000L, 400L, tw0, lp2);
        if (objB0 == obj) {
            return obj;
        }
        Boolean bool4 = (Boolean) objB0;
        return Boolean.valueOf(bool4 != null ? bool4.booleanValue() : false);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0092  */
    /* JADX WARN: Code duplicated, block: B:26:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:33:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:35:0x00df A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:36:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:38:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:40:0x0100  */
    /* JADX WARN: Code duplicated, block: B:42:0x011b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:43:0x011c  */
    /* JADX WARN: Code duplicated, block: B:46:0x012a  */
    /* JADX WARN: Code duplicated, block: B:48:0x0148 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:49:0x0149  */
    /* JADX WARN: Code duplicated, block: B:65:0x00bf A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:49:0x0149 -> B:50:0x0151). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:40:0x0100
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object d(com.getmaya.android.automation.MayaAccessibilityService r19, defpackage.C8977xP1 r20, defpackage.InterfaceC4174fU r21) {
        /*
            Method dump skipped, instruction units count: 402
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ZP1.d(com.getmaya.android.automation.MayaAccessibilityService, xP1, fU):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0146  */
    /* JADX WARN: Code duplicated, block: B:38:0x0160 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:39:0x0161  */
    /* JADX WARN: Code duplicated, block: B:42:0x017e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:45:0x0193  */
    /* JADX WARN: Code duplicated, block: B:48:0x019e  */
    /* JADX WARN: Code duplicated, block: B:51:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:53:0x01cd A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:55:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:57:0x01da  */
    /* JADX WARN: Code duplicated, block: B:59:0x01f1 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:62:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:64:0x0228 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:67:0x0240 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:68:0x0241  */
    /* JADX WARN: Code duplicated, block: B:71:0x0250  */
    /* JADX WARN: Code duplicated, block: B:73:0x0282  */
    /* JADX WARN: Code duplicated, block: B:75:0x02bf A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:54:0x01ce -> B:77:0x02c5). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:74:0x02bd -> B:76:0x02c0). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object e(defpackage.C8977xP1 r19, defpackage.InterfaceC4174fU r20) {
        /*
            Method dump skipped, instruction units count: 786
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ZP1.e(xP1, fU):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:50:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:52:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:53:0x0101  */
    /* JADX WARN: Code duplicated, block: B:57:0x010f  */
    /* JADX WARN: Code duplicated, block: B:60:0x0113  */
    /* JADX WARN: Code duplicated, block: B:63:0x0124 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:66:0x0156 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:67:0x0157  */
    /* JADX WARN: Code duplicated, block: B:69:0x015a  */
    /* JADX WARN: Code duplicated, block: B:70:0x0162  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object f(C8977xP1 c8977xP1, String str, InterfaceC4174fU interfaceC4174fU) {
        OP1 op1;
        ZP1 zp1;
        AccessibilityNodeInfo accessibilityNodeInfoI;
        C8977xP1 c8977xP2;
        String str2;
        MayaAccessibilityService mayaAccessibilityService;
        AccessibilityNodeInfo accessibilityNodeInfoR;
        CharSequence packageName;
        String string;
        boolean zBooleanValue;
        boolean z;
        if (interfaceC4174fU instanceof OP1) {
            op1 = (OP1) interfaceC4174fU;
            int i2 = op1.Y;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                op1.Y = i2 - Integer.MIN_VALUE;
            } else {
                op1 = new OP1(this, interfaceC4174fU);
            }
        } else {
            op1 = new OP1(this, interfaceC4174fU);
        }
        Object objA = op1.W;
        XU xu = XU.O;
        int i3 = op1.Y;
        if (i3 == 0) {
            Gg3.i(objA);
            if (AbstractC8011tn2.o(str)) {
                return new C8007tm2("No caption to write.");
            }
            if (!c8977xP1.a()) {
                return new C8275um2(v(c8977xP1));
            }
            C3775e c3775e = C3775e.a;
            op1.R = this;
            op1.S = c8977xP1;
            op1.T = str;
            op1.Y = 1;
            objA = C3775e.a.a(2500L, op1);
            if (objA == xu) {
                return xu;
            }
            zp1 = this;
        } else {
            if (i3 != 1) {
                if (i3 == 2) {
                    Gg3.i(objA);
                }
                if (i3 == 3) {
                    AccessibilityNodeInfo accessibilityNodeInfo = op1.U;
                    mayaAccessibilityService = (MayaAccessibilityService) op1.T;
                    String str3 = (String) op1.S;
                    c8977xP2 = (C8977xP1) op1.R;
                    Gg3.i(objA);
                    accessibilityNodeInfoI = accessibilityNodeInfo;
                    str2 = str3;
                    accessibilityNodeInfoR = mayaAccessibilityService.r();
                    if (accessibilityNodeInfoR != null) {
                        packageName = accessibilityNodeInfoR.getPackageName();
                        if (packageName != null) {
                            string = packageName.toString();
                        } else {
                            string = null;
                        }
                        if (!AbstractC2894ag3.b(string, c8977xP2.a.a.O)) {
                            accessibilityNodeInfoR = null;
                        }
                        if (accessibilityNodeInfoR != null) {
                            accessibilityNodeInfoI = accessibilityNodeInfoR;
                        }
                    }
                    op1.R = str2;
                    op1.S = null;
                    op1.T = null;
                    op1.U = null;
                    op1.Y = 4;
                    objA = mayaAccessibilityService.R(accessibilityNodeInfoI, str2, op1);
                    if (objA == xu) {
                        return xu;
                    }
                    zBooleanValue = ((Boolean) objA).booleanValue();
                    File file = AbstractC3806e6.a;
                    AbstractC3806e6.c("SOCIAL reel caption typed=" + zBooleanValue + " chars=" + str2.length());
                    op1.R = null;
                    op1.V = zBooleanValue;
                    op1.Y = 5;
                    if (R03.b(700L, op1) == xu) {
                        return xu;
                    }
                    z = zBooleanValue;
                } else if (i3 == 4) {
                    str2 = (String) op1.R;
                    Gg3.i(objA);
                    zBooleanValue = ((Boolean) objA).booleanValue();
                    File file2 = AbstractC3806e6.a;
                    AbstractC3806e6.c("SOCIAL reel caption typed=" + zBooleanValue + " chars=" + str2.length());
                    op1.R = null;
                    op1.V = zBooleanValue;
                    op1.Y = 5;
                    if (R03.b(700L, op1) == xu) {
                        return xu;
                    }
                    z = zBooleanValue;
                } else {
                    if (i3 != 5) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    z = op1.V;
                    Gg3.i(objA);
                }
                return z ? new C8007tm2("The caption is typed in.") : new C8275um2("Typing the caption did not stick. Tap the caption field and type the caption exactly. Do NOT press Share.");
            }
            str = (String) op1.T;
            c8977xP1 = (C8977xP1) op1.S;
            zp1 = (ZP1) op1.R;
            Gg3.i(objA);
        }
        MayaAccessibilityService mayaAccessibilityService2 = (MayaAccessibilityService) objA;
        if (mayaAccessibilityService2 == null) {
            C3775e c3775e2 = C3775e.a;
            String strE = C3775e.e(zp1.a);
            op1.R = null;
            op1.S = null;
            op1.T = null;
            op1.Y = 2;
            objA = zp1.l(null, c8977xP1, strE, op1);
            return objA == xu ? xu : objA;
        }
        String str4 = c8977xP1.d;
        zp1.getClass();
        accessibilityNodeInfoI = i(mayaAccessibilityService2, c8977xP1, str4, c8977xP1.e);
        if (accessibilityNodeInfoI == null) {
            return new C8275um2("The caption field was not found by id or label. Tap the caption field and type the caption exactly. Do NOT press Share.");
        }
        mayaAccessibilityService2.h(accessibilityNodeInfoI);
        op1.R = c8977xP1;
        op1.S = str;
        op1.T = mayaAccessibilityService2;
        op1.U = accessibilityNodeInfoI;
        op1.Y = 3;
        if (R03.b(700L, op1) == xu) {
            return xu;
        }
        c8977xP2 = c8977xP1;
        str2 = str;
        mayaAccessibilityService = mayaAccessibilityService2;
        accessibilityNodeInfoR = mayaAccessibilityService.r();
        if (accessibilityNodeInfoR != null) {
            packageName = accessibilityNodeInfoR.getPackageName();
            if (packageName != null) {
                string = packageName.toString();
            } else {
                string = null;
            }
            if (!AbstractC2894ag3.b(string, c8977xP2.a.a.O)) {
                accessibilityNodeInfoR = null;
            }
            if (accessibilityNodeInfoR != null) {
                accessibilityNodeInfoI = accessibilityNodeInfoR;
            }
        }
        op1.R = str2;
        op1.S = null;
        op1.T = null;
        op1.U = null;
        op1.Y = 4;
        objA = mayaAccessibilityService.R(accessibilityNodeInfoI, str2, op1);
        if (objA == xu) {
            return xu;
        }
        zBooleanValue = ((Boolean) objA).booleanValue();
        File file3 = AbstractC3806e6.a;
        AbstractC3806e6.c("SOCIAL reel caption typed=" + zBooleanValue + " chars=" + str2.length());
        op1.R = null;
        op1.V = zBooleanValue;
        op1.Y = 5;
        if (R03.b(700L, op1) == xu) {
            return xu;
        }
        z = zBooleanValue;
        if (z) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object g(C8977xP1 c8977xP1, InterfaceC4174fU interfaceC4174fU) {
        PP1 pp1;
        ZP1 zp1;
        ZP1 zp2;
        AbstractC6651oi2 c6383ni2;
        if (interfaceC4174fU instanceof PP1) {
            pp1 = (PP1) interfaceC4174fU;
            int i2 = pp1.V;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                pp1.V = i2 - Integer.MIN_VALUE;
            } else {
                pp1 = new PP1(this, interfaceC4174fU);
            }
        } else {
            pp1 = new PP1(this, interfaceC4174fU);
        }
        Object objA = pp1.T;
        XU xu = XU.O;
        int i3 = pp1.V;
        if (i3 != 0) {
            if (i3 == 1) {
                c8977xP1 = pp1.S;
                zp1 = pp1.R;
                Gg3.i(objA);
            } else {
                if (i3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                c8977xP1 = pp1.S;
                zp2 = pp1.R;
                Gg3.i(objA);
            }
            c6383ni2 = (AbstractC6651oi2) objA;
            zp1 = zp2;
            zp1.q(c8977xP1, c6383ni2);
            return zp1.h(c8977xP1.a.a);
        }
        Gg3.i(objA);
        C3775e c3775e = C3775e.a;
        pp1.R = this;
        pp1.S = c8977xP1;
        pp1.V = 1;
        objA = C3775e.a.a(2500L, pp1);
        if (objA == xu) {
            return xu;
        }
        zp1 = this;
        MayaAccessibilityService mayaAccessibilityService = (MayaAccessibilityService) objA;
        if (mayaAccessibilityService == null) {
            c6383ni2 = new C6383ni2(c8977xP1.a);
        } else {
            zp1.h.add(c8977xP1.a.a);
            pp1.R = zp1;
            pp1.S = c8977xP1;
            pp1.V = 2;
            objA = zp1.e.c(mayaAccessibilityService, c8977xP1.a, true, pp1);
            if (objA == xu) {
                return xu;
            }
            zp2 = zp1;
            c6383ni2 = (AbstractC6651oi2) objA;
            zp1 = zp2;
        }
        zp1.q(c8977xP1, c6383ni2);
        return zp1.h(c8977xP1.a.a);
    }

    public final AbstractC8811wm2 h(EnumC2778aF1 enumC2778aF1) {
        String strJ;
        LinkedHashMap linkedHashMap = this.f;
        AbstractC6651oi2 abstractC6651oi2 = (AbstractC6651oi2) linkedHashMap.get(enumC2778aF1);
        List list = this.b;
        if (enumC2778aF1 != AbstractC6552oM.R(list)) {
            if (abstractC6651oi2 == null || (strJ = Yf3.d(abstractC6651oi2)) == null) {
                strJ = AbstractC3708dj.j(enumC2778aF1.P, ": done.");
            }
            return new C8007tm2(strJ);
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            AbstractC6651oi2 abstractC6651oi3 = (AbstractC6651oi2) linkedHashMap.get((EnumC2778aF1) it.next());
            if (abstractC6651oi3 != null) {
                arrayList.add(abstractC6651oi3);
            }
        }
        String strQ = AbstractC6552oM.Q(arrayList, " ", null, null, FI1.h0, 30);
        Collection<AbstractC6651oi2> collectionValues = linkedHashMap.values();
        boolean z = false;
        if (!collectionValues.isEmpty()) {
            for (AbstractC6651oi2 abstractC6651oi4 : collectionValues) {
                abstractC6651oi4.getClass();
                if (abstractC6651oi4 instanceof C6115mi2) {
                    z = true;
                    break;
                }
            }
        }
        r();
        return new C8543vm2(z, AbstractC1258Mc0.j("Video '", this.c.b, "' — ", strQ));
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:46:0x0131  */
    /* JADX WARN: Code duplicated, block: B:48:0x0141  */
    /* JADX WARN: Code duplicated, block: B:51:0x0148  */
    /* JADX WARN: Code duplicated, block: B:54:0x0152  */
    /* JADX WARN: Code duplicated, block: B:56:0x015f  */
    /* JADX WARN: Code duplicated, block: B:62:0x017c  */
    /* JADX WARN: Code duplicated, block: B:71:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:73:0x01b5 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:77:0x0165 A[EDGE_INSN: B:77:0x0165->B:58:0x0165 BREAK  A[LOOP:1: B:52:0x014c->B:81:?], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code duplicated, block: B:80:0x0169 A[SYNTHETIC] */
    public final Enum j(MayaAccessibilityService mayaAccessibilityService, C8977xP1 c8977xP1, InterfaceC4174fU interfaceC4174fU) {
        SP1 sp1;
        Intent className;
        MayaAccessibilityService mayaAccessibilityService2;
        ZP1 zp1;
        String str;
        PackageManager packageManager;
        Intent intent;
        boolean z;
        MayaAccessibilityService mayaAccessibilityService3;
        ZP1 zp2;
        ArrayList arrayList;
        C8709wP1 c8709wP1;
        C8709wP1 c8709wP2;
        Locale locale;
        String str2;
        String lowerCase;
        String lowerCase2;
        String lowerCase3;
        List list;
        Iterator it;
        String str3;
        if (interfaceC4174fU instanceof SP1) {
            sp1 = (SP1) interfaceC4174fU;
            int i2 = sp1.Z;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                sp1.Z = i2 - Integer.MIN_VALUE;
            } else {
                sp1 = new SP1(this, interfaceC4174fU);
            }
        } else {
            sp1 = new SP1(this, interfaceC4174fU);
        }
        Object obj = sp1.X;
        XU xu = XU.O;
        int i3 = sp1.Z;
        if (i3 != 0) {
            if (i3 == 1) {
                className = sp1.V;
                PackageManager packageManager2 = (PackageManager) sp1.U;
                String str4 = sp1.T;
                mayaAccessibilityService2 = sp1.S;
                zp1 = sp1.R;
                Gg3.i(obj);
                packageManager = packageManager2;
                str = str4;
            } else {
                if (i3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                z = sp1.W;
                intent = (Intent) sp1.U;
                str = sp1.T;
                mayaAccessibilityService3 = sp1.S;
                zp2 = sp1.R;
                Gg3.i(obj);
            }
            List list2 = (List) obj;
            C8977xP1 c8977xP2 = C8977xP1.h;
            arrayList = new ArrayList();
            for (Object obj2 : list2) {
                c8709wP2 = (C8709wP1) obj2;
                String str5 = c8709wP2.a;
                locale = Locale.ROOT;
                String lowerCase4 = str5.toLowerCase(locale);
                str2 = c8709wP2.b;
                lowerCase = AbstractC5868ln2.s0(str2).toString().toLowerCase(locale);
                if (lowerCase.equals("reel") || lowerCase.equals("reels") || AbstractC5868ln2.x(lowerCase4, "reelshare", false) || AbstractC5868ln2.x(lowerCase4, "fbshorts", false) || AbstractC5868ln2.x(lowerCase4, "sharetoreel", false)) {
                    lowerCase2 = c8709wP2.a.toLowerCase(locale);
                    lowerCase3 = str2.toLowerCase(locale);
                    list = C8977xP1.j;
                    if (!(list instanceof Collection) && list.isEmpty()) {
                        arrayList.add(obj2);
                        break;
                        break;
                    }
                    it = list.iterator();
                    do {
                        if (!it.hasNext()) {
                            arrayList.add(obj2);
                            break;
                        }
                        str3 = (String) it.next();
                        if (AbstractC5868ln2.x(lowerCase2, str3, false)) {
                            break;
                        }
                    } while (!AbstractC5868ln2.x(lowerCase3, str3, false));
                }
            }
            c8709wP1 = (C8709wP1) AbstractC6552oM.i0(arrayList);
            File file = AbstractC3806e6.a;
            int size = list2.size();
            boolean z2 = c8709wP1 != null;
            StringBuilder sb = new StringBuilder("SOCIAL reel targets known=");
            sb.append(z);
            sb.append(" n=");
            sb.append(size);
            sb.append(" picked=");
            AbstractC8442vP2.j(sb, z2);
            if (c8709wP1 == null && zp2.u(mayaAccessibilityService3, k(zp2).setClassName(str, c8709wP1.a))) {
                return HP1.P;
            }
            if (zp2.u(mayaAccessibilityService3, intent)) {
                return HP1.Q;
            }
            return null;
        }
        Gg3.i(obj);
        String str6 = c8977xP1.a.a.O;
        PackageManager packageManager3 = this.a.getPackageManager();
        Intent intentK = k(this);
        String str7 = c8977xP1.a.c;
        if (str7 == null) {
            str7 = "";
        }
        className = intentK.setClassName(str6, str7);
        ExecutorC8203uX executorC8203uX = AbstractC5651l00.b;
        TP1 tp1 = new TP1(packageManager3, className, null);
        sp1.R = this;
        sp1.S = mayaAccessibilityService;
        sp1.T = str6;
        sp1.U = packageManager3;
        sp1.V = className;
        sp1.Z = 1;
        Object objH = AbstractC5030if3.h(executorC8203uX, tp1, sp1);
        if (objH == xu) {
            return xu;
        }
        mayaAccessibilityService2 = mayaAccessibilityService;
        zp1 = this;
        str = str6;
        obj = objH;
        packageManager = packageManager3;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        if (zBooleanValue && zp1.u(mayaAccessibilityService2, className)) {
            return HP1.O;
        }
        Intent intent2 = k(zp1).setPackage(str);
        ExecutorC8203uX executorC8203uX2 = AbstractC5651l00.b;
        UP1 up1 = new UP1(packageManager, intent2, null);
        sp1.R = zp1;
        sp1.S = mayaAccessibilityService2;
        sp1.T = str;
        sp1.U = intent2;
        sp1.V = null;
        sp1.W = zBooleanValue;
        sp1.Z = 2;
        Object objH2 = AbstractC5030if3.h(executorC8203uX2, up1, sp1);
        if (objH2 == xu) {
            return xu;
        }
        intent = intent2;
        z = zBooleanValue;
        obj = objH2;
        mayaAccessibilityService3 = mayaAccessibilityService2;
        zp2 = zp1;
        List list3 = (List) obj;
        C8977xP1 c8977xP3 = C8977xP1.h;
        arrayList = new ArrayList();
        while (r10.hasNext()) {
            c8709wP2 = (C8709wP1) obj2;
            String str8 = c8709wP2.a;
            locale = Locale.ROOT;
            String lowerCase5 = str8.toLowerCase(locale);
            str2 = c8709wP2.b;
            lowerCase = AbstractC5868ln2.s0(str2).toString().toLowerCase(locale);
            if (lowerCase.equals("reel")) {
                lowerCase2 = c8709wP2.a.toLowerCase(locale);
                lowerCase3 = str2.toLowerCase(locale);
                list = C8977xP1.j;
                if (!(list instanceof Collection)) {
                    it = list.iterator();
                    do {
                        if (!it.hasNext()) {
                            arrayList.add(obj2);
                            break;
                            break;
                        }
                        str3 = (String) it.next();
                        if (AbstractC5868ln2.x(lowerCase2, str3, false)) {
                            break;
                            break;
                        }
                    } while (!AbstractC5868ln2.x(lowerCase3, str3, false));
                } else {
                    it = list.iterator();
                    do {
                        if (!it.hasNext()) {
                            arrayList.add(obj2);
                            break;
                            break;
                        }
                        str3 = (String) it.next();
                        if (AbstractC5868ln2.x(lowerCase2, str3, false)) {
                            break;
                            break;
                        }
                    } while (!AbstractC5868ln2.x(lowerCase3, str3, false));
                }
            } else {
                lowerCase2 = c8709wP2.a.toLowerCase(locale);
                lowerCase3 = str2.toLowerCase(locale);
                list = C8977xP1.j;
                if (!(list instanceof Collection)) {
                    it = list.iterator();
                    do {
                        if (!it.hasNext()) {
                            arrayList.add(obj2);
                            break;
                            break;
                        }
                        str3 = (String) it.next();
                        if (AbstractC5868ln2.x(lowerCase2, str3, false)) {
                            break;
                            break;
                        }
                    } while (!AbstractC5868ln2.x(lowerCase3, str3, false));
                } else {
                    it = list.iterator();
                    do {
                        if (!it.hasNext()) {
                            arrayList.add(obj2);
                            break;
                            break;
                        }
                        str3 = (String) it.next();
                        if (AbstractC5868ln2.x(lowerCase2, str3, false)) {
                            break;
                            break;
                        }
                    } while (!AbstractC5868ln2.x(lowerCase3, str3, false));
                }
            }
        }
        c8709wP1 = (C8709wP1) AbstractC6552oM.i0(arrayList);
        File file2 = AbstractC3806e6.a;
        int size2 = list3.size();
        if (c8709wP1 != null) {
        }
        StringBuilder sb2 = new StringBuilder("SOCIAL reel targets known=");
        sb2.append(z);
        sb2.append(" n=");
        sb2.append(size2);
        sb2.append(" picked=");
        AbstractC8442vP2.j(sb2, z2);
        if (c8709wP1 == null) {
        }
        if (zp2.u(mayaAccessibilityService3, intent)) {
            return HP1.Q;
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object l(MayaAccessibilityService mayaAccessibilityService, C8977xP1 c8977xP1, String str, InterfaceC4174fU interfaceC4174fU) {
        VP1 vp1;
        ZP1 zp1;
        if (interfaceC4174fU instanceof VP1) {
            vp1 = (VP1) interfaceC4174fU;
            int i2 = vp1.W;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                vp1.W = i2 - Integer.MIN_VALUE;
            } else {
                vp1 = new VP1(this, interfaceC4174fU);
            }
        } else {
            vp1 = new VP1(this, interfaceC4174fU);
        }
        Object obj = vp1.U;
        XU xu = XU.O;
        int i3 = vp1.W;
        if (i3 == 0) {
            Gg3.i(obj);
            if (mayaAccessibilityService != null) {
                vp1.R = this;
                vp1.S = c8977xP1;
                vp1.T = str;
                vp1.W = 1;
                if (d(mayaAccessibilityService, c8977xP1, vp1) == xu) {
                    return xu;
                }
            }
            zp1 = this;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = vp1.T;
            c8977xP1 = vp1.S;
            zp1 = vp1.R;
            Gg3.i(obj);
        }
        return zp1.s(c8977xP1, new C5847li2(c8977xP1.a, str));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object m(C8977xP1 c8977xP1, InterfaceC4174fU interfaceC4174fU) {
        WP1 wp1;
        ZP1 zp1;
        if (interfaceC4174fU instanceof WP1) {
            wp1 = (WP1) interfaceC4174fU;
            int i2 = wp1.V;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                wp1.V = i2 - Integer.MIN_VALUE;
            } else {
                wp1 = new WP1(this, interfaceC4174fU);
            }
        } else {
            wp1 = new WP1(this, interfaceC4174fU);
        }
        Object objE = wp1.T;
        XU xu = XU.O;
        int i3 = wp1.V;
        if (i3 == 0) {
            Gg3.i(objE);
            wp1.R = this;
            wp1.S = c8977xP1;
            wp1.V = 1;
            objE = e(c8977xP1, wp1);
            if (objE == xu) {
                return xu;
            }
            zp1 = this;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c8977xP1 = wp1.S;
            zp1 = wp1.R;
            Gg3.i(objE);
        }
        AbstractC6651oi2 abstractC6651oi2 = (AbstractC6651oi2) objE;
        return abstractC6651oi2 == null ? new C8007tm2(AbstractC3708dj.j(c8977xP1.a.a.P, "'s reel screen is open with the video already loaded. Do not choose a video.")) : zp1.s(c8977xP1, abstractC6651oi2);
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:41:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:43:0x00f5 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:44:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:47:0x0101  */
    /* JADX WARN: Code duplicated, block: B:48:0x0106  */
    /* JADX WARN: Code duplicated, block: B:51:0x0126  */
    /* JADX WARN: Code duplicated, block: B:53:0x012e  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:39:0x00bf -> B:54:0x0130). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:44:0x00f6 -> B:45:0x00fd). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object o(defpackage.C8977xP1 r22, defpackage.InterfaceC4174fU r23) {
        /*
            Method dump skipped, instruction units count: 321
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ZP1.o(xP1, fU):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0043  */
    public final void q(C8977xP1 c8977xP1, AbstractC6651oi2 abstractC6651oi2) {
        String str;
        this.f.put(c8977xP1.a.a, abstractC6651oi2);
        EnumC2778aF1 enumC2778aF1 = this.g;
        EnumC2778aF1 enumC2778aF2 = c8977xP1.a.a;
        if (enumC2778aF1 == enumC2778aF2) {
            this.g = null;
        }
        File file = AbstractC3806e6.a;
        String lowerCase = enumC2778aF2.name().toLowerCase(Locale.ROOT);
        String simpleName = abstractC6651oi2.getClass().getSimpleName();
        C6115mi2 c6115mi2 = abstractC6651oi2 instanceof C6115mi2 ? (C6115mi2) abstractC6651oi2 : null;
        if (c6115mi2 != null) {
            str = " verified=" + c6115mi2.b;
            if (str == null) {
                str = "";
            }
        } else {
            str = "";
        }
        AbstractC3806e6.c("SOCIAL reel outcome " + lowerCase + "=" + simpleName + str);
    }

    public final void r() {
        ConcurrentHashMap concurrentHashMap = AbstractC9079xm2.a;
        ArrayList arrayList = this.d;
        ArrayList arrayList2 = new ArrayList(AbstractC7088qM.r(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((C9513zP1) it.next()).c);
        }
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            AbstractC9079xm2.a.remove(AbstractC9079xm2.b((String) it2.next()));
        }
        if (i == this) {
            i = null;
        }
    }

    public final AbstractC8811wm2 s(C8977xP1 c8977xP1, AbstractC6651oi2 abstractC6651oi2) {
        q(c8977xP1, abstractC6651oi2);
        C3973ei2 c3973ei2 = c8977xP1.a;
        return c3973ei2.a == AbstractC6552oM.R(this.b) ? h(c3973ei2.a) : new C8007tm2(AbstractC3708dj.j(Yf3.d(abstractC6651oi2), " Moving on to the next app."));
    }

    /* JADX WARN: Code duplicated, block: B:65:0x012b  */
    /* JADX WARN: Code duplicated, block: B:68:0x013f  */
    /* JADX WARN: Code duplicated, block: B:70:0x014f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:71:0x0150 A[PHI: r2
  0x0150: PHI (r2v16 java.lang.Object) = (r2v13 java.lang.Object), (r2v1 java.lang.Object) binds: [B:69:0x014d, B:18:0x0048] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Code duplicated, block: B:72:0x0151  */
    /* JADX WARN: Code duplicated, block: B:74:0x0183 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:75:0x0184  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Instruction removed from duplicated block: B:72:0x0151, please report this as an issue */
    public final Object t(C8977xP1 c8977xP1, InterfaceC4174fU interfaceC4174fU) {
        YP1 yp1;
        ZP1 zp1;
        C8977xP1 c8977xP2;
        MayaAccessibilityService mayaAccessibilityService;
        AccessibilityNodeInfo accessibilityNodeInfoI;
        Object nu1;
        boolean zBooleanValue;
        C8977xP1 c8977xP3;
        ZP1 zp2;
        MayaAccessibilityService mayaAccessibilityService2;
        boolean z;
        Object objC;
        ZP1 zp3;
        C8977xP1 c8977xP4;
        C8977xP1 c8977xP5 = c8977xP1;
        if (interfaceC4174fU instanceof YP1) {
            yp1 = (YP1) interfaceC4174fU;
            int i2 = yp1.X;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                yp1.X = i2 - Integer.MIN_VALUE;
            } else {
                yp1 = new YP1(this, interfaceC4174fU);
            }
        } else {
            yp1 = new YP1(this, interfaceC4174fU);
        }
        Object objA = yp1.V;
        XU xu = XU.O;
        int i3 = yp1.X;
        if (i3 == 0) {
            Gg3.i(objA);
            if (!c8977xP1.a()) {
                this.h.add(c8977xP5.a.a);
                return new C8275um2(v(c8977xP1));
            }
            C3775e c3775e = C3775e.a;
            yp1.R = this;
            yp1.S = c8977xP5;
            yp1.X = 1;
            objA = C3775e.a.a(2500L, yp1);
            if (objA == xu) {
                return xu;
            }
            zp1 = this;
        } else {
            if (i3 != 1) {
                if (i3 == 2) {
                    Gg3.i(objA);
                }
                if (i3 != 3) {
                    if (i3 == 4) {
                        Gg3.i(objA);
                        return objA;
                    }
                    if (i3 != 5) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    c8977xP4 = yp1.S;
                    zp3 = yp1.R;
                    Gg3.i(objA);
                    AbstractC6651oi2 abstractC6651oi2 = (AbstractC6651oi2) objA;
                    zp3.q(c8977xP4, abstractC6651oi2);
                    return new C8007tm2(AbstractC1329Mu.h("Share was pressed once. Never press it again. ", Yf3.d(abstractC6651oi2)));
                }
                zBooleanValue = yp1.U;
                mayaAccessibilityService2 = yp1.T;
                c8977xP3 = yp1.S;
                zp2 = yp1.R;
                Gg3.i(objA);
                String str = c8977xP3.f;
                zp2.getClass();
                accessibilityNodeInfoI = i(mayaAccessibilityService2, c8977xP3, str, c8977xP3.g);
                mayaAccessibilityService = mayaAccessibilityService2;
                c8977xP2 = c8977xP3;
                zp1 = zp2;
                File file = AbstractC3806e6.a;
                AbstractC8442vP2.j(AbstractC2868ab2.d("SOCIAL reel share found=", " ime=", " last_screen=", accessibilityNodeInfoI != null, zBooleanValue), p(mayaAccessibilityService, c8977xP2));
                if (accessibilityNodeInfoI == null) {
                    yp1.R = null;
                    yp1.S = null;
                    yp1.T = null;
                    yp1.X = 4;
                    objA = zp1.l(mayaAccessibilityService, c8977xP2, "Share button screen pe mila nahi, isliye reel band karke wapas aa gayi.", yp1);
                    if (objA == xu) {
                        return xu;
                    }
                    return objA;
                }
                HashSet hashSet = zp1.h;
                C3973ei2 c3973ei2 = c8977xP2.a;
                hashSet.add(c3973ei2.a);
                AbstractC3806e6.c("SOCIAL publish " + c3973ei2.a());
                mayaAccessibilityService.h(accessibilityNodeInfoI);
                yp1.R = zp1;
                yp1.S = c8977xP2;
                yp1.T = null;
                yp1.X = 5;
                objC = zp1.e.c(mayaAccessibilityService, c3973ei2, true, yp1);
                if (objC == xu) {
                    return xu;
                }
                zp3 = zp1;
                C8977xP1 c8977xP6 = c8977xP2;
                objA = objC;
                c8977xP4 = c8977xP6;
                AbstractC6651oi2 abstractC6651oi3 = (AbstractC6651oi2) objA;
                zp3.q(c8977xP4, abstractC6651oi3);
                return new C8007tm2(AbstractC1329Mu.h("Share was pressed once. Never press it again. ", Yf3.d(abstractC6651oi3)));
            }
            c8977xP5 = yp1.S;
            zp1 = yp1.R;
            Gg3.i(objA);
        }
        Object obj = objA;
        c8977xP2 = c8977xP5;
        mayaAccessibilityService = (MayaAccessibilityService) obj;
        if (mayaAccessibilityService == null) {
            C3775e c3775e2 = C3775e.a;
            String strE = C3775e.e(zp1.a);
            yp1.R = null;
            yp1.S = null;
            yp1.X = 2;
            objA = zp1.l(null, c8977xP2, strE, yp1);
            return objA == xu ? xu : objA;
        }
        String str2 = c8977xP2.f;
        zp1.getClass();
        accessibilityNodeInfoI = i(mayaAccessibilityService, c8977xP2, str2, c8977xP2.g);
        try {
            List<AccessibilityWindowInfo> windows = mayaAccessibilityService.getWindows();
            if (!windows.isEmpty()) {
                Iterator<T> it = windows.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        z = false;
                        break;
                    }
                    if (((AccessibilityWindowInfo) it.next()).getType() == 2) {
                        z = true;
                        break;
                    }
                }
            } else {
                z = false;
                break;
            }
            nu1 = Boolean.valueOf(z);
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        Object obj2 = Boolean.FALSE;
        if (nu1 instanceof NU1) {
            nu1 = obj2;
        }
        zBooleanValue = ((Boolean) nu1).booleanValue();
        if (accessibilityNodeInfoI == null && zBooleanValue) {
            mayaAccessibilityService.performGlobalAction(1);
            yp1.R = zp1;
            yp1.S = c8977xP2;
            yp1.T = mayaAccessibilityService;
            yp1.U = zBooleanValue;
            yp1.X = 3;
            if (R03.b(700L, yp1) == xu) {
                return xu;
            }
            c8977xP3 = c8977xP2;
            zp2 = zp1;
            mayaAccessibilityService2 = mayaAccessibilityService;
            String str3 = c8977xP3.f;
            zp2.getClass();
            accessibilityNodeInfoI = i(mayaAccessibilityService2, c8977xP3, str3, c8977xP3.g);
            mayaAccessibilityService = mayaAccessibilityService2;
            c8977xP2 = c8977xP3;
            zp1 = zp2;
        }
        File file2 = AbstractC3806e6.a;
        AbstractC8442vP2.j(AbstractC2868ab2.d("SOCIAL reel share found=", " ime=", " last_screen=", accessibilityNodeInfoI != null, zBooleanValue), p(mayaAccessibilityService, c8977xP2));
        if (accessibilityNodeInfoI == null) {
            yp1.R = null;
            yp1.S = null;
            yp1.T = null;
            yp1.X = 4;
            objA = zp1.l(mayaAccessibilityService, c8977xP2, "Share button screen pe mila nahi, isliye reel band karke wapas aa gayi.", yp1);
            if (objA == xu) {
                return xu;
            }
            return objA;
        }
        HashSet hashSet2 = zp1.h;
        C3973ei2 c3973ei3 = c8977xP2.a;
        hashSet2.add(c3973ei3.a);
        AbstractC3806e6.c("SOCIAL publish " + c3973ei3.a());
        mayaAccessibilityService.h(accessibilityNodeInfoI);
        yp1.R = zp1;
        yp1.S = c8977xP2;
        yp1.T = null;
        yp1.X = 5;
        objC = zp1.e.c(mayaAccessibilityService, c3973ei3, true, yp1);
        if (objC == xu) {
            return xu;
        }
        zp3 = zp1;
        C8977xP1 c8977xP7 = c8977xP2;
        objA = objC;
        c8977xP4 = c8977xP7;
        AbstractC6651oi2 abstractC6651oi4 = (AbstractC6651oi2) objA;
        zp3.q(c8977xP4, abstractC6651oi4);
        return new C8007tm2(AbstractC1329Mu.h("Share was pressed once. Never press it again. ", Yf3.d(abstractC6651oi4)));
    }

    public final boolean u(MayaAccessibilityService mayaAccessibilityService, Intent intent) {
        Object nu1;
        try {
            try {
                mayaAccessibilityService.startActivity(intent);
                nu1 = UG2.a;
            } catch (Throwable th) {
                nu1 = new NU1(th);
            }
            if (OU1.a(nu1) != null) {
                this.a.startActivity(intent);
            }
            return true;
        } catch (Exception e) {
            File file = AbstractC3806e6.a;
            AbstractC3806e6.c("SOCIAL reel intent refused: ".concat(e.getClass().getSimpleName()));
            return false;
        }
    }
}
