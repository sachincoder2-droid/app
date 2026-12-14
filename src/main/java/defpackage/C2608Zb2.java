package defpackage;

/* JADX INFO: renamed from: Zb2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2608Zb2 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final boolean f;

    public C2608Zb2(String str, String str2, String str3, String str4, String str5, boolean z) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2608Zb2)) {
            return false;
        }
        C2608Zb2 c2608Zb2 = (C2608Zb2) obj;
        return AbstractC2894ag3.b(this.a, c2608Zb2.a) && AbstractC2894ag3.b(this.b, c2608Zb2.b) && AbstractC2894ag3.b(this.c, c2608Zb2.c) && AbstractC2894ag3.b(this.d, c2608Zb2.d) && AbstractC2894ag3.b(this.e, c2608Zb2.e) && this.f == c2608Zb2.f;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f) + AbstractC9355yo2.d(AbstractC9355yo2.d(AbstractC9355yo2.d(AbstractC9355yo2.d(this.a.hashCode() * 31, this.b, 31), this.c, 31), this.d, 31), this.e, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Skill(name=");
        sb.append(this.a);
        sb.append(", description=");
        sb.append(this.b);
        sb.append(", body=");
        sb.append(this.c);
        sb.append(", source=");
        sb.append(this.d);
        sb.append(", updated=");
        sb.append(this.e);
        sb.append(", enabled=");
        return PU1.e(sb, this.f, ")");
    }
}
