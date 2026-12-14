package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import java.io.File;

/* JADX INFO: renamed from: ux2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC8319ux2 {
    public static final C2544Yl2 a;
    public static final C2544Yl2 b;
    public static final C2544Yl2 c;
    public static final C2544Yl2 d;
    public static volatile boolean e;

    static {
        Boolean bool = Boolean.TRUE;
        C2544Yl2 c2544Yl2A = U63.a(bool);
        a = c2544Yl2A;
        C2544Yl2 c2544Yl2A2 = U63.a(bool);
        b = c2544Yl2A2;
        c = c2544Yl2A;
        d = c2544Yl2A2;
    }

    public static boolean a() {
        return ((Boolean) a.getValue()).booleanValue() && ((Boolean) b.getValue()).booleanValue();
    }

    public static void b(Context context) {
        Object nu1;
        Object nu2;
        if (e) {
            return;
        }
        SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences("maya_terminal", 0);
        C2544Yl2 c2544Yl2 = a;
        try {
            nu1 = Boolean.valueOf(sharedPreferences.getBoolean("user_on", true));
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        Boolean bool = Boolean.TRUE;
        if (nu1 instanceof NU1) {
            nu1 = bool;
        }
        c2544Yl2.getClass();
        c2544Yl2.j(null, nu1);
        C2544Yl2 c2544Yl3 = b;
        try {
            nu2 = Boolean.valueOf(sharedPreferences.getBoolean("server_on", true));
        } catch (Throwable th2) {
            nu2 = new NU1(th2);
        }
        Boolean bool2 = Boolean.TRUE;
        if (nu2 instanceof NU1) {
            nu2 = bool2;
        }
        c2544Yl3.getClass();
        c2544Yl3.j(null, nu2);
        e = true;
    }

    public static void c(Context context, boolean z) {
        C2544Yl2 c2544Yl2 = a;
        if (((Boolean) c2544Yl2.getValue()).booleanValue() == z) {
            return;
        }
        Boolean boolValueOf = Boolean.valueOf(z);
        c2544Yl2.getClass();
        c2544Yl2.j(null, boolValueOf);
        try {
            context.getApplicationContext().getSharedPreferences("maya_terminal", 0).edit().putBoolean("user_on", z).apply();
        } catch (Throwable unused) {
        }
        File file = AbstractC3806e6.a;
        AbstractC3806e6.c("TERMINAL switch user=".concat(z ? "on" : "off"));
        if (z) {
            return;
        }
        C2276Vw2 c2276Vw2 = C2276Vw2.a;
        C2276Vw2.s(context);
    }
}
