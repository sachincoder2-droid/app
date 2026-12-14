package defpackage;

/* JADX INFO: renamed from: tu2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8039tu2 extends AbstractC8575vu2 {
    public final int a;
    public final int b;
    public final long c;
    public final long d;
    public final int e;

    public C8039tu2(int i, int i2, int i3, long j, long j2) {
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
        if (!(obj instanceof C8039tu2)) {
            return false;
        }
        C8039tu2 c8039tu2 = (C8039tu2) obj;
        return this.a == c8039tu2.a && this.b == c8039tu2.b && this.c == c8039tu2.c && this.d == c8039tu2.d && this.e == c8039tu2.e;
    }

    public final int hashCode() {
        return Integer.hashCode(this.e) + PU1.b(this.d, PU1.b(this.c, AbstractC0707Gu0.q(this.b, Integer.hashCode(this.a) * 31, 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Receiving(fileIndex=");
        sb.append(this.a);
        sb.append(", fileCount=");
        sb.append(this.b);
        sb.append(", bytesReceived=");
        sb.append(this.c);
        sb.append(", totalBytes=");
        sb.append(this.d);
        sb.append(", saved=");
        return AbstractC3708dj.l(sb, this.e, ")");
    }
}
