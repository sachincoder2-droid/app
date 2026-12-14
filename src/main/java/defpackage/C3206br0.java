package defpackage;

/* JADX INFO: renamed from: br0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3206br0 {
    public final long a;
    public final String b;
    public final String c;

    public C3206br0(long j, String str, String str2) {
        this.a = j;
        this.b = str;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3206br0)) {
            return false;
        }
        C3206br0 c3206br0 = (C3206br0) obj;
        return this.a == c3206br0.a && AbstractC2894ag3.b(this.b, c3206br0.b) && AbstractC2894ag3.b(this.c, c3206br0.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + AbstractC9355yo2.d(Long.hashCode(this.a) * 31, this.b, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Step(atMs=");
        sb.append(this.a);
        sb.append(", key=");
        sb.append(this.b);
        sb.append(", action=");
        return NK.h(sb, this.c, ")");
    }
}
