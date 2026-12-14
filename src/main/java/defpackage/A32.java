package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class A32 {
    public final int a;
    public final String b;
    public final String c;
    public final long d;

    public A32(int i, long j, String str, String str2) {
        this.a = i;
        this.b = str;
        this.c = str2;
        this.d = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof A32)) {
            return false;
        }
        A32 a32 = (A32) obj;
        return this.a == a32.a && AbstractC2894ag3.b(this.b, a32.b) && AbstractC2894ag3.b(this.c, a32.c) && this.d == a32.d;
    }

    public final int hashCode() {
        return Long.hashCode(this.d) + AbstractC9355yo2.d(AbstractC9355yo2.d(AbstractC0094Ax.C(this.a) * 31, this.b, 31), this.c, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Ended(outcome=");
        sb.append(PU1.k(this.a));
        sb.append(", path=");
        sb.append(this.b);
        sb.append(", why=");
        sb.append(this.c);
        sb.append(", at=");
        return AbstractC3708dj.i(this.d, ")", sb);
    }
}
