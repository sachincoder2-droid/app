package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class VW2 {
    public final long a;
    public final long b;
    public final String c;

    public VW2(long j, long j2, String str) {
        this.a = j;
        this.b = j2;
        this.c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VW2)) {
            return false;
        }
        VW2 vw2 = (VW2) obj;
        return this.a == vw2.a && this.b == vw2.b && AbstractC2894ag3.b(this.c, vw2.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + PU1.b(this.b, Long.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Hide(id=");
        sb.append(this.a);
        sb.append(", by=");
        sb.append(this.b);
        sb.append(", why=");
        return NK.h(sb, this.c, ")");
    }
}
