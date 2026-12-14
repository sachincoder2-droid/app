package defpackage;

/* JADX INFO: renamed from: qx0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7246qx0 {
    public final String a;
    public final String b;
    public final int c;
    public final int d;
    public final String e;
    public final String f;
    public final String g;
    public final long h;

    public /* synthetic */ C7246qx0(int i, int i2, String str, String str2, String str3) {
        this(str, str2, i, i2, str3, "", "", 0L);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7246qx0)) {
            return false;
        }
        C7246qx0 c7246qx0 = (C7246qx0) obj;
        return AbstractC2894ag3.b(this.a, c7246qx0.a) && AbstractC2894ag3.b(this.b, c7246qx0.b) && this.c == c7246qx0.c && this.d == c7246qx0.d && AbstractC2894ag3.b(this.e, c7246qx0.e) && AbstractC2894ag3.b(this.f, c7246qx0.f) && AbstractC2894ag3.b(this.g, c7246qx0.g) && this.h == c7246qx0.h;
    }

    public final int hashCode() {
        return Long.hashCode(this.h) + AbstractC9355yo2.d(AbstractC9355yo2.d(AbstractC9355yo2.d(AbstractC0707Gu0.q(this.d, AbstractC0707Gu0.q(this.c, AbstractC9355yo2.d(this.a.hashCode() * 31, this.b, 31), 31), 31), this.e, 31), this.f, 31), this.g, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Made(prompt=");
        sb.append(this.a);
        sb.append(", sizeLabel=");
        sb.append(this.b);
        sb.append(", width=");
        sb.append(this.c);
        sb.append(", height=");
        sb.append(this.d);
        sb.append(", source=");
        sb.append(this.e);
        sb.append(", relayId=");
        sb.append(this.f);
        sb.append(", requestId=");
        sb.append(this.g);
        sb.append(", relayExpiresAt=");
        return AbstractC3708dj.i(this.h, ")", sb);
    }

    public C7246qx0(String str, String str2, int i, int i2, String str3, String str4, String str5, long j) {
        this.a = str;
        this.b = str2;
        this.c = i;
        this.d = i2;
        this.e = str3;
        this.f = str4;
        this.g = str5;
        this.h = j;
    }
}
