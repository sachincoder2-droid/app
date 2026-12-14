package defpackage;

/* JADX INFO: renamed from: Sv0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1958Sv0 {
    public final int a;

    public static final boolean a(int i, int i2) {
        return i == i2;
    }

    public static String b(int i) {
        if (a(i, 1)) {
            return "Hyphens.None";
        }
        if (a(i, 2)) {
            return "Hyphens.Auto";
        }
        return a(i, Integer.MIN_VALUE) ? "Hyphens.Unspecified" : "Invalid";
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C1958Sv0) {
            return this.a == ((C1958Sv0) obj).a;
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
