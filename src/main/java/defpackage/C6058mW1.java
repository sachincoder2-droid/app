package defpackage;

/* JADX INFO: renamed from: mW1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6058mW1 {
    public final int a;

    public static final boolean a(int i, int i2) {
        return i == i2;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C6058mW1) {
            return this.a == ((C6058mW1) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.a);
    }

    public final String toString() {
        int i = this.a;
        if (a(i, 0)) {
            return "Button";
        }
        if (a(i, 1)) {
            return "Checkbox";
        }
        if (a(i, 2)) {
            return "Switch";
        }
        if (a(i, 3)) {
            return "RadioButton";
        }
        if (a(i, 4)) {
            return "Tab";
        }
        if (a(i, 5)) {
            return "Image";
        }
        return a(i, 6) ? "DropdownList" : "Unknown";
    }
}
