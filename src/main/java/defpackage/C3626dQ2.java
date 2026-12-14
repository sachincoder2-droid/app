package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.PowerManager;
import android.os.SystemClock;
import android.util.Log;
import com.getmaya.android.core.MayaForegroundService;
import java.io.File;
import java.time.LocalDate;
import java.util.Set;

/* JADX INFO: renamed from: dQ2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3626dQ2 {
    public static final C3626dQ2 a = new C3626dQ2();
    public static final C2544Yl2 b;
    public static final ZN1 c;

    static {
        C2544Yl2 c2544Yl2A = U63.a(null);
        b = c2544Yl2A;
        c = new ZN1(c2544Yl2A);
    }

    public static boolean a(Context context, EnumC4161fQ2 enumC4161fQ2) {
        Object nu1;
        Object nu2;
        switch (enumC4161fQ2) {
            case MIC_PERMISSION:
                return AbstractC6761p73.a(context);
            case MIC_SILENCED:
            case MIC_BUSY:
            case LEASE:
                try {
                    GD0 gd0 = MayaForegroundService.T5;
                    GD0.v(2, context, "by the wake health card", false);
                    nu1 = UG2.a;
                    break;
                } catch (Throwable th) {
                    nu1 = new NU1(th);
                }
                return !(nu1 instanceof NU1);
            case BATTERY:
                return AbstractC6761p73.b(context);
            case AUTOSTART:
            case SWIPE_KILL:
                try {
                    C3775e c3775e = C3775e.a;
                    nu2 = Boolean.valueOf(C3775e.i(context));
                    break;
                } catch (Throwable th2) {
                    nu2 = new NU1(th2);
                }
                Object obj = Boolean.FALSE;
                if (nu2 instanceof NU1) {
                    nu2 = obj;
                }
                return ((Boolean) nu2).booleanValue();
            default:
                throw new C6288nN();
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0044  */
    public static C4965iQ2 b(Context context) {
        boolean z;
        Object nu1;
        Object nu2;
        Object systemService = context.getSystemService("power");
        PowerManager powerManager = systemService instanceof PowerManager ? (PowerManager) systemService : null;
        boolean zC = Ke3.c(context).c();
        C2215Vh1 c2215Vh1 = C2215Vh1.a;
        boolean z2 = false;
        if (C2215Vh1.c()) {
            z = true;
        } else {
            long j = C2215Vh1.e;
            if (((!(C2215Vh1.b == 1) || C2215Vh1.d || j == 0) ? 0L : SystemClock.elapsedRealtime() - j) > 0) {
                z = true;
            } else {
                z = false;
            }
        }
        boolean z3 = AbstractC4986iW.d(context, "android.permission.RECORD_AUDIO") == 0;
        if (powerManager != null) {
            try {
                if (powerManager.isIgnoringBatteryOptimizations(context.getPackageName())) {
                    z2 = true;
                }
            } catch (Throwable th) {
                nu1 = new NU1(th);
            }
        }
        nu1 = Boolean.valueOf(z2);
        Object obj = Boolean.TRUE;
        if (nu1 instanceof NU1) {
            nu1 = obj;
        }
        boolean zBooleanValue = ((Boolean) nu1).booleanValue();
        try {
            C3775e c3775e = C3775e.a;
            nu2 = Boolean.valueOf(C3775e.d(context));
        } catch (Throwable th2) {
            nu2 = new NU1(th2);
        }
        Object obj2 = Boolean.FALSE;
        if (nu2 instanceof NU1) {
            nu2 = obj2;
        }
        return new C4965iQ2(zC, z, z3, zBooleanValue, ((Boolean) nu2).booleanValue(), ((Boolean) C1281Mi.e.O.getValue()).booleanValue());
    }

    public static C5499kQ2 c(Context context) {
        String str = "";
        try {
            SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences("maya_wake_health", 0);
            long j = sharedPreferences.getLong("since", 0L);
            long j2 = sharedPreferences.getLong("day", Long.MIN_VALUE);
            int i = sharedPreferences.getInt("day_wakes", 0);
            int i2 = sharedPreferences.getInt("day_button", 0);
            int i3 = sharedPreferences.getInt("day_mic_denied", 0);
            int i4 = sharedPreferences.getInt("day_mic_busy", 0);
            int i5 = sharedPreferences.getInt("day_silenced", 0);
            int i6 = sharedPreferences.getInt("day_killed", 0);
            int i7 = sharedPreferences.getInt("day_lease", 0);
            long j3 = sharedPreferences.getLong("last_wake_at", 0L);
            long j4 = sharedPreferences.getLong("last_button_at", 0L);
            long j5 = sharedPreferences.getLong("mic_denied_at", 0L);
            long j6 = sharedPreferences.getLong("mic_busy_at", 0L);
            long j7 = sharedPreferences.getLong("silenced_at", 0L);
            long j8 = sharedPreferences.getLong("killed_at", 0L);
            long j9 = sharedPreferences.getLong("lease_at", 0L);
            long j10 = sharedPreferences.getLong("armed_at", 0L);
            long j11 = sharedPreferences.getLong("armed_boot", 0L);
            int i8 = sharedPreferences.getInt("armed_version", 0);
            long j12 = sharedPreferences.getLong("off_at", 0L);
            long j13 = sharedPreferences.getLong("hint_day", Long.MIN_VALUE);
            int i9 = sharedPreferences.getInt("dismissals", 0);
            long j14 = sharedPreferences.getLong("dismissed_day", Long.MIN_VALUE);
            long j15 = sharedPreferences.getLong("tapped_day", Long.MIN_VALUE);
            long j16 = sharedPreferences.getLong("check_day", Long.MIN_VALUE);
            String string = sharedPreferences.getString("check_why", "");
            if (string != null) {
                str = string;
            }
            return new C5499kQ2(j, j2, i, i2, i3, i4, i5, i6, i7, j3, j4, j5, j6, j7, j8, j9, j10, j11, i8, j12, j13, i9, j14, j15, j16, str, sharedPreferences.getLong("swiped_at", 0L), sharedPreferences.getLong("swipe_killed_at", 0L));
        } catch (Exception unused) {
            return new C5499kQ2(0L, Long.MIN_VALUE, 0, 0, 0, 0, 0, 0, 0, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0, 0L, Long.MIN_VALUE, 0, Long.MIN_VALUE, Long.MIN_VALUE, Long.MIN_VALUE, "", 0L, 0L);
        }
    }

    public static void f(Context context, C5499kQ2 c5499kQ2, boolean z) {
        try {
            SharedPreferences.Editor editorPutLong = context.getApplicationContext().getSharedPreferences("maya_wake_health", 0).edit().putLong("since", c5499kQ2.a).putLong("day", c5499kQ2.b).putInt("day_wakes", c5499kQ2.c).putInt("day_button", c5499kQ2.d).putInt("day_mic_denied", c5499kQ2.e).putInt("day_mic_busy", c5499kQ2.f).putInt("day_silenced", c5499kQ2.g).putInt("day_killed", c5499kQ2.h).putInt("day_lease", c5499kQ2.i).putLong("last_wake_at", c5499kQ2.j).putLong("last_button_at", c5499kQ2.k).putLong("mic_denied_at", c5499kQ2.l).putLong("mic_busy_at", c5499kQ2.m).putLong("silenced_at", c5499kQ2.n).putLong("killed_at", c5499kQ2.o).putLong("lease_at", c5499kQ2.p).putLong("armed_at", c5499kQ2.q).putLong("armed_boot", c5499kQ2.r).putInt("armed_version", c5499kQ2.s).putLong("off_at", c5499kQ2.t).putLong("hint_day", c5499kQ2.u).putInt("dismissals", c5499kQ2.v).putLong("dismissed_day", c5499kQ2.w).putLong("tapped_day", c5499kQ2.x).putLong("check_day", c5499kQ2.y).putString("check_why", c5499kQ2.z).putLong("swiped_at", c5499kQ2.A).putLong("swipe_killed_at", c5499kQ2.B);
            if (z) {
                editorPutLong.commit();
            } else {
                editorPutLong.apply();
            }
        } catch (Throwable unused) {
        }
    }

    public static long g() {
        Object nu1;
        try {
            nu1 = Long.valueOf(LocalDate.now().toEpochDay());
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        if (nu1 instanceof NU1) {
            nu1 = 0L;
        }
        return ((Number) nu1).longValue();
    }

    public static int i() {
        Object nu1;
        try {
            nu1 = 262;
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        if (nu1 instanceof NU1) {
            nu1 = 0;
        }
        return ((Number) nu1).intValue();
    }

    public final void d(Context context, EnumC4161fQ2 enumC4161fQ2, boolean z, String str) {
        h(context, false, QL2.Z);
        if (str.equals("card")) {
            b.i(null);
        }
        File file = AbstractC3806e6.a;
        String str2 = z ? "yes" : "no";
        StringBuilder sb = new StringBuilder("WAKE health hint tapped cause=");
        AbstractC0707Gu0.p(sb, enumC4161fQ2.O, " via=", str, " opened=");
        AbstractC0094Ax.y(sb, str2);
    }

    public final void e(Context context) {
        Object nu1;
        Context applicationContext = context.getApplicationContext();
        try {
            C4965iQ2 c4965iQ2B = b(applicationContext);
            long jCurrentTimeMillis = System.currentTimeMillis();
            long jG = g();
            try {
                nu1 = Boolean.valueOf(Log.isLoggable("MayaWakeHealthFast", 2));
            } catch (Throwable th) {
                nu1 = new NU1(th);
            }
            Object obj = Boolean.FALSE;
            if (nu1 instanceof NU1) {
                nu1 = obj;
            }
            boolean zBooleanValue = ((Boolean) nu1).booleanValue();
            long j = zBooleanValue ? 600000L : 86400000L;
            C5766lQ1 c5766lQ1 = new C5766lQ1();
            C5766lQ1 c5766lQ2 = new C5766lQ1();
            h(applicationContext, false, new C3358cQ2(jCurrentTimeMillis, jG, c4965iQ2B, j, c5766lQ1, zBooleanValue, c5766lQ2));
            String str = (String) c5766lQ2.O;
            if (str != null) {
                AbstractC3806e6.c(str);
            }
            C4429gQ2 c4429gQ2 = (C4429gQ2) c5766lQ1.O;
            EnumC4161fQ2 enumC4161fQ2 = null;
            if (c4429gQ2 != null) {
                if (!c4429gQ2.b) {
                    c4429gQ2 = null;
                }
                if (c4429gQ2 != null) {
                    enumC4161fQ2 = c4429gQ2.a;
                }
            }
            b.i(enumC4161fQ2);
        } catch (Exception e) {
            File file = AbstractC3806e6.a;
            AbstractC3806e6.c("WAKE health facts failed: ".concat(e.getClass().getSimpleName()));
        }
    }

    public final C5499kQ2 h(Context context, boolean z, InterfaceC0555Fi0 interfaceC0555Fi0) {
        C5499kQ2 c5499kQ2;
        String str;
        synchronized (this) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            Set set = C5767lQ2.a;
            C5231jQ2 c5231jQ2G = C5767lQ2.g(c(context), g(), jCurrentTimeMillis);
            c5499kQ2 = (C5499kQ2) interfaceC0555Fi0.j(c5231jQ2G.a, Long.valueOf(jCurrentTimeMillis));
            f(context, c5499kQ2, z);
            str = c5231jQ2G.b;
        }
        if (str != null) {
            AbstractC3806e6.c(str);
        }
        return c5499kQ2;
    }
}
