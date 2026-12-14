package defpackage;

/* JADX INFO: renamed from: Ty1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2075Ty1 extends AbstractC3506cz1 {
    public final float c;
    public final float d;
    public final float e;
    public final float f;
    public final float g;
    public final float h;

    public C2075Ty1(float f, float f2, float f3, float f4, float f5, float f6) {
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
        if (!(obj instanceof C2075Ty1)) {
            return false;
        }
        C2075Ty1 c2075Ty1 = (C2075Ty1) obj;
        return Float.compare(this.c, c2075Ty1.c) == 0 && Float.compare(this.d, c2075Ty1.d) == 0 && Float.compare(this.e, c2075Ty1.e) == 0 && Float.compare(this.f, c2075Ty1.f) == 0 && Float.compare(this.g, c2075Ty1.g) == 0 && Float.compare(this.h, c2075Ty1.h) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.h) + AbstractC1258Mc0.g(this.g, AbstractC1258Mc0.g(this.f, AbstractC1258Mc0.g(this.e, AbstractC1258Mc0.g(this.d, Float.hashCode(this.c) * 31, 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RelativeCurveTo(dx1=");
        sb.append(this.c);
        sb.append(", dy1=");
        sb.append(this.d);
        sb.append(", dx2=");
        sb.append(this.e);
        sb.append(", dy2=");
        sb.append(this.f);
        sb.append(", dx3=");
        sb.append(this.g);
        sb.append(", dy3=");
        return AbstractC6494o8.m(sb, this.h, ')');
    }
}
