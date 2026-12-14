package defpackage;

/* JADX INFO: renamed from: Yu2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2580Yu2 extends AbstractC4624h83 {
    public final int b;
    public final int c;
    public final long d;
    public final long e;
    public final int f;

    public C2580Yu2(int i, int i2, int i3, long j, long j2) {
        this.b = i;
        this.c = i2;
        this.d = j;
        this.e = j2;
        this.f = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2580Yu2)) {
            return false;
        }
        C2580Yu2 c2580Yu2 = (C2580Yu2) obj;
        return this.b == c2580Yu2.b && this.c == c2580Yu2.c && this.d == c2580Yu2.d && this.e == c2580Yu2.e && this.f == c2580Yu2.f;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f) + PU1.b(this.e, PU1.b(this.d, AbstractC0707Gu0.q(this.c, Integer.hashCode(this.b) * 31, 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Progress(fileIndex=");
        sb.append(this.b);
        sb.append(", fileCount=");
        sb.append(this.c);
        sb.append(", bytes=");
        sb.append(this.d);
        sb.append(", total=");
        sb.append(this.e);
        sb.append(", delivered=");
        return AbstractC3708dj.l(sb, this.f, ")");
    }
}
