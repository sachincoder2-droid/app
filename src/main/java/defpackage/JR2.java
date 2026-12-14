package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class JR2 {
    public final long a;
    public final String b;

    public JR2(long j, String str) {
        this.a = j;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof JR2)) {
            return false;
        }
        JR2 jr2 = (JR2) obj;
        return this.a == jr2.a && AbstractC2894ag3.b(this.b, jr2.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Long.hashCode(this.a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Came(at=");
        sb.append(this.a);
        sb.append(", who=");
        return NK.h(sb, this.b, ")");
    }
}
