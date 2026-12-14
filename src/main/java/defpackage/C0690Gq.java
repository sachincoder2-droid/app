package defpackage;

/* JADX INFO: renamed from: Gq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0690Gq {
    public final boolean a;
    public final String b;
    public final boolean c;

    public C0690Gq(String str, boolean z, boolean z2) {
        this.a = z;
        this.b = str;
        this.c = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0690Gq)) {
            return false;
        }
        C0690Gq c0690Gq = (C0690Gq) obj;
        return this.a == c0690Gq.a && AbstractC2894ag3.b(this.b, c0690Gq.b) && this.c == c0690Gq.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + AbstractC9355yo2.d(Boolean.hashCode(this.a) * 31, this.b, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Answer(ok=");
        sb.append(this.a);
        sb.append(", message=");
        sb.append(this.b);
        sb.append(", unverified=");
        return PU1.e(sb, this.c, ")");
    }
}
