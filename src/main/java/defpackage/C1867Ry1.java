package defpackage;

/* JADX INFO: renamed from: Ry1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1867Ry1 extends AbstractC3506cz1 {
    public final float c;
    public final float d;

    public C1867Ry1(float f, float f2) {
        super(1, false, true);
        this.c = f;
        this.d = f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1867Ry1)) {
            return false;
        }
        C1867Ry1 c1867Ry1 = (C1867Ry1) obj;
        return Float.compare(this.c, c1867Ry1.c) == 0 && Float.compare(this.d, c1867Ry1.d) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.d) + (Float.hashCode(this.c) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ReflectiveQuadTo(x=");
        sb.append(this.c);
        sb.append(", y=");
        return AbstractC6494o8.m(sb, this.d, ')');
    }
}
