package defpackage;

/* JADX INFO: renamed from: nb0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6346nb0 {
    public final long a;
    public final String b;
    public final long c;
    public final String d;

    public C6346nb0(long j, long j2, String str, String str2) {
        this.a = j;
        this.b = str;
        this.c = j2;
        this.d = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6346nb0)) {
            return false;
        }
        C6346nb0 c6346nb0 = (C6346nb0) obj;
        return this.a == c6346nb0.a && AbstractC2894ag3.b(this.b, c6346nb0.b) && this.c == c6346nb0.c && AbstractC2894ag3.b(this.d, c6346nb0.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + PU1.b(this.c, AbstractC9355yo2.d(Long.hashCode(this.a) * 31, this.b, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Answer(at=");
        sb.append(this.a);
        sb.append(", lens=");
        sb.append(this.b);
        sb.append(", turn=");
        sb.append(this.c);
        sb.append(", text=");
        return NK.h(sb, this.d, ")");
    }
}
