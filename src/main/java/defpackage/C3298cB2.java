package defpackage;

/* JADX INFO: renamed from: cB2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3298cB2 {
    public static final C3566dB2[] b = {new C3566dB2(0), new C3566dB2(4294967296L), new C3566dB2(8589934592L)};
    public static final long c = Xa3.p(Float.NaN, 0);
    public final long a;

    public /* synthetic */ C3298cB2(long j) {
        this.a = j;
    }

    public static final boolean a(long j, long j2) {
        return j == j2;
    }

    public static final long b(long j) {
        return b[(int) ((j & 1095216660480L) >>> 32)].a;
    }

    public static final float c(long j) {
        return Float.intBitsToFloat((int) (j & 4294967295L));
    }

    public static String d(long j) {
        long jB = b(j);
        if (C3566dB2.a(jB, 0L)) {
            return "Unspecified";
        }
        if (C3566dB2.a(jB, 4294967296L)) {
            return c(j) + ".sp";
        }
        if (!C3566dB2.a(jB, 8589934592L)) {
            return "Invalid";
        }
        return c(j) + ".em";
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C3298cB2) {
            return this.a == ((C3298cB2) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.a);
    }

    public final String toString() {
        return d(this.a);
    }
}
