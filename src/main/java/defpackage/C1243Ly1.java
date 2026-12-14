package defpackage;

/* JADX INFO: renamed from: Ly1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1243Ly1 extends AbstractC3506cz1 {
    public final float c;
    public final float d;
    public final float e;
    public final float f;
    public final float g;
    public final float h;

    public C1243Ly1(float f, float f2, float f3, float f4, float f5, float f6) {
        super(2, true, false);
        this.c = f;
        this.d = f2;
        this.e = f3;
        this.f = f4;
        this.g = f5;
        this.h = f6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1243Ly1)) {
            return false;
        }
        C1243Ly1 c1243Ly1 = (C1243Ly1) obj;
        return Float.compare(this.c, c1243Ly1.c) == 0 && Float.compare(this.d, c1243Ly1.d) == 0 && Float.compare(this.e, c1243Ly1.e) == 0 && Float.compare(this.f, c1243Ly1.f) == 0 && Float.compare(this.g, c1243Ly1.g) == 0 && Float.compare(this.h, c1243Ly1.h) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.h) + AbstractC1258Mc0.g(this.g, AbstractC1258Mc0.g(this.f, AbstractC1258Mc0.g(this.e, AbstractC1258Mc0.g(this.d, Float.hashCode(this.c) * 31, 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CurveTo(x1=");
        sb.append(this.c);
        sb.append(", y1=");
        sb.append(this.d);
        sb.append(", x2=");
        sb.append(this.e);
        sb.append(", y2=");
        sb.append(this.f);
        sb.append(", x3=");
        sb.append(this.g);
        sb.append(", y3=");
        return AbstractC6494o8.m(sb, this.h, ')');
    }
}
