package defpackage;

/* JADX INFO: renamed from: Kw, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1130Kw extends Jf3 {
    public final String a;
    public final String b;
    public final String c;
    public final long d;
    public final long e;
    public final boolean f;
    public final int g;

    public C1130Kw(String str, String str2, String str3, long j, long j2, boolean z, int i) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = j;
        this.e = j2;
        this.f = z;
        this.g = i;
    }

    public static C1130Kw e(C1130Kw c1130Kw, long j, boolean z, int i, int i2) {
        String str = c1130Kw.a;
        String str2 = c1130Kw.b;
        String str3 = c1130Kw.c;
        long j2 = c1130Kw.d;
        if ((i2 & 16) != 0) {
            j = c1130Kw.e;
        }
        long j3 = j;
        if ((i2 & 32) != 0) {
            z = c1130Kw.f;
        }
        boolean z2 = z;
        if ((i2 & 64) != 0) {
            i = c1130Kw.g;
        }
        c1130Kw.getClass();
        return new C1130Kw(str, str2, str3, j2, j3, z2, i);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1130Kw)) {
            return false;
        }
        C1130Kw c1130Kw = (C1130Kw) obj;
        return AbstractC2894ag3.b(this.a, c1130Kw.a) && AbstractC2894ag3.b(this.b, c1130Kw.b) && AbstractC2894ag3.b(this.c, c1130Kw.c) && this.d == c1130Kw.d && this.e == c1130Kw.e && this.f == c1130Kw.f && this.g == c1130Kw.g;
    }

    public final int hashCode() {
        return Integer.hashCode(this.g) + AbstractC7055qD2.i(PU1.b(this.e, PU1.b(this.d, AbstractC9355yo2.d(AbstractC9355yo2.d(this.a.hashCode() * 31, this.b, 31), this.c, 31), 31), 31), 31, this.f);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Inviting(callId=");
        sb.append(this.a);
        sb.append(", mode=");
        sb.append(this.b);
        sb.append(", platform=");
        sb.append(this.c);
        sb.append(", startedAt=");
        sb.append(this.d);
        sb.append(", lastInviteAt=");
        sb.append(this.e);
        sb.append(", waiting=");
        sb.append(this.f);
        sb.append(", etaSec=");
        return AbstractC3708dj.l(sb, this.g, ")");
    }
}
