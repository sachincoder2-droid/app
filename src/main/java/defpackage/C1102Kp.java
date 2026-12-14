package defpackage;

/* JADX INFO: renamed from: Kp, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1102Kp implements X8 {
    public final float b;

    public C1102Kp(float f) {
        this.b = f;
    }

    @Override // defpackage.X8
    public final long a(long j, long j2, EnumC8144uI0 enumC8144uI0) {
        long jA = Mf3.a(((int) (j2 >> 32)) - ((int) (j >> 32)), ((int) (j2 & 4294967295L)) - ((int) (j & 4294967295L)));
        float f = 1;
        return Kf3.a(Math.round((this.b + f) * (((int) (jA >> 32)) / 2.0f)), Math.round((f - 1.0f) * (((int) (jA & 4294967295L)) / 2.0f)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1102Kp) {
            return Float.compare(this.b, ((C1102Kp) obj).b) == 0 && Float.compare(-1.0f, -1.0f) == 0;
        }
        return false;
    }

    public final int hashCode() {
        return Float.hashCode(-1.0f) + (Float.hashCode(this.b) * 31);
    }

    public final String toString() {
        return "BiasAbsoluteAlignment(horizontalBias=" + this.b + ", verticalBias=-1.0)";
    }
}
