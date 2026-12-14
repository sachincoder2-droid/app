package defpackage;

/* JADX INFO: renamed from: ez1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4041ez1 {
    public final float a;
    public final float b;

    public C4041ez1(float f, float f2) {
        this.a = f;
        this.b = f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4041ez1)) {
            return false;
        }
        C4041ez1 c4041ez1 = (C4041ez1) obj;
        return Float.compare(this.a, c4041ez1.a) == 0 && Float.compare(this.b, c4041ez1.b) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.b) + (Float.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "Point(x=" + this.a + ", y=" + this.b + ")";
    }
}
