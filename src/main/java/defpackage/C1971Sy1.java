package defpackage;

/* JADX INFO: renamed from: Sy1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1971Sy1 extends AbstractC3506cz1 {
    public final float c;
    public final float d;
    public final float e;
    public final boolean f;
    public final boolean g;
    public final float h;
    public final float i;

    public C1971Sy1(float f, float f2, float f3, boolean z, boolean z2, float f4, float f5) {
        super(3, false, false);
        this.c = f;
        this.d = f2;
        this.e = f3;
        this.f = z;
        this.g = z2;
        this.h = f4;
        this.i = f5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1971Sy1)) {
            return false;
        }
        C1971Sy1 c1971Sy1 = (C1971Sy1) obj;
        return Float.compare(this.c, c1971Sy1.c) == 0 && Float.compare(this.d, c1971Sy1.d) == 0 && Float.compare(this.e, c1971Sy1.e) == 0 && this.f == c1971Sy1.f && this.g == c1971Sy1.g && Float.compare(this.h, c1971Sy1.h) == 0 && Float.compare(this.i, c1971Sy1.i) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.i) + AbstractC1258Mc0.g(this.h, AbstractC7055qD2.i(AbstractC7055qD2.i(AbstractC1258Mc0.g(this.e, AbstractC1258Mc0.g(this.d, Float.hashCode(this.c) * 31, 31), 31), 31, this.f), 31, this.g), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RelativeArcTo(horizontalEllipseRadius=");
        sb.append(this.c);
        sb.append(", verticalEllipseRadius=");
        sb.append(this.d);
        sb.append(", theta=");
        sb.append(this.e);
        sb.append(", isMoreThanHalf=");
        sb.append(this.f);
        sb.append(", isPositiveArc=");
        sb.append(this.g);
        sb.append(", arcStartDx=");
        sb.append(this.h);
        sb.append(", arcStartDy=");
        return AbstractC6494o8.m(sb, this.i, ')');
    }
}
