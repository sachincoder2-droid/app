package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class HY implements GY {
    public final float O;
    public final float P;

    public HY(float f, float f2) {
        this.O = f;
        this.P = f2;
    }

    @Override // defpackage.GY
    public final float a() {
        return this.O;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HY)) {
            return false;
        }
        HY hy = (HY) obj;
        return Float.compare(this.O, hy.O) == 0 && Float.compare(this.P, hy.P) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.P) + (Float.hashCode(this.O) * 31);
    }

    @Override // defpackage.GY
    public final float p() {
        return this.P;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DensityImpl(density=");
        sb.append(this.O);
        sb.append(", fontScale=");
        return AbstractC6494o8.m(sb, this.P, ')');
    }
}
