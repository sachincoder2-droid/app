package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class JJ2 {
    public final long a;
    public final String b;
    public final String c;
    public final String d;
    public final long e;
    public final int f;
    public final String g;
    public final int h;

    public JJ2(long j, String str, String str2, String str3, long j2, int i, String str4, int i2) {
        this.a = j;
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = j2;
        this.f = i;
        this.g = str4;
        this.h = i2;
    }

    public static JJ2 a(JJ2 jj2, String str, int i, int i2) {
        long j = jj2.a;
        String str2 = jj2.b;
        String str3 = jj2.c;
        if ((i2 & 8) != 0) {
            str = jj2.d;
        }
        String str4 = str;
        long j2 = jj2.e;
        int i3 = jj2.f;
        String str5 = jj2.g;
        if ((i2 & 128) != 0) {
            i = jj2.h;
        }
        jj2.getClass();
        return new JJ2(j, str2, str3, str4, j2, i3, str5, i);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof JJ2)) {
            return false;
        }
        JJ2 jj2 = (JJ2) obj;
        return this.a == jj2.a && AbstractC2894ag3.b(this.b, jj2.b) && AbstractC2894ag3.b(this.c, jj2.c) && AbstractC2894ag3.b(this.d, jj2.d) && this.e == jj2.e && this.f == jj2.f && AbstractC2894ag3.b(this.g, jj2.g) && this.h == jj2.h;
    }

    public final int hashCode() {
        return Integer.hashCode(this.h) + AbstractC9355yo2.d(AbstractC0707Gu0.q(this.f, PU1.b(this.e, AbstractC9355yo2.d(AbstractC9355yo2.d(AbstractC9355yo2.d(Long.hashCode(this.a) * 31, this.b, 31), this.c, 31), this.d, 31), 31), 31), this.g, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Doc(id=");
        sb.append(this.a);
        sb.append(", name=");
        sb.append(this.b);
        sb.append(", mime=");
        sb.append(this.c);
        sb.append(", file=");
        sb.append(this.d);
        sb.append(", addedAt=");
        sb.append(this.e);
        sb.append(", chars=");
        sb.append(this.f);
        sb.append(", about=");
        sb.append(this.g);
        sb.append(", fields=");
        return AbstractC3708dj.l(sb, this.h, ")");
    }
}
