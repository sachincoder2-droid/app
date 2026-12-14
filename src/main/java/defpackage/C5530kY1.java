package defpackage;

/* JADX INFO: renamed from: kY1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5530kY1 {
    public final float a;
    public final long b;
    public final InterfaceC1262Md0 c;

    public C5530kY1(float f, long j, InterfaceC1262Md0 interfaceC1262Md0) {
        this.a = f;
        this.b = j;
        this.c = interfaceC1262Md0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5530kY1)) {
            return false;
        }
        C5530kY1 c5530kY1 = (C5530kY1) obj;
        return Float.compare(this.a, c5530kY1.a) == 0 && BE2.a(this.b, c5530kY1.b) && AbstractC2894ag3.b(this.c, c5530kY1.c);
    }

    public final int hashCode() {
        int iHashCode = Float.hashCode(this.a) * 31;
        int i = BE2.c;
        return this.c.hashCode() + PU1.b(this.b, iHashCode, 31);
    }

    public final String toString() {
        return "Scale(scale=" + this.a + ", transformOrigin=" + ((Object) BE2.d(this.b)) + ", animationSpec=" + this.c + ')';
    }
}
