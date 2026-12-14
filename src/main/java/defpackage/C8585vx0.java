package defpackage;

/* JADX INFO: renamed from: vx0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8585vx0 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final int e;
    public final int f;
    public final String g;
    public final long h;
    public final long i;
    public final String j;
    public final String k;

    public C8585vx0(String str, String str2, String str3, String str4, int i, int i2, String str5, long j, long j2, String str6, String str7) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = i;
        this.f = i2;
        this.g = str5;
        this.h = j;
        this.i = j2;
        this.j = str6;
        this.k = str7;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8585vx0)) {
            return false;
        }
        C8585vx0 c8585vx0 = (C8585vx0) obj;
        return AbstractC2894ag3.b(this.a, c8585vx0.a) && AbstractC2894ag3.b(this.b, c8585vx0.b) && AbstractC2894ag3.b(this.c, c8585vx0.c) && AbstractC2894ag3.b(this.d, c8585vx0.d) && this.e == c8585vx0.e && this.f == c8585vx0.f && AbstractC2894ag3.b(this.g, c8585vx0.g) && this.h == c8585vx0.h && this.i == c8585vx0.i && AbstractC2894ag3.b(this.j, c8585vx0.j) && AbstractC2894ag3.b(this.k, c8585vx0.k);
    }

    public final int hashCode() {
        return this.k.hashCode() + AbstractC9355yo2.d(PU1.b(this.i, PU1.b(this.h, AbstractC9355yo2.d(AbstractC0707Gu0.q(this.f, AbstractC0707Gu0.q(this.e, AbstractC9355yo2.d(AbstractC9355yo2.d(AbstractC9355yo2.d(this.a.hashCode() * 31, this.b, 31), this.c, 31), this.d, 31), 31), 31), this.g, 31), 31), 31), this.j, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Row(id=");
        sb.append(this.a);
        sb.append(", location=");
        sb.append(this.b);
        sb.append(", prompt=");
        sb.append(this.c);
        sb.append(", sizeLabel=");
        sb.append(this.d);
        sb.append(", width=");
        sb.append(this.e);
        sb.append(", height=");
        sb.append(this.f);
        sb.append(", source=");
        sb.append(this.g);
        sb.append(", createdAt=");
        sb.append(this.h);
        sb.append(", expiresAt=");
        sb.append(this.i);
        sb.append(", relayId=");
        sb.append(this.j);
        sb.append(", requestId=");
        return NK.h(sb, this.k, ")");
    }
}
