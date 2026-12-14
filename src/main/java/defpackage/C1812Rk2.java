package defpackage;

import java.util.Set;

/* JADX INFO: renamed from: Rk2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1812Rk2 {
    public final String a;
    public final String b;
    public final int c;
    public final boolean d;
    public final boolean e;
    public final boolean f;
    public final boolean g;
    public final boolean h;
    public final boolean i;
    public final boolean j;
    public final String k;
    public final Set l;
    public final boolean m;

    public C1812Rk2(String str, String str2, int i, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, String str3, Set set, boolean z8) {
        this.a = str;
        this.b = str2;
        this.c = i;
        this.d = z;
        this.e = z2;
        this.f = z3;
        this.g = z4;
        this.h = z5;
        this.i = z6;
        this.j = z7;
        this.k = str3;
        this.l = set;
        this.m = z8;
    }

    public static C1812Rk2 a(C1812Rk2 c1812Rk2, String str, boolean z, int i) {
        return new C1812Rk2(c1812Rk2.a, (i & 2) != 0 ? c1812Rk2.b : str, c1812Rk2.c, c1812Rk2.d, c1812Rk2.e, c1812Rk2.f, c1812Rk2.g, c1812Rk2.h, c1812Rk2.i, c1812Rk2.j, c1812Rk2.k, c1812Rk2.l, z);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1812Rk2)) {
            return false;
        }
        C1812Rk2 c1812Rk2 = (C1812Rk2) obj;
        return AbstractC2894ag3.b(this.a, c1812Rk2.a) && AbstractC2894ag3.b(this.b, c1812Rk2.b) && this.c == c1812Rk2.c && this.d == c1812Rk2.d && this.e == c1812Rk2.e && this.f == c1812Rk2.f && this.g == c1812Rk2.g && this.h == c1812Rk2.h && this.i == c1812Rk2.i && this.j == c1812Rk2.j && AbstractC2894ag3.b(this.k, c1812Rk2.k) && AbstractC2894ag3.b(this.l, c1812Rk2.l) && this.m == c1812Rk2.m;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        int i = AbstractC7055qD2.i(AbstractC7055qD2.i(AbstractC7055qD2.i(AbstractC7055qD2.i(AbstractC7055qD2.i(AbstractC7055qD2.i(AbstractC7055qD2.i(AbstractC0707Gu0.q(this.c, (iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31), 31, this.d), 31, this.e), 31, this.f), 31, this.g), 31, this.h), 31, this.i), 31, this.j);
        String str2 = this.k;
        return Boolean.hashCode(this.m) + ((this.l.hashCode() + ((i + (str2 != null ? str2.hashCode() : 0)) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Input(said=");
        sb.append(this.a);
        sb.append(", afterLastCall=");
        sb.append(this.b);
        sb.append(", toolsRunning=");
        sb.append(this.c);
        sb.append(", confirmPending=");
        sb.append(this.d);
        sb.append(", usersTurn=");
        sb.append(this.e);
        sb.append(", nudgedThisTurn=");
        sb.append(this.f);
        sb.append(", backgroundJob=");
        sb.append(this.g);
        sb.append(", cut=");
        sb.append(this.h);
        sb.append(", agentic=");
        sb.append(this.i);
        sb.append(", wide=");
        sb.append(this.j);
        sb.append(", words=");
        sb.append(this.k);
        sb.append(", liveKinds=");
        sb.append(this.l);
        sb.append(", lookedThisTurn=");
        return PU1.e(sb, this.m, ")");
    }
}
