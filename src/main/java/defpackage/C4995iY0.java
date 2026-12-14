package defpackage;

/* JADX INFO: renamed from: iY0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4995iY0 extends AbstractC6065mY0 {
    public final String a;
    public final long b;
    public final int c;

    public C4995iY0(long j, int i, String str) {
        this.a = str;
        this.b = j;
        this.c = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4995iY0)) {
            return false;
        }
        C4995iY0 c4995iY0 = (C4995iY0) obj;
        return AbstractC2894ag3.b(this.a, c4995iY0.a) && this.b == c4995iY0.b && this.c == c4995iY0.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + PU1.b(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Joining(game=");
        sb.append(this.a);
        sb.append(", sinceMs=");
        sb.append(this.b);
        sb.append(", size=");
        return AbstractC3708dj.l(sb, this.c, ")");
    }
}
