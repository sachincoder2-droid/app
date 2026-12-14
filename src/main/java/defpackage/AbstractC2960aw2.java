package defpackage;

import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: aw2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC2960aw2 {
    public static final String a;
    public static final long b;
    public static final int c;
    public static final int d;
    public static final long e;
    public static final H53 f;
    public static final C3731dp g;
    public static final C3731dp h;

    static {
        String property;
        int i = AbstractC8563vr2.a;
        try {
            property = System.getProperty("kotlinx.coroutines.scheduler.default.name");
        } catch (SecurityException unused) {
            property = null;
        }
        if (property == null) {
            property = "DefaultDispatcher";
        }
        a = property;
        b = AbstractC5957m73.c("kotlinx.coroutines.scheduler.resolution.ns", 100000L, 1L, Long.MAX_VALUE);
        int i2 = AbstractC8563vr2.a;
        if (i2 < 2) {
            i2 = 2;
        }
        c = AbstractC5957m73.d(i2, 1, 0, 8, "kotlinx.coroutines.scheduler.core.pool.size");
        d = AbstractC5957m73.d(2097150, 0, 2097150, 4, "kotlinx.coroutines.scheduler.max.pool.size");
        e = TimeUnit.SECONDS.toNanos(AbstractC5957m73.c("kotlinx.coroutines.scheduler.keep.alive.sec", 60L, 1L, Long.MAX_VALUE));
        f = H53.U;
        g = new C3731dp(0);
        h = new C3731dp(1);
    }
}
