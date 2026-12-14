package defpackage;

/* JADX INFO: renamed from: lS1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5774lS1 {
    public final int a;
    public final int b;
    public final int c;
    public final int d;

    public C5774lS1(int i, int i2, int i3, int i4) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5774lS1)) {
            return false;
        }
        C5774lS1 c5774lS1 = (C5774lS1) obj;
        return this.a == c5774lS1.a && this.b == c5774lS1.b && this.c == c5774lS1.c && this.d == c5774lS1.d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.d) + AbstractC0707Gu0.q(this.c, AbstractC0707Gu0.q(this.b, Integer.hashCode(this.a) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Quota(dayUsed=");
        sb.append(this.a);
        sb.append(", dayLimit=");
        sb.append(this.b);
        sb.append(", weekUsed=");
        sb.append(this.c);
        sb.append(", weekLimit=");
        return AbstractC3708dj.l(sb, this.d, ")");
    }
}
