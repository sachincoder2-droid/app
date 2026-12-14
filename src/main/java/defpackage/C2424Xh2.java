package defpackage;

/* JADX INFO: renamed from: Xh2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2424Xh2 {
    public final long a;
    public final long b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;

    public C2424Xh2(long j, long j2, String str, String str2, String str3, String str4, String str5) {
        this.a = j;
        this.b = j2;
        this.c = str;
        this.d = str2;
        this.e = str3;
        this.f = str4;
        this.g = str5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2424Xh2)) {
            return false;
        }
        C2424Xh2 c2424Xh2 = (C2424Xh2) obj;
        return this.a == c2424Xh2.a && this.b == c2424Xh2.b && AbstractC2894ag3.b(this.c, c2424Xh2.c) && AbstractC2894ag3.b(this.d, c2424Xh2.d) && AbstractC2894ag3.b(this.e, c2424Xh2.e) && AbstractC2894ag3.b(this.f, c2424Xh2.f) && AbstractC2894ag3.b(this.g, c2424Xh2.g);
    }

    public final int hashCode() {
        return this.g.hashCode() + AbstractC9355yo2.d(AbstractC9355yo2.d(AbstractC9355yo2.d(AbstractC9355yo2.d(PU1.b(this.b, Long.hashCode(this.a) * 31, 31), this.c, 31), this.d, 31), this.e, 31), this.f, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Pending(id=");
        sb.append(this.a);
        sb.append(", dueAt=");
        sb.append(this.b);
        sb.append(", platform=");
        sb.append(this.c);
        sb.append(", destination=");
        sb.append(this.d);
        sb.append(", imageUri=");
        sb.append(this.e);
        sb.append(", prompt=");
        sb.append(this.f);
        sb.append(", caption=");
        return NK.h(sb, this.g, ")");
    }
}
