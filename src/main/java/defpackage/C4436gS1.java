package defpackage;

/* JADX INFO: renamed from: gS1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4436gS1 extends AbstractC5506kS1 {
    public final String a;
    public final int b;
    public final int c;

    public C4436gS1(String str, int i, int i2) {
        this.a = str;
        this.b = i;
        this.c = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4436gS1)) {
            return false;
        }
        C4436gS1 c4436gS1 = (C4436gS1) obj;
        return AbstractC2894ag3.b(this.a, c4436gS1.a) && this.b == c4436gS1.b && this.c == c4436gS1.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + AbstractC0707Gu0.q(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Refused(why=");
        sb.append(this.a);
        sb.append(", premiumLeft=");
        sb.append(this.b);
        sb.append(", premiumWeekLimit=");
        return AbstractC3708dj.l(sb, this.c, ")");
    }
}
