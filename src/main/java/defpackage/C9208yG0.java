package defpackage;

/* JADX INFO: renamed from: yG0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9208yG0 {
    public final int a;

    public static final boolean a(int i, int i2) {
        return i == i2;
    }

    public static String b(int i) {
        if (a(i, -1)) {
            return "Unspecified";
        }
        if (a(i, 0)) {
            return "None";
        }
        if (a(i, 1)) {
            return "Characters";
        }
        if (a(i, 2)) {
            return "Words";
        }
        return a(i, 3) ? "Sentences" : "Invalid";
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C9208yG0) {
            return this.a == ((C9208yG0) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.a);
    }

    public final String toString() {
        return b(this.a);
    }
}
