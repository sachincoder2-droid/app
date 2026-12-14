package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class MA {
    public final boolean a;
    public final C8387vC b;
    public final int c;
    public final EnumC4366gB d;
    public final boolean e;
    public final C6879pa2 f;
    public final C6879pa2 g;
    public final int h;
    public final C7147qa2 i;
    public final int j;
    public final int k;
    public final long l;

    public MA(boolean z, C8387vC c8387vC, int i, EnumC4366gB enumC4366gB, boolean z2, C6879pa2 c6879pa2, C6879pa2 c6879pa3, int i2, C7147qa2 c7147qa2, int i3, int i4, long j) {
        this.a = z;
        this.b = c8387vC;
        this.c = i;
        this.d = enumC4366gB;
        this.e = z2;
        this.f = c6879pa2;
        this.g = c6879pa3;
        this.h = i2;
        this.i = c7147qa2;
        this.j = i3;
        this.k = i4;
        this.l = j;
    }

    public final boolean a() {
        C8387vC c8387vC = this.b;
        return (c8387vC == null || c8387vC.b() || c8387vC.f != this.c || this.e || this.f != null) ? false : true;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MA)) {
            return false;
        }
        MA ma = (MA) obj;
        return this.a == ma.a && AbstractC2894ag3.b(this.b, ma.b) && this.c == ma.c && this.d == ma.d && this.e == ma.e && AbstractC2894ag3.b(this.f, ma.f) && AbstractC2894ag3.b(this.g, ma.g) && this.h == ma.h && AbstractC2894ag3.b(this.i, ma.i) && this.j == ma.j && this.k == ma.k && this.l == ma.l;
    }

    public final int hashCode() {
        int iHashCode = Boolean.hashCode(this.a) * 31;
        C8387vC c8387vC = this.b;
        int i = AbstractC7055qD2.i((this.d.hashCode() + AbstractC0707Gu0.q(this.c, (iHashCode + (c8387vC == null ? 0 : c8387vC.hashCode())) * 31, 31)) * 31, 31, this.e);
        C6879pa2 c6879pa2 = this.f;
        int iHashCode2 = (i + (c6879pa2 == null ? 0 : c6879pa2.hashCode())) * 31;
        C6879pa2 c6879pa3 = this.g;
        int iQ = AbstractC0707Gu0.q(this.h, (iHashCode2 + (c6879pa3 == null ? 0 : c6879pa3.hashCode())) * 31, 31);
        C7147qa2 c7147qa2 = this.i;
        return Long.hashCode(this.l) + AbstractC0707Gu0.q(this.k, AbstractC0707Gu0.q(this.j, (iQ + (c7147qa2 != null ? c7147qa2.hashCode() : 0)) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Snapshot(loaded=");
        sb.append(this.a);
        sb.append(", state=");
        sb.append(this.b);
        sb.append(", mySeat=");
        sb.append(this.c);
        sb.append(", level=");
        sb.append(this.d);
        sb.append(", thinking=");
        sb.append(this.e);
        sb.append(", herAim=");
        sb.append(this.f);
        sb.append(", suggestion=");
        sb.append(this.g);
        sb.append(", suggestionAt=");
        sb.append(this.h);
        sb.append(", anim=");
        sb.append(this.i);
        sb.append(", wins=");
        sb.append(this.j);
        sb.append(", losses=");
        sb.append(this.k);
        sb.append(", version=");
        return AbstractC3708dj.i(this.l, ")", sb);
    }
}
