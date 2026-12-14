package defpackage;

/* JADX INFO: renamed from: tA2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7846tA2 {
    public static final C7846tA2 c = new C7846tA2(1.0f, 0.0f);
    public final float a;
    public final float b;

    public C7846tA2(float f, float f2) {
        this.a = f;
        this.b = f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7846tA2)) {
            return false;
        }
        C7846tA2 c7846tA2 = (C7846tA2) obj;
        return this.a == c7846tA2.a && this.b == c7846tA2.b;
    }

    public final int hashCode() {
        return Float.hashCode(this.b) + (Float.hashCode(this.a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TextGeometricTransform(scaleX=");
        sb.append(this.a);
        sb.append(", skewX=");
        return AbstractC6494o8.m(sb, this.b, ')');
    }
}
