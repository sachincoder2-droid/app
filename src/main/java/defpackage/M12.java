package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class M12 {
    public final long a;
    public final EnumC5024ie1 b;
    public final long c;
    public final double d;
    public final double e;
    public final double f;
    public final double g;

    public M12(long j, EnumC5024ie1 enumC5024ie1, long j2, double d, double d2, double d3, double d4) {
        this.a = j;
        this.b = enumC5024ie1;
        this.c = j2;
        this.d = d;
        this.e = d2;
        this.f = d3;
        this.g = d4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof M12)) {
            return false;
        }
        M12 m12 = (M12) obj;
        return this.a == m12.a && this.b == m12.b && this.c == m12.c && Double.compare(this.d, m12.d) == 0 && Double.compare(this.e, m12.e) == 0 && Double.compare(this.f, m12.f) == 0 && Double.compare(this.g, m12.g) == 0;
    }

    public final int hashCode() {
        return Double.hashCode(this.g) + AbstractC7055qD2.h(this.f, AbstractC7055qD2.h(this.e, AbstractC7055qD2.h(this.d, PU1.b(this.c, (this.b.hashCode() + (Long.hashCode(this.a) * 31)) * 31, 31), 31), 31), 31);
    }

    public final String toString() {
        return "SearchHit(id=" + this.a + ", kind=" + this.b + ", timeMs=" + this.c + ", score=" + this.d + ", cosine=" + this.e + ", keyword=" + this.f + ", z=" + this.g + ")";
    }
}
