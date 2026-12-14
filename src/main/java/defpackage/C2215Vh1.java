package defpackage;

import android.app.ActivityManager;
import android.app.ApplicationExitInfo;
import android.content.Context;
import android.os.BatteryManager;
import android.os.Build;
import android.os.PowerManager;
import android.os.SystemClock;
import android.util.Log;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import org.tensorflow.lite.Interpreter;

/* JADX INFO: renamed from: Vh1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2215Vh1 {
    public static volatile int b;
    public static volatile boolean c;
    public static volatile boolean d;
    public static volatile long e;
    public static int f;
    public static volatile Context h;
    public static final C2215Vh1 a = new C2215Vh1();
    public static final LinkedHashSet g = new LinkedHashSet();

    public static C5248jV a() {
        if (Log.isLoggable("MayaCoresParked", 2)) {
            return new C5248jV("0-7", "0-3");
        }
        C3663da c3663da = new C3663da(1, C5516kV.a, C5516kV.class, "readSysfs", "readSysfs(Ljava/lang/String;)Ljava/lang/String;", 0, 3);
        String str = (String) c3663da.k("/sys/devices/system/cpu/online");
        String string = str != null ? AbstractC5868ln2.s0(str).toString() : null;
        if (string == null) {
            string = "";
        }
        String str2 = (String) c3663da.k("/sys/devices/system/cpu/present");
        if (str2 == null) {
            str2 = (String) c3663da.k("/sys/devices/system/cpu/possible");
        }
        String string2 = str2 != null ? AbstractC5868ln2.s0(str2).toString() : null;
        String str3 = string2 != null ? string2 : "";
        if (C5516kV.a(string).isEmpty() || C5516kV.a(str3).isEmpty()) {
            return null;
        }
        return new C5248jV(str3, string);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x008a A[PHI: r1
  0x008a: PHI (r1v12 int) = (r1v8 int), (r1v9 int), (r1v8 int) binds: [B:25:0x0088, B:77:0x008a, B:28:0x0090] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:71:0x0136  */
    public static List b(long j, Context context) {
        ArrayList arrayListB;
        int i;
        boolean z;
        String string;
        Object next;
        int i2 = Build.VERSION.SDK_INT;
        Q50 q50 = Q50.O;
        if (i2 < 30) {
            return q50;
        }
        Object systemService = context.getSystemService("activity");
        ActivityManager activityManager = systemService instanceof ActivityManager ? (ActivityManager) systemService : null;
        if (activityManager == null) {
            return q50;
        }
        String packageName = context.getPackageName();
        List historicalProcessExitReasons = activityManager.getHistoricalProcessExitReasons(packageName, 0, 32);
        ArrayList arrayList = new ArrayList();
        for (Object obj : historicalProcessExitReasons) {
            ApplicationExitInfo applicationExitInfoD = AbstractC4311g.d(obj);
            if (AbstractC2894ag3.b(applicationExitInfoD.getProcessName(), packageName) && applicationExitInfoD.getReason() == 5 && applicationExitInfoD.getTimestamp() > j) {
                arrayList.add(obj);
            }
        }
        List listL0 = AbstractC6552oM.l0(AbstractC6552oM.k0(arrayList, new C6793pF0(26)), 6);
        ArrayList arrayList2 = new ArrayList(AbstractC7088qM.r(listL0, 10));
        Iterator it = listL0.iterator();
        int i3 = 0;
        while (it.hasNext()) {
            ApplicationExitInfo applicationExitInfoD2 = AbstractC4311g.d(it.next());
            if (i3 >= 3) {
                arrayListB = null;
            } else {
                try {
                    InputStream traceInputStream = applicationExitInfoD2.getTraceInputStream();
                    if (traceInputStream != null) {
                        i3++;
                        try {
                            List list = A80.a;
                            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(65536);
                            byte[] bArr = new byte[16384];
                            while (byteArrayOutputStream.size() < 524288 && (i = traceInputStream.read(bArr, 0, Math.min(16384, 524288 - byteArrayOutputStream.size()))) > 0) {
                                byteArrayOutputStream.write(bArr, 0, i);
                            }
                            arrayListB = A80.b(byteArrayOutputStream.toByteArray());
                            AbstractC8254uh3.a(traceInputStream, null);
                        } catch (Throwable th) {
                            try {
                                throw th;
                            } catch (Throwable th2) {
                                AbstractC8254uh3.a(traceInputStream, th);
                                throw th2;
                            }
                        }
                    } else {
                        arrayListB = null;
                    }
                } catch (Throwable unused) {
                    arrayListB = null;
                }
            }
            long timestamp = applicationExitInfoD2.getTimestamp();
            if (arrayListB != null) {
                Iterator it2 = arrayListB.iterator();
                int i4 = 0;
                while (true) {
                    if (it2.hasNext()) {
                        String str = (String) it2.next();
                        if (AbstractC8011tn2.u(str, "#", false)) {
                            if (AbstractC5868ln2.x(str, "libtensorflowlite", false)) {
                                z = true;
                                break;
                            }
                            i4++;
                            if (i4 >= 4) {
                            }
                        }
                    }
                    z = false;
                    break;
                }
            }
            z = false;
            break;
            if (arrayListB != null) {
                Iterator it3 = arrayListB.iterator();
                do {
                    if (!it3.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it3.next();
                } while (!AbstractC8011tn2.u((String) next, "== crashed thread: ", false));
                String str2 = (String) next;
                if (str2 == null) {
                    string = "";
                } else {
                    string = AbstractC5868ln2.s0(AbstractC5868ln2.m0(AbstractC5868ln2.X("== crashed thread: ", str2), " (tid")).toString();
                }
            } else {
                string = "";
            }
            arrayList2.add(new C1903Sh1(timestamp, string, z, arrayListB != null));
        }
        return arrayList2;
    }

    public static boolean c() {
        return b >= 2 || AbstractC3434ch3.a;
    }

    public static String e() {
        String str;
        try {
            Context context = h;
            Integer num = null;
            Object systemService = context != null ? context.getSystemService("power") : null;
            PowerManager powerManager = systemService instanceof PowerManager ? (PowerManager) systemService : null;
            Object systemService2 = context != null ? context.getSystemService("batterymanager") : null;
            BatteryManager batteryManager = systemService2 instanceof BatteryManager ? (BatteryManager) systemService2 : null;
            if (powerManager == null) {
                return "power not read";
            }
            Object obj = "?";
            String strValueOf = Build.VERSION.SDK_INT >= 29 ? String.valueOf(powerManager.getCurrentThermalStatus()) : "?";
            if (batteryManager != null) {
                int intProperty = batteryManager.getIntProperty(4);
                Integer numValueOf = Integer.valueOf(intProperty);
                if (intProperty >= 0 && intProperty < 101) {
                    num = numValueOf;
                }
            }
            String str2 = powerManager.isPowerSaveMode() ? "on" : "off";
            String str3 = powerManager.isInteractive() ? "on" : "off";
            if (batteryManager != null) {
                str = batteryManager.isCharging() ? "yes" : "no";
            } else {
                str = "?";
            }
            if (num != null) {
                obj = num;
            }
            return "saver=" + str2 + " thermal=" + strValueOf + " screen=" + str3 + " charging=" + str + " battery=" + obj;
        } catch (Throwable unused) {
            return "power not read";
        }
    }

    public static void g() {
        int i;
        String str;
        if (Log.isLoggable("MayaModelsOff", 2)) {
            i = 2;
        } else if (!Log.isLoggable("MayaModelsCareful", 2)) {
            return;
        } else {
            i = 1;
        }
        if (i <= b) {
            return;
        }
        b = i;
        if (i >= 2) {
            c = true;
        }
        File file = AbstractC3806e6.a;
        if (i != 0) {
            str = i != 1 ? "off" : "careful";
        } else {
            str = "normal";
        }
        AbstractC3806e6.c("MODELS guard — stage " + i + " (" + str + ") forced by a test flag, not saved");
    }

    public final Interpreter.Options d(int i) {
        String strA;
        if (c()) {
            throw new C8411vI("on-device models are off on this phone");
        }
        if (f()) {
            Interpreter.Options options = new Interpreter.Options();
            options.setNumThreads(i);
            return options;
        }
        C5248jV c5248jVA = a();
        if (c5248jVA == null || (strA = c5248jVA.a()) == null) {
            strA = "?";
        }
        throw new C2423Xh1(AbstractC6079mb1.e("on-device models wait for the cores (", strA, ")"));
    }

    public final boolean f() {
        String strA;
        int i;
        if (c()) {
            return false;
        }
        if ((b == 1) && !d) {
            C5248jV c5248jVA = a();
            if (c5248jVA != null) {
                Set setA = C5516kV.a(c5248jVA.a);
                if (!(!setA.isEmpty()) || !C5516kV.a(c5248jVA.b).containsAll(setA)) {
                    synchronized (this) {
                        try {
                            long jElapsedRealtime = SystemClock.elapsedRealtime();
                            LinkedHashSet linkedHashSet = g;
                            if (linkedHashSet.size() < 6) {
                                linkedHashSet.add(c5248jVA.b);
                            }
                            if (e == 0) {
                                e = jElapsedRealtime;
                                File file = AbstractC3806e6.a;
                                AbstractC3806e6.c("MODELS guard — first model postponed: cores online " + c5248jVA.a() + "; " + e());
                            } else {
                                long j = jElapsedRealtime - e;
                                int i2 = f;
                                long[] jArr = AbstractC3538d53.a;
                                long j2 = jArr[5];
                                if (j >= j2) {
                                    i = 5 + ((int) (j / j2));
                                } else {
                                    i = 0;
                                    for (int i3 = 0; i3 < 6; i3++) {
                                        if (j >= jArr[i3]) {
                                            i++;
                                        }
                                    }
                                }
                                int iMax = Math.max(i, i2);
                                if (iMax != f) {
                                    f = iMax;
                                    File file2 = AbstractC3806e6.a;
                                    AbstractC3806e6.c("MODELS guard — still postponed after " + (j / ((long) 1000)) + "s: cores online " + c5248jVA.a() + ", seen " + AbstractC6552oM.Q(g, "|", null, null, null, 62) + "; " + e());
                                }
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    return false;
                }
            }
            d = true;
            long jElapsedRealtime2 = e == 0 ? 0L : (SystemClock.elapsedRealtime() - e) / ((long) 1000);
            File file3 = AbstractC3806e6.a;
            String strF = jElapsedRealtime2 > 0 ? AbstractC2951au1.f(jElapsedRealtime2, " after ", "s") : "";
            if (c5248jVA == null || (strA = c5248jVA.a()) == null) {
                strA = "not reported";
            }
            AbstractC7896tN0.l("MODELS guard — first model goes ahead", strF, ": cores online ", strA);
        }
        return true;
    }
}
