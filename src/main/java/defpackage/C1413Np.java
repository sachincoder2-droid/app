package defpackage;

/* JADX INFO: renamed from: Np, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1413Np implements X8 {
    public final float b;
    public final float c;

    public C1413Np(float f, float f2) {
        this.b = f;
        this.c = f2;
    }

    @Override // defpackage.X8
    public final long a(long j, long j2, EnumC8144uI0 enumC8144uI0) {
        float f = (((int) (j2 >> 32)) - ((int) (j >> 32))) / 2.0f;
        float f2 = (((int) (j2 & 4294967295L)) - ((int) (j & 4294967295L))) / 2.0f;
        EnumC8144uI0 enumC8144uI1 = EnumC8144uI0.O;
        float f3 = this.b;
        if (enumC8144uI0 != enumC8144uI1) {
            f3 *= -1;
        }
        float f4 = 1;
        return Kf3.a(Math.round((f3 + f4) * f), Math.round((f4 + this.c) * f2));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1413Np)) {
            return false;
        }
        C1413Np c1413Np = (C1413Np) obj;
        return Float.compare(this.b, c1413Np.b) == 0 && Float.compare(this.c, c1413Np.c) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.c) + (Float.hashCode(this.b) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BiasAlignment(horizontalBias=");
        sb.append(this.b);
        sb.append(", verticalBias=");
        return AbstractC6494o8.m(sb, this.c, ')');
    }
}
