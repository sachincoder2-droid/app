package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class JU2 {
    public final KU2 a;
    public final String b;
    public final long c;

    public JU2(KU2 ku2, String str, long j) {
        this.a = ku2;
        this.b = str;
        this.c = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof JU2)) {
            return false;
        }
        JU2 ju2 = (JU2) obj;
        return this.a == ju2.a && AbstractC2894ag3.b(this.b, ju2.b) && this.c == ju2.c;
    }

    public final int hashCode() {
        return Long.hashCode(this.c) + AbstractC9355yo2.d(this.a.hashCode() * 31, this.b, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Entry(page=");
        sb.append(this.a);
        sb.append(", summary=");
        sb.append(this.b);
        sb.append(", updatedAt=");
        return AbstractC3708dj.i(this.c, ")", sb);
    }
}
