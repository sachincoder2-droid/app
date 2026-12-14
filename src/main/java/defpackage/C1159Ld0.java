package defpackage;

import java.util.List;

/* JADX INFO: renamed from: Ld0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1159Ld0 {
    public final long a;
    public final String b;
    public final List c;
    public final String d;
    public final String e;
    public final String f;
    public final long g;
    public final int h;
    public final int i;
    public final int j;
    public final int k;

    public C1159Ld0(long j, String str, List list, String str2, String str3, String str4, long j2, int i, int i2, int i3, int i4) {
        this.a = j;
        this.b = str;
        this.c = list;
        this.d = str2;
        this.e = str3;
        this.f = str4;
        this.g = j2;
        this.h = i;
        this.i = i2;
        this.j = i3;
        this.k = i4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1159Ld0)) {
            return false;
        }
        C1159Ld0 c1159Ld0 = (C1159Ld0) obj;
        return this.a == c1159Ld0.a && AbstractC2894ag3.b(this.b, c1159Ld0.b) && AbstractC2894ag3.b(this.c, c1159Ld0.c) && AbstractC2894ag3.b(this.d, c1159Ld0.d) && AbstractC2894ag3.b(this.e, c1159Ld0.e) && AbstractC2894ag3.b(this.f, c1159Ld0.f) && this.g == c1159Ld0.g && this.h == c1159Ld0.h && this.i == c1159Ld0.i && this.j == c1159Ld0.j && this.k == c1159Ld0.k;
    }

    public final int hashCode() {
        return Integer.hashCode(this.k) + AbstractC0707Gu0.q(this.j, AbstractC0707Gu0.q(this.i, AbstractC0707Gu0.q(this.h, PU1.b(this.g, AbstractC9355yo2.d(AbstractC9355yo2.d(AbstractC9355yo2.d(AbstractC9355yo2.e(this.c, AbstractC9355yo2.d(Long.hashCode(this.a) * 31, this.b, 31), 31), this.d, 31), this.e, 31), this.f, 31), 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FinishedGame(id=");
        sb.append(this.a);
        sb.append(", pgn=");
        sb.append(this.b);
        sb.append(", moves=");
        sb.append(this.c);
        sb.append(", startFen=");
        sb.append(this.d);
        sb.append(", result=");
        sb.append(this.e);
        sb.append(", status=");
        sb.append(this.f);
        sb.append(", endedAt=");
        sb.append(this.g);
        sb.append(", userColour=");
        sb.append(this.h);
        sb.append(", herElo=");
        sb.append(this.i);
        sb.append(", ratingBefore=");
        sb.append(this.j);
        sb.append(", ratingAfter=");
        return AbstractC3708dj.l(sb, this.k, ")");
    }
}
