package defpackage;

import android.os.Build;
import java.util.Locale;

/* JADX INFO: renamed from: Zt, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2677Zt {
    static {
        int i = Build.VERSION.SDK_INT;
        C2573Yt c2573Yt = C2573Yt.a;
        if (i >= 30) {
            c2573Yt.a(30);
        }
        if (i >= 30) {
            c2573Yt.a(31);
        }
        if (i >= 30) {
            c2573Yt.a(33);
        }
        if (i >= 30) {
            c2573Yt.a(1000000);
        }
    }

    public static final boolean a() {
        int i = Build.VERSION.SDK_INT;
        if (i < 33) {
            if (i >= 32) {
                String str = Build.VERSION.CODENAME;
                if (!"REL".equals(str)) {
                    Locale locale = Locale.ROOT;
                    if (str.toUpperCase(locale).compareTo("Tiramisu".toUpperCase(locale)) >= 0) {
                    }
                }
            }
            return false;
        }
        return true;
    }
}
