package defpackage;

/* JADX INFO: renamed from: Gn0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0679Gn0 {
    public final int a;
    public final int b;
    public final int c;
    public final int d;

    public C0679Gn0(int i, int i2, int i3, int i4) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0679Gn0)) {
            return false;
        }
        C0679Gn0 c0679Gn0 = (C0679Gn0) obj;
        return this.a == c0679Gn0.a && this.b == c0679Gn0.b && this.c == c0679Gn0.c && this.d == c0679Gn0.d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.d) + AbstractC0707Gu0.q(this.c, AbstractC0707Gu0.q(this.b, Integer.hashCode(this.a) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Counts(accepted=");
        sb.append(this.a);
        sb.append(", tie=");
        sb.append(this.b);
        sb.append(", near=");
        sb.append(this.c);
        sb.append(", low=");
        return AbstractC3708dj.l(sb, this.d, ")");
    }
}
