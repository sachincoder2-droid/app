package defpackage;

/* JADX INFO: renamed from: zM2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9502zM2 {
    public final int a;
    public final float b;
    public final int c;
    public final float d;
    public final float e;

    public C9502zM2(float f, float f2, float f3, int i, int i2) {
        this.a = i;
        this.b = f;
        this.c = i2;
        this.d = f2;
        this.e = f3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9502zM2)) {
            return false;
        }
        C9502zM2 c9502zM2 = (C9502zM2) obj;
        return this.a == c9502zM2.a && Float.compare(this.b, c9502zM2.b) == 0 && this.c == c9502zM2.c && Float.compare(this.d, c9502zM2.d) == 0 && Float.compare(this.e, c9502zM2.e) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.e) + AbstractC1258Mc0.g(this.d, AbstractC0707Gu0.q(this.c, AbstractC1258Mc0.g(this.b, AbstractC0094Ax.C(this.a) * 31, 31), 31), 31);
    }

    public final String toString() {
        return "Result(verdict=" + AbstractC7055qD2.B(this.a) + ", medianF0=" + this.b + ", voicedFrames=" + this.c + ", voicedSeconds=" + this.d + ", highFraction=" + this.e + ")";
    }
}
