package defpackage;

/* JADX INFO: renamed from: ou2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6700ou2 extends AbstractC8575vu2 {
    public final int a;
    public final long b;
    public final String c;

    public C6700ou2(long j, int i, String str) {
        this.a = i;
        this.b = j;
        this.c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6700ou2)) {
            return false;
        }
        C6700ou2 c6700ou2 = (C6700ou2) obj;
        return this.a == c6700ou2.a && this.b == c6700ou2.b && AbstractC2894ag3.b(this.c, c6700ou2.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + PU1.b(this.b, Integer.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Done(savedCount=");
        sb.append(this.a);
        sb.append(", totalBytes=");
        sb.append(this.b);
        sb.append(", folder=");
        return NK.h(sb, this.c, ")");
    }
}
