package defpackage;

/* JADX INFO: renamed from: rr1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7490rr1 {
    public final String a;
    public final int b;
    public final boolean c;
    public final double d;
    public final long e;
    public final long f;
    public final long g;
    public final String h;

    public C7490rr1(String str, int i, boolean z, double d, long j, long j2, long j3, String str2) {
        this.a = str;
        this.b = i;
        this.c = z;
        this.d = d;
        this.e = j;
        this.f = j2;
        this.g = j3;
        this.h = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7490rr1)) {
            return false;
        }
        C7490rr1 c7490rr1 = (C7490rr1) obj;
        return AbstractC2894ag3.b(this.a, c7490rr1.a) && this.b == c7490rr1.b && this.c == c7490rr1.c && Double.compare(this.d, c7490rr1.d) == 0 && this.e == c7490rr1.e && this.f == c7490rr1.f && this.g == c7490rr1.g && AbstractC2894ag3.b(this.h, c7490rr1.h);
    }

    public final int hashCode() {
        return this.h.hashCode() + PU1.b(this.g, PU1.b(this.f, PU1.b(this.e, AbstractC7055qD2.h(this.d, AbstractC7055qD2.i(AbstractC0707Gu0.q(this.b, this.a.hashCode() * 31, 31), 31, this.c), 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Remembered(fingerprint=");
        sb.append(this.a);
        sb.append(", appVersion=");
        sb.append(this.b);
        sb.append(", usable=");
        sb.append(this.c);
        sb.append(", rtf=");
        sb.append(this.d);
        sb.append(", firstAudioMs=");
        sb.append(this.e);
        sb.append(", at=");
        sb.append(this.f);
        sb.append(", loadMs=");
        sb.append(this.g);
        sb.append(", from=");
        return NK.h(sb, this.h, ")");
    }
}
