package defpackage;

/* JADX INFO: renamed from: om, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6665om {
    public final long a;
    public final long b;
    public final C7732sl c;

    public C6665om(long j, long j2, C7732sl c7732sl) {
        this.a = j;
        this.b = j2;
        this.c = c7732sl;
    }

    public static C6665om a(long j, long j2, C7732sl c7732sl) {
        Re3.b("duration must be positive value.", j >= 0);
        Re3.b("bytes must be positive value.", j2 >= 0);
        return new C6665om(j, j2, c7732sl);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C6665om)) {
            return false;
        }
        C6665om c6665om = (C6665om) obj;
        return this.a == c6665om.a && this.b == c6665om.b && this.c.equals(c6665om.c);
    }

    public final int hashCode() {
        long j = this.a;
        int i = (((int) (j ^ (j >>> 32))) ^ 1000003) * 1000003;
        long j2 = this.b;
        return ((i ^ ((int) ((j2 >>> 32) ^ j2))) * 1000003) ^ this.c.hashCode();
    }

    public final String toString() {
        return "RecordingStats{recordedDurationNanos=" + this.a + ", numBytesRecorded=" + this.b + ", audioStats=" + this.c + "}";
    }
}
