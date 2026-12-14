package defpackage;

/* JADX INFO: renamed from: Qy1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1763Qy1 extends AbstractC3506cz1 {
    public final float c;
    public final float d;
    public final float e;
    public final float f;

    public C1763Qy1(float f, float f2, float f3, float f4) {
        super(2, true, false);
        this.c = f;
        this.d = f2;
        this.e = f3;
        this.f = f4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1763Qy1)) {
            return false;
        }
        C1763Qy1 c1763Qy1 = (C1763Qy1) obj;
        return Float.compare(this.c, c1763Qy1.c) == 0 && Float.compare(this.d, c1763Qy1.d) == 0 && Float.compare(this.e, c1763Qy1.e) == 0 && Float.compare(this.f, c1763Qy1.f) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f) + AbstractC1258Mc0.g(this.e, AbstractC1258Mc0.g(this.d, Float.hashCode(this.c) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ReflectiveCurveTo(x1=");
        sb.append(this.c);
        sb.append(", y1=");
        sb.append(this.d);
        sb.append(", x2=");
        sb.append(this.e);
        sb.append(", y2=");
        return AbstractC6494o8.m(sb, this.f, ')');
    }
}
