package defpackage;

/* JADX INFO: renamed from: Cx0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0303Cx0 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;

    public C0303Cx0(String str, String str2, String str3, String str4, String str5) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0303Cx0)) {
            return false;
        }
        C0303Cx0 c0303Cx0 = (C0303Cx0) obj;
        return AbstractC2894ag3.b(this.a, c0303Cx0.a) && AbstractC2894ag3.b(this.b, c0303Cx0.b) && AbstractC2894ag3.b(this.c, c0303Cx0.c) && AbstractC2894ag3.b(this.d, c0303Cx0.d) && AbstractC2894ag3.b(this.e, c0303Cx0.e);
    }

    public final int hashCode() {
        return this.e.hashCode() + AbstractC9355yo2.d(AbstractC9355yo2.d(AbstractC9355yo2.d(this.a.hashCode() * 31, this.b, 31), this.c, 31), this.d, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Preset(label=");
        sb.append(this.a);
        sb.append(", kind=");
        sb.append(this.b);
        sb.append(", baseUrl=");
        sb.append(this.c);
        sb.append(", model=");
        sb.append(this.d);
        sb.append(", note=");
        return NK.h(sb, this.e, ")");
    }
}
