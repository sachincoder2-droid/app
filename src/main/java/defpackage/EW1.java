package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class EW1 {
    public final int a;
    public final int b;
    public final C6879pa2 c;
    public final boolean d;
    public final C7414ra2 e;

    public EW1(int i, int i2, C6879pa2 c6879pa2, boolean z, C7414ra2 c7414ra2) {
        this.a = i;
        this.b = i2;
        this.c = c6879pa2;
        this.d = z;
        this.e = c7414ra2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EW1)) {
            return false;
        }
        EW1 ew1 = (EW1) obj;
        return this.a == ew1.a && this.b == ew1.b && AbstractC2894ag3.b(this.c, ew1.c) && this.d == ew1.d && AbstractC2894ag3.b(this.e, ew1.e);
    }

    public final int hashCode() {
        return this.e.hashCode() + AbstractC7055qD2.i((this.c.hashCode() + AbstractC0707Gu0.q(this.b, Integer.hashCode(this.a) * 31, 31)) * 31, 31, this.d);
    }

    public final String toString() {
        return "RoomShot(seq=" + this.a + ", seat=" + this.b + ", shot=" + this.c + ", byMaya=" + this.d + ", report=" + this.e + ")";
    }
}
