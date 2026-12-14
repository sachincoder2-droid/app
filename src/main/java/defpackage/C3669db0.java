package defpackage;

/* JADX INFO: renamed from: db0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3669db0 {
    public final String a;
    public final long b;
    public final String c;

    public C3669db0(String str, long j, String str2) {
        this.a = str;
        this.b = j;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3669db0)) {
            return false;
        }
        C3669db0 c3669db0 = (C3669db0) obj;
        return AbstractC2894ag3.b(this.a, c3669db0.a) && this.b == c3669db0.b && AbstractC2894ag3.b(this.c, c3669db0.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + PU1.b(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Pin(name=");
        sb.append(this.a);
        sb.append(", size=");
        sb.append(this.b);
        sb.append(", sha256=");
        return NK.h(sb, this.c, ")");
    }
}
