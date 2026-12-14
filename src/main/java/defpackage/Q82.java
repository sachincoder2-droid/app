package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class Q82 {
    public final int a;
    public final int b;
    public final int c;
    public final int d;

    public Q82(int i, int i2, int i3, int i4) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    public final int a() {
        return (this.b + this.d) / 2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Q82)) {
            return false;
        }
        Q82 q82 = (Q82) obj;
        return this.a == q82.a && this.b == q82.b && this.c == q82.c && this.d == q82.d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.d) + AbstractC0707Gu0.q(this.c, AbstractC0707Gu0.q(this.b, Integer.hashCode(this.a) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Box(left=");
        sb.append(this.a);
        sb.append(", top=");
        sb.append(this.b);
        sb.append(", right=");
        sb.append(this.c);
        sb.append(", bottom=");
        return AbstractC3708dj.l(sb, this.d, ")");
    }
}
