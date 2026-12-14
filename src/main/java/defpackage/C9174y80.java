package defpackage;

/* JADX INFO: renamed from: y80, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9174y80 {
    public final long a;
    public final int b;
    public final String c;

    public C9174y80(long j, int i, String str) {
        this.a = j;
        this.b = i;
        this.c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9174y80)) {
            return false;
        }
        C9174y80 c9174y80 = (C9174y80) obj;
        return this.a == c9174y80.a && this.b == c9174y80.b && AbstractC2894ag3.b(this.c, c9174y80.c);
    }

    public final int hashCode() {
        int iQ = AbstractC0707Gu0.q(this.b, Long.hashCode(this.a) * 31, 31);
        String str = this.c;
        return iQ + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ExitRecord(timestampMs=");
        sb.append(this.a);
        sb.append(", reason=");
        sb.append(this.b);
        sb.append(", description=");
        return NK.h(sb, this.c, ")");
    }
}
