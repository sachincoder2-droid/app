package defpackage;

/* JADX INFO: renamed from: uz0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8325uz0 {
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
            return "Default";
        }
        if (a(i, 2)) {
            return "Go";
        }
        if (a(i, 3)) {
            return "Search";
        }
        if (a(i, 4)) {
            return "Send";
        }
        if (a(i, 5)) {
            return "Previous";
        }
        if (a(i, 6)) {
            return "Next";
        }
        return a(i, 7) ? "Done" : "Invalid";
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C8325uz0) {
            return this.a == ((C8325uz0) obj).a;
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
