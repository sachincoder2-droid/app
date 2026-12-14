package defpackage;

/* JADX INFO: renamed from: Yz, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2597Yz {
    public final long a;
    public final double b;
    public final double c;
    public final double d;
    public final double e;
    public final long f;

    public C2597Yz(long j, double d, double d2, double d3, double d4, long j2) {
        this.a = j;
        this.b = d;
        this.c = d2;
        this.d = d3;
        this.e = d4;
        this.f = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2597Yz)) {
            return false;
        }
        C2597Yz c2597Yz = (C2597Yz) obj;
        return this.a == c2597Yz.a && Double.compare(this.b, c2597Yz.b) == 0 && Double.compare(this.c, c2597Yz.c) == 0 && Double.compare(this.d, c2597Yz.d) == 0 && Double.compare(this.e, c2597Yz.e) == 0 && this.f == c2597Yz.f;
    }

    public final int hashCode() {
        return Long.hashCode(this.f) + AbstractC7055qD2.h(this.e, AbstractC7055qD2.h(this.d, AbstractC7055qD2.h(this.c, AbstractC7055qD2.h(this.b, Long.hashCode(this.a) * 31, 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Candle(timeSec=");
        sb.append(this.a);
        sb.append(", open=");
        sb.append(this.b);
        sb.append(", high=");
        sb.append(this.c);
        sb.append(", low=");
        sb.append(this.d);
        sb.append(", close=");
        sb.append(this.e);
        sb.append(", volume=");
        return AbstractC3708dj.i(this.f, ")", sb);
    }
}
