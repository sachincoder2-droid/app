package defpackage;

/* JADX INFO: renamed from: lv2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5900lv2 extends AbstractC6168mv2 {
    public final C0584Fp1 a;
    public final long b;
    public final int c;

    public C5900lv2(C0584Fp1 c0584Fp1, long j, int i) {
        this.a = c0584Fp1;
        this.b = j;
        this.c = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5900lv2)) {
            return false;
        }
        C5900lv2 c5900lv2 = (C5900lv2) obj;
        return AbstractC2894ag3.b(this.a, c5900lv2.a) && this.b == c5900lv2.b && this.c == c5900lv2.c;
    }

    public final int hashCode() {
        int iB = PU1.b(this.b, this.a.hashCode() * 31, 31);
        int i = this.c;
        return iB + (i == 0 ? 0 : AbstractC0094Ax.C(i));
    }

    public final String toString() {
        return "WaitingForTap(offer=" + this.a + ", sinceMs=" + this.b + ", hint=" + AbstractC9355yo2.s(this.c) + ")";
    }
}
