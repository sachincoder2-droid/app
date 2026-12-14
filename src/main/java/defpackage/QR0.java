package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class QR0 {
    public final int a;
    public final int b;
    public final float c;
    public final float d;
    public final float e;

    public QR0(float f, float f2, float f3, int i, int i2) {
        this.a = i;
        this.b = i2;
        this.c = f;
        this.d = f2;
        this.e = f3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof QR0)) {
            return false;
        }
        QR0 qr0 = (QR0) obj;
        return this.a == qr0.a && this.b == qr0.b && Float.compare(this.c, qr0.c) == 0 && Float.compare(this.d, qr0.d) == 0 && Float.compare(this.e, qr0.e) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.e) + AbstractC1258Mc0.g(this.d, AbstractC1258Mc0.g(this.c, AbstractC0707Gu0.q(this.b, Integer.hashCode(this.a) * 31, 31), 31), 31);
    }

    public final String toString() {
        return "Dot(seat=" + this.a + ", token=" + this.b + ", r=" + this.c + ", c=" + this.d + ", lift=" + this.e + ")";
    }
}
