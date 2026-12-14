package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class D32 {
    public final String a;
    public final long b;

    public D32(long j, String str) {
        this.a = str;
        this.b = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof D32)) {
            return false;
        }
        D32 d32 = (D32) obj;
        return AbstractC2894ag3.b(this.a, d32.a) && this.b == d32.b;
    }

    public final int hashCode() {
        return Long.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Spoken(line=");
        sb.append(this.a);
        sb.append(", at=");
        return AbstractC3708dj.i(this.b, ")", sb);
    }
}
