package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class ZG0 {
    public final long a;
    public final boolean b;
    public final String c;
    public final boolean d;
    public final boolean e;
    public final int f;
    public final long g;

    public ZG0(long j, boolean z, String str, boolean z2, boolean z3, int i, long j2) {
        this.a = j;
        this.b = z;
        this.c = str;
        this.d = z2;
        this.e = z3;
        this.f = i;
        this.g = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ZG0)) {
            return false;
        }
        ZG0 zg0 = (ZG0) obj;
        return this.a == zg0.a && this.b == zg0.b && AbstractC2894ag3.b(this.c, zg0.c) && this.d == zg0.d && this.e == zg0.e && this.f == zg0.f && this.g == zg0.g;
    }

    public final int hashCode() {
        return Long.hashCode(this.g) + AbstractC0707Gu0.q(this.f, AbstractC7055qD2.i(AbstractC7055qD2.i(AbstractC9355yo2.d(AbstractC7055qD2.i(Long.hashCode(this.a) * 31, 31, this.b), this.c, 31), 31, this.d), 31, this.e), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Record(lastTurnAt=");
        sb.append(this.a);
        sb.append(", live=");
        sb.append(this.b);
        sb.append(", engine=");
        sb.append(this.c);
        sb.append(", licensed=");
        sb.append(this.d);
        sb.append(", minorLocked=");
        sb.append(this.e);
        sb.append(", autoResumes=");
        sb.append(this.f);
        sb.append(", handledExitAt=");
        return AbstractC3708dj.i(this.g, ")", sb);
    }
}
