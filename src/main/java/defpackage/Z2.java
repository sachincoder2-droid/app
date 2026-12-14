package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class Z2 {
    public final int a;
    public final int b;
    public final int c;

    public Z2(int i, int i2, int i3) {
        this.a = i;
        this.b = i2;
        this.c = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Z2)) {
            return false;
        }
        Z2 z2 = (Z2) obj;
        return this.a == z2.a && this.b == z2.b && this.c == z2.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + AbstractC0707Gu0.q(this.b, Integer.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Layout(ctxTurns=");
        sb.append(this.a);
        sb.append(", ctxPieces=");
        sb.append(this.b);
        sb.append(", curPieces=");
        return AbstractC3708dj.l(sb, this.c, ")");
    }
}
