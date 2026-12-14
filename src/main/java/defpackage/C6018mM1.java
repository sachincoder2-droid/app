package defpackage;

/* JADX INFO: renamed from: mM1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6018mM1 {
    public final long a;
    public final String b;
    public final long c;
    public final String d;

    public C6018mM1(long j, long j2, String str, String str2) {
        this.a = j;
        this.b = str;
        this.c = j2;
        this.d = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6018mM1)) {
            return false;
        }
        C6018mM1 c6018mM1 = (C6018mM1) obj;
        return this.a == c6018mM1.a && AbstractC2894ag3.b(this.b, c6018mM1.b) && this.c == c6018mM1.c && AbstractC2894ag3.b(this.d, c6018mM1.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + PU1.b(this.c, AbstractC9355yo2.d(Long.hashCode(this.a) * 31, this.b, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DocLine(id=");
        sb.append(this.a);
        sb.append(", name=");
        sb.append(this.b);
        sb.append(", addedAt=");
        sb.append(this.c);
        sb.append(", about=");
        return NK.h(sb, this.d, ")");
    }
}
