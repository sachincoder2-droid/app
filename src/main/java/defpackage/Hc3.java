package defpackage;

import android.os.SystemClock;
import java.io.Closeable;
import java.util.HashMap;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public class Hc3 implements Closeable {
    public static final HashMap T = new HashMap();
    public int O;
    public long P;
    public long Q;
    public long R = 2147483647L;
    public long S = -2147483648L;

    public Hc3(String str) {
    }

    public void c() {
        this.P = SystemClock.elapsedRealtimeNanos() / 1000;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        long j = this.P;
        if (j == 0) {
            throw new IllegalStateException("Did you forget to call start()?");
        }
        g(j);
    }

    public void d(long j) {
        long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos() / 1000;
        long j2 = this.Q;
        if (j2 != 0 && jElapsedRealtimeNanos - j2 >= 1000000) {
            this.O = 0;
            this.P = 0L;
            this.R = 2147483647L;
            this.S = -2147483648L;
        }
        this.Q = jElapsedRealtimeNanos;
        this.O++;
        this.R = Math.min(this.R, j);
        this.S = Math.max(this.S, j);
        if (this.O % 50 == 0) {
            Locale locale = Locale.US;
            C8770wd3.h0();
        }
        if (this.O % 500 == 0) {
            this.O = 0;
            this.P = 0L;
            this.R = 2147483647L;
            this.S = -2147483648L;
        }
    }

    public void g(long j) {
        d((SystemClock.elapsedRealtimeNanos() / 1000) - j);
    }
}
