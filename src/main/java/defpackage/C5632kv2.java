package defpackage;

/* JADX INFO: renamed from: kv2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5632kv2 extends AbstractC6168mv2 {
    public final C0584Fp1 a;
    public final long b;
    public final boolean c;
    public final int d;

    public C5632kv2(C0584Fp1 c0584Fp1, long j, boolean z, int i) {
        this.a = c0584Fp1;
        this.b = j;
        this.c = z;
        this.d = i;
    }

    public static C5632kv2 d(C5632kv2 c5632kv2, long j, int i, int i2) {
        C0584Fp1 c0584Fp1 = c5632kv2.a;
        if ((i2 & 2) != 0) {
            j = c5632kv2.b;
        }
        long j2 = j;
        boolean z = (i2 & 4) != 0 ? c5632kv2.c : false;
        if ((i2 & 8) != 0) {
            i = c5632kv2.d;
        }
        c5632kv2.getClass();
        return new C5632kv2(c0584Fp1, j2, z, i);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5632kv2)) {
            return false;
        }
        C5632kv2 c5632kv2 = (C5632kv2) obj;
        return AbstractC2894ag3.b(this.a, c5632kv2.a) && this.b == c5632kv2.b && this.c == c5632kv2.c && this.d == c5632kv2.d;
    }

    public final int hashCode() {
        int i = AbstractC7055qD2.i(PU1.b(this.b, this.a.hashCode() * 31, 31), 31, this.c);
        int i2 = this.d;
        return i + (i2 == 0 ? 0 : AbstractC0094Ax.C(i2));
    }

    public final String toString() {
        return "WaitingForAccept(offer=" + this.a + ", deadlineMs=" + this.b + ", accepted=" + this.c + ", hint=" + AbstractC9355yo2.s(this.d) + ")";
    }
}
