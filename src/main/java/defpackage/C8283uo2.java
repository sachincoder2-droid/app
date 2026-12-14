package defpackage;

/* JADX INFO: renamed from: uo2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8283uo2 {
    public final long a;
    public final long b;
    public final String c;
    public final String d;
    public final boolean e;
    public final String f;
    public final String g;

    public C8283uo2(long j, long j2, String str, String str2, boolean z, String str3, String str4) {
        this.a = j;
        this.b = j2;
        this.c = str;
        this.d = str2;
        this.e = z;
        this.f = str3;
        this.g = str4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8283uo2)) {
            return false;
        }
        C8283uo2 c8283uo2 = (C8283uo2) obj;
        return this.a == c8283uo2.a && this.b == c8283uo2.b && AbstractC2894ag3.b(this.c, c8283uo2.c) && AbstractC2894ag3.b(this.d, c8283uo2.d) && this.e == c8283uo2.e && AbstractC2894ag3.b(this.f, c8283uo2.f) && AbstractC2894ag3.b(this.g, c8283uo2.g);
    }

    public final int hashCode() {
        return this.g.hashCode() + AbstractC9355yo2.d(AbstractC7055qD2.i(AbstractC9355yo2.d(AbstractC9355yo2.d(PU1.b(this.b, Long.hashCode(this.a) * 31, 31), this.c, 31), this.d, 31), 31, this.e), this.f, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SupportEntry(id=");
        sb.append(this.a);
        sb.append(", at=");
        sb.append(this.b);
        sb.append(", chat=");
        sb.append(this.c);
        sb.append(", kind=");
        sb.append(this.d);
        sb.append(", owner=");
        sb.append(this.e);
        sb.append(", note=");
        sb.append(this.f);
        sb.append(", outcome=");
        return NK.h(sb, this.g, ")");
    }
}
