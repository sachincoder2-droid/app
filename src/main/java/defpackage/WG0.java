package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class WG0 {
    public final int a;
    public final String b;
    public final long c;
    public final int d;

    public WG0(int i, int i2, long j, String str) {
        this.a = i;
        this.b = str;
        this.c = j;
        this.d = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof WG0)) {
            return false;
        }
        WG0 wg0 = (WG0) obj;
        return this.a == wg0.a && AbstractC2894ag3.b(this.b, wg0.b) && this.c == wg0.c && this.d == wg0.d;
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.a) * 31;
        String str = this.b;
        return Integer.hashCode(this.d) + PU1.b(this.c, (iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Exit(reason=");
        sb.append(this.a);
        sb.append(", description=");
        sb.append(this.b);
        sb.append(", timestamp=");
        sb.append(this.c);
        sb.append(", importance=");
        return AbstractC3708dj.l(sb, this.d, ")");
    }
}
