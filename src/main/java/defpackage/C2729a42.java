package defpackage;

/* JADX INFO: renamed from: a42, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2729a42 {
    public final float a;
    public final float b;
    public final float c;
    public final float d;

    public C2729a42(float f, float f2, float f3, float f4) {
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2729a42)) {
            return false;
        }
        C2729a42 c2729a42 = (C2729a42) obj;
        return Float.compare(this.a, c2729a42.a) == 0 && Float.compare(this.b, c2729a42.b) == 0 && Float.compare(this.c, c2729a42.c) == 0 && Float.compare(this.d, c2729a42.d) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.d) + AbstractC1258Mc0.g(this.c, AbstractC1258Mc0.g(this.b, Float.hashCode(this.a) * 31, 31), 31);
    }

    public final String toString() {
        return "Place(cx=" + this.a + ", cy=" + this.b + ", w=" + this.c + ", h=" + this.d + ")";
    }
}
