package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class K10 implements Comparable {
    public final float O;

    public static final boolean a(float f, float f2) {
        return Float.compare(f, f2) == 0;
    }

    public static String b(float f) {
        if (Float.isNaN(f)) {
            return "Dp.Unspecified";
        }
        return f + ".dp";
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return Float.compare(this.O, ((K10) obj).O);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof K10) {
            return Float.compare(this.O, ((K10) obj).O) == 0;
        }
        return false;
    }

    public final int hashCode() {
        return Float.hashCode(this.O);
    }

    public final String toString() {
        return b(this.O);
    }
}
