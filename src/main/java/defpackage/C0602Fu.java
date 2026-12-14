package defpackage;

/* JADX INFO: renamed from: Fu, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0602Fu {
    public final float a;
    public final float b;
    public final float c;
    public final float d;
    public final float e;

    public C0602Fu(float f, float f2, float f3, float f4, float f5) {
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
        this.e = f5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof C0602Fu)) {
            return false;
        }
        C0602Fu c0602Fu = (C0602Fu) obj;
        return K10.a(this.a, c0602Fu.a) && K10.a(this.b, c0602Fu.b) && K10.a(this.c, c0602Fu.c) && K10.a(this.d, c0602Fu.d) && K10.a(this.e, c0602Fu.e);
    }

    public final int hashCode() {
        return Float.hashCode(this.e) + AbstractC1258Mc0.g(this.d, AbstractC1258Mc0.g(this.c, AbstractC1258Mc0.g(this.b, Float.hashCode(this.a) * 31, 31), 31), 31);
    }
}
