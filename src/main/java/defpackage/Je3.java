package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.BatteryManager;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;

/* JADX INFO: loaded from: classes.dex */
public abstract class Je3 {
    /* JADX WARN: Code duplicated, block: B:22:0x0051  */
    public static C7071qH2 a(C7071qH2 c7071qH2, C7338rH2 c7338rH2) {
        long j;
        long j2 = c7338rH2.b;
        long jMax = j2 - c7071qH2.c;
        long j3 = c7338rH2.a;
        long j4 = c7071qH2.b;
        long jC = AbstractC9316yf3.c(j3 - j4, 0L);
        int i = c7071qH2.d;
        int i2 = c7338rH2.c;
        boolean z = (i2 == -1 || i == -1) ? false : true;
        if (z && i2 == i) {
            j = 0;
            if (jMax < 0) {
            }
            long j5 = Long.MAX_VALUE - jMax;
            long j6 = c7071qH2.a;
            return new C7071qH2(c7338rH2.c, AbstractC9316yf3.c(j6 <= j5 ? j6 + jMax : Long.MAX_VALUE, j6), Math.max(j4, j3), c7338rH2.b);
        }
        j = 0;
        jMax = (z || jMax < j) ? Math.max(jC, AbstractC9316yf3.c(j2, j)) : Math.max(jC, jMax);
        long j7 = Long.MAX_VALUE - jMax;
        long j8 = c7071qH2.a;
        return new C7071qH2(c7338rH2.c, AbstractC9316yf3.c(j8 <= j7 ? j8 + jMax : Long.MAX_VALUE, j8), Math.max(j4, j3), c7338rH2.b);
    }

    public static int b(Context context) {
        Object nu1;
        try {
            nu1 = Integer.valueOf(((BatteryManager) context.getSystemService("batterymanager")).getIntProperty(4));
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        if (nu1 instanceof NU1) {
            nu1 = -1;
        }
        return ((Number) nu1).intValue();
    }

    public static void c(String str, boolean z) {
        if (!z) {
            throw new IllegalArgumentException(str);
        }
    }

    public static void d(Handler handler) {
        Looper looperMyLooper = Looper.myLooper();
        if (looperMyLooper != handler.getLooper()) {
            throw new IllegalStateException(AbstractC6079mb1.f("Must be called on ", handler.getLooper().getThread().getName(), " thread, but got ", looperMyLooper != null ? looperMyLooper.getThread().getName() : "null current looper", "."));
        }
    }

    public static void e(String str) {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("Given String is empty or null");
        }
    }

    public static void f(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException(str2);
        }
    }

    public static void g() {
        Looper looperMyLooper = Looper.myLooper();
        if (looperMyLooper != null) {
            String name = looperMyLooper.getThread().getName();
            if (name == "GoogleApiHandler" || (name != null && name.equals("GoogleApiHandler"))) {
                throw new IllegalStateException("Must not be called on GoogleApiHandler thread.");
            }
        }
    }

    public static void h(Object obj) {
        if (obj == null) {
            throw new NullPointerException("null reference");
        }
    }

    public static void i(Object obj, String str) {
        if (obj == null) {
            throw new NullPointerException(str);
        }
    }

    public static void j(String str, boolean z) {
        if (!z) {
            throw new IllegalStateException(String.valueOf(str));
        }
    }

    public static final boolean k(String str) {
        return (str.equals("GET") || str.equals("HEAD")) ? false : true;
    }

    public static C0374Dp l(Context context) {
        Object nu1;
        String str;
        try {
            Intent intentRegisterReceiver = context.getApplicationContext().registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
            int intExtra = intentRegisterReceiver != null ? intentRegisterReceiver.getIntExtra("level", -1) : -1;
            int intExtra2 = intentRegisterReceiver != null ? intentRegisterReceiver.getIntExtra("scale", -1) : -1;
            int iB = (intExtra < 0 || intExtra2 <= 0) ? b(context) : (intExtra * 100) / intExtra2;
            int intExtra3 = intentRegisterReceiver != null ? intentRegisterReceiver.getIntExtra("plugged", -1) : -1;
            int intExtra4 = intentRegisterReceiver != null ? intentRegisterReceiver.getIntExtra("status", -1) : -1;
            int i = 2;
            if (intExtra3 <= 0 || intExtra4 != 5) {
                if (intExtra3 > 0 && intExtra4 == 2) {
                    i = 1;
                } else if (intExtra3 > 0) {
                    i = 3;
                } else if (intExtra4 == 2) {
                    i = 1;
                } else {
                    i = intExtra3 == 0 ? 4 : 5;
                }
            }
            if (intExtra3 <= 0) {
                str = "";
            } else if ((intExtra3 & 1) != 0) {
                str = "charger";
            } else if ((intExtra3 & 2) != 0) {
                str = "USB";
            } else {
                str = (intExtra3 & 4) != 0 ? "wireless" : "dock";
            }
            nu1 = new C0374Dp(iB, str, i);
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        Object c0374Dp = new C0374Dp(b(context), "", 5);
        if (nu1 instanceof NU1) {
            nu1 = c0374Dp;
        }
        return (C0374Dp) nu1;
    }
}
