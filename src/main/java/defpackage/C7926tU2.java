package defpackage;

/* JADX INFO: renamed from: tU2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7926tU2 {
    public final float a;
    public final float b;

    public C7926tU2(float f, float f2) {
        this.a = f;
        this.b = f2;
    }

    public final float[] a() {
        float f = this.a;
        float f2 = this.b;
        return new float[]{f / f2, 1.0f, ((1.0f - f) - f2) / f2};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7926tU2)) {
            return false;
        }
        C7926tU2 c7926tU2 = (C7926tU2) obj;
        return Float.compare(this.a, c7926tU2.a) == 0 && Float.compare(this.b, c7926tU2.b) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.b) + (Float.hashCode(this.a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("WhitePoint(x=");
        sb.append(this.a);
        sb.append(", y=");
        return AbstractC6494o8.m(sb, this.b, ')');
    }
}
