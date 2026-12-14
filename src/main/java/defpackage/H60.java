package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class H60 extends D63 {
    public final long k;
    public final long l;
    public final long m;
    public final long n;
    public final int o;
    public final long p;

    public H60(long j, long j2, long j3, long j4, int i, long j5) {
        this.k = j;
        this.l = j2;
        this.m = j3;
        this.n = j4;
        this.o = i;
        this.p = j5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof H60)) {
            return false;
        }
        H60 h60 = (H60) obj;
        return this.k == h60.k && this.l == h60.l && this.m == h60.m && this.n == h60.n && this.o == h60.o && this.p == h60.p;
    }

    public final int hashCode() {
        return Long.hashCode(this.p) + AbstractC0707Gu0.j(this.o, PU1.b(this.n, PU1.b(this.m, PU1.b(this.l, Long.hashCode(this.k) * 31, 31), 31), 31), 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("TurnEnd(speechMs=");
        sb.append(this.k);
        sb.append(", silenceMs=");
        sb.append(this.l);
        sb.append(", baseMs=");
        sb.append(this.m);
        sb.append(", thresholdMs=");
        sb.append(this.n);
        sb.append(", hint=");
        int i = this.o;
        if (i == 1) {
            str = "LIKELY_COMPLETE";
        } else if (i != 2) {
            str = i != 3 ? "null" : "NEUTRAL";
        } else {
            str = "LIKELY_INCOMPLETE";
        }
        sb.append(str);
        sb.append(", modelMs=");
        return AbstractC3708dj.i(this.p, ")", sb);
    }
}
