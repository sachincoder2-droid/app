package defpackage;

/* JADX INFO: renamed from: kB1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5438kB1 {
    public final int a;
    public final String b;
    public final int c;

    public C5438kB1(int i, String str, int i2) {
        this.a = i;
        this.b = str;
        this.c = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5438kB1)) {
            return false;
        }
        C5438kB1 c5438kB1 = (C5438kB1) obj;
        return this.a == c5438kB1.a && AbstractC2894ag3.b(this.b, c5438kB1.b) && this.c == c5438kB1.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + AbstractC9355yo2.d(Integer.hashCode(this.a) * 31, this.b, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PendingRoll(seq=");
        sb.append(this.a);
        sb.append(", seat=");
        sb.append(this.b);
        sb.append(", value=");
        return AbstractC3708dj.l(sb, this.c, ")");
    }
}
