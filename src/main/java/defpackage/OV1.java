package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class OV1 {
    public final float a;
    public final float b;
    public final float c;
    public final float d;

    public OV1(float f, float f2, float f3, float f4) {
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OV1)) {
            return false;
        }
        OV1 ov1 = (OV1) obj;
        return this.a == ov1.a && this.b == ov1.b && this.c == ov1.c && this.d == ov1.d;
    }

    public final int hashCode() {
        return Float.hashCode(this.d) + AbstractC1258Mc0.g(this.c, AbstractC1258Mc0.g(this.b, Float.hashCode(this.a) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RippleAlpha(draggedAlpha=");
        sb.append(this.a);
        sb.append(", focusedAlpha=");
        sb.append(this.b);
        sb.append(", hoveredAlpha=");
        sb.append(this.c);
        sb.append(", pressedAlpha=");
        return AbstractC6494o8.m(sb, this.d, ')');
    }
}
