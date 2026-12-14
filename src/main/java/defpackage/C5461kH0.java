package defpackage;

/* JADX INFO: renamed from: kH0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5461kH0 {
    public final EnumC8408vH0 a;
    public final double b;
    public final long c;
    public final long d;
    public final boolean e;

    public C5461kH0(EnumC8408vH0 enumC8408vH0, double d, long j, long j2, boolean z) {
        this.a = enumC8408vH0;
        this.b = d;
        this.c = j;
        this.d = j2;
        this.e = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5461kH0)) {
            return false;
        }
        C5461kH0 c5461kH0 = (C5461kH0) obj;
        return this.a == c5461kH0.a && Double.compare(this.b, c5461kH0.b) == 0 && this.c == c5461kH0.c && this.d == c5461kH0.d && this.e == c5461kH0.e;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.e) + PU1.b(this.d, PU1.b(this.c, AbstractC7055qD2.h(this.b, this.a.hashCode() * 31, 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Row(metric=");
        sb.append(this.a);
        sb.append(", value=");
        sb.append(this.b);
        sb.append(", periodStart=");
        sb.append(this.c);
        sb.append(", periodEnd=");
        sb.append(this.d);
        sb.append(", datedInFile=");
        return PU1.e(sb, this.e, ")");
    }
}
