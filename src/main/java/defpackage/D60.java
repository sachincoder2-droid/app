package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class D60 {
    public final float a = 0.5f;
    public final long b = 700;
    public final long c = 250;
    public final double d = 0.6d;
    public final double e = 1.8d;
    public final double f = 1.0d;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof D60)) {
            return false;
        }
        D60 d60 = (D60) obj;
        return Float.compare(this.a, d60.a) == 0 && this.b == d60.b && this.c == d60.c && Double.compare(this.d, d60.d) == 0 && Double.compare(this.e, d60.e) == 0 && Double.compare(this.f, d60.f) == 0;
    }

    public final int hashCode() {
        return Double.hashCode(this.f) + AbstractC7055qD2.h(this.e, AbstractC7055qD2.h(this.d, PU1.b(this.c, PU1.b(this.b, Float.hashCode(this.a) * 31, 31), 31), 31), 31);
    }

    public final String toString() {
        return "Config(speechThreshold=" + this.a + ", baseSilenceMs=" + this.b + ", minSpeechMs=" + this.c + ", completeFactor=" + this.d + ", incompleteFactor=" + this.e + ", neutralFactor=" + this.f + ")";
    }
}
