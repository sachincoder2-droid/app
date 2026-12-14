package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class ZJ {
    public final long a;
    public final boolean b;
    public final String c;

    public ZJ(long j, String str, boolean z) {
        this.a = j;
        this.b = z;
        this.c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ZJ)) {
            return false;
        }
        ZJ zj = (ZJ) obj;
        return this.a == zj.a && this.b == zj.b && AbstractC2894ag3.b(this.c, zj.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + AbstractC7055qD2.i(Long.hashCode(this.a) * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Feedback(at=");
        sb.append(this.a);
        sb.append(", liked=");
        sb.append(this.b);
        sb.append(", text=");
        return NK.h(sb, this.c, ")");
    }
}
