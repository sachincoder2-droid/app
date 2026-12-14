package defpackage;

import android.app.KeyguardManager;
import android.content.Context;
import android.os.Build;
import android.os.PowerManager;
import android.view.accessibility.AccessibilityNodeInfo;
import com.getmaya.android.automation.MayaAccessibilityService;
import com.getmaya.android.ui.UnlockActivity;
import java.io.File;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class OG0 {
    public static volatile EG0 c;
    public static volatile long d;
    public static final OG0 a = new OG0();
    public static final C0772Hk1 b = AbstractC9162y53.a();
    public static final List e = AbstractC6820pM.i("systemui", "keyguard");
    public static final List f = AbstractC6820pM.i("notification_panel", "keyguard_root", "keyguard_bottom", "lock_screen", "lockscreen");
    public static final List g = AbstractC6820pM.i("lock_icon", "lockicon", "unlock_indicator");
    public static final List h = AbstractC6820pM.i("unlock", "swipe up", "upar swipe");
    public static final int i = AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_UP.getId();

    /* JADX WARN: Code duplicated, block: B:24:0x009f A[Catch: Exception -> 0x016b, TryCatch #0 {Exception -> 0x016b, blocks: (B:22:0x0094, B:24:0x009f, B:27:0x00a5), top: B:77:0x0094 }] */
    /* JADX WARN: Code duplicated, block: B:25:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:27:0x00a5 A[Catch: Exception -> 0x016b, TRY_LEAVE, TryCatch #0 {Exception -> 0x016b, blocks: (B:22:0x0094, B:24:0x009f, B:27:0x00a5), top: B:77:0x0094 }] */
    /* JADX WARN: Code duplicated, block: B:30:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:32:0x00c3 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:33:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:35:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:38:0x00de  */
    /* JADX WARN: Code duplicated, block: B:40:0x00f2 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:41:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:44:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:51:0x011f  */
    /* JADX WARN: Code duplicated, block: B:53:0x0125  */
    /* JADX WARN: Code duplicated, block: B:55:0x0139 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:56:0x013a  */
    /* JADX WARN: Code duplicated, block: B:58:0x013e  */
    /* JADX WARN: Code duplicated, block: B:61:0x0150  */
    /* JADX WARN: Code duplicated, block: B:70:0x0168 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:77:0x0094 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:56:0x013a -> B:57:0x013b). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:58:0x013e -> B:59:0x0144). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object a(android.content.Context r18, com.getmaya.android.automation.MayaAccessibilityService r19, defpackage.InterfaceC4174fU r20) {
        /*
            Method dump skipped, instruction units count: 369
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.OG0.a(android.content.Context, com.getmaya.android.automation.MayaAccessibilityService, fU):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0047  */
    /* JADX WARN: Code duplicated, block: B:19:0x0057 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:26:0x006b  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x0055 -> B:20:0x0058). Please report as a decompilation issue!!! */
    public final Object b(MayaAccessibilityService mayaAccessibilityService, long j, InterfaceC4174fU interfaceC4174fU) {
        HG0 hg0;
        OG0 og0;
        MayaAccessibilityService mayaAccessibilityService2;
        long j2;
        long j3;
        if (interfaceC4174fU instanceof HG0) {
            hg0 = (HG0) interfaceC4174fU;
            int i2 = hg0.X;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                hg0.X = i2 - Integer.MIN_VALUE;
            } else {
                hg0 = new HG0(this, interfaceC4174fU);
            }
        } else {
            hg0 = new HG0(this, interfaceC4174fU);
        }
        Object obj = hg0.V;
        XU xu = XU.O;
        int i3 = hg0.X;
        if (i3 == 0) {
            Gg3.i(obj);
            og0 = this;
            mayaAccessibilityService2 = mayaAccessibilityService;
            j2 = 0;
            j3 = j;
            if (j2 < j3) {
                return Boolean.FALSE;
            }
            hg0.R = og0;
            hg0.S = mayaAccessibilityService2;
            hg0.T = j3;
            hg0.U = j2;
            hg0.X = 1;
            if (R03.b(200L, hg0) == xu) {
                return xu;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j2 = hg0.U;
            j3 = hg0.T;
            mayaAccessibilityService2 = hg0.S;
            og0 = hg0.R;
            Gg3.i(obj);
        }
        j2 += 200;
        og0.getClass();
        if (C5379jz1.a(mayaAccessibilityService2) == null || C2774aE1.a(mayaAccessibilityService2, 1) != null) {
            return Boolean.TRUE;
        }
        if (j2 < j3) {
            return Boolean.FALSE;
        }
        hg0.R = og0;
        hg0.S = mayaAccessibilityService2;
        hg0.T = j3;
        hg0.U = j2;
        hg0.X = 1;
        if (R03.b(200L, hg0) == xu) {
            return xu;
        }
        j2 += 200;
        og0.getClass();
        if (C5379jz1.a(mayaAccessibilityService2) == null) {
        }
        return Boolean.TRUE;
    }

    /* JADX WARN: Code duplicated, block: B:114:0x0157 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:116:0x0168 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:122:0x00dd A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:57:0x00d6 A[Catch: all -> 0x006b, TRY_LEAVE, TryCatch #9 {all -> 0x006b, blocks: (B:28:0x0065, B:55:0x00d2, B:57:0x00d6, B:63:0x00fb, B:66:0x0101, B:62:0x00f5, B:59:0x00dd), top: B:127:0x0065, inners: #6 }] */
    /* JADX WARN: Code duplicated, block: B:65:0x0100  */
    /* JADX WARN: Code duplicated, block: B:73:0x0112  */
    /* JADX WARN: Code duplicated, block: B:75:0x0115 A[Catch: all -> 0x0130, TRY_LEAVE, TryCatch #1 {all -> 0x0130, blocks: (B:67:0x0103, B:69:0x0109, B:75:0x0115), top: B:112:0x0103 }] */
    /* JADX WARN: Code duplicated, block: B:77:0x012a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:78:0x012b  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code duplicated, block: B:83:0x0134  */
    /* JADX WARN: Code duplicated, block: B:86:0x0146 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:87:0x0147  */
    /* JADX WARN: Code duplicated, block: B:92:0x015d A[Catch: all -> 0x0160, TRY_LEAVE, TryCatch #2 {all -> 0x0160, blocks: (B:90:0x0157, B:92:0x015d), top: B:114:0x0157 }] */
    /* JADX WARN: Code duplicated, block: B:99:0x016e A[Catch: all -> 0x0171, TRY_LEAVE, TryCatch #3 {all -> 0x0171, blocks: (B:97:0x0168, B:99:0x016e), top: B:116:0x0168 }] */
    public final Enum c(Context context, InterfaceC4174fU interfaceC4174fU) throws Throwable {
        IG0 ig0;
        InterfaceC0460Ek1 interfaceC0460Ek1;
        Throwable th;
        InterfaceC0460Ek1 interfaceC0460Ek2;
        EG0 eg0;
        Context context2;
        MayaAccessibilityService mayaAccessibilityService;
        Object nu1;
        boolean z;
        Object obj;
        PowerManager.WakeLock wakeLock;
        InterfaceC0460Ek1 interfaceC0460Ek3;
        PowerManager.WakeLock wakeLock2;
        boolean z2;
        InterfaceC0460Ek1 interfaceC0460Ek4;
        InterfaceC0460Ek1 interfaceC0460Ek5;
        MayaAccessibilityService mayaAccessibilityService2;
        InterfaceC0460Ek1 interfaceC0460Ek6;
        if (interfaceC4174fU instanceof IG0) {
            ig0 = (IG0) interfaceC4174fU;
            int i2 = ig0.X;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                ig0.X = i2 - Integer.MIN_VALUE;
            } else {
                ig0 = new IG0(this, interfaceC4174fU);
            }
        } else {
            ig0 = new IG0(this, interfaceC4174fU);
        }
        Object objA = ig0.V;
        XU xu = XU.O;
        int i3 = ig0.X;
        OG0 og0 = a;
        try {
            try {
                if (i3 == 0) {
                    Gg3.i(objA);
                    C0772Hk1 c0772Hk1 = b;
                    ig0.R = context;
                    ig0.S = c0772Hk1;
                    ig0.X = 1;
                    Object objD = c0772Hk1.d(ig0, null);
                    interfaceC0460Ek1 = c0772Hk1;
                    if (objD == xu) {
                        return xu;
                    }
                } else {
                    if (i3 != 1) {
                        if (i3 != 2) {
                            if (i3 != 3) {
                                if (i3 != 4) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                wakeLock2 = (PowerManager.WakeLock) ig0.S;
                                interfaceC0460Ek3 = (InterfaceC0460Ek1) ig0.R;
                                try {
                                    Gg3.i(objA);
                                    interfaceC0460Ek3 = interfaceC0460Ek3;
                                    c = (EG0) objA;
                                    d = System.currentTimeMillis();
                                    EG0 eg1 = (EG0) objA;
                                    if (wakeLock2 != null) {
                                        try {
                                            if (wakeLock2.isHeld()) {
                                                wakeLock2.release();
                                            }
                                        } catch (Throwable unused) {
                                        }
                                    }
                                    eg0 = eg1;
                                    interfaceC0460Ek6 = interfaceC0460Ek3;
                                    ((C0772Hk1) interfaceC0460Ek6).f(null);
                                    return eg0;
                                } catch (Throwable th2) {
                                    th = th2;
                                    if (wakeLock2 != null) {
                                        try {
                                            if (wakeLock2.isHeld()) {
                                                wakeLock2.release();
                                            }
                                        } catch (Throwable unused2) {
                                        }
                                    }
                                    try {
                                        throw th;
                                    } catch (Throwable th3) {
                                        th = th3;
                                        interfaceC0460Ek2 = interfaceC0460Ek3;
                                        ((C0772Hk1) interfaceC0460Ek2).f(null);
                                        throw th;
                                    }
                                }
                            }
                            mayaAccessibilityService2 = ig0.U;
                            wakeLock = ig0.T;
                            interfaceC0460Ek4 = (InterfaceC0460Ek1) ig0.S;
                            context2 = (Context) ig0.R;
                            try {
                                Gg3.i(objA);
                                interfaceC0460Ek5 = interfaceC0460Ek4;
                                mayaAccessibilityService = mayaAccessibilityService2;
                                interfaceC0460Ek4 = interfaceC0460Ek5;
                                wakeLock2 = wakeLock;
                                try {
                                    ig0.R = interfaceC0460Ek4;
                                    ig0.S = wakeLock2;
                                    ig0.T = null;
                                    ig0.U = null;
                                    ig0.X = 4;
                                    objA = og0.a(context2, mayaAccessibilityService, ig0);
                                    if (objA == xu) {
                                        return xu;
                                    }
                                    interfaceC0460Ek3 = interfaceC0460Ek4;
                                    c = (EG0) objA;
                                    d = System.currentTimeMillis();
                                    EG0 eg2 = (EG0) objA;
                                    if (wakeLock2 != null) {
                                        if (wakeLock2.isHeld()) {
                                            wakeLock2.release();
                                        }
                                    }
                                    eg0 = eg2;
                                    interfaceC0460Ek6 = interfaceC0460Ek3;
                                    ((C0772Hk1) interfaceC0460Ek6).f(null);
                                    return eg0;
                                } catch (Throwable th4) {
                                    th = th4;
                                    interfaceC0460Ek3 = interfaceC0460Ek4;
                                    if (wakeLock2 != null) {
                                        if (wakeLock2.isHeld()) {
                                            wakeLock2.release();
                                        }
                                    }
                                    throw th;
                                }
                            } catch (Throwable th5) {
                                th = th5;
                                wakeLock2 = wakeLock;
                                interfaceC0460Ek3 = interfaceC0460Ek4;
                                if (wakeLock2 != null) {
                                    if (wakeLock2.isHeld()) {
                                        wakeLock2.release();
                                    }
                                }
                                throw th;
                            }
                        }
                        interfaceC0460Ek2 = (InterfaceC0460Ek1) ig0.S;
                        Context context3 = (Context) ig0.R;
                        try {
                            Gg3.i(objA);
                            context2 = context3;
                            interfaceC0460Ek2 = interfaceC0460Ek2;
                            mayaAccessibilityService = (MayaAccessibilityService) objA;
                            if (mayaAccessibilityService == null) {
                                interfaceC0460Ek6 = interfaceC0460Ek2;
                                eg0 = EG0.R;
                            } else {
                                try {
                                    PowerManager.WakeLock wakeLockNewWakeLock = ((PowerManager) context2.getSystemService("power")).newWakeLock(268435466, "maya:keyguard");
                                    wakeLockNewWakeLock.acquire(32000L);
                                    nu1 = wakeLockNewWakeLock;
                                } catch (Throwable th6) {
                                    nu1 = new NU1(th6);
                                }
                                z = nu1 instanceof NU1;
                                obj = nu1;
                                if (z) {
                                    obj = null;
                                }
                                wakeLock = (PowerManager.WakeLock) obj;
                                try {
                                    if (C5379jz1.a(mayaAccessibilityService) == null || C2774aE1.a(mayaAccessibilityService, 1) != null) {
                                        z2 = true;
                                    } else {
                                        z2 = false;
                                    }
                                    if (z2) {
                                        interfaceC0460Ek4 = interfaceC0460Ek2;
                                    } else {
                                        AbstractC3806e6.c("KEYGUARD prompt not up — swiping to reveal it");
                                        ig0.R = context2;
                                        ig0.S = interfaceC0460Ek2;
                                        ig0.T = wakeLock;
                                        ig0.U = mayaAccessibilityService;
                                        ig0.X = 3;
                                        if (og0.d(context2, mayaAccessibilityService, ig0) == xu) {
                                            return xu;
                                        }
                                        interfaceC0460Ek5 = interfaceC0460Ek2;
                                        mayaAccessibilityService2 = mayaAccessibilityService;
                                        mayaAccessibilityService = mayaAccessibilityService2;
                                        interfaceC0460Ek4 = interfaceC0460Ek5;
                                    }
                                    wakeLock2 = wakeLock;
                                    ig0.R = interfaceC0460Ek4;
                                    ig0.S = wakeLock2;
                                    ig0.T = null;
                                    ig0.U = null;
                                    ig0.X = 4;
                                    objA = og0.a(context2, mayaAccessibilityService, ig0);
                                    if (objA == xu) {
                                        return xu;
                                    }
                                    interfaceC0460Ek3 = interfaceC0460Ek4;
                                    c = (EG0) objA;
                                    d = System.currentTimeMillis();
                                    EG0 eg3 = (EG0) objA;
                                    if (wakeLock2 != null) {
                                        if (wakeLock2.isHeld()) {
                                            wakeLock2.release();
                                        }
                                    }
                                    eg0 = eg3;
                                    interfaceC0460Ek6 = interfaceC0460Ek3;
                                } catch (Throwable th7) {
                                    th = th7;
                                    interfaceC0460Ek3 = interfaceC0460Ek2;
                                    wakeLock2 = wakeLock;
                                    if (wakeLock2 != null) {
                                        if (wakeLock2.isHeld()) {
                                            wakeLock2.release();
                                        }
                                    }
                                    throw th;
                                }
                            }
                            ((C0772Hk1) interfaceC0460Ek6).f(null);
                            return eg0;
                        } catch (Throwable th8) {
                            th = th8;
                            ((C0772Hk1) interfaceC0460Ek2).f(null);
                            throw th;
                        }
                    }
                    InterfaceC0460Ek1 interfaceC0460Ek7 = (InterfaceC0460Ek1) ig0.S;
                    Context context4 = (Context) ig0.R;
                    Gg3.i(objA);
                    interfaceC0460Ek1 = interfaceC0460Ek7;
                    context = context4;
                }
                Object systemService = context.getSystemService("keyguard");
                KeyguardManager keyguardManager = systemService instanceof KeyguardManager ? (KeyguardManager) systemService : null;
                if (keyguardManager == null || !keyguardManager.isKeyguardLocked()) {
                    eg0 = EG0.O;
                    interfaceC0460Ek6 = interfaceC0460Ek1;
                } else {
                    C4309fz1 c4309fz1 = C4309fz1.a;
                    if (!C4309fz1.i(context)) {
                        eg0 = EG0.P;
                        interfaceC0460Ek6 = interfaceC0460Ek1;
                    } else if (c4309fz1.j(context)) {
                        eg0 = EG0.Q;
                        interfaceC0460Ek6 = interfaceC0460Ek1;
                    } else {
                        C3775e c3775e = C3775e.a;
                        ig0.R = context;
                        ig0.S = interfaceC0460Ek1;
                        ig0.X = 2;
                        Object objA2 = C3775e.a.a(2500L, ig0);
                        if (objA2 == xu) {
                            return xu;
                        }
                        context2 = context;
                        interfaceC0460Ek2 = interfaceC0460Ek1;
                        objA = objA2;
                        mayaAccessibilityService = (MayaAccessibilityService) objA;
                        if (mayaAccessibilityService == null) {
                            interfaceC0460Ek6 = interfaceC0460Ek2;
                            eg0 = EG0.R;
                        } else {
                            PowerManager.WakeLock wakeLockNewWakeLock2 = ((PowerManager) context2.getSystemService("power")).newWakeLock(268435466, "maya:keyguard");
                            wakeLockNewWakeLock2.acquire(32000L);
                            nu1 = wakeLockNewWakeLock2;
                            z = nu1 instanceof NU1;
                            obj = nu1;
                            if (z) {
                                obj = null;
                            }
                            wakeLock = (PowerManager.WakeLock) obj;
                            if (C5379jz1.a(mayaAccessibilityService) == null) {
                                z2 = true;
                            } else {
                                z2 = true;
                            }
                            if (z2) {
                                AbstractC3806e6.c("KEYGUARD prompt not up — swiping to reveal it");
                                ig0.R = context2;
                                ig0.S = interfaceC0460Ek2;
                                ig0.T = wakeLock;
                                ig0.U = mayaAccessibilityService;
                                ig0.X = 3;
                                if (og0.d(context2, mayaAccessibilityService, ig0) == xu) {
                                    return xu;
                                }
                                interfaceC0460Ek5 = interfaceC0460Ek2;
                                mayaAccessibilityService2 = mayaAccessibilityService;
                                mayaAccessibilityService = mayaAccessibilityService2;
                                interfaceC0460Ek4 = interfaceC0460Ek5;
                            } else {
                                interfaceC0460Ek4 = interfaceC0460Ek2;
                            }
                            wakeLock2 = wakeLock;
                            ig0.R = interfaceC0460Ek4;
                            ig0.S = wakeLock2;
                            ig0.T = null;
                            ig0.U = null;
                            ig0.X = 4;
                            objA = og0.a(context2, mayaAccessibilityService, ig0);
                            if (objA == xu) {
                                return xu;
                            }
                            interfaceC0460Ek3 = interfaceC0460Ek4;
                            c = (EG0) objA;
                            d = System.currentTimeMillis();
                            EG0 eg4 = (EG0) objA;
                            if (wakeLock2 != null) {
                                if (wakeLock2.isHeld()) {
                                    wakeLock2.release();
                                }
                            }
                            eg0 = eg4;
                            interfaceC0460Ek6 = interfaceC0460Ek3;
                        }
                    }
                }
            } catch (Exception unused3) {
            }
            ((C0772Hk1) interfaceC0460Ek6).f(null);
            return eg0;
        } catch (Throwable th9) {
            InterfaceC0460Ek1 interfaceC0460Ek8 = interfaceC0460Ek1;
            th = th9;
            interfaceC0460Ek2 = interfaceC0460Ek8;
            ((C0772Hk1) interfaceC0460Ek2).f(null);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:140:0x02be  */
    /* JADX WARN: Code duplicated, block: B:145:0x02ce A[Catch: all -> 0x02d5, TryCatch #2 {all -> 0x02d5, blocks: (B:143:0x02c4, B:145:0x02ce, B:189:0x0372, B:149:0x02d8, B:151:0x02de, B:163:0x0312, B:165:0x0318, B:175:0x033c, B:177:0x0342, B:180:0x0349, B:181:0x034d, B:183:0x0353, B:185:0x0360, B:187:0x036c, B:168:0x031f, B:169:0x0323, B:171:0x0329, B:154:0x02e5, B:155:0x02e9, B:157:0x02ef, B:159:0x02fe, B:161:0x030a), top: B:301:0x02c4 }] */
    /* JADX WARN: Code duplicated, block: B:149:0x02d8 A[Catch: all -> 0x02d5, TryCatch #2 {all -> 0x02d5, blocks: (B:143:0x02c4, B:145:0x02ce, B:189:0x0372, B:149:0x02d8, B:151:0x02de, B:163:0x0312, B:165:0x0318, B:175:0x033c, B:177:0x0342, B:180:0x0349, B:181:0x034d, B:183:0x0353, B:185:0x0360, B:187:0x036c, B:168:0x031f, B:169:0x0323, B:171:0x0329, B:154:0x02e5, B:155:0x02e9, B:157:0x02ef, B:159:0x02fe, B:161:0x030a), top: B:301:0x02c4 }] */
    /* JADX WARN: Code duplicated, block: B:154:0x02e5 A[Catch: all -> 0x02d5, TryCatch #2 {all -> 0x02d5, blocks: (B:143:0x02c4, B:145:0x02ce, B:189:0x0372, B:149:0x02d8, B:151:0x02de, B:163:0x0312, B:165:0x0318, B:175:0x033c, B:177:0x0342, B:180:0x0349, B:181:0x034d, B:183:0x0353, B:185:0x0360, B:187:0x036c, B:168:0x031f, B:169:0x0323, B:171:0x0329, B:154:0x02e5, B:155:0x02e9, B:157:0x02ef, B:159:0x02fe, B:161:0x030a), top: B:301:0x02c4 }] */
    /* JADX WARN: Code duplicated, block: B:157:0x02ef A[Catch: all -> 0x02d5, TryCatch #2 {all -> 0x02d5, blocks: (B:143:0x02c4, B:145:0x02ce, B:189:0x0372, B:149:0x02d8, B:151:0x02de, B:163:0x0312, B:165:0x0318, B:175:0x033c, B:177:0x0342, B:180:0x0349, B:181:0x034d, B:183:0x0353, B:185:0x0360, B:187:0x036c, B:168:0x031f, B:169:0x0323, B:171:0x0329, B:154:0x02e5, B:155:0x02e9, B:157:0x02ef, B:159:0x02fe, B:161:0x030a), top: B:301:0x02c4 }] */
    /* JADX WARN: Code duplicated, block: B:161:0x030a A[Catch: all -> 0x02d5, TryCatch #2 {all -> 0x02d5, blocks: (B:143:0x02c4, B:145:0x02ce, B:189:0x0372, B:149:0x02d8, B:151:0x02de, B:163:0x0312, B:165:0x0318, B:175:0x033c, B:177:0x0342, B:180:0x0349, B:181:0x034d, B:183:0x0353, B:185:0x0360, B:187:0x036c, B:168:0x031f, B:169:0x0323, B:171:0x0329, B:154:0x02e5, B:155:0x02e9, B:157:0x02ef, B:159:0x02fe, B:161:0x030a), top: B:301:0x02c4 }] */
    /* JADX WARN: Code duplicated, block: B:162:0x030f A[LOOP:9: B:155:0x02e9->B:162:0x030f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:168:0x031f A[Catch: all -> 0x02d5, TryCatch #2 {all -> 0x02d5, blocks: (B:143:0x02c4, B:145:0x02ce, B:189:0x0372, B:149:0x02d8, B:151:0x02de, B:163:0x0312, B:165:0x0318, B:175:0x033c, B:177:0x0342, B:180:0x0349, B:181:0x034d, B:183:0x0353, B:185:0x0360, B:187:0x036c, B:168:0x031f, B:169:0x0323, B:171:0x0329, B:154:0x02e5, B:155:0x02e9, B:157:0x02ef, B:159:0x02fe, B:161:0x030a), top: B:301:0x02c4 }] */
    /* JADX WARN: Code duplicated, block: B:171:0x0329 A[Catch: all -> 0x02d5, TryCatch #2 {all -> 0x02d5, blocks: (B:143:0x02c4, B:145:0x02ce, B:189:0x0372, B:149:0x02d8, B:151:0x02de, B:163:0x0312, B:165:0x0318, B:175:0x033c, B:177:0x0342, B:180:0x0349, B:181:0x034d, B:183:0x0353, B:185:0x0360, B:187:0x036c, B:168:0x031f, B:169:0x0323, B:171:0x0329, B:154:0x02e5, B:155:0x02e9, B:157:0x02ef, B:159:0x02fe, B:161:0x030a), top: B:301:0x02c4 }] */
    /* JADX WARN: Code duplicated, block: B:174:0x0339 A[LOOP:8: B:169:0x0323->B:174:0x0339, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:177:0x0342 A[Catch: all -> 0x02d5, TryCatch #2 {all -> 0x02d5, blocks: (B:143:0x02c4, B:145:0x02ce, B:189:0x0372, B:149:0x02d8, B:151:0x02de, B:163:0x0312, B:165:0x0318, B:175:0x033c, B:177:0x0342, B:180:0x0349, B:181:0x034d, B:183:0x0353, B:185:0x0360, B:187:0x036c, B:168:0x031f, B:169:0x0323, B:171:0x0329, B:154:0x02e5, B:155:0x02e9, B:157:0x02ef, B:159:0x02fe, B:161:0x030a), top: B:301:0x02c4 }] */
    /* JADX WARN: Code duplicated, block: B:180:0x0349 A[Catch: all -> 0x02d5, TryCatch #2 {all -> 0x02d5, blocks: (B:143:0x02c4, B:145:0x02ce, B:189:0x0372, B:149:0x02d8, B:151:0x02de, B:163:0x0312, B:165:0x0318, B:175:0x033c, B:177:0x0342, B:180:0x0349, B:181:0x034d, B:183:0x0353, B:185:0x0360, B:187:0x036c, B:168:0x031f, B:169:0x0323, B:171:0x0329, B:154:0x02e5, B:155:0x02e9, B:157:0x02ef, B:159:0x02fe, B:161:0x030a), top: B:301:0x02c4 }] */
    /* JADX WARN: Code duplicated, block: B:183:0x0353 A[Catch: all -> 0x02d5, TryCatch #2 {all -> 0x02d5, blocks: (B:143:0x02c4, B:145:0x02ce, B:189:0x0372, B:149:0x02d8, B:151:0x02de, B:163:0x0312, B:165:0x0318, B:175:0x033c, B:177:0x0342, B:180:0x0349, B:181:0x034d, B:183:0x0353, B:185:0x0360, B:187:0x036c, B:168:0x031f, B:169:0x0323, B:171:0x0329, B:154:0x02e5, B:155:0x02e9, B:157:0x02ef, B:159:0x02fe, B:161:0x030a), top: B:301:0x02c4 }] */
    /* JADX WARN: Code duplicated, block: B:187:0x036c A[Catch: all -> 0x02d5, TryCatch #2 {all -> 0x02d5, blocks: (B:143:0x02c4, B:145:0x02ce, B:189:0x0372, B:149:0x02d8, B:151:0x02de, B:163:0x0312, B:165:0x0318, B:175:0x033c, B:177:0x0342, B:180:0x0349, B:181:0x034d, B:183:0x0353, B:185:0x0360, B:187:0x036c, B:168:0x031f, B:169:0x0323, B:171:0x0329, B:154:0x02e5, B:155:0x02e9, B:157:0x02ef, B:159:0x02fe, B:161:0x030a), top: B:301:0x02c4 }] */
    /* JADX WARN: Code duplicated, block: B:188:0x0371  */
    /* JADX WARN: Code duplicated, block: B:196:0x038a  */
    /* JADX WARN: Code duplicated, block: B:199:0x0393  */
    /* JADX WARN: Code duplicated, block: B:202:0x039c A[Catch: all -> 0x03a8, TryCatch #6 {all -> 0x03a8, blocks: (B:200:0x0395, B:202:0x039c, B:204:0x03a2), top: B:309:0x0395 }] */
    /* JADX WARN: Code duplicated, block: B:204:0x03a2 A[Catch: all -> 0x03a8, TRY_LEAVE, TryCatch #6 {all -> 0x03a8, blocks: (B:200:0x0395, B:202:0x039c, B:204:0x03a2), top: B:309:0x0395 }] */
    /* JADX WARN: Code duplicated, block: B:209:0x03c2  */
    /* JADX WARN: Code duplicated, block: B:213:0x03ee A[LOOP:0: B:42:0x0143->B:213:0x03ee, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:217:0x042b A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:218:0x042d  */
    /* JADX WARN: Code duplicated, block: B:243:0x04b3  */
    /* JADX WARN: Code duplicated, block: B:245:0x04b6  */
    /* JADX WARN: Code duplicated, block: B:247:0x051c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:248:0x051d  */
    /* JADX WARN: Code duplicated, block: B:251:0x0531  */
    /* JADX WARN: Code duplicated, block: B:253:0x053c  */
    /* JADX WARN: Code duplicated, block: B:255:0x053f  */
    /* JADX WARN: Code duplicated, block: B:256:0x054b  */
    /* JADX WARN: Code duplicated, block: B:259:0x0559  */
    /* JADX WARN: Code duplicated, block: B:261:0x055e  */
    /* JADX WARN: Code duplicated, block: B:264:0x058a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:265:0x058b  */
    /* JADX WARN: Code duplicated, block: B:318:0x0415 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:319:0x03fe A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:322:0x019d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:336:0x03a5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:337:0x0371 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:338:0x0360 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:339:? A[LOOP:7: B:181:0x034d->B:339:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:340:0x033c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:341:0x0338 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:342:0x0312 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:343:0x02fe A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:44:0x0149  */
    /* JADX WARN: Code duplicated, block: B:46:0x015e  */
    /* JADX WARN: Code duplicated, block: B:49:0x0169 A[Catch: all -> 0x01a0, TryCatch #0 {all -> 0x01a0, blocks: (B:47:0x0163, B:49:0x0169, B:50:0x0172, B:52:0x0178), top: B:297:0x0163 }] */
    /* JADX WARN: Code duplicated, block: B:52:0x0178 A[Catch: all -> 0x01a0, TRY_LEAVE, TryCatch #0 {all -> 0x01a0, blocks: (B:47:0x0163, B:49:0x0169, B:50:0x0172, B:52:0x0178), top: B:297:0x0163 }] */
    /* JADX WARN: Code duplicated, block: B:60:0x0192  */
    /* JADX WARN: Code duplicated, block: B:63:0x0197 A[Catch: all -> 0x019b, TryCatch #7 {all -> 0x019b, blocks: (B:58:0x018e, B:61:0x0193, B:63:0x0197, B:57:0x0189, B:73:0x01ae, B:53:0x017e), top: B:311:0x018e, inners: #4 }] */
    /* JADX WARN: Code duplicated, block: B:70:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:72:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:79:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:7:0x001a  */
    /* JADX WARN: Code duplicated, block: B:83:0x01db  */
    /* JADX WARN: Code duplicated, block: B:85:0x01ed  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v47 */
    /* JADX WARN: Type inference failed for: r3v48 */
    /* JADX WARN: Type inference failed for: r3v49, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r3v50 */
    /* JADX WARN: Type inference failed for: r3v58 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:255:0x053f -> B:42:0x0143). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:265:0x058b -> B:266:0x0596). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object d(android.content.Context r49, com.getmaya.android.automation.MayaAccessibilityService r50, defpackage.InterfaceC4174fU r51) {
        /*
            Method dump skipped, instruction units count: 1572
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.OG0.d(android.content.Context, com.getmaya.android.automation.MayaAccessibilityService, fU):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:68:0x0126 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:69:0x0127  */
    /* JADX WARN: Code duplicated, block: B:72:0x0131  */
    /* JADX WARN: Code duplicated, block: B:73:0x0139  */
    /* JADX WARN: Code duplicated, block: B:75:0x0141  */
    /* JADX WARN: Code duplicated, block: B:77:0x014a  */
    /* JADX WARN: Code duplicated, block: B:79:0x014e  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code duplicated, block: B:81:0x0152  */
    /* JADX WARN: Code duplicated, block: B:82:0x0155 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:83:0x0157  */
    /* JADX WARN: Code duplicated, block: B:84:0x015a  */
    public final Object e(Context context, InterfaceC4174fU interfaceC4174fU) {
        KG0 kg0;
        boolean zG;
        OG0 og0;
        Object nu1;
        OG0 og1;
        Context context2;
        boolean z;
        Context context3;
        OG0 og2;
        String strP;
        EG0 eg0;
        String str;
        if (interfaceC4174fU instanceof KG0) {
            kg0 = (KG0) interfaceC4174fU;
            int i2 = kg0.W;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                kg0.W = i2 - Integer.MIN_VALUE;
            } else {
                kg0 = new KG0(this, interfaceC4174fU);
            }
        } else {
            kg0 = new KG0(this, interfaceC4174fU);
        }
        Object objA = kg0.U;
        XU xu = XU.O;
        int i3 = kg0.W;
        C4309fz1 c4309fz1 = C4309fz1.a;
        if (i3 == 0) {
            Gg3.i(objA);
            if (!c4309fz1.a(context)) {
                return new FG0(false, "This phone can't store the credential securely (its keystore isn't working), so the feature is off. Keeping a pattern or PIN unencrypted is not a trade worth making.");
            }
            c4309fz1.s(context);
            boolean zF = c4309fz1.f(context);
            zG = c4309fz1.g(context);
            if (!zF && !zG) {
                return new FG0(false, "Save a pattern or a PIN first.");
            }
            if (!c4309fz1.k(context)) {
                return new FG0(false, "Turn the feature on first.");
            }
            try {
                Object systemService = context.getSystemService("keyguard");
                KeyguardManager keyguardManager = systemService instanceof KeyguardManager ? (KeyguardManager) systemService : null;
                if (keyguardManager != null && keyguardManager.isDeviceSecure()) {
                    C3775e c3775e = C3775e.a;
                    kg0.R = this;
                    kg0.S = context;
                    kg0.T = zG;
                    kg0.W = 1;
                    objA = C3775e.a.a(2500L, kg0);
                    if (objA == xu) {
                        return xu;
                    }
                    og0 = this;
                }
            } catch (Exception unused) {
            }
            return new FG0(false, "This phone has no screen lock, so there is nothing to test.");
        }
        if (i3 == 1) {
            boolean z2 = kg0.T;
            Context context4 = kg0.S;
            og0 = kg0.R;
            Gg3.i(objA);
            zG = z2;
            context = context4;
        } else if (i3 == 2) {
            z = kg0.T;
            context2 = kg0.S;
            og1 = kg0.R;
            Gg3.i(objA);
            c = null;
            C5731lH2 c5731lH2 = UnlockActivity.P;
            kg0.R = og1;
            kg0.S = context2;
            kg0.T = z;
            kg0.W = 3;
            objA = UnlockActivity.P.e(context2, true, null, kg0);
            if (objA == xu) {
                return xu;
            }
            context3 = context2;
            og2 = og1;
        } else {
            if (i3 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            z = kg0.T;
            context3 = kg0.S;
            og2 = kg0.R;
            Gg3.i(objA);
        }
        if (((Boolean) objA).booleanValue()) {
            return new FG0(true, "Worked — Maya unlocked the phone on her own.");
        }
        strP = c4309fz1.p(context3);
        if (strP == null) {
            eg0 = c;
            og2.getClass();
            if (eg0 == EG0.S) {
                str = "The unlock prompt never came up, so nothing was drawn or typed — your pattern or PIN is not the problem. Set the swipe under Fine-tuning to a longer one and test again.";
            } else if (eg0 == EG0.T) {
                str = "Android refused the gesture, so nothing reached the lock screen. Turn Maya's accessibility service off and on again, then test.";
            } else if (z) {
                str = "The phone didn't open. Check the PIN matches the one set on this phone. If it does, this ROM's keypad isn't visible to Maya — worth reporting.";
            } else {
                str = "The phone didn't open. Slow the drawing speed, or move the grid to where the real dots appear, then test again. Also check the pattern matches the one set on this phone.";
            }
            strP = str;
        }
        return new FG0(false, strP);
        MayaAccessibilityService mayaAccessibilityService = (MayaAccessibilityService) objA;
        if (mayaAccessibilityService == null) {
            C3775e c3775e2 = C3775e.a;
            return new FG0(false, C3775e.e(context));
        }
        if (Build.VERSION.SDK_INT < 28) {
            return new FG0(false, "This Android version won't let Maya lock the screen herself. Lock it with the power button, then say “Maya, phone unlock karo”.");
        }
        try {
            nu1 = Boolean.valueOf(mayaAccessibilityService.performGlobalAction(8));
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        Object obj = Boolean.FALSE;
        if (nu1 instanceof NU1) {
            nu1 = obj;
        }
        if (!((Boolean) nu1).booleanValue()) {
            return new FG0(false, "The screen wouldn't lock, so the test couldn't run.");
        }
        kg0.R = og0;
        kg0.S = context;
        kg0.T = zG;
        kg0.W = 2;
        if (R03.b(1600L, kg0) == xu) {
            return xu;
        }
        og1 = og0;
        boolean z3 = zG;
        context2 = context;
        z = z3;
        c = null;
        C5731lH2 c5731lH3 = UnlockActivity.P;
        kg0.R = og1;
        kg0.S = context2;
        kg0.T = z;
        kg0.W = 3;
        objA = UnlockActivity.P.e(context2, true, null, kg0);
        if (objA == xu) {
            return xu;
        }
        context3 = context2;
        og2 = og1;
        if (((Boolean) objA).booleanValue()) {
            return new FG0(true, "Worked — Maya unlocked the phone on her own.");
        }
        strP = c4309fz1.p(context3);
        if (strP == null) {
            eg0 = c;
            og2.getClass();
            if (eg0 == EG0.S) {
                str = "The unlock prompt never came up, so nothing was drawn or typed — your pattern or PIN is not the problem. Set the swipe under Fine-tuning to a longer one and test again.";
            } else if (eg0 == EG0.T) {
                str = "Android refused the gesture, so nothing reached the lock screen. Turn Maya's accessibility service off and on again, then test.";
            } else if (z) {
                str = "The phone didn't open. Check the PIN matches the one set on this phone. If it does, this ROM's keypad isn't visible to Maya — worth reporting.";
            } else {
                str = "The phone didn't open. Slow the drawing speed, or move the grid to where the real dots appear, then test again. Also check the pattern matches the one set on this phone.";
            }
            strP = str;
        }
        return new FG0(false, strP);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object f(InterfaceC4174fU interfaceC4174fU, C4542gq2 c4542gq2, MayaAccessibilityService mayaAccessibilityService) {
        LG0 lg0;
        boolean zBooleanValue;
        if (interfaceC4174fU instanceof LG0) {
            lg0 = (LG0) interfaceC4174fU;
            int i2 = lg0.U;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                lg0.U = i2 - Integer.MIN_VALUE;
            } else {
                lg0 = new LG0(this, interfaceC4174fU);
            }
        } else {
            lg0 = new LG0(this, interfaceC4174fU);
        }
        Object objQ = lg0.S;
        XU xu = XU.O;
        int i3 = lg0.U;
        if (i3 == 0) {
            Gg3.i(objQ);
            long j = c4542gq2.e + 3000;
            NG0 ng0 = new NG0(null, c4542gq2, mayaAccessibilityService);
            lg0.getClass();
            lg0.R = c4542gq2;
            lg0.U = 1;
            objQ = AbstractC6885pb3.q(j, ng0, lg0);
            if (objQ == xu) {
                return xu;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c4542gq2 = lg0.R;
            Gg3.i(objQ);
        }
        Boolean bool = (Boolean) objQ;
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            File file = AbstractC3806e6.a;
            AbstractC0094Ax.t(c4542gq2.e, "KEYGUARD swipe callback never came (", "ms stroke)");
            zBooleanValue = false;
        }
        return Boolean.valueOf(zBooleanValue);
    }
}
