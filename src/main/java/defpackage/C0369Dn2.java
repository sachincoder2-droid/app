package defpackage;

/* JADX INFO: renamed from: Dn2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0369Dn2 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;

    public /* synthetic */ C0369Dn2(String str, String str2, String str3) {
        this(str, str2, str3, "openai");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0369Dn2)) {
            return false;
        }
        C0369Dn2 c0369Dn2 = (C0369Dn2) obj;
        return AbstractC2894ag3.b(this.a, c0369Dn2.a) && AbstractC2894ag3.b(this.b, c0369Dn2.b) && AbstractC2894ag3.b(this.c, c0369Dn2.c) && AbstractC2894ag3.b(this.d, c0369Dn2.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + AbstractC9355yo2.d(AbstractC9355yo2.d(this.a.hashCode() * 31, this.b, 31), this.c, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Preset(label=");
        sb.append(this.a);
        sb.append(", baseUrl=");
        sb.append(this.b);
        sb.append(", model=");
        sb.append(this.c);
        sb.append(", kind=");
        return NK.h(sb, this.d, ")");
    }

    public C0369Dn2(String str, String str2, String str3, String str4) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
    }
}
