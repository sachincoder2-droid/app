package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class U90 {
    public final float a;
    public final float b;

    public U90(float f, float f2) {
        this.a = f;
        this.b = f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof U90)) {
            return false;
        }
        U90 u90 = (U90) obj;
        return Float.compare(this.a, u90.a) == 0 && Float.compare(this.b, u90.b) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.b) + (Float.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "Pose(yaw=" + this.a + ", pitch=" + this.b + ")";
    }
}
