package defpackage;

/* JADX INFO: renamed from: uD0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8124uD0 {
    public final long a;
    public final long b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;

    public C8124uD0(long j, long j2, String str, String str2, String str3, String str4) {
        this.a = j;
        this.b = j2;
        this.c = str;
        this.d = str2;
        this.e = str3;
        this.f = str4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8124uD0)) {
            return false;
        }
        C8124uD0 c8124uD0 = (C8124uD0) obj;
        return this.a == c8124uD0.a && this.b == c8124uD0.b && AbstractC2894ag3.b(this.c, c8124uD0.c) && AbstractC2894ag3.b(this.d, c8124uD0.d) && AbstractC2894ag3.b(this.e, c8124uD0.e) && AbstractC2894ag3.b(this.f, c8124uD0.f);
    }

    public final int hashCode() {
        return this.f.hashCode() + AbstractC9355yo2.d(AbstractC9355yo2.d(AbstractC9355yo2.d(PU1.b(this.b, Long.hashCode(this.a) * 31, 31), this.c, 31), this.d, 31), this.e, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Entry(id=");
        sb.append(this.a);
        sb.append(", at=");
        sb.append(this.b);
        sb.append(", where=");
        sb.append(this.c);
        sb.append(", who=");
        sb.append(this.d);
        sb.append(", outcome=");
        sb.append(this.e);
        sb.append(", photo=");
        return NK.h(sb, this.f, ")");
    }
}
