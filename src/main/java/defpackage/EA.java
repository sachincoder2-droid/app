package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class EA {
    public final float a;
    public final float b;
    public final float c;
    public final float d;
    public final float e;

    public EA(float f, float f2, float f3, float f4, float f5, float f6) {
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
        this.e = f6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof EA)) {
            return false;
        }
        EA ea = (EA) obj;
        return K10.a(this.a, ea.a) && K10.a(this.b, ea.b) && K10.a(this.c, ea.c) && K10.a(this.d, ea.d) && K10.a(this.e, ea.e);
    }

    public final int hashCode() {
        return Float.hashCode(this.e) + AbstractC1258Mc0.g(this.d, AbstractC1258Mc0.g(this.c, AbstractC1258Mc0.g(this.b, Float.hashCode(this.a) * 31, 31), 31), 31);
    }
}
