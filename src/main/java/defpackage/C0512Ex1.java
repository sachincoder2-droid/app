package defpackage;

/* JADX INFO: renamed from: Ex1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0512Ex1 {
    public final String a;
    public final String b;
    public final long c;
    public final String d;
    public final long e;

    public C0512Ex1(long j, long j2, String str, String str2, String str3) {
        this.a = str;
        this.b = str2;
        this.c = j;
        this.d = str3;
        this.e = j2;
    }

    public final String a() {
        return this.b;
    }

    public final long b() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0512Ex1)) {
            return false;
        }
        C0512Ex1 c0512Ex1 = (C0512Ex1) obj;
        return AbstractC2894ag3.b(this.a, c0512Ex1.a) && AbstractC2894ag3.b(this.b, c0512Ex1.b) && this.c == c0512Ex1.c && AbstractC2894ag3.b(this.d, c0512Ex1.d) && this.e == c0512Ex1.e;
    }

    public final int hashCode() {
        return Long.hashCode(this.e) + AbstractC9355yo2.d(PU1.b(this.c, AbstractC9355yo2.d(this.a.hashCode() * 31, this.b, 31), 31), this.d, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PackFile(role=");
        sb.append(this.a);
        sb.append(", file=");
        sb.append(this.b);
        sb.append(", size=");
        sb.append(this.c);
        sb.append(", sha256=");
        sb.append(this.d);
        sb.append(", plainSize=");
        return AbstractC3708dj.i(this.e, ")", sb);
    }
}
