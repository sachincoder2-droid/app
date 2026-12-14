package defpackage;

/* JADX INFO: renamed from: wR0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C8716wR0 extends AbstractC8180uR0 {
    static {
        new C8716wR0(1L, 0L);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C8716wR0) {
            long j = this.O;
            long j2 = this.P;
            if (j > j2) {
                C8716wR0 c8716wR0 = (C8716wR0) obj;
                if (c8716wR0.O <= c8716wR0.P) {
                }
                return true;
            }
            C8716wR0 c8716wR1 = (C8716wR0) obj;
            if (j == c8716wR1.O && j2 == c8716wR1.P) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        long j = this.O;
        long j2 = this.P;
        if (j > j2) {
            return -1;
        }
        return (int) ((((long) 31) * (j ^ (j >>> 32))) + ((j2 >>> 32) ^ j2));
    }

    public final String toString() {
        return this.O + ".." + this.P;
    }
}
