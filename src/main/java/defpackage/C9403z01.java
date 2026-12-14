package defpackage;

/* JADX INFO: renamed from: z01, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9403z01 {
    public final String a;
    public final String b;
    public final String c;
    public final int d;
    public final int e;
    public final boolean f;

    public C9403z01(int i, int i2, String str, String str2, String str3, boolean z) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = i;
        this.e = i2;
        this.f = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9403z01)) {
            return false;
        }
        C9403z01 c9403z01 = (C9403z01) obj;
        return AbstractC2894ag3.b(this.a, c9403z01.a) && AbstractC2894ag3.b(this.b, c9403z01.b) && AbstractC2894ag3.b(this.c, c9403z01.c) && this.d == c9403z01.d && this.e == c9403z01.e && this.f == c9403z01.f;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f) + AbstractC0707Gu0.q(this.e, AbstractC0707Gu0.q(this.d, AbstractC9355yo2.d(AbstractC9355yo2.d(this.a.hashCode() * 31, this.b, 31), this.c, 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Info(id=");
        sb.append(this.a);
        sb.append(", name=");
        sb.append(this.b);
        sb.append(", firmware=");
        sb.append(this.c);
        sb.append(", channels=");
        sb.append(this.d);
        sb.append(", protocol=");
        sb.append(this.e);
        sb.append(", passwordDefault=");
        return PU1.e(sb, this.f, ")");
    }
}
