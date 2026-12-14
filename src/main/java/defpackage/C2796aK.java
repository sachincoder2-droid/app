package defpackage;

/* JADX INFO: renamed from: aK, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2796aK {
    public final long a;
    public final String b;
    public final String c;
    public final boolean d;
    public final int e;
    public final int f;
    public final String g;

    public C2796aK(long j, String str, String str2, boolean z, int i, int i2, String str3) {
        this.a = j;
        this.b = str;
        this.c = str2;
        this.d = z;
        this.e = i;
        this.f = i2;
        this.g = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2796aK)) {
            return false;
        }
        C2796aK c2796aK = (C2796aK) obj;
        return this.a == c2796aK.a && AbstractC2894ag3.b(this.b, c2796aK.b) && AbstractC2894ag3.b(this.c, c2796aK.c) && this.d == c2796aK.d && this.e == c2796aK.e && this.f == c2796aK.f && AbstractC2894ag3.b(this.g, c2796aK.g);
    }

    public final int hashCode() {
        return this.g.hashCode() + AbstractC0707Gu0.q(this.f, AbstractC0707Gu0.q(this.e, AbstractC7055qD2.i(AbstractC9355yo2.d(AbstractC9355yo2.d(Long.hashCode(this.a) * 31, this.b, 31), this.c, 31), 31, this.d), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Revision(at=");
        sb.append(this.a);
        sb.append(", request=");
        sb.append(this.b);
        sb.append(", summary=");
        sb.append(this.c);
        sb.append(", ok=");
        sb.append(this.d);
        sb.append(", filesTouched=");
        sb.append(this.e);
        sb.append(", turns=");
        sb.append(this.f);
        sb.append(", brainNote=");
        return NK.h(sb, this.g, ")");
    }
}
