package defpackage;

/* JADX INFO: renamed from: mB1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5974mB1 implements MU {
    public final float a;

    public C5974mB1(float f) {
        this.a = f;
        if (f < 0.0f || f > 100.0f) {
            throw new IllegalArgumentException("The percent should be in the range of [0, 100]");
        }
    }

    @Override // defpackage.MU
    public final float a(long j, GY gy) {
        return (this.a / 100.0f) * C2088Ub2.c(j);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C5974mB1) && Float.compare(this.a, ((C5974mB1) obj).a) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.a);
    }

    public final String toString() {
        return "CornerSize(size = " + this.a + "%)";
    }
}
