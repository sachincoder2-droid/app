package defpackage;

import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import com.getmaya.android.termux.TermuxResultReceiver;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: Oy2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1556Oy2 {
    public static final C1556Oy2 a = new C1556Oy2();
    public static final AtomicInteger b = new AtomicInteger(1000);
    public static final long c = System.currentTimeMillis();
    public static final LinkedHashMap d = new LinkedHashMap();
    public static final LinkedHashMap e = new LinkedHashMap();

    public static Integer c(C7787sy2 c7787sy2) {
        Bundle bundle;
        C7519ry2 c7519ry2 = c7787sy2.g;
        if (c7519ry2 == null || (bundle = c7519ry2.a) == null) {
            return null;
        }
        int i = bundle.getInt("err", -1);
        if (i == -1 || i == 0) {
            return Integer.valueOf(bundle.getInt("exitCode", -1));
        }
        return null;
    }

    public static void e(C7787sy2 c7787sy2) {
        LinkedHashMap linkedHashMap = d;
        synchronized (linkedHashMap) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x004b  */
    /* JADX WARN: Code duplicated, block: B:23:0x0055  */
    public static AbstractC0517Ey2 f(Context context, Intent intent) {
        Object nu1;
        int i;
        Object nu2;
        String message;
        String strConcat;
        try {
            nu1 = context.startService(intent);
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        Throwable thA = OU1.a(nu1);
        if (thA == null) {
            if (nu1 instanceof NU1) {
                nu1 = null;
            }
            if (nu1 != null) {
                return null;
            }
            AbstractC3806e6.c("TERMUX start failed: no RunCommandService in the installed Termux");
            return new C0101Ay2("the installed Termux has no RunCommandService");
        }
        String message2 = thA.getMessage();
        if (message2 == null) {
            message2 = "";
        }
        File file = AbstractC3806e6.a;
        AbstractC3806e6.c("TERMUX start failed: ".concat(message2));
        boolean z = thA instanceof SecurityException;
        boolean z2 = thA instanceof IllegalStateException;
        if (AbstractC5868ln2.x(message2, "without permission", true)) {
            i = 1;
        } else if (AbstractC5868ln2.x(message2, "app is in background", true)) {
            i = 2;
        } else {
            i = 3;
            if (!AbstractC5868ln2.x(message2, "Unable to start service", true)) {
                if (z) {
                    i = 1;
                } else if (z2) {
                    i = 2;
                }
            }
        }
        int iC = AbstractC0094Ax.C(i);
        if (iC == 0) {
            return C8591vy2.a;
        }
        if (iC != 1) {
            if (iC == 2) {
                return new C0101Ay2(AbstractC5868ln2.p0(200, message2));
            }
            throw new C6288nN();
        }
        try {
            nu2 = context.startForegroundService(intent);
        } catch (Throwable th2) {
            nu2 = new NU1(th2);
        }
        boolean z3 = ((ComponentName) (nu2 instanceof NU1 ? null : nu2)) != null;
        if (z3) {
            strConcat = "ok";
        } else {
            Throwable thA2 = OU1.a(nu2);
            if (thA2 == null || (message = thA2.getMessage()) == null) {
                message = "Android took it and named no service";
            }
            strConcat = "failed: ".concat(message);
        }
        File file2 = AbstractC3806e6.a;
        PU1.f("TERMUX start retry foreground -> ", strConcat);
        return z3 ? null : C9127xy2.a;
    }

    public static boolean g(C7787sy2 c7787sy2) {
        boolean z;
        LinkedHashMap linkedHashMap = d;
        synchronized (linkedHashMap) {
            z = linkedHashMap.get(Integer.valueOf(c7787sy2.a)) == c7787sy2;
        }
        return z;
    }

    public static L93 h(Context context, String str, String str2, boolean z, InterfaceC0139Bi0 interfaceC0139Bi0) {
        AbstractC0517Ey2 abstractC0517Ey2L = l(context);
        if (abstractC0517Ey2L != null) {
            return new C0725Gy2(abstractC0517Ey2L);
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        LinkedHashMap linkedHashMap = d;
        synchronized (linkedHashMap) {
            try {
                m(jElapsedRealtime);
                if (str2.length() > 0) {
                    Object obj = null;
                    for (Object obj2 : linkedHashMap.values()) {
                        if (AbstractC2894ag3.b(((C7787sy2) obj2).c, str2)) {
                            obj = obj2;
                        }
                    }
                    C7787sy2 c7787sy2 = (C7787sy2) obj;
                    if (c7787sy2 != null) {
                        if (c7787sy2.e.h0() && !z) {
                            d.remove(Integer.valueOf(c7787sy2.a));
                        }
                        return new C0621Fy2(c7787sy2, true);
                    }
                }
                int iIncrementAndGet = b.incrementAndGet();
                long j = c;
                if (j < 0) {
                    j = -(j + 1);
                }
                String str3 = Long.toString(j, 36) + "x" + (iIncrementAndGet < 0 ? -(iIncrementAndGet + 1) : iIncrementAndGet);
                C7787sy2 c7787sy3 = new C7787sy2(iIncrementAndGet, jElapsedRealtime, str3, str2);
                Integer numValueOf = Integer.valueOf(iIncrementAndGet);
                LinkedHashMap linkedHashMap2 = d;
                linkedHashMap2.put(numValueOf, c7787sy3);
                String str4 = (String) interfaceC0139Bi0.k(str3);
                Intent intent = new Intent("com.termux.RUN_COMMAND");
                intent.setClassName("com.termux", "com.termux.app.RunCommandService");
                intent.putExtra("com.termux.RUN_COMMAND_PATH", "/data/data/com.termux/files/usr/bin/bash");
                intent.putExtra("com.termux.RUN_COMMAND_ARGUMENTS", new String[]{"-lc", str4});
                intent.putExtra("com.termux.RUN_COMMAND_WORKDIR", str);
                intent.putExtra("com.termux.RUN_COMMAND_BACKGROUND", true);
                intent.putExtra("com.termux.RUN_COMMAND_COMMAND_LABEL", "Maya");
                intent.putExtra("com.termux.RUN_COMMAND_PENDING_INTENT", o(context, iIncrementAndGet));
                AbstractC0517Ey2 abstractC0517Ey2F = f(context, intent);
                if (abstractC0517Ey2F == null) {
                    return new C0621Fy2(c7787sy3, false);
                }
                linkedHashMap2.remove(Integer.valueOf(iIncrementAndGet));
                return new C0725Gy2(abstractC0517Ey2F);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static /* synthetic */ L93 i(C1556Oy2 c1556Oy2, Context context, String str, String str2, InterfaceC0139Bi0 interfaceC0139Bi0, int i) {
        if ((i & 4) != 0) {
            str2 = "";
        }
        c1556Oy2.getClass();
        return h(context, str, str2, true, interfaceC0139Bi0);
    }

    public static C7787sy2 j(Context context, String str) {
        LinkedHashMap linkedHashMap;
        Object nu1;
        if (l(context) != null) {
            return null;
        }
        int iIncrementAndGet = b.incrementAndGet();
        C7787sy2 c7787sy2 = new C7787sy2(iIncrementAndGet, SystemClock.elapsedRealtime(), "", "");
        synchronized (e) {
            while (true) {
                try {
                    linkedHashMap = e;
                    if (linkedHashMap.size() < 24) {
                        break;
                    }
                    linkedHashMap.remove(AbstractC6552oM.H(linkedHashMap.keySet()));
                } catch (Throwable th) {
                    throw th;
                }
            }
            linkedHashMap.put(Integer.valueOf(iIncrementAndGet), c7787sy2);
        }
        Intent intent = new Intent("com.termux.RUN_COMMAND");
        intent.setClassName("com.termux", "com.termux.app.RunCommandService");
        intent.putExtra("com.termux.RUN_COMMAND_PATH", "/data/data/com.termux/files/usr/bin/bash");
        intent.putExtra("com.termux.RUN_COMMAND_ARGUMENTS", new String[]{"-c", str});
        intent.putExtra("com.termux.RUN_COMMAND_WORKDIR", "/data/data/com.termux/files/home");
        intent.putExtra("com.termux.RUN_COMMAND_BACKGROUND", true);
        intent.putExtra("com.termux.RUN_COMMAND_COMMAND_LABEL", "Maya");
        intent.putExtra("com.termux.RUN_COMMAND_PENDING_INTENT", o(context, iIncrementAndGet));
        try {
            nu1 = context.startService(intent);
        } catch (Throwable th2) {
            nu1 = new NU1(th2);
        }
        if (nu1 instanceof NU1) {
            nu1 = null;
        }
        if (nu1 != null) {
            return c7787sy2;
        }
        LinkedHashMap linkedHashMap2 = e;
        synchronized (linkedHashMap2) {
        }
        return null;
    }

    public static boolean k(Context context) {
        Object nu1;
        Intent launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage("com.termux");
        if (launchIntentForPackage == null) {
            return false;
        }
        launchIntentForPackage.addFlags(268435456);
        try {
            context.startActivity(launchIntentForPackage);
            nu1 = Boolean.TRUE;
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        Object obj = Boolean.FALSE;
        if (nu1 instanceof NU1) {
            nu1 = obj;
        }
        return ((Boolean) nu1).booleanValue();
    }

    public static AbstractC0517Ey2 l(Context context) {
        Object nu1;
        try {
            context.getPackageManager().getPackageInfo("com.termux", 0);
            nu1 = Boolean.TRUE;
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        Object obj = Boolean.FALSE;
        if (nu1 instanceof NU1) {
            nu1 = obj;
        }
        if (!((Boolean) nu1).booleanValue()) {
            return C8859wy2.a;
        }
        if (context.checkSelfPermission("com.termux.permission.RUN_COMMAND") == 0) {
            return null;
        }
        return C8591vy2.a;
    }

    public static void m(long j) {
        Object next;
        Iterator it = d.values().iterator();
        while (it.hasNext()) {
            C7787sy2 c7787sy2 = (C7787sy2) it.next();
            if (c7787sy2.e.h0() && j - c7787sy2.f > 600000) {
                it.remove();
            }
        }
        while (true) {
            LinkedHashMap linkedHashMap = d;
            if (linkedHashMap.size() < 16) {
                return;
            }
            Iterator it2 = linkedHashMap.values().iterator();
            do {
                if (!it2.hasNext()) {
                    next = null;
                    break;
                }
                next = it2.next();
            } while (!((C7787sy2) next).e.h0());
            C7787sy2 c7787sy3 = (C7787sy2) next;
            if (c7787sy3 == null) {
                c7787sy3 = (C7787sy2) AbstractC6552oM.H(d.values());
            }
            d.remove(Integer.valueOf(c7787sy3.a));
        }
    }

    public static AbstractC0517Ey2 n(Bundle bundle) {
        int i = bundle.getInt("err", -1);
        String string = bundle.getString("errmsg");
        if (string == null) {
            string = "";
        }
        if (i != -1 && i != 0) {
            return AbstractC5868ln2.x(string, "allow-external-apps", true) ? C8055ty2.a : new C9663zy2(i, string);
        }
        String string2 = bundle.getString("stdout");
        if (string2 == null) {
            string2 = "";
        }
        String string3 = bundle.getString("stderr");
        String str = string3 != null ? string3 : "";
        String string4 = bundle.getString("stdout_original_length");
        Integer numJ = string4 != null ? AbstractC7743sn2.j(10, string4) : null;
        return new C9395yy2(bundle.getInt("exitCode", -1), string2, str, numJ != null && numJ.intValue() > string2.length());
    }

    public static PendingIntent o(Context context, int i) {
        Intent intent = new Intent(context, (Class<?>) TermuxResultReceiver.class);
        intent.setAction("com.getmaya.android.TERMUX_RESULT");
        intent.putExtra("maya_exec_id", i);
        return PendingIntent.getBroadcast(context, i, intent, (Build.VERSION.SDK_INT >= 31 ? 33554432 : 0) | 134217728);
    }

    public static /* synthetic */ Object r(C1556Oy2 c1556Oy2, Context context, String str, int i, C4574gy2 c4574gy2, boolean z, String str2, AbstractC4710hU abstractC4710hU, int i2) {
        return c1556Oy2.q(context, str, (i2 & 4) != 0 ? 1 : i, (i2 & 8) != 0 ? null : c4574gy2, (i2 & 16) != 0 ? false : z, (i2 & 32) != 0 ? null : str2, abstractC4710hU);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(C7787sy2 c7787sy2, long j, InterfaceC4174fU interfaceC4174fU) {
        C0829Hy2 c0829Hy2;
        C1556Oy2 c1556Oy2;
        if (interfaceC4174fU instanceof C0829Hy2) {
            c0829Hy2 = (C0829Hy2) interfaceC4174fU;
            int i = c0829Hy2.V;
            if ((i & Integer.MIN_VALUE) != 0) {
                c0829Hy2.V = i - Integer.MIN_VALUE;
            } else {
                c0829Hy2 = new C0829Hy2(this, interfaceC4174fU);
            }
        } else {
            c0829Hy2 = new C0829Hy2(this, interfaceC4174fU);
        }
        Object objQ = c0829Hy2.T;
        XU xu = XU.O;
        int i2 = c0829Hy2.V;
        if (i2 == 0) {
            Gg3.i(objQ);
            long jC = AbstractC9316yf3.c(j, 0L);
            C0933Iy2 c0933Iy2 = new C0933Iy2(c7787sy2, null);
            c0829Hy2.R = this;
            c0829Hy2.S = c7787sy2;
            c0829Hy2.V = 1;
            objQ = AbstractC6885pb3.q(jC, c0933Iy2, c0829Hy2);
            if (objQ == xu) {
                return xu;
            }
            c1556Oy2 = this;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c7787sy2 = c0829Hy2.S;
            c1556Oy2 = c0829Hy2.R;
            Gg3.i(objQ);
        }
        C7519ry2 c7519ry2 = (C7519ry2) objQ;
        if (c7519ry2 == null) {
            return null;
        }
        c1556Oy2.getClass();
        e(c7787sy2);
        Bundle bundle = c7519ry2.a;
        return bundle == null ? new C9663zy2(-1, "Termux ne nateeje ke bina jawab bheja") : n(bundle);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(C7787sy2 c7787sy2, long j, InterfaceC4174fU interfaceC4174fU) {
        C1037Jy2 c1037Jy2;
        C1556Oy2 c1556Oy2;
        if (interfaceC4174fU instanceof C1037Jy2) {
            c1037Jy2 = (C1037Jy2) interfaceC4174fU;
            int i = c1037Jy2.V;
            if ((i & Integer.MIN_VALUE) != 0) {
                c1037Jy2.V = i - Integer.MIN_VALUE;
            } else {
                c1037Jy2 = new C1037Jy2(this, interfaceC4174fU);
            }
        } else {
            c1037Jy2 = new C1037Jy2(this, interfaceC4174fU);
        }
        Object objQ = c1037Jy2.T;
        XU xu = XU.O;
        int i2 = c1037Jy2.V;
        if (i2 == 0) {
            Gg3.i(objQ);
            long jC = AbstractC9316yf3.c(j, 0L);
            C1141Ky2 c1141Ky2 = new C1141Ky2(c7787sy2, null);
            c1037Jy2.R = this;
            c1037Jy2.S = c7787sy2;
            c1037Jy2.V = 1;
            objQ = AbstractC6885pb3.q(jC, c1141Ky2, c1037Jy2);
            if (objQ == xu) {
                return xu;
            }
            c1556Oy2 = this;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c7787sy2 = c1037Jy2.S;
            c1556Oy2 = c1037Jy2.R;
            Gg3.i(objQ);
        }
        C7519ry2 c7519ry2 = (C7519ry2) objQ;
        if (c7519ry2 == null) {
            return null;
        }
        LinkedHashMap linkedHashMap = e;
        synchronized (linkedHashMap) {
        }
        Bundle bundle = c7519ry2.a;
        if (bundle == null) {
            return new C9663zy2(-1, "");
        }
        c1556Oy2.getClass();
        return n(bundle);
    }

    /* JADX WARN: Failed to calculate best type for var: r14v3 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r14v3 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r14v3 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r14v3 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(Unknown Source)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r14v5 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r14v5 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(Unknown Source)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /*  JADX ERROR: Types fix failed
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r14v3 ??, new type: char
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryPossibleTypes(FixTypesVisitor.java:186)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:245)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
        Caused by: java.lang.NullPointerException
        */
    public final java.lang.Object d(android.content.Context r24, defpackage.C7787sy2 r25, java.lang.String r26, defpackage.InterfaceC4174fU r27) {
        /*
            Method dump skipped, instruction units count: 401
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.C1556Oy2.d(android.content.Context, sy2, java.lang.String, fU):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    public final Object p(Context context, String str, int i, String str2, InterfaceC0139Bi0 interfaceC0139Bi0, InterfaceC0139Bi0 interfaceC0139Bi1, InterfaceC4174fU interfaceC4174fU) {
        C1348My2 c1348My2;
        C7787sy2 c7787sy2;
        String str3;
        C1556Oy2 c1556Oy2;
        int i2;
        if (interfaceC4174fU instanceof C1348My2) {
            c1348My2 = (C1348My2) interfaceC4174fU;
            int i3 = c1348My2.X;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c1348My2.X = i3 - Integer.MIN_VALUE;
            } else {
                c1348My2 = new C1348My2(this, interfaceC4174fU);
            }
        } else {
            c1348My2 = new C1348My2(this, interfaceC4174fU);
        }
        C1348My2 c1348My3 = c1348My2;
        Object objA = c1348My3.V;
        XU xu = XU.O;
        int i4 = c1348My3.X;
        if (i4 == 0) {
            Gg3.i(objA);
            L93 l93I = i(this, context, str, null, interfaceC0139Bi1, 12);
            if (l93I instanceof C0725Gy2) {
                return ((C0725Gy2) l93I).b;
            }
            if (!(l93I instanceof C0621Fy2)) {
                throw new C6288nN();
            }
            c7787sy2 = ((C0621Fy2) l93I).b;
            interfaceC0139Bi0.k(c7787sy2);
            c1348My3.R = this;
            str3 = str2;
            c1348My3.S = str3;
            c1348My3.T = c7787sy2;
            c1348My3.U = i;
            c1348My3.X = 1;
            objA = a(c7787sy2, ((long) i) * 1000, c1348My3);
            if (objA == xu) {
                return xu;
            }
            c1556Oy2 = this;
            i2 = i;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i2 = c1348My3.U;
            c7787sy2 = c1348My3.T;
            str3 = c1348My3.S;
            c1556Oy2 = c1348My3.R;
            Gg3.i(objA);
        }
        AbstractC0517Ey2 abstractC0517Ey2 = (AbstractC0517Ey2) objA;
        if (abstractC0517Ey2 != null) {
            return abstractC0517Ey2;
        }
        c1556Oy2.getClass();
        e(c7787sy2);
        File file = AbstractC3806e6.a;
        AbstractC3806e6.c("TERMUX timeout " + i2 + "s: " + AbstractC5868ln2.p0(60, str3));
        return new C0309Cy2(i2);
    }

    /* JADX WARN: Code duplicated, block: B:110:0x029a  */
    /* JADX WARN: Code duplicated, block: B:7:0x0021  */
    public final Object q(Context context, String str, int i, C4574gy2 c4574gy2, boolean z, String str2, InterfaceC4174fU interfaceC4174fU) {
        C1452Ny2 c1452Ny2;
        EnumC7256qz2 enumC7256qz2;
        Integer numJ;
        if (interfaceC4174fU instanceof C1452Ny2) {
            c1452Ny2 = (C1452Ny2) interfaceC4174fU;
            int i2 = c1452Ny2.T;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c1452Ny2.T = i2 - Integer.MIN_VALUE;
            } else {
                c1452Ny2 = new C1452Ny2(this, interfaceC4174fU);
            }
        } else {
            c1452Ny2 = new C1452Ny2(this, interfaceC4174fU);
        }
        Object objP = c1452Ny2.R;
        Object obj = XU.O;
        int i3 = c1452Ny2.T;
        if (i3 == 0) {
            Gg3.i(objP);
            StringBuilder sb = new StringBuilder();
            sb.append("t=" + str + "\n");
            sb.append("f=\"" + NK.h(new StringBuilder("${TMPDIR:-/data/data/com.termux/files/usr/tmp}/maya-run-"), str, ".pid") + "\"\n");
            sb.append("MAYA_RUN=self-$t sleep 30 > /dev/null 2>&1 &\nsp=$!\n");
            if (c4574gy2 != null) {
                sb.append("probe() { e=$(timeout 2 bash -c \"exec 3<>/dev/tcp/$1/$2\" 2>&1) && { echo open; return; }; case \"$e\" in *efused*) echo refused ;; *) echo unknown ;; esac; }\n");
            }
            sb.append("n=0; seen=no; port=none; sh=no; pids=\"\"; alive=no\nlook() {\n  sh=no; p=$(cat \"$f\" 2>/dev/null)\n  case \"$p\" in ''|*[!0-9]*) p=\"\" ;; esac\n  [ -n \"$p\" ] && kill -0 \"$p\" 2>/dev/null && sh=$p\n  pids=$(grep -lsz -x \"MAYA_RUN=$t\" /proc/[0-9]*/environ 2>/dev/null | cut -d/ -f3 | tr '\\n' ',')\n  if [ \"$sh\" != no ] || [ -n \"$pids\" ]; then seen=yes; alive=yes; else alive=no; fi\n}\nwhile :; do\n  look\n  [ \"$alive\" = no ] && [ \"$seen\" = yes ] && break\n");
            if (c4574gy2 != null) {
                String str3 = c4574gy2.b;
                if (str3.length() <= 0) {
                    str3 = "127.0.0.1";
                    break;
                }
                for (int i4 = 0; i4 < str3.length(); i4++) {
                    char cCharAt = str3.charAt(i4);
                    if (!Character.isDigit(cCharAt) && cCharAt != '.') {
                        str3 = "127.0.0.1";
                        break;
                    }
                }
                StringBuilder sbB = AbstractC2868ab2.b("  port=$(probe ", str3, " ");
                sbB.append(c4574gy2.a);
                sbB.append("); [ \"$port\" = open ] && { look; break; }\n");
                sb.append(sbB.toString());
            } else if (z) {
                sb.append("  [ \"$seen\" = yes ] && break\n");
            }
            sb.append("  n=$((n+1)); [ \"$n\" -ge " + AbstractC9316yf3.i(i, 1, 40) + " ] && break\n");
            sb.append("  sleep 0.5\ndone\nscan=broken; grep -qsz -x \"MAYA_RUN=self-$t\" \"/proc/$sp/environ\" 2>/dev/null && scan=ok\nkill \"$sp\" 2>/dev/null\nfile=no; [ -s \"$f\" ] && file=yes\necho \"MAYA_WATCH shell=$sh file=$file seen=$seen pids=${pids:-none} port=$port scan=$scan\"\n");
            if (str2 != null) {
                sb.append("echo MAYA_LOG\n");
                sb.append("tail -c 4000 \"" + str2 + "\" 2>/dev/null\n");
            }
            String string = sb.toString();
            int i5 = i / 2;
            int i6 = c4574gy2 != null ? 4 : 0;
            c1452Ny2.T = 1;
            objP = p(context, "/data/data/com.termux/files/home", i5 + i6 + 8, string, C2248Vp2.o0, new C7419rb2(string, 14), c1452Ny2);
            if (objP == obj) {
                return obj;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(objP);
        }
        C7523rz2 c7523rz2 = null;
        C9395yy2 c9395yy2 = objP instanceof C9395yy2 ? (C9395yy2) objP : null;
        if (c9395yy2 == null) {
            return null;
        }
        List listD0 = AbstractC5868ln2.d0(AbstractC8011tn2.r(c9395yy2.a, "\r", "", false), new char[]{'\n'}, 0, 6);
        Iterator it = listD0.iterator();
        int i7 = 0;
        while (true) {
            if (!it.hasNext()) {
                i7 = -1;
                break;
            }
            if (AbstractC8011tn2.u((String) it.next(), "MAYA_WATCH ", false)) {
                break;
            }
            i7++;
        }
        if (i7 >= 0) {
            HashMap map = new HashMap();
            for (String str4 : AbstractC5868ln2.d0(AbstractC5868ln2.s0(AbstractC5868ln2.X("MAYA_WATCH", (String) listD0.get(i7))).toString(), new char[]{' '}, 0, 6)) {
                int iK = AbstractC5868ln2.K(str4, '=', 0, false, 6);
                if (iK > 0) {
                    map.put(str4.substring(0, iK), str4.substring(iK + 1));
                }
            }
            int iIndexOf = listD0.indexOf("MAYA_LOG");
            String str5 = (String) map.get("shell");
            Integer num = (str5 == null || (numJ = AbstractC7743sn2.j(10, str5)) == null || numJ.intValue() <= 1) ? null : numJ;
            boolean zB = AbstractC2894ag3.b(map.get("file"), "yes");
            boolean zB2 = AbstractC2894ag3.b(map.get("seen"), "yes");
            String str6 = (String) map.get("pids");
            if (str6 == null) {
                str6 = "";
            }
            List listD1 = AbstractC5868ln2.d0(str6, new char[]{','}, 0, 6);
            ArrayList arrayList = new ArrayList();
            Iterator it2 = listD1.iterator();
            while (it2.hasNext()) {
                Integer numJ2 = AbstractC7743sn2.j(10, (String) it2.next());
                if (numJ2 != null) {
                    arrayList.add(numJ2);
                }
            }
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : arrayList) {
                if (((Number) obj2).intValue() > 1) {
                    arrayList2.add(obj2);
                }
            }
            String str7 = (String) map.get("port");
            if (str7 == null) {
                enumC7256qz2 = EnumC7256qz2.O;
            } else {
                int iHashCode = str7.hashCode();
                if (iHashCode != -284840886) {
                    if (iHashCode != 3417674) {
                        if (iHashCode == 1085547216 && str7.equals("refused")) {
                            enumC7256qz2 = EnumC7256qz2.Q;
                        } else {
                            enumC7256qz2 = EnumC7256qz2.O;
                        }
                    } else if (str7.equals("open")) {
                        enumC7256qz2 = EnumC7256qz2.P;
                    } else {
                        enumC7256qz2 = EnumC7256qz2.O;
                    }
                } else if (str7.equals("unknown")) {
                    enumC7256qz2 = EnumC7256qz2.R;
                } else {
                    enumC7256qz2 = EnumC7256qz2.O;
                }
            }
            c7523rz2 = new C7523rz2(num, zB, zB2, arrayList2, enumC7256qz2, AbstractC2894ag3.b(map.get("scan"), "ok"), iIndexOf > i7 ? AbstractC5868ln2.t0(AbstractC6552oM.Q(AbstractC6552oM.D(listD0, iIndexOf + 1), "\n", null, null, null, 62), '\n') : "");
        }
        if (c7523rz2 == null) {
            File file = AbstractC3806e6.a;
            AbstractC3806e6.c("TERMUX watch unreadable exit=" + c9395yy2.c + " " + AbstractC5868ln2.p0(80, c9395yy2.b));
        } else if (!c7523rz2.f) {
            AbstractC3806e6.c("TERMUX watch scan=broken (marked processes cannot be seen on this phone)");
        }
        return c7523rz2;
    }
}
