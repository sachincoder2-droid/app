package defpackage;

/* JADX INFO: renamed from: bv, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3221bv {
    public final int a;
    public final int b;
    public final int c;

    public C3221bv(int i, int i2, int i3) {
        this.a = i;
        this.b = i2;
        this.c = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3221bv)) {
            return false;
        }
        C3221bv c3221bv = (C3221bv) obj;
        return this.a == c3221bv.a && this.b == c3221bv.b && this.c == c3221bv.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + AbstractC0707Gu0.q(this.b, Integer.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Batch(week=");
        sb.append(this.a);
        sb.append(", firstDay=");
        sb.append(this.b);
        sb.append(", days=");
        return AbstractC3708dj.l(sb, this.c, ")");
    }
}
