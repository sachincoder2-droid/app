package defpackage;

/* JADX INFO: renamed from: mS1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6042mS1 {
    public final String a;
    public final String b;
    public final long c;
    public final long d;
    public final String e;
    public final String f;
    public final String g;

    public C6042mS1(long j, long j2, String str, String str2, String str3, String str4, String str5) {
        this.a = str;
        this.b = str2;
        this.c = j;
        this.d = j2;
        this.e = str3;
        this.f = str4;
        this.g = str5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6042mS1)) {
            return false;
        }
        C6042mS1 c6042mS1 = (C6042mS1) obj;
        return AbstractC2894ag3.b(this.a, c6042mS1.a) && AbstractC2894ag3.b(this.b, c6042mS1.b) && this.c == c6042mS1.c && this.d == c6042mS1.d && AbstractC2894ag3.b(this.e, c6042mS1.e) && AbstractC2894ag3.b(this.f, c6042mS1.f) && AbstractC2894ag3.b(this.g, c6042mS1.g);
    }

    public final int hashCode() {
        return this.g.hashCode() + AbstractC9355yo2.d(AbstractC9355yo2.d(PU1.b(this.d, PU1.b(this.c, AbstractC9355yo2.d(this.a.hashCode() * 31, this.b, 31), 31), 31), this.e, 31), this.f, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Remote(id=");
        sb.append(this.a);
        sb.append(", requestId=");
        sb.append(this.b);
        sb.append(", createdAtMs=");
        sb.append(this.c);
        sb.append(", expiresAtMs=");
        sb.append(this.d);
        sb.append(", aspect=");
        sb.append(this.e);
        sb.append(", mime=");
        sb.append(this.f);
        sb.append(", prompt=");
        return NK.h(sb, this.g, ")");
    }
}
