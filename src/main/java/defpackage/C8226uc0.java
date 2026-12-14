package defpackage;

/* JADX INFO: renamed from: uc0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8226uc0 {
    public final String a;
    public final String b;
    public final int c;
    public final int d;
    public final long e;
    public final int f;

    public C8226uc0(int i, int i2, int i3, long j, String str, String str2) {
        this.a = str;
        this.b = str2;
        this.c = i;
        this.d = i2;
        this.e = j;
        this.f = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8226uc0)) {
            return false;
        }
        C8226uc0 c8226uc0 = (C8226uc0) obj;
        return AbstractC2894ag3.b(this.a, c8226uc0.a) && AbstractC2894ag3.b(this.b, c8226uc0.b) && this.c == c8226uc0.c && this.d == c8226uc0.d && this.e == c8226uc0.e && this.f == c8226uc0.f;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f) + PU1.b(this.e, AbstractC0707Gu0.q(this.d, AbstractC0707Gu0.q(this.c, AbstractC9355yo2.d(this.a.hashCode() * 31, this.b, 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FetchFacts(requestedUrl=");
        sb.append(this.a);
        sb.append(", finalUrl=");
        sb.append(this.b);
        sb.append(", status=");
        sb.append(this.c);
        sb.append(", bytes=");
        sb.append(this.d);
        sb.append(", millis=");
        sb.append(this.e);
        sb.append(", redirects=");
        return AbstractC3708dj.l(sb, this.f, ")");
    }
}
