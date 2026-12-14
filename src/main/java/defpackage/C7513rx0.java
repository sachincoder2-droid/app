package defpackage;

/* JADX INFO: renamed from: rx0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7513rx0 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final int e;
    public final int f;
    public final long g;
    public final EnumC8049tx0 h;

    public C7513rx0(String str, String str2, String str3, String str4, int i, int i2, long j, EnumC8049tx0 enumC8049tx0) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = i;
        this.f = i2;
        this.g = j;
        this.h = enumC8049tx0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7513rx0)) {
            return false;
        }
        C7513rx0 c7513rx0 = (C7513rx0) obj;
        return AbstractC2894ag3.b(this.a, c7513rx0.a) && AbstractC2894ag3.b(this.b, c7513rx0.b) && AbstractC2894ag3.b(this.c, c7513rx0.c) && AbstractC2894ag3.b(this.d, c7513rx0.d) && this.e == c7513rx0.e && this.f == c7513rx0.f && this.g == c7513rx0.g && this.h == c7513rx0.h;
    }

    public final int hashCode() {
        return this.h.hashCode() + PU1.b(this.g, AbstractC0707Gu0.q(this.f, AbstractC0707Gu0.q(this.e, AbstractC9355yo2.d(AbstractC9355yo2.d(AbstractC9355yo2.d(this.a.hashCode() * 31, this.b, 31), this.c, 31), this.d, 31), 31), 31), 31);
    }

    public final String toString() {
        return "Pending(requestId=" + this.a + ", prompt=" + this.b + ", aspect=" + this.c + ", sizeLabel=" + this.d + ", width=" + this.e + ", height=" + this.f + ", createdAt=" + this.g + ", state=" + this.h + ")";
    }

    public /* synthetic */ C7513rx0(String str, String str2, String str3, String str4, int i, int i2, long j) {
        this(str, str2, str3, str4, i, i2, j, EnumC8049tx0.SENT);
    }
}
