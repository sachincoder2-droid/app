package defpackage;

/* JADX INFO: renamed from: jy2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5376jy2 {
    public final String a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;

    public C5376jy2(int i, int i2, String str, int i3, int i4, int i5) {
        this.a = str;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = i4;
        this.f = i5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5376jy2)) {
            return false;
        }
        C5376jy2 c5376jy2 = (C5376jy2) obj;
        return AbstractC2894ag3.b(this.a, c5376jy2.a) && this.b == c5376jy2.b && this.c == c5376jy2.c && this.d == c5376jy2.d && this.e == c5376jy2.e && this.f == c5376jy2.f;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f) + AbstractC0707Gu0.q(this.e, AbstractC0707Gu0.q(this.d, AbstractC0707Gu0.q(this.c, AbstractC0707Gu0.q(this.b, this.a.hashCode() * 31, 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Page(text=");
        sb.append(this.a);
        sb.append(", index=");
        sb.append(this.b);
        sb.append(", total=");
        sb.append(this.c);
        sb.append(", fromLine=");
        sb.append(this.d);
        sb.append(", toLine=");
        sb.append(this.e);
        sb.append(", totalLines=");
        return AbstractC3708dj.l(sb, this.f, ")");
    }
}
