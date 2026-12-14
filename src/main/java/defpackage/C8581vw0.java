package defpackage;

/* JADX INFO: renamed from: vw0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8581vw0 {
    public final int a;

    public static final boolean a(int i, int i2) {
        return i == i2;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C8581vw0) {
            return this.a == ((C8581vw0) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.a);
    }

    public final String toString() {
        int i = this.a;
        if (a(i, 0)) {
            return "Argb8888";
        }
        if (a(i, 1)) {
            return "Alpha8";
        }
        if (a(i, 2)) {
            return "Rgb565";
        }
        if (a(i, 3)) {
            return "F16";
        }
        return a(i, 4) ? "Gpu" : "Unknown";
    }
}
