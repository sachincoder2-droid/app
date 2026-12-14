package defpackage;

import androidx.security.crypto.MasterKey;

/* JADX INFO: loaded from: classes.dex */
public final class TO0 {
    public final long a;
    public final long b;
    public final double c;
    public final long d;
    public final long e;
    public final long f;
    public final long g;
    public final long h;
    public final long i;
    public final long j;
    public final long k;
    public final long l;

    public TO0(int i, long j) {
        j = (i & MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE) != 0 ? 30000L : j;
        this.a = 12000L;
        this.b = 30000L;
        this.c = 2.5d;
        this.d = 1200L;
        this.e = 1000L;
        this.f = 1500L;
        this.g = 15000L;
        this.h = 8000L;
        this.i = j;
        this.j = 12000L;
        this.k = 15000L;
        this.l = 8000L;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TO0)) {
            return false;
        }
        TO0 to0 = (TO0) obj;
        return this.a == to0.a && this.b == to0.b && Double.compare(this.c, to0.c) == 0 && this.d == to0.d && this.e == to0.e && this.f == to0.f && this.g == to0.g && this.h == to0.h && this.i == to0.i && this.j == to0.j && this.k == to0.k && this.l == to0.l;
    }

    public final int hashCode() {
        return Long.hashCode(this.l) + PU1.b(this.k, PU1.b(this.j, PU1.b(this.i, PU1.b(this.h, PU1.b(this.g, PU1.b(this.f, PU1.b(this.e, PU1.b(this.d, AbstractC7055qD2.h(this.c, PU1.b(this.b, Long.hashCode(this.a) * 31, 31), 31), 31), 31), 31), 31), 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Tuning(silentMs=");
        sb.append(this.a);
        sb.append(", silentMaxMs=");
        sb.append(this.b);
        sb.append(", idleGapFactor=");
        sb.append(this.c);
        sb.append(", voicedMinMs=");
        sb.append(this.d);
        sb.append(", runGapMs=");
        sb.append(this.e);
        sb.append(", herTailMs=");
        sb.append(this.f);
        sb.append(", stuckMs=");
        sb.append(this.g);
        sb.append(", slowBytesPerSec=");
        sb.append(this.h);
        sb.append(", setupAckMs=");
        sb.append(this.i);
        sb.append(", st15SilentMs=");
        sb.append(this.j);
        sb.append(", st15PingMs=");
        sb.append(this.k);
        sb.append(", st15QueueMs=");
        return AbstractC3708dj.i(this.l, ")", sb);
    }
}
