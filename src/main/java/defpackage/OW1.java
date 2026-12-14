package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class OW1 {
    public final float a;
    public final float b;
    public final long c;
    public final int d;

    public OW1(float f, float f2, int i, long j) {
        this.a = f;
        this.b = f2;
        this.c = j;
        this.d = i;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof OW1) {
            OW1 ow1 = (OW1) obj;
            if (ow1.a == this.a && ow1.b == this.b && ow1.c == this.c && ow1.d == this.d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.d) + PU1.b(this.c, AbstractC1258Mc0.g(this.b, Float.hashCode(this.a) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RotaryScrollEvent(verticalScrollPixels=");
        sb.append(this.a);
        sb.append(",horizontalScrollPixels=");
        sb.append(this.b);
        sb.append(",uptimeMillis=");
        sb.append(this.c);
        sb.append(",deviceId=");
        return AbstractC3708dj.k(sb, this.d, ')');
    }
}
