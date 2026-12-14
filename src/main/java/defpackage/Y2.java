package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class Y2 {
    public final float a;
    public final float b;

    public /* synthetic */ Y2() {
        this(0.0f, 2.0f);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Y2)) {
            return false;
        }
        Y2 y2 = (Y2) obj;
        return Float.compare(this.a, y2.a) == 0 && Float.compare(this.b, y2.b) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.b) + (Float.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "Bands(low=" + this.a + ", high=" + this.b + ")";
    }

    public Y2(float f, float f2) {
        this.a = f;
        this.b = f2;
    }
}
