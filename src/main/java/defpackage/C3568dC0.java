package defpackage;

/* JADX INFO: renamed from: dC0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3568dC0 {
    public final long a;

    public static final boolean a(long j, long j2) {
        return j == j2;
    }

    public static final int b(long j) {
        return (int) (j & 4294967295L);
    }

    public static final int c(long j) {
        return (int) (j >> 32);
    }

    public static String d(long j) {
        return ((int) (j >> 32)) + " x " + ((int) (j & 4294967295L));
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C3568dC0) {
            return this.a == ((C3568dC0) obj).a;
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
