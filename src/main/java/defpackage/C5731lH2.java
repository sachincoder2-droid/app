package defpackage;

import android.app.KeyguardManager;
import android.content.Context;
import android.content.Intent;
import android.os.PowerManager;
import android.os.SystemClock;
import com.getmaya.android.ui.UnlockActivity;
import java.io.File;

/* JADX INFO: renamed from: lH2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5731lH2 {
    public static final Object a(Context context, PowerManager.WakeLock wakeLock, InterfaceC4174fU interfaceC4174fU) {
        C5731lH2 c5731lH2 = UnlockActivity.P;
        if (wakeLock != null) {
            try {
                if (wakeLock.isHeld()) {
                    wakeLock.release();
                }
            } catch (Throwable unused) {
            }
        }
        Object objH = AbstractC5030if3.h(AbstractC5651l00.b, new FH2(context.getApplicationContext(), null), interfaceC4174fU);
        XU xu = XU.O;
        UG2 ug2 = UG2.a;
        if (objH != xu) {
            objH = ug2;
        }
        return objH == xu ? objH : ug2;
    }

    public static EnumC8410vH2 c(Context context) {
        try {
            Object systemService = context.getSystemService("keyguard");
            KeyguardManager keyguardManager = systemService instanceof KeyguardManager ? (KeyguardManager) systemService : null;
            if (keyguardManager == null || !keyguardManager.isDeviceSecure()) {
                return null;
            }
            OG0 og0 = OG0.a;
            if (!C4309fz1.a.b(context)) {
                return null;
            }
            C9238yN2 c9238yN2 = C9238yN2.a;
            return C9238yN2.V("GUARD proof");
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0233  */
    /* JADX WARN: Code duplicated, block: B:102:0x024e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:109:0x01ca A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:111:0x01a4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:123:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:125:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:126:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x001f  */
    /* JADX WARN: Code duplicated, block: B:82:0x01c4 A[RETURN] */
    public final Object b(Context context, long j, String str, Long l, InterfaceC4174fU interfaceC4174fU) throws Throwable {
        ZG2 zg2;
        String str2;
        PowerManager.WakeLock wakeLock;
        C5731lH2 c5731lH2;
        Context context2;
        Long l2;
        String str3;
        CH2 ch2;
        PowerManager.WakeLock wakeLock2;
        EH2 eh2;
        long jElapsedRealtime;
        PowerManager.WakeLock wakeLock3;
        Context context3;
        XU xu;
        Context context4;
        PowerManager.WakeLock wakeLock4;
        Object objD;
        EH2 eh3;
        String str4;
        long j2;
        Object nu1;
        C1303Mn1 c1303Mn1;
        C2787aH2 c2787aH2;
        CH2 ch3;
        YG2 yg2;
        C1303Mn1 c1303Mn2;
        C2787aH2 c2787aH3;
        long j3 = j;
        if (interfaceC4174fU instanceof ZG2) {
            zg2 = (ZG2) interfaceC4174fU;
            int i = zg2.a0;
            if ((i & Integer.MIN_VALUE) != 0) {
                zg2.a0 = i - Integer.MIN_VALUE;
            } else {
                zg2 = new ZG2(this, interfaceC4174fU);
            }
        } else {
            zg2 = new ZG2(this, interfaceC4174fU);
        }
        Object obj = zg2.Y;
        XU xu2 = XU.O;
        int i2 = zg2.a0;
        boolean z = false;
        try {
            try {
                try {
                    if (i2 == 0) {
                        Gg3.i(obj);
                        if (j3 <= 0) {
                            try {
                                Object systemService = context.getSystemService("keyguard");
                                KeyguardManager keyguardManager = systemService instanceof KeyguardManager ? (KeyguardManager) systemService : null;
                                ch2 = (keyguardManager == null || !keyguardManager.isKeyguardLocked()) ? CH2.UNLOCKED : CH2.TIMED_OUT;
                            } catch (Exception unused) {
                            }
                            return new YG2(ch2);
                        }
                        Context applicationContext = context.getApplicationContext();
                        File file = AbstractC3806e6.a;
                        if (l != null) {
                            str2 = " in_call_ms=" + l + " held=true";
                        } else {
                            str2 = "";
                        }
                        AbstractC0094Ax.z(AbstractC0094Ax.m("UNLOCK waiting for the owner why=", str, " budget_ms=", j3), " - shown on the lock screen", str2);
                        zg2.R = this;
                        zg2.S = str;
                        zg2.T = l;
                        zg2.U = applicationContext;
                        zg2.W = j3;
                        zg2.a0 = 1;
                        Context applicationContext2 = applicationContext.getApplicationContext();
                        Re3.a = false;
                        wakeLock = null;
                        Object objH = AbstractC5030if3.h(AbstractC5651l00.b, new GH2(applicationContext2, j3, null), zg2);
                        if (objH != xu2) {
                            objH = UG2.a;
                        }
                        if (objH == xu2) {
                            return xu2;
                        }
                        c5731lH2 = this;
                        context2 = applicationContext;
                        l2 = l;
                        str3 = str;
                    } else {
                        if (i2 != 1) {
                            if (i2 != 2) {
                                if (i2 == 3) {
                                    YG2 yg3 = (YG2) zg2.R;
                                    Gg3.i(obj);
                                    return yg3;
                                }
                                if (i2 == 4) {
                                    YG2 yg4 = (YG2) zg2.R;
                                    Gg3.i(obj);
                                    return yg4;
                                }
                                if (i2 != 5) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                Throwable th = (Throwable) zg2.R;
                                Gg3.i(obj);
                                throw th;
                            }
                            long j4 = zg2.X;
                            long j5 = zg2.W;
                            EH2 eh4 = zg2.V;
                            wakeLock4 = (PowerManager.WakeLock) zg2.U;
                            context4 = (Context) zg2.T;
                            str4 = zg2.S;
                            try {
                                Gg3.i(obj);
                                eh3 = eh4;
                                j2 = j4;
                                j3 = j5;
                                objD = obj;
                                xu = xu2;
                                try {
                                    ch3 = (CH2) objD;
                                    if (ch3 != null) {
                                        try {
                                            yg2 = new YG2(ch3);
                                            c1303Mn2 = C1303Mn1.P;
                                            c2787aH3 = new C2787aH2(context4, wakeLock4, null);
                                            zg2.R = yg2;
                                            zg2.S = null;
                                            zg2.T = null;
                                            zg2.U = null;
                                            zg2.V = null;
                                            zg2.a0 = 3;
                                            if (AbstractC5030if3.h(c1303Mn2, c2787aH3, zg2) == xu) {
                                                return xu;
                                            }
                                            return yg2;
                                        } catch (Throwable th2) {
                                            th = th2;
                                            z = false;
                                        }
                                    } else {
                                        try {
                                            File file2 = AbstractC3806e6.a;
                                            AbstractC3806e6.c("UNLOCK wait handed over after_ms=" + (SystemClock.elapsedRealtime() - j2) + " why=" + str4 + " - the call answers now, the wait goes on budget_ms=" + j3);
                                            WX wxC = AbstractC5030if3.c(UnlockActivity.U, null, new C3322cH2(context4, eh3, j2, str4, wakeLock4, null), 3);
                                            UnlockActivity.T = wxC;
                                            return new YG2(CH2.WAITING, false, wxC);
                                        } catch (Throwable th3) {
                                            th = th3;
                                            z = true;
                                        }
                                    }
                                } catch (Throwable th4) {
                                    th = th4;
                                    z = false;
                                }
                            } catch (Throwable th5) {
                                th = th5;
                                xu = xu2;
                            }
                            if (!z) {
                                throw th;
                            }
                            c1303Mn1 = C1303Mn1.P;
                            c2787aH2 = new C2787aH2(context4, wakeLock4, null);
                            zg2.R = th;
                            zg2.S = null;
                            zg2.T = null;
                            zg2.U = null;
                            zg2.V = null;
                            zg2.a0 = 5;
                            if (AbstractC5030if3.h(c1303Mn1, c2787aH2, zg2) == xu) {
                                return xu;
                            }
                            throw th;
                        }
                        j3 = zg2.W;
                        Context context5 = (Context) zg2.U;
                        Long l3 = (Long) zg2.T;
                        String str5 = zg2.S;
                        C5731lH2 c5731lH3 = (C5731lH2) zg2.R;
                        Gg3.i(obj);
                        context2 = context5;
                        l2 = l3;
                        str3 = str5;
                        c5731lH2 = c5731lH3;
                        wakeLock = null;
                    }
                    objD = c5731lH2.d(context2, eh2, jElapsedRealtime, str3, wakeLock3, zg2);
                    if (objD == xu) {
                        return xu;
                    }
                    eh3 = eh2;
                    str4 = str3;
                    context4 = context3;
                    j2 = jElapsedRealtime;
                    wakeLock4 = wakeLock3;
                    ch3 = (CH2) objD;
                    if (ch3 != null) {
                        yg2 = new YG2(ch3);
                        c1303Mn2 = C1303Mn1.P;
                        c2787aH3 = new C2787aH2(context4, wakeLock4, null);
                        zg2.R = yg2;
                        zg2.S = null;
                        zg2.T = null;
                        zg2.U = null;
                        zg2.V = null;
                        zg2.a0 = 3;
                        if (AbstractC5030if3.h(c1303Mn2, c2787aH3, zg2) == xu) {
                            return xu;
                        }
                        return yg2;
                    }
                    File file3 = AbstractC3806e6.a;
                    AbstractC3806e6.c("UNLOCK wait handed over after_ms=" + (SystemClock.elapsedRealtime() - j2) + " why=" + str4 + " - the call answers now, the wait goes on budget_ms=" + j3);
                    WX wxC2 = AbstractC5030if3.c(UnlockActivity.U, null, new C3322cH2(context4, eh3, j2, str4, wakeLock4, null), 3);
                    UnlockActivity.T = wxC2;
                    return new YG2(CH2.WAITING, false, wxC2);
                    if (!z) {
                        throw th;
                    }
                    c1303Mn1 = C1303Mn1.P;
                    c2787aH2 = new C2787aH2(context4, wakeLock4, null);
                    zg2.R = th;
                    zg2.S = null;
                    zg2.T = null;
                    zg2.U = null;
                    zg2.V = null;
                    zg2.a0 = 5;
                    if (AbstractC5030if3.h(c1303Mn1, c2787aH2, zg2) == xu) {
                        return xu;
                    }
                    throw th;
                } catch (Throwable th6) {
                    th = th6;
                    z = false;
                    context4 = context3;
                    wakeLock4 = wakeLock3;
                }
                zg2.S = str3;
                zg2.T = context2;
                zg2.U = wakeLock2;
                zg2.V = eh2;
                zg2.W = j3;
                zg2.X = jElapsedRealtime;
                zg2.a0 = 2;
                wakeLock3 = wakeLock2;
                context3 = context2;
                xu = xu2;
            } catch (Throwable th7) {
                th = th7;
                wakeLock3 = wakeLock2;
                context3 = context2;
                xu = xu2;
            }
            zg2.R = c5731lH2;
        } catch (Throwable th8) {
            th = th8;
            wakeLock3 = wakeLock2;
            context3 = context2;
            xu = xu2;
        }
        if (l2 != null) {
            c5731lH2.getClass();
            try {
                PowerManager.WakeLock wakeLockNewWakeLock = ((PowerManager) context2.getSystemService("power")).newWakeLock(10, "maya:unlock-wait");
                wakeLockNewWakeLock.setReferenceCounted(false);
                wakeLockNewWakeLock.acquire(j3 + 2000);
                nu1 = wakeLockNewWakeLock;
            } catch (Throwable th9) {
                nu1 = new NU1(th9);
            }
            Throwable thA = OU1.a(nu1);
            if (thA != null) {
                File file4 = AbstractC3806e6.a;
                PU1.f("UNLOCK could not hold the screen: ", thA.getMessage());
            }
            boolean z2 = nu1 instanceof NU1;
            Object obj2 = nu1;
            if (z2) {
                obj2 = wakeLock;
            }
            wakeLock2 = (PowerManager.WakeLock) obj2;
        } else {
            wakeLock2 = wakeLock;
        }
        eh2 = new EH2(j3, l2);
        jElapsedRealtime = SystemClock.elapsedRealtime();
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:103:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:105:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:106:0x01df  */
    /* JADX WARN: Code duplicated, block: B:111:0x0239 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:112:0x023a  */
    /* JADX WARN: Code duplicated, block: B:17:0x007d  */
    /* JADX WARN: Code duplicated, block: B:20:0x008b  */
    /* JADX WARN: Code duplicated, block: B:22:0x008f  */
    /* JADX WARN: Code duplicated, block: B:23:0x0097  */
    /* JADX WARN: Code duplicated, block: B:25:0x009d  */
    /* JADX WARN: Code duplicated, block: B:27:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:29:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:31:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:34:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:37:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:38:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:46:0x00df  */
    /* JADX WARN: Code duplicated, block: B:51:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:53:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:61:0x0108  */
    /* JADX WARN: Code duplicated, block: B:64:0x0113  */
    /* JADX WARN: Code duplicated, block: B:67:0x011b  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:82:0x014b  */
    /* JADX WARN: Code duplicated, block: B:84:0x0163  */
    /* JADX WARN: Code duplicated, block: B:87:0x016c  */
    /* JADX WARN: Code duplicated, block: B:89:0x0173 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:90:0x0174  */
    /* JADX WARN: Code duplicated, block: B:92:0x017a  */
    /* JADX WARN: Code duplicated, block: B:99:0x01c1  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:112:0x023a -> B:113:0x023c). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Enum d(android.content.Context r26, defpackage.EH2 r27, long r28, java.lang.String r30, android.os.PowerManager.WakeLock r31, defpackage.InterfaceC4174fU r32) {
        /*
            Method dump skipped, instruction units count: 582
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.C5731lH2.d(android.content.Context, EH2, long, java.lang.String, android.os.PowerManager$WakeLock, fU):java.lang.Enum");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object e(Context context, boolean z, InterfaceC0035Ai0 interfaceC0035Ai0, InterfaceC4174fU interfaceC4174fU) {
        C3857eH2 c3857eH2;
        if (interfaceC4174fU instanceof C3857eH2) {
            c3857eH2 = (C3857eH2) interfaceC4174fU;
            int i = c3857eH2.T;
            if ((i & Integer.MIN_VALUE) != 0) {
                c3857eH2.T = i - Integer.MIN_VALUE;
            } else {
                c3857eH2 = new C3857eH2(this, interfaceC4174fU);
            }
        } else {
            c3857eH2 = new C3857eH2(this, interfaceC4174fU);
        }
        Object objF = c3857eH2.R;
        Object obj = XU.O;
        int i2 = c3857eH2.T;
        if (i2 == 0) {
            Gg3.i(objF);
            c3857eH2.T = 1;
            objF = f(context, z, interfaceC0035Ai0, c3857eH2);
            if (objF == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(objF);
        }
        return Boolean.valueOf(objF == CH2.UNLOCKED);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r10v3 */
    /* JADX WARN: Type inference failed for: r10v6 */
    /* JADX WARN: Type inference failed for: r1v2, types: [lH2] */
    /* JADX WARN: Type inference failed for: r2v1, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r9v0, types: [android.content.Context, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v11 */
    /* JADX WARN: Type inference failed for: r9v12 */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final Enum f(Context context, boolean z, InterfaceC0035Ai0 interfaceC0035Ai0, InterfaceC4174fU interfaceC4174fU) {
        C4125fH2 c4125fH2;
        boolean z2;
        InterfaceC0035Ai0 interfaceC0035Ai1;
        ?? r10;
        C0772Hk1 c0772Hk1;
        if (interfaceC4174fU instanceof C4125fH2) {
            c4125fH2 = (C4125fH2) interfaceC4174fU;
            int i = c4125fH2.X;
            if ((i & Integer.MIN_VALUE) != 0) {
                c4125fH2.X = i - Integer.MIN_VALUE;
            } else {
                c4125fH2 = new C4125fH2(this, interfaceC4174fU);
            }
        } else {
            c4125fH2 = new C4125fH2(this, interfaceC4174fU);
        }
        C4125fH2 c4125fH3 = c4125fH2;
        Object objG = c4125fH3.V;
        XU xu = XU.O;
        int i2 = c4125fH3.X;
        try {
            if (i2 != 0) {
                if (i2 == 1) {
                    boolean z3 = c4125fH3.U;
                    C0772Hk1 c0772Hk2 = c4125fH3.T;
                    InterfaceC0035Ai0 interfaceC0035Ai2 = c4125fH3.S;
                    Context context2 = (Context) c4125fH3.R;
                    Gg3.i(objG);
                    z2 = z3;
                    interfaceC0035Ai1 = interfaceC0035Ai2;
                    r10 = context2;
                    c0772Hk1 = c0772Hk2;
                } else {
                    if (i2 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    InterfaceC0460Ek1 interfaceC0460Ek1 = (InterfaceC0460Ek1) c4125fH3.R;
                    Gg3.i(objG);
                    context = interfaceC0460Ek1;
                }
                CH2 ch2 = ((YG2) objG).a;
                ((C0772Hk1) context).f(null);
                return ch2;
            }
            Gg3.i(objG);
            C0772Hk1 c0772Hk3 = UnlockActivity.R;
            c4125fH3.R = context;
            c4125fH3.S = interfaceC0035Ai0;
            c4125fH3.T = c0772Hk3;
            c4125fH3.U = z;
            c4125fH3.X = 1;
            if (c0772Hk3.d(c4125fH3, null) == xu) {
                return xu;
            }
            z2 = z;
            interfaceC0035Ai1 = interfaceC0035Ai0;
            r10 = context;
            c0772Hk1 = c0772Hk3;
            ?? r1 = UnlockActivity.P;
            c4125fH3.R = c0772Hk1;
            c4125fH3.S = null;
            c4125fH3.T = null;
            c4125fH3.X = 2;
            objG = r1.g(r10, z2, interfaceC0035Ai1, false, c4125fH3);
            context = c0772Hk1;
            if (objG == xu) {
                return xu;
            }
            CH2 ch3 = ((YG2) objG).a;
            ((C0772Hk1) context).f(null);
            return ch3;
        } catch (Throwable th) {
            ((C0772Hk1) context).f(null);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0260 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:115:0x02c8  */
    /* JADX WARN: Code duplicated, block: B:117:0x02d0  */
    /* JADX WARN: Code duplicated, block: B:122:0x02ed A[Catch: Exception -> 0x0406, TryCatch #1 {Exception -> 0x0406, blocks: (B:120:0x02e5, B:122:0x02ed, B:125:0x02f3), top: B:200:0x02e5 }] */
    /* JADX WARN: Code duplicated, block: B:123:0x02f0  */
    /* JADX WARN: Code duplicated, block: B:130:0x02fe  */
    /* JADX WARN: Code duplicated, block: B:132:0x0304  */
    /* JADX WARN: Code duplicated, block: B:134:0x030b  */
    /* JADX WARN: Code duplicated, block: B:136:0x0313 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:139:0x0322  */
    /* JADX WARN: Code duplicated, block: B:140:0x0324  */
    /* JADX WARN: Code duplicated, block: B:148:0x033a  */
    /* JADX WARN: Code duplicated, block: B:151:0x0343  */
    /* JADX WARN: Code duplicated, block: B:153:0x0347  */
    /* JADX WARN: Code duplicated, block: B:154:0x034a  */
    /* JADX WARN: Code duplicated, block: B:156:0x034e  */
    /* JADX WARN: Code duplicated, block: B:157:0x0357  */
    /* JADX WARN: Code duplicated, block: B:159:0x035a  */
    /* JADX WARN: Code duplicated, block: B:164:0x0365  */
    /* JADX WARN: Code duplicated, block: B:165:0x0367  */
    /* JADX WARN: Code duplicated, block: B:168:0x0370  */
    /* JADX WARN: Code duplicated, block: B:170:0x0373  */
    /* JADX WARN: Code duplicated, block: B:172:0x0376  */
    /* JADX WARN: Code duplicated, block: B:174:0x037a  */
    /* JADX WARN: Code duplicated, block: B:176:0x0381  */
    /* JADX WARN: Code duplicated, block: B:178:0x0387  */
    /* JADX WARN: Code duplicated, block: B:180:0x03aa A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:181:0x03ab A[PHI: r0
  0x03ab: PHI (r0v105 java.lang.Object) = (r0v74 java.lang.Object), (r0v1 java.lang.Object) binds: [B:179:0x03a8, B:13:0x0043] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Code duplicated, block: B:182:0x03ac  */
    /* JADX WARN: Code duplicated, block: B:184:0x03cd A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:185:0x03ce  */
    /* JADX WARN: Code duplicated, block: B:188:0x03e8  */
    /* JADX WARN: Code duplicated, block: B:190:0x03f0  */
    /* JADX WARN: Code duplicated, block: B:192:0x0404 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:193:0x0405 A[PHI: r0
  0x0405: PHI (r0v104 java.lang.Object) = (r0v102 java.lang.Object), (r0v1 java.lang.Object) binds: [B:191:0x0402, B:14:0x0048] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Code duplicated, block: B:198:0x0315 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:200:0x02e5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:45:0x012a  */
    /* JADX WARN: Code duplicated, block: B:53:0x0141  */
    /* JADX WARN: Code duplicated, block: B:78:0x01db A[Catch: Exception -> 0x0264, TryCatch #3 {Exception -> 0x0264, blocks: (B:76:0x01d3, B:78:0x01db, B:81:0x01e1), top: B:204:0x01d3 }] */
    /* JADX WARN: Code duplicated, block: B:79:0x01de  */
    /* JADX WARN: Code duplicated, block: B:86:0x01fb A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:87:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    /* JADX WARN: Code duplicated, block: B:90:0x021b  */
    /* JADX WARN: Code duplicated, block: B:92:0x0221  */
    /* JADX WARN: Code duplicated, block: B:94:0x0228  */
    /* JADX WARN: Code duplicated, block: B:96:0x0244 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:98:0x0248  */
    public final Object g(Context context, boolean z, InterfaceC0035Ai0 interfaceC0035Ai0, boolean z2, InterfaceC4174fU interfaceC4174fU) throws Throwable {
        C4393gH2 c4393gH2;
        boolean z3;
        Object nu1;
        String str;
        long j;
        C4393gH2 c4393gH3;
        InterfaceC0035Ai0 interfaceC0035Ai1;
        C4696hQ1 c4696hQ1;
        C5731lH2 c5731lH2;
        Context context2;
        boolean z4;
        boolean z5;
        long j2;
        long j3;
        long jElapsedRealtime;
        InterfaceC4414gN interfaceC4414gN;
        C5731lH2 c5731lH3;
        CH2 ch2;
        Object systemService;
        KeyguardManager keyguardManager;
        Enum enumC;
        C5731lH2 c5731lH4;
        Context context3;
        boolean z6;
        long j4;
        EG0 eg0;
        long jElapsedRealtime2;
        Boolean bool;
        boolean zBooleanValue;
        Object systemService2;
        KeyguardManager keyguardManager2;
        long jElapsedRealtime3;
        long j5;
        Long l;
        int i;
        int iC;
        XU xu;
        C5731lH2 c5731lH5;
        long j6;
        C5731lH2 c5731lH6;
        Context context4;
        boolean z7;
        Object nu2;
        Object obj;
        EG0 eg1;
        Context context5 = context;
        boolean z8 = z2;
        if (interfaceC4174fU instanceof C4393gH2) {
            c4393gH2 = (C4393gH2) interfaceC4174fU;
            int i2 = c4393gH2.b0;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c4393gH2.b0 = i2 - Integer.MIN_VALUE;
            } else {
                c4393gH2 = new C4393gH2(this, interfaceC4174fU);
            }
        } else {
            c4393gH2 = new C4393gH2(this, interfaceC4174fU);
        }
        C4393gH2 c4393gH4 = c4393gH2;
        Object objQ = c4393gH4.Z;
        XU xu2 = XU.O;
        int i3 = c4393gH4.b0;
        EG0 eg2 = EG0.O;
        C4309fz1 c4309fz1 = C4309fz1.a;
        CH2 ch3 = CH2.TIMED_OUT;
        CH2 ch4 = CH2.UNLOCKED;
        boolean z9 = false;
        switch (i3) {
            case 0:
                Gg3.i(objQ);
                if (!AbstractC4510gi3.l(context) && AbstractC4510gi3.m(context)) {
                    return new YG2(ch4);
                }
                VX vx = UnlockActivity.T;
                if (vx != null) {
                    if (!vx.c()) {
                        vx = null;
                    }
                    if (vx != null) {
                        File file = AbstractC3806e6.a;
                        AbstractC3806e6.c("UNLOCK wait already on - this request joins it (hand_over=" + z8 + ")");
                        if (z8) {
                            return new YG2(CH2.WAITING, true, vx);
                        }
                        C4661hH2 c4661hH2 = new C4661hH2(vx, null);
                        c4393gH4.b0 = 1;
                        objQ = AbstractC6885pb3.q(30000L, c4661hH2, c4393gH4);
                        if (objQ == xu2) {
                            return xu2;
                        }
                        ch2 = (CH2) objQ;
                        if (ch2 != null) {
                            ch3 = ch2;
                        }
                        return new YG2(ch3);
                    }
                }
                boolean zN = AbstractC4510gi3.n(context);
                if (zN) {
                    OG0 og0 = OG0.a;
                    if (c4309fz1.b(context5)) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                } else {
                    z3 = false;
                }
                boolean z10 = z3 && z;
                if (z3 && !z) {
                    AbstractC3806e6.c("UNLOCK credential withheld - the system prompt instead");
                }
                C4682hN c4682hNA = Th3.a();
                UnlockActivity.Q = c4682hNA;
                UnlockActivity.S = z10;
                try {
                    context5.startActivity(new Intent(context5, (Class<?>) UnlockActivity.class).addFlags(268435456).addFlags(65536).addFlags(8388608));
                    nu1 = UG2.a;
                    break;
                } catch (Throwable th) {
                    nu1 = new NU1(th);
                }
                Throwable thA = OU1.a(nu1);
                if (thA != null) {
                    C5731lH2 c5731lH7 = UnlockActivity.P;
                    UnlockActivity.Q = null;
                    UnlockActivity.S = false;
                    File file2 = AbstractC3806e6.a;
                    AbstractC3806e6.c("UNLOCK could not start activity: " + thA.getMessage());
                    return new YG2(CH2.NOT_SHOWN);
                }
                if (z10) {
                    jElapsedRealtime = SystemClock.elapsedRealtime();
                    interfaceC4414gN = null;
                    C4929iH2 c4929iH2 = new C4929iH2(c4682hNA, null);
                    c4393gH4.R = this;
                    c4393gH4.S = context5;
                    c4393gH4.V = z8;
                    c4393gH4.X = jElapsedRealtime;
                    c4393gH4.b0 = 2;
                    if (AbstractC6885pb3.q(3000L, c4929iH2, c4393gH4) == xu2) {
                        return xu2;
                    }
                    c5731lH3 = this;
                    UnlockActivity.Q = interfaceC4414gN;
                    UnlockActivity.S = false;
                    try {
                        systemService = context5.getSystemService("keyguard");
                        if (systemService instanceof KeyguardManager) {
                            keyguardManager = (KeyguardManager) systemService;
                        } else {
                            keyguardManager = null;
                        }
                        if (keyguardManager != null && keyguardManager.isKeyguardLocked()) {
                            OG0 og1 = OG0.a;
                            c4393gH4.R = c5731lH3;
                            c4393gH4.S = context5;
                            c4393gH4.V = z8;
                            c4393gH4.X = jElapsedRealtime;
                            c4393gH4.b0 = 3;
                            enumC = og1.c(context5, c4393gH4);
                            if (enumC == xu2) {
                                return xu2;
                            }
                            long j7 = jElapsedRealtime;
                            c5731lH4 = c5731lH3;
                            context3 = context5;
                            objQ = enumC;
                            z6 = z8;
                            j4 = j7;
                            eg0 = (EG0) objQ;
                            File file3 = AbstractC3806e6.a;
                            AbstractC3806e6.c("UNLOCK keyguard outcome=" + eg0);
                            if (eg0 == eg2) {
                                return new YG2(ch4);
                            }
                            jElapsedRealtime2 = SystemClock.elapsedRealtime() - j4;
                            if (!z6) {
                                c4393gH4.R = null;
                                c4393gH4.S = null;
                                c4393gH4.b0 = 5;
                                objQ = c5731lH4.b(context3, 30000 - jElapsedRealtime2, "after_draw", null, c4393gH4);
                                if (objQ == xu2) {
                                    return xu2;
                                }
                                return (YG2) objQ;
                            }
                            Long l2 = new Long(8000L);
                            c4393gH4.R = null;
                            c4393gH4.S = null;
                            c4393gH4.b0 = 4;
                            objQ = c5731lH4.b(context3, 30000L, "after_draw", l2, c4393gH4);
                            if (objQ == xu2) {
                                return xu2;
                            }
                            return (YG2) objQ;
                        }
                    } catch (Exception unused) {
                    }
                    return new YG2(ch4);
                }
                str = "UNLOCK keyguard outcome=";
                j = 30000;
                long j8 = zN ? 30000L : 6000L;
                long jElapsedRealtime4 = SystemClock.elapsedRealtime();
                C4696hQ1 c4696hQ2 = new C4696hQ1();
                C5195jH2 c5195jH2 = new C5195jH2(c4682hNA, null);
                c4393gH3 = c4393gH4;
                c4393gH3.R = this;
                c4393gH3.S = context5;
                interfaceC0035Ai1 = interfaceC0035Ai0;
                c4393gH3.T = interfaceC0035Ai1;
                c4393gH3.U = c4696hQ2;
                c4393gH3.V = z8;
                c4393gH3.W = zN;
                long j9 = j8;
                c4393gH3.X = j9;
                c4393gH3.Y = jElapsedRealtime4;
                c4393gH3.b0 = 6;
                Object objQ2 = AbstractC6885pb3.q(j9, c5195jH2, c4393gH3);
                if (objQ2 == xu2) {
                    return xu2;
                }
                c4696hQ1 = c4696hQ2;
                c5731lH2 = this;
                context2 = context;
                z4 = z8;
                objQ = objQ2;
                z5 = zN;
                j2 = jElapsedRealtime4;
                j3 = j9;
                bool = (Boolean) objQ;
                if (bool != null) {
                    zBooleanValue = bool.booleanValue();
                } else {
                    File file4 = AbstractC3806e6.a;
                    AbstractC0094Ax.t(j3, "UNLOCK timed out after ", "ms");
                    c4696hQ1.O = true;
                    zBooleanValue = false;
                }
                UnlockActivity.Q = null;
                if (!zBooleanValue) {
                    try {
                        systemService2 = context2.getSystemService("keyguard");
                        if (systemService2 instanceof KeyguardManager) {
                            keyguardManager2 = (KeyguardManager) systemService2;
                        } else {
                            keyguardManager2 = null;
                        }
                        if (keyguardManager2 != null && keyguardManager2.isKeyguardLocked()) {
                            if (c4696hQ1.O) {
                                return new YG2(ch3);
                            }
                            jElapsedRealtime3 = SystemClock.elapsedRealtime() - j2;
                            if (z5) {
                                OG0 og2 = OG0.a;
                                if (c4309fz1.b(context2)) {
                                    if (interfaceC0035Ai1 != null) {
                                        try {
                                            if (((Boolean) interfaceC0035Ai1.a()).booleanValue()) {
                                                z7 = true;
                                            } else {
                                                z7 = false;
                                            }
                                            nu2 = Boolean.valueOf(z7);
                                        } catch (Throwable th2) {
                                            nu2 = new NU1(th2);
                                        }
                                        obj = Boolean.FALSE;
                                        if (nu2 instanceof NU1) {
                                            nu2 = obj;
                                        }
                                        if (((Boolean) nu2).booleanValue()) {
                                            z9 = true;
                                        }
                                        break;
                                    } else {
                                        z7 = false;
                                        nu2 = Boolean.valueOf(z7);
                                        obj = Boolean.FALSE;
                                        if (nu2 instanceof NU1) {
                                            nu2 = obj;
                                        }
                                        if (((Boolean) nu2).booleanValue()) {
                                            z9 = true;
                                        }
                                    }
                                    return objQ;
                                }
                            }
                            if (z4) {
                                j5 = j;
                            } else {
                                j5 = 12000;
                            }
                            if (z4) {
                                l = new Long(8000L);
                            } else {
                                l = null;
                            }
                            if (z5 || jElapsedRealtime3 >= 2000) {
                                i = 3;
                            } else if (z9) {
                                i = 1;
                            } else {
                                i = 2;
                            }
                            iC = AbstractC0094Ax.C(i);
                            if (iC != 0) {
                                if (iC != 1) {
                                    if (iC == 2) {
                                        throw new C6288nN();
                                    }
                                    if (z5) {
                                        ch3 = CH2.CANCELLED;
                                    }
                                    return new YG2(ch3);
                                }
                                File file5 = AbstractC3806e6.a;
                                AbstractC0094Ax.t(jElapsedRealtime3, "UNLOCK answered no in ", "ms - too fast for a person, waiting for the owner");
                                c4393gH3.R = null;
                                c4393gH3.S = null;
                                c4393gH3.T = null;
                                c4393gH3.U = null;
                                c4393gH3.b0 = 9;
                                objQ = c5731lH2.b(context2, j5, "rom_no", l, c4393gH3);
                                if (objQ == xu2) {
                                    return xu2;
                                }
                                return objQ;
                            }
                            xu = xu2;
                            File file6 = AbstractC3806e6.a;
                            AbstractC0094Ax.t(jElapsedRealtime3, "UNLOCK answered no in ", "ms - the saved credential is allowed now, entering it");
                            OG0 og3 = OG0.a;
                            c5731lH5 = c5731lH2;
                            c4393gH3.R = c5731lH5;
                            c4393gH3.S = context2;
                            c4393gH3.T = l;
                            c4393gH3.U = null;
                            c4393gH3.X = j5;
                            c4393gH3.b0 = 7;
                            objQ = og3.c(context2, c4393gH3);
                            if (objQ == xu) {
                                return xu;
                            }
                            j6 = j5;
                            c5731lH6 = c5731lH5;
                            context4 = context2;
                            eg1 = (EG0) objQ;
                            File file7 = AbstractC3806e6.a;
                            AbstractC3806e6.c(str + eg1);
                            if (eg1 == eg2) {
                                return new YG2(ch4);
                            }
                            c4393gH3.R = null;
                            c4393gH3.S = null;
                            c4393gH3.T = null;
                            c4393gH3.b0 = 8;
                            objQ = c5731lH6.b(context4, j6, "rom_no_after_draw", l, c4393gH3);
                            if (objQ == xu) {
                                return xu;
                            }
                            return objQ;
                        }
                    } catch (Exception unused2) {
                    }
                }
                return new YG2(ch4);
            case 1:
                Gg3.i(objQ);
                ch2 = (CH2) objQ;
                if (ch2 != null) {
                    ch3 = ch2;
                }
                return new YG2(ch3);
            case 2:
                long j10 = c4393gH4.X;
                boolean z11 = c4393gH4.V;
                Context context6 = c4393gH4.S;
                C5731lH2 c5731lH8 = c4393gH4.R;
                Gg3.i(objQ);
                c5731lH3 = c5731lH8;
                z8 = z11;
                context5 = context6;
                interfaceC4414gN = null;
                jElapsedRealtime = j10;
                UnlockActivity.Q = interfaceC4414gN;
                UnlockActivity.S = false;
                systemService = context5.getSystemService("keyguard");
                if (systemService instanceof KeyguardManager) {
                    keyguardManager = (KeyguardManager) systemService;
                } else {
                    keyguardManager = null;
                }
                if (keyguardManager != null) {
                    OG0 og4 = OG0.a;
                    c4393gH4.R = c5731lH3;
                    c4393gH4.S = context5;
                    c4393gH4.V = z8;
                    c4393gH4.X = jElapsedRealtime;
                    c4393gH4.b0 = 3;
                    enumC = og4.c(context5, c4393gH4);
                    if (enumC == xu2) {
                        return xu2;
                    }
                    long j11 = jElapsedRealtime;
                    c5731lH4 = c5731lH3;
                    context3 = context5;
                    objQ = enumC;
                    z6 = z8;
                    j4 = j11;
                    eg0 = (EG0) objQ;
                    File file8 = AbstractC3806e6.a;
                    AbstractC3806e6.c("UNLOCK keyguard outcome=" + eg0);
                    if (eg0 == eg2) {
                        return new YG2(ch4);
                    }
                    jElapsedRealtime2 = SystemClock.elapsedRealtime() - j4;
                    if (!z6) {
                        c4393gH4.R = null;
                        c4393gH4.S = null;
                        c4393gH4.b0 = 5;
                        objQ = c5731lH4.b(context3, 30000 - jElapsedRealtime2, "after_draw", null, c4393gH4);
                        if (objQ == xu2) {
                            return xu2;
                        }
                        return (YG2) objQ;
                    }
                    Long l3 = new Long(8000L);
                    c4393gH4.R = null;
                    c4393gH4.S = null;
                    c4393gH4.b0 = 4;
                    objQ = c5731lH4.b(context3, 30000L, "after_draw", l3, c4393gH4);
                    if (objQ == xu2) {
                        return xu2;
                    }
                    return (YG2) objQ;
                }
                return new YG2(ch4);
            case 3:
                j4 = c4393gH4.X;
                z6 = c4393gH4.V;
                context3 = c4393gH4.S;
                c5731lH4 = c4393gH4.R;
                Gg3.i(objQ);
                eg0 = (EG0) objQ;
                File file9 = AbstractC3806e6.a;
                AbstractC3806e6.c("UNLOCK keyguard outcome=" + eg0);
                if (eg0 == eg2) {
                    return new YG2(ch4);
                }
                jElapsedRealtime2 = SystemClock.elapsedRealtime() - j4;
                if (!z6) {
                    c4393gH4.R = null;
                    c4393gH4.S = null;
                    c4393gH4.b0 = 5;
                    objQ = c5731lH4.b(context3, 30000 - jElapsedRealtime2, "after_draw", null, c4393gH4);
                    if (objQ == xu2) {
                        return xu2;
                    }
                    return (YG2) objQ;
                }
                Long l4 = new Long(8000L);
                c4393gH4.R = null;
                c4393gH4.S = null;
                c4393gH4.b0 = 4;
                objQ = c5731lH4.b(context3, 30000L, "after_draw", l4, c4393gH4);
                if (objQ == xu2) {
                    return xu2;
                }
                return (YG2) objQ;
            case 4:
                Gg3.i(objQ);
                return (YG2) objQ;
            case 5:
                Gg3.i(objQ);
                return (YG2) objQ;
            case 6:
                long j12 = c4393gH4.Y;
                long j13 = c4393gH4.X;
                boolean z12 = c4393gH4.W;
                z4 = c4393gH4.V;
                C4696hQ1 c4696hQ3 = c4393gH4.U;
                InterfaceC0035Ai0 interfaceC0035Ai2 = (InterfaceC0035Ai0) c4393gH4.T;
                Context context7 = c4393gH4.S;
                C5731lH2 c5731lH9 = c4393gH4.R;
                Gg3.i(objQ);
                z5 = z12;
                j = 30000;
                interfaceC0035Ai1 = interfaceC0035Ai2;
                c5731lH2 = c5731lH9;
                context2 = context7;
                j2 = j12;
                j3 = j13;
                str = "UNLOCK keyguard outcome=";
                c4696hQ1 = c4696hQ3;
                c4393gH3 = c4393gH4;
                bool = (Boolean) objQ;
                if (bool != null) {
                    zBooleanValue = bool.booleanValue();
                } else {
                    File file10 = AbstractC3806e6.a;
                    AbstractC0094Ax.t(j3, "UNLOCK timed out after ", "ms");
                    c4696hQ1.O = true;
                    zBooleanValue = false;
                }
                UnlockActivity.Q = null;
                if (!zBooleanValue) {
                    systemService2 = context2.getSystemService("keyguard");
                    if (systemService2 instanceof KeyguardManager) {
                        keyguardManager2 = (KeyguardManager) systemService2;
                    } else {
                        keyguardManager2 = null;
                    }
                    if (keyguardManager2 != null) {
                        if (c4696hQ1.O) {
                            return new YG2(ch3);
                        }
                        jElapsedRealtime3 = SystemClock.elapsedRealtime() - j2;
                        if (z5) {
                            OG0 og5 = OG0.a;
                            if (c4309fz1.b(context2)) {
                                if (interfaceC0035Ai1 != null) {
                                    if (((Boolean) interfaceC0035Ai1.a()).booleanValue()) {
                                        z7 = true;
                                    } else {
                                        z7 = false;
                                    }
                                    nu2 = Boolean.valueOf(z7);
                                    obj = Boolean.FALSE;
                                    if (nu2 instanceof NU1) {
                                        nu2 = obj;
                                    }
                                    if (((Boolean) nu2).booleanValue()) {
                                        z9 = true;
                                    }
                                } else {
                                    z7 = false;
                                    nu2 = Boolean.valueOf(z7);
                                    obj = Boolean.FALSE;
                                    if (nu2 instanceof NU1) {
                                        nu2 = obj;
                                    }
                                    if (((Boolean) nu2).booleanValue()) {
                                        z9 = true;
                                    }
                                }
                                return objQ;
                            }
                        }
                        if (z4) {
                            j5 = j;
                        } else {
                            j5 = 12000;
                        }
                        if (z4) {
                            l = new Long(8000L);
                        } else {
                            l = null;
                        }
                        if (z5) {
                            i = 3;
                        } else if (z9) {
                            i = 1;
                        } else {
                            i = 2;
                        }
                        iC = AbstractC0094Ax.C(i);
                        if (iC != 0) {
                            if (iC != 1) {
                                if (iC == 2) {
                                    throw new C6288nN();
                                }
                                if (z5) {
                                    ch3 = CH2.CANCELLED;
                                }
                                return new YG2(ch3);
                            }
                            File file11 = AbstractC3806e6.a;
                            AbstractC0094Ax.t(jElapsedRealtime3, "UNLOCK answered no in ", "ms - too fast for a person, waiting for the owner");
                            c4393gH3.R = null;
                            c4393gH3.S = null;
                            c4393gH3.T = null;
                            c4393gH3.U = null;
                            c4393gH3.b0 = 9;
                            objQ = c5731lH2.b(context2, j5, "rom_no", l, c4393gH3);
                            if (objQ == xu2) {
                                return xu2;
                            }
                            return objQ;
                        }
                        xu = xu2;
                        File file12 = AbstractC3806e6.a;
                        AbstractC0094Ax.t(jElapsedRealtime3, "UNLOCK answered no in ", "ms - the saved credential is allowed now, entering it");
                        OG0 og6 = OG0.a;
                        c5731lH5 = c5731lH2;
                        c4393gH3.R = c5731lH5;
                        c4393gH3.S = context2;
                        c4393gH3.T = l;
                        c4393gH3.U = null;
                        c4393gH3.X = j5;
                        c4393gH3.b0 = 7;
                        objQ = og6.c(context2, c4393gH3);
                        if (objQ == xu) {
                            return xu;
                        }
                        j6 = j5;
                        c5731lH6 = c5731lH5;
                        context4 = context2;
                        eg1 = (EG0) objQ;
                        File file13 = AbstractC3806e6.a;
                        AbstractC3806e6.c(str + eg1);
                        if (eg1 == eg2) {
                            return new YG2(ch4);
                        }
                        c4393gH3.R = null;
                        c4393gH3.S = null;
                        c4393gH3.T = null;
                        c4393gH3.b0 = 8;
                        objQ = c5731lH6.b(context4, j6, "rom_no_after_draw", l, c4393gH3);
                        if (objQ == xu) {
                            return xu;
                        }
                        return objQ;
                    }
                }
                return new YG2(ch4);
            case 7:
                long j14 = c4393gH4.X;
                Long l5 = (Long) c4393gH4.T;
                Context context8 = c4393gH4.S;
                C5731lH2 c5731lH10 = c4393gH4.R;
                Gg3.i(objQ);
                xu = xu2;
                l = l5;
                eg2 = eg2;
                context4 = context8;
                c5731lH6 = c5731lH10;
                ch4 = ch4;
                c4393gH3 = c4393gH4;
                str = "UNLOCK keyguard outcome=";
                j6 = j14;
                eg1 = (EG0) objQ;
                File file14 = AbstractC3806e6.a;
                AbstractC3806e6.c(str + eg1);
                if (eg1 == eg2) {
                    return new YG2(ch4);
                }
                c4393gH3.R = null;
                c4393gH3.S = null;
                c4393gH3.T = null;
                c4393gH3.b0 = 8;
                objQ = c5731lH6.b(context4, j6, "rom_no_after_draw", l, c4393gH3);
                if (objQ == xu) {
                    return xu;
                }
                return objQ;
            case 8:
                Gg3.i(objQ);
                return objQ;
            case 9:
                Gg3.i(objQ);
                return objQ;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r10v3 */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r1v2, types: [lH2] */
    /* JADX WARN: Type inference failed for: r2v1, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r9v0, types: [android.content.Context, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v11 */
    /* JADX WARN: Type inference failed for: r9v12 */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final Object h(Context context, boolean z, InterfaceC0035Ai0 interfaceC0035Ai0, boolean z2, InterfaceC4174fU interfaceC4174fU) {
        C5463kH2 c5463kH2;
        boolean z3;
        InterfaceC0035Ai0 interfaceC0035Ai1;
        boolean z4;
        ?? r10;
        C0772Hk1 c0772Hk1;
        if (interfaceC4174fU instanceof C5463kH2) {
            c5463kH2 = (C5463kH2) interfaceC4174fU;
            int i = c5463kH2.Y;
            if ((i & Integer.MIN_VALUE) != 0) {
                c5463kH2.Y = i - Integer.MIN_VALUE;
            } else {
                c5463kH2 = new C5463kH2(this, interfaceC4174fU);
            }
        } else {
            c5463kH2 = new C5463kH2(this, interfaceC4174fU);
        }
        C5463kH2 c5463kH3 = c5463kH2;
        Object objG = c5463kH3.W;
        XU xu = XU.O;
        int i2 = c5463kH3.Y;
        try {
            if (i2 != 0) {
                if (i2 == 1) {
                    boolean z5 = c5463kH3.V;
                    boolean z6 = c5463kH3.U;
                    C0772Hk1 c0772Hk2 = c5463kH3.T;
                    InterfaceC0035Ai0 interfaceC0035Ai2 = c5463kH3.S;
                    Context context2 = (Context) c5463kH3.R;
                    Gg3.i(objG);
                    z3 = z6;
                    interfaceC0035Ai1 = interfaceC0035Ai2;
                    z4 = z5;
                    r10 = context2;
                    c0772Hk1 = c0772Hk2;
                } else {
                    if (i2 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    InterfaceC0460Ek1 interfaceC0460Ek1 = (InterfaceC0460Ek1) c5463kH3.R;
                    Gg3.i(objG);
                    context = interfaceC0460Ek1;
                }
                YG2 yg2 = (YG2) objG;
                ((C0772Hk1) context).f(null);
                return yg2;
            }
            Gg3.i(objG);
            C0772Hk1 c0772Hk3 = UnlockActivity.R;
            c5463kH3.R = context;
            c5463kH3.S = interfaceC0035Ai0;
            c5463kH3.T = c0772Hk3;
            c5463kH3.U = z;
            c5463kH3.V = z2;
            c5463kH3.Y = 1;
            if (c0772Hk3.d(c5463kH3, null) == xu) {
                return xu;
            }
            z3 = z;
            interfaceC0035Ai1 = interfaceC0035Ai0;
            z4 = z2;
            r10 = context;
            c0772Hk1 = c0772Hk3;
            ?? r1 = UnlockActivity.P;
            c5463kH3.R = c0772Hk1;
            c5463kH3.S = null;
            c5463kH3.T = null;
            c5463kH3.Y = 2;
            objG = r1.g(r10, z3, interfaceC0035Ai1, z4, c5463kH3);
            context = c0772Hk1;
            if (objG == xu) {
                return xu;
            }
            YG2 yg3 = (YG2) objG;
            ((C0772Hk1) context).f(null);
            return yg3;
        } catch (Throwable th) {
            ((C0772Hk1) context).f(null);
            throw th;
        }
    }
}
