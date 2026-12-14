package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class IJ2 {
    public final long a;
    public final long b;
    public final int c;
    public final String d;

    public IJ2(int i, long j, long j2, String str) {
        this.a = j;
        this.b = j2;
        this.c = i;
        this.d = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof IJ2)) {
            return false;
        }
        IJ2 ij2 = (IJ2) obj;
        return this.a == ij2.a && this.b == ij2.b && this.c == ij2.c && AbstractC2894ag3.b(this.d, ij2.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + AbstractC0707Gu0.q(this.c, PU1.b(this.b, Long.hashCode(this.a) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Chunk(id=");
        sb.append(this.a);
        sb.append(", docId=");
        sb.append(this.b);
        sb.append(", ord=");
        sb.append(this.c);
        sb.append(", text=");
        return NK.h(sb, this.d, ")");
    }
}
