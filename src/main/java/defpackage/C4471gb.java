package defpackage;

/* JADX INFO: renamed from: gb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4471gb {
    public final float a;
    public final float b;

    public C4471gb(float f, float f2) {
        this.a = f;
        this.b = f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4471gb)) {
            return false;
        }
        C4471gb c4471gb = (C4471gb) obj;
        return Float.compare(this.a, c4471gb.a) == 0 && Float.compare(this.b, c4471gb.b) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.b) + (Float.hashCode(this.a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FlingResult(distanceCoefficient=");
        sb.append(this.a);
        sb.append(", velocityCoefficient=");
        return AbstractC6494o8.m(sb, this.b, ')');
    }
}
