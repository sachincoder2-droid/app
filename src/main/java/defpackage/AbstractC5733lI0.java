package defpackage;

import android.os.SystemClock;
import java.io.File;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: renamed from: lI0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC5733lI0 {
    public static volatile int b;
    public static final AtomicInteger a = new AtomicInteger(1);
    public static final AtomicLong c = new AtomicLong(0);
    public static final AtomicLong d = new AtomicLong(0);
    public static final AtomicInteger e = new AtomicInteger(0);
    public static final AtomicInteger f = new AtomicInteger(0);
    public static final AtomicLong g = new AtomicLong(0);
    public static final AtomicLong h = new AtomicLong(0);
    public static final AtomicLong i = new AtomicLong(0);

    public static void a(long j) {
        if (j > 0) {
            g.addAndGet(j);
        }
    }

    public static void b() {
        c("t4", "first-response-byte gen=" + e.incrementAndGet());
    }

    public static void c(String str, String str2) {
        long j = c.get();
        if (j == 0) {
            return;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        d.set(jElapsedRealtime);
        String strConcat = str2.length() == 0 ? "" : " ".concat(str2);
        File file = AbstractC3806e6.a;
        AbstractC3806e6.c("LAT cmd=" + b + " +" + (jElapsedRealtime - j) + " " + str + strConcat);
    }

    public static void d(String str) {
        int i2;
        AtomicLong atomicLong = c;
        long j = atomicLong.get();
        if (j != 0 && ((i2 = e.get()) != 0 || f.get() != 0)) {
            long jC = AbstractC9316yf3.c(d.get() - j, 0L);
            File file = AbstractC3806e6.a;
            int i3 = b;
            int i4 = f.get();
            long j2 = g.get();
            long j3 = i.get();
            StringBuilder sb = new StringBuilder("LAT cmd=");
            sb.append(i3);
            sb.append(" SUMMARY active_ms=");
            sb.append(jC);
            sb.append(" gens=");
            sb.append(i2);
            sb.append(" find_tool=");
            sb.append(i4);
            PU1.h(sb, " echo_mute_ms=", j2, " uplink_dropped_ms=");
            sb.append(j3);
            AbstractC3806e6.c(sb.toString());
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long andSet = h.getAndSet(0L);
        long jC2 = andSet == 0 ? -1L : AbstractC9316yf3.c(jElapsedRealtime - andSet, 0L);
        b = a.getAndIncrement();
        atomicLong.set(jElapsedRealtime);
        d.set(jElapsedRealtime);
        e.set(0);
        f.set(0);
        g.set(0L);
        i.set(0L);
        String strD = (0 > jC2 || jC2 >= 60001) ? "" : AbstractC6079mb1.d(jC2, " lag_ms=");
        File file2 = AbstractC3806e6.a;
        AbstractC3806e6.c("LAT cmd=" + b + " +0 t0 " + str + strD);
    }
}
