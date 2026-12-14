package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class JJ {
    public final long a;
    public final String b;
    public final String c;

    public JJ(long j, String str, String str2) {
        this.a = j;
        this.b = str;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof JJ)) {
            return false;
        }
        JJ jj = (JJ) obj;
        return this.a == jj.a && AbstractC2894ag3.b(this.b, jj.b) && AbstractC2894ag3.b(this.c, jj.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + AbstractC9355yo2.d(Long.hashCode(this.a) * 31, this.b, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Note(at=");
        sb.append(this.a);
        sb.append(", text=");
        sb.append(this.b);
        sb.append(", project=");
        return NK.h(sb, this.c, ")");
    }
}
