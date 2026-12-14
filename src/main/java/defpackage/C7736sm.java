package defpackage;

/* JADX INFO: renamed from: sm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C7736sm {
    public final long a;
    public final long b;
    public final long c;

    public C7736sm(long j, long j2, long j3) {
        this.a = j;
        this.b = j2;
        this.c = j3;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C7736sm)) {
            return false;
        }
        C7736sm c7736sm = (C7736sm) obj;
        return this.a == c7736sm.a && this.b == c7736sm.b && this.c == c7736sm.c;
    }

    public final int hashCode() {
        long j = this.a;
        long j2 = this.b;
        int i = (((((int) (j ^ (j >>> 32))) ^ 1000003) * 1000003) ^ ((int) (j2 ^ (j2 >>> 32)))) * 1000003;
        long j3 = this.c;
        return i ^ ((int) ((j3 >>> 32) ^ j3));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("StartupTime{epochMillis=");
        sb.append(this.a);
        sb.append(", elapsedRealtime=");
        sb.append(this.b);
        sb.append(", uptimeMillis=");
        return AbstractC3708dj.i(this.c, "}", sb);
    }
}
