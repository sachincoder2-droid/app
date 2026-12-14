package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class F91 {
    public final String a;
    public final String b;
    public final String c;
    public final int d;
    public final int e;
    public final long f;
    public final long g;
    public final long h;
    public final long i;
    public final long j;
    public final long k;
    public final long l;
    public final long m;
    public final long n;
    public final long o;
    public final long p;
    public final long q;
    public final long r;
    public final long s;
    public final boolean t;

    public F91(String str, String str2, String str3, int i, int i2, long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10, long j11, long j12, long j13, long j14, boolean z) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = i;
        this.e = i2;
        this.f = j;
        this.g = j2;
        this.h = j3;
        this.i = j4;
        this.j = j5;
        this.k = j6;
        this.l = j7;
        this.m = j8;
        this.n = j9;
        this.o = j10;
        this.p = j11;
        this.q = j12;
        this.r = j13;
        this.s = j14;
        this.t = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof F91)) {
            return false;
        }
        F91 f91 = (F91) obj;
        return AbstractC2894ag3.b(this.a, f91.a) && AbstractC2894ag3.b(this.b, f91.b) && AbstractC2894ag3.b(this.c, f91.c) && this.d == f91.d && this.e == f91.e && C8427vM.c(this.f, f91.f) && C8427vM.c(this.g, f91.g) && C8427vM.c(this.h, f91.h) && C8427vM.c(this.i, f91.i) && C8427vM.c(this.j, f91.j) && C8427vM.c(this.k, f91.k) && C8427vM.c(this.l, f91.l) && C8427vM.c(this.m, f91.m) && C8427vM.c(this.n, f91.n) && C8427vM.c(this.o, f91.o) && C8427vM.c(this.p, f91.p) && C8427vM.c(this.q, f91.q) && C8427vM.c(this.r, f91.r) && C8427vM.c(this.s, f91.s) && this.t == f91.t;
    }

    public final int hashCode() {
        int iQ = AbstractC0707Gu0.q(this.e, AbstractC0707Gu0.q(this.d, AbstractC9355yo2.d(AbstractC9355yo2.d(this.a.hashCode() * 31, this.b, 31), this.c, 31), 31), 31);
        int i = C8427vM.i;
        return Boolean.hashCode(this.t) + PU1.b(this.s, PU1.b(this.r, PU1.b(this.q, PU1.b(this.p, PU1.b(this.o, PU1.b(this.n, PU1.b(this.m, PU1.b(this.l, PU1.b(this.k, PU1.b(this.j, PU1.b(this.i, PU1.b(this.h, PU1.b(this.g, PU1.b(this.f, iQ, 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31);
    }

    public final String toString() {
        String strI = C8427vM.i(this.f);
        String strI2 = C8427vM.i(this.g);
        String strI3 = C8427vM.i(this.h);
        String strI4 = C8427vM.i(this.i);
        String strI5 = C8427vM.i(this.j);
        String strI6 = C8427vM.i(this.k);
        String strI7 = C8427vM.i(this.l);
        String strI8 = C8427vM.i(this.m);
        String strI9 = C8427vM.i(this.n);
        String strI10 = C8427vM.i(this.o);
        String strI11 = C8427vM.i(this.p);
        String strI12 = C8427vM.i(this.q);
        String strI13 = C8427vM.i(this.r);
        String strI14 = C8427vM.i(this.s);
        StringBuilder sb = new StringBuilder("MayaPalette(key=");
        sb.append(this.a);
        sb.append(", label=");
        sb.append(this.b);
        sb.append(", blurb=");
        sb.append(this.c);
        sb.append(", labelRes=");
        sb.append(this.d);
        sb.append(", blurbRes=");
        AbstractC0094Ax.s(this.e, ", background=", strI, ", backgroundAlt=", sb);
        AbstractC0707Gu0.p(sb, strI2, ", surface=", strI3, ", elevated=");
        AbstractC0707Gu0.p(sb, strI4, ", border=", strI5, ", primary=");
        AbstractC0707Gu0.p(sb, strI6, ", secondary=", strI7, ", warning=");
        AbstractC0707Gu0.p(sb, strI8, ", success=", strI9, ", error=");
        AbstractC0707Gu0.p(sb, strI10, ", textPrimary=", strI11, ", textSecondary=");
        AbstractC0707Gu0.p(sb, strI12, ", disabled=", strI13, ", backgroundEnd=");
        sb.append(strI14);
        sb.append(", isLight=");
        return PU1.e(sb, this.t, ")");
    }
}
