package defpackage;

import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes.dex */
public final class LL0 {
    public static volatile long a = 0;
    public static volatile long b = 120000;
    public static volatile long e;
    public static volatile int g;
    public static final AtomicLong c = new AtomicLong(0);
    public static final Object d = new Object();
    public static volatile int f = 3;

    public static boolean a(long j, long j2) {
        if (a == 0 || j == 0) {
            return false;
        }
        long j3 = j ^ a;
        long j4 = b;
        if (j3 <= 0) {
            return false;
        }
        long j5 = j2 - j3;
        return j5 >= 0 && j5 < AbstractC9316yf3.f(AbstractC9316yf3.c(j4, 0L) + 90000, 600000L);
    }
}
