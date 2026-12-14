package defpackage;

/* JADX INFO: renamed from: dj1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3710dj1 {
    public final long a;
    public final int b;
    public final int c;

    public C3710dj1(long j, int i, int i2) {
        this.a = j;
        this.b = i;
        this.c = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3710dj1)) {
            return false;
        }
        C3710dj1 c3710dj1 = (C3710dj1) obj;
        return this.a == c3710dj1.a && this.b == c3710dj1.b && this.c == c3710dj1.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + AbstractC0707Gu0.q(this.b, Long.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MoveAnim(key=");
        sb.append(this.a);
        sb.append(", move=");
        sb.append(this.b);
        sb.append(", captured=");
        return AbstractC3708dj.l(sb, this.c, ")");
    }
}
