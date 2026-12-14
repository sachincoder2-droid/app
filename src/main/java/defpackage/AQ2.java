package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class AQ2 {
    public final boolean a;
    public final String b;
    public final long c;

    public AQ2(long j, String str, boolean z) {
        this.a = z;
        this.b = str;
        this.c = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AQ2)) {
            return false;
        }
        AQ2 aq2 = (AQ2) obj;
        return this.a == aq2.a && AbstractC2894ag3.b(this.b, aq2.b) && this.c == aq2.c;
    }

    public final int hashCode() {
        return Long.hashCode(this.c) + AbstractC9355yo2.d(Boolean.hashCode(this.a) * 31, this.b, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Said(fromBoss=");
        sb.append(this.a);
        sb.append(", text=");
        sb.append(this.b);
        sb.append(", at=");
        return AbstractC3708dj.i(this.c, ")", sb);
    }
}
