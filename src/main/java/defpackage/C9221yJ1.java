package defpackage;

/* JADX INFO: renamed from: yJ1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9221yJ1 {
    public final long a;

    public static final boolean a(long j, long j2) {
        return j == j2;
    }

    public static String b(long j) {
        return "PointerId(value=" + j + ')';
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C9221yJ1) {
            return this.a == ((C9221yJ1) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.a);
    }

    public final String toString() {
        return b(this.a);
    }
}
