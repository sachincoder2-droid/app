package defpackage;

/* JADX INFO: renamed from: me0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6093me0 {
    public final float a;
    public final float b;
    public final long c;

    public C6093me0(float f, float f2, long j) {
        this.a = f;
        this.b = f2;
        this.c = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6093me0)) {
            return false;
        }
        C6093me0 c6093me0 = (C6093me0) obj;
        return Float.compare(this.a, c6093me0.a) == 0 && Float.compare(this.b, c6093me0.b) == 0 && this.c == c6093me0.c;
    }

    public final int hashCode() {
        return Long.hashCode(this.c) + AbstractC1258Mc0.g(this.b, Float.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        return "FlingInfo(initialVelocity=" + this.a + ", distance=" + this.b + ", duration=" + this.c + ')';
    }
}
