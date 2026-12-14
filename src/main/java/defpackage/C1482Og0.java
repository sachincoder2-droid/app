package defpackage;

/* JADX INFO: renamed from: Og0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1482Og0 {
    public final int a;

    public static final boolean a(int i, int i2) {
        return i == i2;
    }

    public static String b(int i) {
        if (a(i, 0)) {
            return "None";
        }
        if (a(i, 1)) {
            return "All";
        }
        if (a(i, 2)) {
            return "Weight";
        }
        return a(i, 3) ? "Style" : "Invalid";
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C1482Og0) {
            return this.a == ((C1482Og0) obj).a;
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
