package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class RJ {
    public final String a;
    public final String b;
    public final int c;
    public final int d;

    public RJ(int i, int i2, String str, String str2) {
        this.a = str;
        this.b = str2;
        this.c = i;
        this.d = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RJ)) {
            return false;
        }
        RJ rj = (RJ) obj;
        return AbstractC2894ag3.b(this.a, rj.a) && AbstractC2894ag3.b(this.b, rj.b) && this.c == rj.c && this.d == rj.d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.d) + AbstractC0707Gu0.q(this.c, AbstractC9355yo2.d(this.a.hashCode() * 31, this.b, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Pending(path=");
        sb.append(this.a);
        sb.append(", text=");
        sb.append(this.b);
        sb.append(", parts=");
        sb.append(this.c);
        sb.append(", noGain=");
        return AbstractC3708dj.l(sb, this.d, ")");
    }
}
