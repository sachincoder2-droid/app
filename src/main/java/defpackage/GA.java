package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class GA {
    public final C6879pa2 a;
    public final double b;
    public final int c;
    public final int d;

    public GA(C6879pa2 c6879pa2, double d, int i, int i2) {
        this.a = c6879pa2;
        this.b = d;
        this.c = i;
        this.d = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GA)) {
            return false;
        }
        GA ga = (GA) obj;
        return AbstractC2894ag3.b(this.a, ga.a) && Double.compare(this.b, ga.b) == 0 && this.c == ga.c && this.d == ga.d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.d) + AbstractC0707Gu0.q(this.c, AbstractC7055qD2.h(this.b, this.a.hashCode() * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Candidate(shot=");
        sb.append(this.a);
        sb.append(", priority=");
        sb.append(this.b);
        sb.append(", target=");
        sb.append(this.c);
        sb.append(", pocket=");
        return AbstractC3708dj.l(sb, this.d, ")");
    }
}
