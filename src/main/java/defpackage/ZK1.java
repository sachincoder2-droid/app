package defpackage;

import java.util.Arrays;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class ZK1 {
    public final long a;
    public final String b;
    public final String c;
    public final boolean d;
    public final double e;
    public final String f;
    public final long g;
    public final Long h;
    public final boolean i;

    public ZK1(long j, String str, String str2, boolean z, double d, String str3, long j2, Long l, boolean z2) {
        this.a = j;
        this.b = str;
        this.c = str2;
        this.d = z;
        this.e = d;
        this.f = str3;
        this.g = j2;
        this.h = l;
        this.i = z2;
    }

    public final String a() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.b);
        sb.append(' ');
        sb.append(this.d ? "≥ " : "≤ ");
        double d = this.e;
        sb.append((Double.isNaN(d) || Double.isInfinite(d)) ? "?" : String.format(Locale.US, "%.2f", Arrays.copyOf(new Object[]{Double.valueOf(d)}, 1)));
        String str = this.f;
        if (!AbstractC8011tn2.o(str)) {
            sb.append(" — ");
            sb.append(str);
        }
        if (this.h != null && !this.i) {
            sb.append(" (fired)");
        }
        return sb.toString();
    }

    public final boolean b() {
        return this.h == null || this.i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ZK1)) {
            return false;
        }
        ZK1 zk1 = (ZK1) obj;
        return this.a == zk1.a && AbstractC2894ag3.b(this.b, zk1.b) && AbstractC2894ag3.b(this.c, zk1.c) && this.d == zk1.d && Double.compare(this.e, zk1.e) == 0 && AbstractC2894ag3.b(this.f, zk1.f) && this.g == zk1.g && AbstractC2894ag3.b(this.h, zk1.h) && this.i == zk1.i;
    }

    public final int hashCode() {
        int iB = PU1.b(this.g, AbstractC9355yo2.d(AbstractC7055qD2.h(this.e, AbstractC7055qD2.i(AbstractC9355yo2.d(AbstractC9355yo2.d(Long.hashCode(this.a) * 31, this.b, 31), this.c, 31), 31, this.d), 31), this.f, 31), 31);
        Long l = this.h;
        return Boolean.hashCode(this.i) + ((iB + (l == null ? 0 : l.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PriceAlert(id=");
        sb.append(this.a);
        sb.append(", symbol=");
        sb.append(this.b);
        sb.append(", name=");
        sb.append(this.c);
        sb.append(", above=");
        sb.append(this.d);
        sb.append(", price=");
        sb.append(this.e);
        sb.append(", note=");
        sb.append(this.f);
        sb.append(", createdAt=");
        sb.append(this.g);
        sb.append(", firedAt=");
        sb.append(this.h);
        sb.append(", repeat=");
        return PU1.e(sb, this.i, ")");
    }
}
