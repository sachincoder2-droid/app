package defpackage;

/* JADX INFO: renamed from: b92, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3022b92 {
    public static final C3022b92 l = new C3022b92();
    public int b;
    public long c;
    public long e;
    public boolean f;
    public long g;
    public int h;
    public long i;
    public int j;
    public int k;
    public final boolean a = true;
    public long d = Long.MIN_VALUE;

    public final String a(long j, long j2, String str) {
        int i = this.j;
        if (i == 0) {
            return null;
        }
        int i2 = this.h;
        long jC = AbstractC9316yf3.c(j - this.g, 0L) / ((long) 1000);
        long j3 = this.i / ((long) 1024);
        int i3 = this.k;
        StringBuilder sbL = AbstractC1329Mu.l("LIVE setup-loop end how=", i2, str, " attempts=", " unanswered=");
        sbL.append(i);
        sbL.append(" secs=");
        sbL.append(jC);
        PU1.h(sbL, " kb=", j3, " took_ms=");
        sbL.append(j2);
        sbL.append(" extended=");
        sbL.append(i3);
        String string = sbL.toString();
        this.g = 0L;
        this.h = 0;
        this.i = 0L;
        this.j = 0;
        this.k = 0;
        return string;
    }

    public final synchronized String b(long j) {
        long jC;
        try {
            long j2 = this.d;
            jC = j2 != Long.MIN_VALUE ? AbstractC9316yf3.c(j - j2, 0L) : 0L;
            this.c = jC;
            this.b = 0;
        } catch (Throwable th) {
            throw th;
        }
        return a(j, jC, "answered");
    }
}
