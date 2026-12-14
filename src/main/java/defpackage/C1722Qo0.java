package defpackage;

/* JADX INFO: renamed from: Qo0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1722Qo0 {
    public final float a;
    public final float b;
    public final boolean c;

    public C1722Qo0(float f, float f2, boolean z) {
        this.a = f;
        this.b = f2;
        this.c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1722Qo0)) {
            return false;
        }
        C1722Qo0 c1722Qo0 = (C1722Qo0) obj;
        return Float.compare(this.a, c1722Qo0.a) == 0 && Float.compare(this.b, c1722Qo0.b) == 0 && this.c == c1722Qo0.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + AbstractC1258Mc0.g(this.b, Float.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Press(shift=");
        sb.append(this.a);
        sb.append(", lip=");
        sb.append(this.b);
        sb.append(", pressedLook=");
        return PU1.e(sb, this.c, ")");
    }
}
