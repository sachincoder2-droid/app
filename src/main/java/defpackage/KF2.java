package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class KF2 {
    public final float a;
    public final long b;
    public final long c;
    public final long d;
    public final float e;

    public /* synthetic */ KF2() {
        this(0.5f, 400L, 1500L, 3000L, 0.5f);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof KF2)) {
            return false;
        }
        KF2 kf2 = (KF2) obj;
        return Float.compare(this.a, kf2.a) == 0 && this.b == kf2.b && this.c == kf2.c && this.d == kf2.d && Float.compare(this.e, kf2.e) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.e) + PU1.b(this.d, PU1.b(this.c, PU1.b(this.b, Float.hashCode(this.a) * 31, 31), 31), 31);
    }

    public final String toString() {
        return "Config(threshold=" + this.a + ", minDelayMs=" + this.b + ", incompleteDelayMs=" + this.c + ", maxDelayMs=" + this.d + ", lowThreshold=" + this.e + ")";
    }

    public KF2(float f, long j, long j2, long j3, float f2) {
        this.a = f;
        this.b = j;
        this.c = j2;
        this.d = j3;
        this.e = f2;
    }
}
