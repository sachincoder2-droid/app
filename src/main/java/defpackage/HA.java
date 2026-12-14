package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class HA {
    public final C6879pa2 a;
    public final C6879pa2 b;
    public final int c;
    public final C7414ra2 d;
    public final int e;
    public final int f;
    public final int g;

    public HA(C6879pa2 c6879pa2, C6879pa2 c6879pa3, int i, C7414ra2 c7414ra2, int i2, int i3, int i4) {
        this.a = c6879pa2;
        this.b = c6879pa3;
        this.c = i;
        this.d = c7414ra2;
        this.e = i2;
        this.f = i3;
        this.g = i4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HA)) {
            return false;
        }
        HA ha = (HA) obj;
        return AbstractC2894ag3.b(this.a, ha.a) && AbstractC2894ag3.b(this.b, ha.b) && this.c == ha.c && AbstractC2894ag3.b(this.d, ha.d) && this.e == ha.e && this.f == ha.f && this.g == ha.g;
    }

    public final int hashCode() {
        int iQ = AbstractC0707Gu0.q(this.c, (this.b.hashCode() + (this.a.hashCode() * 31)) * 31, 31);
        C7414ra2 c7414ra2 = this.d;
        return Integer.hashCode(this.g) + AbstractC0707Gu0.q(this.f, AbstractC0707Gu0.q(this.e, (iQ + (c7414ra2 == null ? 0 : c7414ra2.hashCode())) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Choice(shot=");
        sb.append(this.a);
        sb.append(", planned=");
        sb.append(this.b);
        sb.append(", score=");
        sb.append(this.c);
        sb.append(", report=");
        sb.append(this.d);
        sb.append(", target=");
        sb.append(this.e);
        sb.append(", pocket=");
        sb.append(this.f);
        sb.append(", tried=");
        return AbstractC3708dj.l(sb, this.g, ")");
    }
}
