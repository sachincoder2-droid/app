package defpackage;

/* JADX INFO: renamed from: Bz1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0208Bz1 {
    public final String a;
    public final String b;
    public final String c;

    public C0208Bz1(String str, String str2, String str3) {
        this.a = str;
        this.b = str2;
        this.c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0208Bz1)) {
            return false;
        }
        C0208Bz1 c0208Bz1 = (C0208Bz1) obj;
        return AbstractC2894ag3.b(this.a, c0208Bz1.a) && AbstractC2894ag3.b(this.b, c0208Bz1.b) && AbstractC2894ag3.b(this.c, c0208Bz1.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + AbstractC9355yo2.d(this.a.hashCode() * 31, this.b, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Saved(name=");
        sb.append(this.a);
        sb.append(", where=");
        sb.append(this.b);
        sb.append(", uri=");
        return NK.h(sb, this.c, ")");
    }
}
