package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class L10 implements MU {
    public final float a;

    public L10(float f) {
        this.a = f;
    }

    @Override // defpackage.MU
    public final float a(long j, GY gy) {
        return gy.C(this.a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof L10) && K10.a(this.a, ((L10) obj).a);
    }

    public final int hashCode() {
        return Float.hashCode(this.a);
    }

    public final String toString() {
        return "CornerSize(size = " + this.a + ".dp)";
    }
}
