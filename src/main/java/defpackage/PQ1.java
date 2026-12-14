package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class PQ1 {
    public final String a;
    public final long b;

    public PQ1(long j, String str) {
        this.a = str;
        this.b = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PQ1)) {
            return false;
        }
        PQ1 pq1 = (PQ1) obj;
        return AbstractC2894ag3.b(this.a, pq1.a) && this.b == pq1.b;
    }

    public final int hashCode() {
        return Long.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Stamped(text=");
        sb.append(this.a);
        sb.append(", eventAt=");
        return AbstractC3708dj.i(this.b, ")", sb);
    }
}
