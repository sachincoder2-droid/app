package defpackage;

/* JADX INFO: renamed from: Ln0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1199Ln0 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final long e;
    public final long f;
    public final String g;
    public final String h;
    public final float i;
    public final float j;
    public final int k;
    public final String l;

    public C1199Ln0(String str, String str2, String str3, String str4, long j, long j2, String str5, String str6, float f, float f2, int i, String str7) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = j;
        this.f = j2;
        this.g = str5;
        this.h = str6;
        this.i = f;
        this.j = f2;
        this.k = i;
        this.l = str7;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1199Ln0)) {
            return false;
        }
        C1199Ln0 c1199Ln0 = (C1199Ln0) obj;
        return AbstractC2894ag3.b(this.a, c1199Ln0.a) && AbstractC2894ag3.b(this.b, c1199Ln0.b) && AbstractC2894ag3.b(this.c, c1199Ln0.c) && AbstractC2894ag3.b(this.d, c1199Ln0.d) && this.e == c1199Ln0.e && this.f == c1199Ln0.f && AbstractC2894ag3.b(this.g, c1199Ln0.g) && AbstractC2894ag3.b(this.h, c1199Ln0.h) && Float.compare(this.i, c1199Ln0.i) == 0 && Float.compare(this.j, c1199Ln0.j) == 0 && this.k == c1199Ln0.k && AbstractC2894ag3.b(this.l, c1199Ln0.l);
    }

    public final int hashCode() {
        return this.l.hashCode() + AbstractC0707Gu0.q(this.k, AbstractC1258Mc0.g(this.j, AbstractC1258Mc0.g(this.i, AbstractC9355yo2.d(AbstractC9355yo2.d(PU1.b(this.f, PU1.b(this.e, AbstractC9355yo2.d(AbstractC9355yo2.d(AbstractC9355yo2.d(this.a.hashCode() * 31, this.b, 31), this.c, 31), this.d, 31), 31), 31), this.g, 31), this.h, 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("GuardianModelInfo(id=");
        sb.append(this.a);
        sb.append(", label=");
        sb.append(this.b);
        sb.append(", file=");
        sb.append(this.c);
        sb.append(", cohort=");
        sb.append(this.d);
        sb.append(", bytes=");
        sb.append(this.e);
        sb.append(", cohortBytes=");
        sb.append(this.f);
        sb.append(", sha256=");
        sb.append(this.g);
        sb.append(", cohortSha256=");
        sb.append(this.h);
        sb.append(", logisticA=");
        sb.append(this.i);
        sb.append(", logisticB=");
        sb.append(this.j);
        sb.append(", windowSec=");
        sb.append(this.k);
        sb.append(", note=");
        return NK.h(sb, this.l, ")");
    }
}
