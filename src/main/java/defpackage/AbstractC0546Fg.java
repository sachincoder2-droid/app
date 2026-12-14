package defpackage;

import android.content.Context;
import android.os.SystemClock;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: renamed from: Fg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0546Fg {
    public static volatile String a;
    public static volatile String b;
    public static volatile long c;
    public static volatile String d;
    public static volatile long f;
    public static volatile Set e = V50.O;
    public static final ExecutorService g = Executors.newSingleThreadExecutor(new ThreadFactoryC2989b3(3));

    public static void a(Context context, String str, boolean z) {
        if (str.equals(context.getPackageName()) || z) {
            return;
        }
        C0835Ia0 c0835Ia0M = C0835Ia0.b.m(context);
        EnumC0627Ga0 enumC0627Ga0B = c0835Ia0M.b();
        String str2 = a;
        if (str2 != null && !str2.equals(str)) {
            C0939Ja0 c0939Ja0 = C0939Ja0.a;
            Set set = AbstractC0731Ha0.a;
            c0939Ja0.c("app:".concat(str2), enumC0627Ga0B);
        }
        a = str;
        if (c0835Ia0M.a.getBoolean("app_lock_on", false) && c0835Ia0M.a().contains(str)) {
            Set set2 = AbstractC0731Ha0.a;
            String strConcat = "app:".concat(str);
            C0939Ja0 c0939Ja1 = C0939Ja0.a;
            if (c0939Ja1.b(strConcat)) {
                c0939Ja1.a(strConcat);
                return;
            }
            if (AbstractC2894ag3.b(d, str)) {
                return;
            }
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            if (!AbstractC2894ag3.b(b, str) || jElapsedRealtime - c >= 700) {
                b = str;
                c = jElapsedRealtime;
                g.execute(new M7(3, context.getApplicationContext(), str));
            }
        }
    }
}
