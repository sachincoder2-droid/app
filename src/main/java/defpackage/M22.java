package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class M22 {
    public final float a;
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public final float f;

    public M22(float f, float f2, float f3, float f4, float f5, float f6) {
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
        this.e = f5;
        this.f = f6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof M22)) {
            return false;
        }
        M22 m22 = (M22) obj;
        return K10.a(this.a, m22.a) && K10.a(this.b, m22.b) && K10.a(this.c, m22.c) && K10.a(this.d, m22.d) && K10.a(this.f, m22.f);
    }

    public final int hashCode() {
        return Float.hashCode(this.f) + AbstractC1258Mc0.g(this.d, AbstractC1258Mc0.g(this.c, AbstractC1258Mc0.g(this.b, Float.hashCode(this.a) * 31, 31), 31), 31);
    }
}
