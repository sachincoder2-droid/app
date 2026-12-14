package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class EX0 extends AbstractC1743Qt1 {
    public final String c;
    public final long d;
    public final int e;

    public EX0(long j, int i, String str) {
        this.c = str;
        this.d = j;
        this.e = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EX0)) {
            return false;
        }
        EX0 ex0 = (EX0) obj;
        return AbstractC2894ag3.b(this.c, ex0.c) && this.d == ex0.d && this.e == ex0.e;
    }

    public final int hashCode() {
        return Integer.hashCode(this.e) + PU1.b(this.d, this.c.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Join(game=");
        sb.append(this.c);
        sb.append(", nowMs=");
        sb.append(this.d);
        sb.append(", size=");
        return AbstractC3708dj.l(sb, this.e, ")");
    }
}
