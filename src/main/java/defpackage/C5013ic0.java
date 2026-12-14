package defpackage;

/* JADX INFO: renamed from: ic0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5013ic0 {
    public final long a;
    public final String b;
    public final String c;
    public final int d;
    public final boolean e;
    public final boolean f;
    public final boolean g;
    public final boolean h;

    public C5013ic0(long j, String str, String str2, int i, boolean z, boolean z2, boolean z3, boolean z4) {
        this.a = j;
        this.b = str;
        this.c = str2;
        this.d = i;
        this.e = z;
        this.f = z2;
        this.g = z3;
        this.h = z4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5013ic0)) {
            return false;
        }
        C5013ic0 c5013ic0 = (C5013ic0) obj;
        return this.a == c5013ic0.a && AbstractC2894ag3.b(this.b, c5013ic0.b) && AbstractC2894ag3.b(this.c, c5013ic0.c) && this.d == c5013ic0.d && this.e == c5013ic0.e && this.f == c5013ic0.f && this.g == c5013ic0.g && this.h == c5013ic0.h;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.h) + AbstractC7055qD2.i(AbstractC7055qD2.i(AbstractC7055qD2.i(AbstractC0707Gu0.q(this.d, AbstractC9355yo2.d(AbstractC9355yo2.d(Long.hashCode(this.a) * 31, this.b, 31), this.c, 31), 31), 31, this.e), 31, this.f), 31, this.g);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Favorite(id=");
        sb.append(this.a);
        sb.append(", name=");
        sb.append(this.b);
        sb.append(", number=");
        sb.append(this.c);
        sb.append(", priority=");
        sb.append(this.d);
        sb.append(", isSos=");
        sb.append(this.e);
        sb.append(", sms=");
        sb.append(this.f);
        sb.append(", whatsapp=");
        sb.append(this.g);
        sb.append(", call=");
        return PU1.e(sb, this.h, ")");
    }
}
