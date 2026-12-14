package defpackage;

/* JADX INFO: renamed from: db2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3671db2 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final long f;
    public final long g;
    public final long h;
    public final int i;

    public C3671db2(String str, String str2, String str3, String str4, String str5, long j, long j2, long j3, int i) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = j;
        this.g = j2;
        this.h = j3;
        this.i = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3671db2)) {
            return false;
        }
        C3671db2 c3671db2 = (C3671db2) obj;
        return AbstractC2894ag3.b(this.a, c3671db2.a) && AbstractC2894ag3.b(this.b, c3671db2.b) && AbstractC2894ag3.b(this.c, c3671db2.c) && AbstractC2894ag3.b(this.d, c3671db2.d) && AbstractC2894ag3.b(this.e, c3671db2.e) && this.f == c3671db2.f && this.g == c3671db2.g && this.h == c3671db2.h && this.i == c3671db2.i;
    }

    public final int hashCode() {
        return Integer.hashCode(this.i) + PU1.b(this.h, PU1.b(this.g, PU1.b(this.f, AbstractC9355yo2.d(AbstractC9355yo2.d(AbstractC9355yo2.d(AbstractC9355yo2.d(this.a.hashCode() * 31, this.b, 31), this.c, 31), this.d, 31), this.e, 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Site(name=");
        sb.append(this.a);
        sb.append(", url=");
        sb.append(this.b);
        sb.append(", title=");
        sb.append(this.c);
        sb.append(", status=");
        sb.append(this.d);
        sb.append(", statusReason=");
        sb.append(this.e);
        sb.append(", bytes=");
        sb.append(this.f);
        sb.append(", updatedAtMs=");
        sb.append(this.g);
        sb.append(", dbBytes=");
        sb.append(this.h);
        sb.append(", dbDocs=");
        return AbstractC3708dj.l(sb, this.i, ")");
    }
}
