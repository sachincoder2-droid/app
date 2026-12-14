package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class LK0 {
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;
    public final int g;
    public final int h;
    public final int i;
    public final int j;
    public final int k;
    public final int l;
    public final int m;

    public LK0(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = i5;
        this.f = i6;
        this.g = i7;
        this.h = i8;
        this.i = i9;
        this.j = i10;
        this.k = i11;
        this.l = i12;
        this.m = i13;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LK0)) {
            return false;
        }
        LK0 lk0 = (LK0) obj;
        return this.a == lk0.a && this.b == lk0.b && this.c == lk0.c && this.d == lk0.d && this.e == lk0.e && this.f == lk0.f && this.g == lk0.g && this.h == lk0.h && this.i == lk0.i && this.j == lk0.j && this.k == lk0.k && this.l == lk0.l && this.m == lk0.m;
    }

    public final int hashCode() {
        return Integer.hashCode(this.m) + AbstractC0707Gu0.q(this.l, AbstractC0707Gu0.q(this.k, AbstractC0707Gu0.q(this.j, AbstractC0707Gu0.q(this.i, AbstractC0707Gu0.q(this.h, AbstractC0707Gu0.q(this.g, AbstractC0707Gu0.q(this.f, AbstractC0707Gu0.q(this.e, AbstractC0707Gu0.q(this.d, AbstractC0707Gu0.q(this.c, AbstractC0707Gu0.q(this.b, Integer.hashCode(this.a) * 31, 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Rules(highAt=");
        sb.append(this.a);
        sb.append(", mediumAt=");
        sb.append(this.b);
        sb.append(", urgencyHigh=");
        sb.append(this.c);
        sb.append(", urgencyMedium=");
        sb.append(this.d);
        sb.append(", hasBudget=");
        sb.append(this.e);
        sb.append(", hasPhone=");
        sb.append(this.f);
        sb.append(", serviceMatches=");
        sb.append(this.g);
        sb.append(", referral=");
        sb.append(this.h);
        sb.append(", directMessage=");
        sb.append(this.i);
        sb.append(", otherSource=");
        sb.append(this.j);
        sb.append(", fresh=");
        sb.append(this.k);
        sb.append(", qualified=");
        sb.append(this.l);
        sb.append(", proposal=");
        return AbstractC3708dj.l(sb, this.m, ")");
    }
}
