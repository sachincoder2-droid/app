package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class KK {
    public final long a;
    public final String b;
    public final String c;

    public KK(long j, String str, String str2) {
        this.a = j;
        this.b = str;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof KK)) {
            return false;
        }
        KK kk = (KK) obj;
        return this.a == kk.a && AbstractC2894ag3.b(this.b, kk.b) && AbstractC2894ag3.b(this.c, kk.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + AbstractC9355yo2.d(Long.hashCode(this.a) * 31, this.b, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Event(at=");
        sb.append(this.a);
        sb.append(", kind=");
        sb.append(this.b);
        sb.append(", text=");
        return NK.h(sb, this.c, ")");
    }
}
