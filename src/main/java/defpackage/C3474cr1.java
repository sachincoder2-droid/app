package defpackage;

/* JADX INFO: renamed from: cr1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3474cr1 implements InterfaceC4009er1 {
    public final long a;
    public final long b;
    public final long c;

    public C3474cr1(long j, long j2, long j3) {
        this.a = j;
        this.b = j2;
        this.c = j3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3474cr1)) {
            return false;
        }
        C3474cr1 c3474cr1 = (C3474cr1) obj;
        return this.a == c3474cr1.a && this.b == c3474cr1.b && this.c == c3474cr1.c;
    }

    public final int hashCode() {
        return Long.hashCode(this.c) + PU1.b(this.b, Long.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Spoke(firstAudioMs=");
        sb.append(this.a);
        sb.append(", audioMs=");
        sb.append(this.b);
        sb.append(", totalMs=");
        return AbstractC3708dj.i(this.c, ")", sb);
    }
}
