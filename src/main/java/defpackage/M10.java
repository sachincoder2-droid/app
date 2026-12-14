package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class M10 {
    public final long a;

    public static String a(long j) {
        if (j == 9205357640488583168L) {
            return "DpOffset.Unspecified";
        }
        return "(" + ((Object) K10.b(Float.intBitsToFloat((int) (j >> 32)))) + ", " + ((Object) K10.b(Float.intBitsToFloat((int) (j & 4294967295L)))) + ')';
    }

    public final boolean equals(Object obj) {
        if (obj instanceof M10) {
            return this.a == ((M10) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.a);
    }

    public final String toString() {
        return a(this.a);
    }
}
