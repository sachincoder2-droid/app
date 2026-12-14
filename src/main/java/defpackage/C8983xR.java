package defpackage;

/* JADX INFO: renamed from: xR, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8983xR {
    public final C8715wR a;
    public final boolean b;
    public final String c;
    public final long d;
    public final long e;

    public C8983xR(C8715wR c8715wR, boolean z, String str, long j, long j2) {
        this.a = c8715wR;
        this.b = z;
        this.c = str;
        this.d = j;
        this.e = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8983xR)) {
            return false;
        }
        C8983xR c8983xR = (C8983xR) obj;
        return AbstractC2894ag3.b(this.a, c8983xR.a) && this.b == c8983xR.b && AbstractC2894ag3.b(this.c, c8983xR.c) && this.d == c8983xR.d && this.e == c8983xR.e;
    }

    public final int hashCode() {
        int i = AbstractC7055qD2.i(this.a.hashCode() * 31, 31, this.b);
        String str = this.c;
        return Long.hashCode(this.e) + PU1.b(this.d, (i + (str == null ? 0 : str.hashCode())) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ConnectorState(spec=");
        sb.append(this.a);
        sb.append(", linked=");
        sb.append(this.b);
        sb.append(", accountLabel=");
        sb.append(this.c);
        sb.append(", linkedAtMs=");
        sb.append(this.d);
        sb.append(", lastUsedAtMs=");
        return AbstractC3708dj.i(this.e, ")", sb);
    }
}
