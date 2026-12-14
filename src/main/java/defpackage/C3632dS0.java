package defpackage;

import java.util.List;

/* JADX INFO: renamed from: dS0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3632dS0 {
    public final boolean a;
    public final FT0 b;
    public final boolean c;
    public final int d;
    public final int e;
    public final int f;
    public final long g;
    public final boolean h;
    public final List i;
    public final C8720wS0 j;
    public final long k;
    public final boolean l;
    public final GT0 m;
    public final long n;

    public C3632dS0(boolean z, FT0 ft0, boolean z2, int i, int i2, int i3, long j, boolean z3, List list, C8720wS0 c8720wS0, long j2, boolean z4, GT0 gt0, long j3) {
        this.a = z;
        this.b = ft0;
        this.c = z2;
        this.d = i;
        this.e = i2;
        this.f = i3;
        this.g = j;
        this.h = z3;
        this.i = list;
        this.j = c8720wS0;
        this.k = j2;
        this.l = z4;
        this.m = gt0;
        this.n = j3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3632dS0)) {
            return false;
        }
        C3632dS0 c3632dS0 = (C3632dS0) obj;
        return this.a == c3632dS0.a && AbstractC2894ag3.b(this.b, c3632dS0.b) && this.c == c3632dS0.c && this.d == c3632dS0.d && this.e == c3632dS0.e && this.f == c3632dS0.f && this.g == c3632dS0.g && this.h == c3632dS0.h && AbstractC2894ag3.b(this.i, c3632dS0.i) && AbstractC2894ag3.b(this.j, c3632dS0.j) && this.k == c3632dS0.k && this.l == c3632dS0.l && AbstractC2894ag3.b(this.m, c3632dS0.m) && this.n == c3632dS0.n;
    }

    public final int hashCode() {
        int iHashCode = Boolean.hashCode(this.a) * 31;
        FT0 ft0 = this.b;
        int iE = AbstractC9355yo2.e(this.i, AbstractC7055qD2.i(PU1.b(this.g, AbstractC0707Gu0.q(this.f, AbstractC0707Gu0.q(this.e, AbstractC0707Gu0.q(this.d, AbstractC7055qD2.i((iHashCode + (ft0 == null ? 0 : ft0.hashCode())) * 31, 31, this.c), 31), 31), 31), 31), 31, this.h), 31);
        C8720wS0 c8720wS0 = this.j;
        return Long.hashCode(this.n) + ((this.m.hashCode() + AbstractC7055qD2.i(PU1.b(this.k, (iE + (c8720wS0 != null ? c8720wS0.hashCode() : 0)) * 31, 31), 31, this.l)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Snapshot(loaded=");
        sb.append(this.a);
        sb.append(", game=");
        sb.append(this.b);
        sb.append(", active=");
        sb.append(this.c);
        sb.append(", human=");
        sb.append(this.d);
        sb.append(", dice=");
        sb.append(this.e);
        sb.append(", diceSeat=");
        sb.append(this.f);
        sb.append(", diceId=");
        sb.append(this.g);
        sb.append(", awaitingMove=");
        sb.append(this.h);
        sb.append(", legal=");
        sb.append(this.i);
        sb.append(", last=");
        sb.append(this.j);
        sb.append(", lastId=");
        sb.append(this.k);
        sb.append(", busy=");
        sb.append(this.l);
        sb.append(", stats=");
        sb.append(this.m);
        sb.append(", version=");
        return AbstractC3708dj.i(this.n, ")", sb);
    }
}
