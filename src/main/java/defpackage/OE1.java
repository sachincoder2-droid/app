package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class OE1 {
    public final long a;
    public final double b;
    public final double c;
    public final long d;
    public final long e;
    public final boolean f;
    public final long g;
    public final long h;
    public final boolean i;
    public final int j;

    public OE1(long j, double d, double d2, long j2, long j3, boolean z, long j4, long j5, boolean z2, int i) {
        this.a = j;
        this.b = d;
        this.c = d2;
        this.d = j2;
        this.e = j3;
        this.f = z;
        this.g = j4;
        this.h = j5;
        this.i = z2;
        this.j = i;
    }

    public static OE1 a(OE1 oe1, double d, double d2, long j, long j2, int i) {
        long j3 = oe1.a;
        double d3 = (i & 2) != 0 ? oe1.b : d;
        double d4 = (i & 4) != 0 ? oe1.c : d2;
        long j4 = (i & 8) != 0 ? oe1.d : j;
        long j5 = (i & 16) != 0 ? oe1.e : j2;
        boolean z = oe1.f;
        long j6 = oe1.g;
        long j7 = oe1.h;
        boolean z2 = oe1.i;
        int i2 = oe1.j;
        oe1.getClass();
        return new OE1(j3, d3, d4, j4, j5, z, j6, j7, z2, i2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OE1)) {
            return false;
        }
        OE1 oe1 = (OE1) obj;
        return this.a == oe1.a && Double.compare(this.b, oe1.b) == 0 && Double.compare(this.c, oe1.c) == 0 && this.d == oe1.d && this.e == oe1.e && this.f == oe1.f && this.g == oe1.g && this.h == oe1.h && this.i == oe1.i && this.j == oe1.j;
    }

    public final int hashCode() {
        return Integer.hashCode(this.j) + AbstractC7055qD2.i(PU1.b(this.h, PU1.b(this.g, AbstractC7055qD2.i(PU1.b(this.e, PU1.b(this.d, AbstractC7055qD2.h(this.c, AbstractC7055qD2.h(this.b, Long.hashCode(this.a) * 31, 31), 31), 31), 31), 31, this.f), 31), 31), 31, this.i);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PlanStatus(untilMs=");
        sb.append(this.a);
        sb.append(", dailyPct=");
        sb.append(this.b);
        sb.append(", weeklyPct=");
        sb.append(this.c);
        sb.append(", dailyResetsAtMs=");
        sb.append(this.d);
        sb.append(", weeklyResetsAtMs=");
        sb.append(this.e);
        sb.append(", gift=");
        sb.append(this.f);
        sb.append(", sinceMs=");
        sb.append(this.g);
        sb.append(", paidUntilMs=");
        sb.append(this.h);
        sb.append(", ultraOn=");
        sb.append(this.i);
        sb.append(", ultraCharsLeft=");
        return AbstractC3708dj.l(sb, this.j, ")");
    }
}
