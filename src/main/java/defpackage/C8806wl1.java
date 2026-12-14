package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.provider.Settings;
import java.io.File;

/* JADX INFO: renamed from: wl1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8806wl1 {
    public static final C8806wl1 a = new C8806wl1();
    public static final C6931pl1 b = new C6931pl1();
    public static final C2544Yl2 c;
    public static final C2544Yl2 d;
    public static final C2544Yl2 e;
    public static final C2544Yl2 f;
    public static volatile boolean g;
    public static volatile InterfaceC0035Ai0 h;
    public static volatile boolean i;

    static {
        C2544Yl2 c2544Yl2A = U63.a(Boolean.FALSE);
        c = c2544Yl2A;
        d = c2544Yl2A;
        C2544Yl2 c2544Yl2A2 = U63.a(EnumC6663ol1.O);
        e = c2544Yl2A2;
        f = c2544Yl2A2;
    }

    public static int a(Context context) {
        Object nu1;
        try {
            nu1 = Integer.valueOf(Settings.Global.getInt(context.getContentResolver(), "boot_count", -1));
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        if (nu1 instanceof NU1) {
            nu1 = -1;
        }
        return ((Number) nu1).intValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v6 */
    public static void b(String str, boolean z) {
        boolean z2;
        String str2;
        if (b.b) {
            if (!AbstractC8011tn2.o(str) || z) {
                int iB = AbstractC0048Al1.b(str);
                if (1 > iB || iB >= 7) {
                    z2 = false;
                } else {
                    int i2 = 0;
                    while (true) {
                        if (i2 < str.length()) {
                            char cCharAt = str.charAt(i2);
                            if (cCharAt == '?' || cCharAt == 1567 || cCharAt == 65311) {
                                z2 = true;
                            } else {
                                i2++;
                            }
                        } else {
                            z2 = false;
                        }
                    }
                }
                ?? r1 = (z2 || z) ? 1 : 0;
                C6931pl1 c6931pl1 = b;
                synchronized (c6931pl1) {
                    try {
                        if (c6931pl1.i) {
                            if (c6931pl1.j) {
                                c6931pl1.i = false;
                            } else {
                                c6931pl1.j = true;
                            }
                        }
                        c6931pl1.k = r1;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (c6931pl1.c <= jCurrentTimeMillis) {
                    File file = AbstractC3806e6.a;
                    if (z) {
                        str2 = "send";
                    } else {
                        str2 = z2 ? "short" : "-";
                    }
                    AbstractC3806e6.c("NAME her asked=" + ((int) r1) + " why=" + str2);
                }
                d(jCurrentTimeMillis);
            }
        }
    }

    public static void d(long j) {
        EnumC6663ol1 enumC6663ol1F = b.f(j);
        C2544Yl2 c2544Yl2 = e;
        c2544Yl2.getClass();
        c2544Yl2.j(null, enumC6663ol1F);
    }

    public final void c(Context context) {
        Object nu1;
        Object nu2;
        Object nu3;
        if (g) {
            return;
        }
        synchronized (this) {
            try {
                if (g) {
                    return;
                }
                SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences("maya_name_only", 0);
                try {
                    nu1 = Boolean.valueOf(sharedPreferences.getBoolean("on", false));
                } catch (Throwable th) {
                    nu1 = new NU1(th);
                }
                Object obj = Boolean.FALSE;
                if (nu1 instanceof NU1) {
                    nu1 = obj;
                }
                Boolean bool = (Boolean) nu1;
                boolean zBooleanValue = bool.booleanValue();
                b.g(zBooleanValue);
                C2544Yl2 c2544Yl2 = c;
                c2544Yl2.getClass();
                c2544Yl2.j(null, bool);
                try {
                    nu2 = Long.valueOf(sharedPreferences.getLong("open_until", 0L));
                } catch (Throwable th2) {
                    nu2 = new NU1(th2);
                }
                if (nu2 instanceof NU1) {
                    nu2 = 0L;
                }
                long jLongValue = ((Number) nu2).longValue();
                try {
                    nu3 = Integer.valueOf(sharedPreferences.getInt("open_boot", -1));
                } catch (Throwable th3) {
                    nu3 = new NU1(th3);
                }
                if (nu3 instanceof NU1) {
                    nu3 = -1;
                }
                int iIntValue = ((Number) nu3).intValue();
                if (zBooleanValue && jLongValue > 0 && iIntValue == a(context)) {
                    C6931pl1 c6931pl1 = b;
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    synchronized (c6931pl1) {
                        if (jLongValue <= jCurrentTimeMillis) {
                            jLongValue = 0;
                        }
                        c6931pl1.c = jLongValue;
                        c6931pl1.d = c6931pl1.c > 0;
                    }
                }
                g = true;
                d(System.currentTimeMillis());
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }
}
