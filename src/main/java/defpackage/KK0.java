package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class KK0 {
    public final long a;
    public final String b;

    public KK0(long j, String str) {
        this.a = j;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof KK0)) {
            return false;
        }
        KK0 kk0 = (KK0) obj;
        return this.a == kk0.a && AbstractC2894ag3.b(this.b, kk0.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Long.hashCode(this.a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LeadNote(at=");
        sb.append(this.a);
        sb.append(", text=");
        return NK.h(sb, this.b, ")");
    }
}
