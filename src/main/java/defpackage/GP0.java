package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class GP0 {
    public final int a;
    public final C8201uW1 b;
    public final boolean c;
    public final boolean d;

    public GP0(int i, C8201uW1 c8201uW1, boolean z, boolean z2) {
        this.a = i;
        this.b = c8201uW1;
        this.c = z;
        this.d = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GP0)) {
            return false;
        }
        GP0 gp0 = (GP0) obj;
        return this.a == gp0.a && AbstractC2894ag3.b(this.b, gp0.b) && this.c == gp0.c && this.d == gp0.d;
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.a) * 31;
        C8201uW1 c8201uW1 = this.b;
        return Boolean.hashCode(this.d) + AbstractC7055qD2.i((iHashCode + (c8201uW1 == null ? 0 : c8201uW1.hashCode())) * 31, 31, this.c);
    }

    public final String toString() {
        return "Seat(index=" + this.a + ", player=" + this.b + ", host=" + this.c + ", me=" + this.d + ")";
    }
}
