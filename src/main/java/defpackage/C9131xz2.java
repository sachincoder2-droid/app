package defpackage;

/* JADX INFO: renamed from: xz2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9131xz2 {
    public final int a;

    public /* synthetic */ C9131xz2(int i) {
        this.a = i;
    }

    public static final /* synthetic */ C9131xz2 a() {
        return new C9131xz2(3);
    }

    public static final boolean b(int i, int i2) {
        return i == i2;
    }

    public static String c(int i) {
        if (b(i, 1)) {
            return "Left";
        }
        if (b(i, 2)) {
            return "Right";
        }
        if (b(i, 3)) {
            return "Center";
        }
        if (b(i, 4)) {
            return "Justify";
        }
        if (b(i, 5)) {
            return "Start";
        }
        if (b(i, 6)) {
            return "End";
        }
        return b(i, Integer.MIN_VALUE) ? "Unspecified" : "Invalid";
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C9131xz2) {
            return this.a == ((C9131xz2) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.a);
    }

    public final String toString() {
        return c(this.a);
    }
}
