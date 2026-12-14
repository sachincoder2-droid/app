package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class AG0 {
    public final int a;

    public static final boolean a(int i, int i2) {
        return i == i2;
    }

    public static String b(int i) {
        if (a(i, 0)) {
            return "Unspecified";
        }
        if (a(i, 1)) {
            return "Text";
        }
        if (a(i, 2)) {
            return "Ascii";
        }
        if (a(i, 3)) {
            return "Number";
        }
        if (a(i, 4)) {
            return "Phone";
        }
        if (a(i, 5)) {
            return "Uri";
        }
        if (a(i, 6)) {
            return "Email";
        }
        if (a(i, 7)) {
            return "Password";
        }
        if (a(i, 8)) {
            return "NumberPassword";
        }
        return a(i, 9) ? "Decimal" : "Invalid";
    }

    public final boolean equals(Object obj) {
        if (obj instanceof AG0) {
            return this.a == ((AG0) obj).a;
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
