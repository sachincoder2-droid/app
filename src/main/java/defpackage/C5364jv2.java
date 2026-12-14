package defpackage;

/* JADX INFO: renamed from: jv2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5364jv2 extends AbstractC6168mv2 {
    public final int a;
    public final int b;
    public final long c;
    public final long d;
    public final int e;

    public C5364jv2(int i, int i2, int i3, long j, long j2) {
        this.a = i;
        this.b = i2;
        this.c = j;
        this.d = j2;
        this.e = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5364jv2)) {
            return false;
        }
        C5364jv2 c5364jv2 = (C5364jv2) obj;
        return this.a == c5364jv2.a && this.b == c5364jv2.b && this.c == c5364jv2.c && this.d == c5364jv2.d && this.e == c5364jv2.e;
    }

    public final int hashCode() {
        return Integer.hashCode(this.e) + PU1.b(this.d, PU1.b(this.c, AbstractC0707Gu0.q(this.b, Integer.hashCode(this.a) * 31, 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Sending(fileIndex=");
        sb.append(this.a);
        sb.append(", fileCount=");
        sb.append(this.b);
        sb.append(", bytesSent=");
        sb.append(this.c);
        sb.append(", totalBytes=");
        sb.append(this.d);
        sb.append(", delivered=");
        return AbstractC3708dj.l(sb, this.e, ")");
    }
}
