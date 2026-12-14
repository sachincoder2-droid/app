package defpackage;

/* JADX INFO: renamed from: tW1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7933tW1 {
    public final VI1 a;
    public final int b;
    public final String c;
    public final boolean d;

    public C7933tW1(VI1 vi1, int i, String str, boolean z) {
        this.a = vi1;
        this.b = i;
        this.c = str;
        this.d = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7933tW1)) {
            return false;
        }
        C7933tW1 c7933tW1 = (C7933tW1) obj;
        return AbstractC2894ag3.b(this.a, c7933tW1.a) && this.b == c7933tW1.b && AbstractC2894ag3.b(this.c, c7933tW1.c) && this.d == c7933tW1.d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.d) + AbstractC9355yo2.d(AbstractC0707Gu0.q(this.b, this.a.hashCode() * 31, 31), this.c, 31);
    }

    public final String toString() {
        return "RoomPlayed(played=" + this.a + ", seq=" + this.b + ", seat=" + this.c + ", byMaya=" + this.d + ")";
    }
}
