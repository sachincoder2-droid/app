package defpackage;

/* JADX INFO: renamed from: dv1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3757dv1 {
    public final String a;
    public final String b;
    public final String c;

    public C3757dv1(String str, String str2, String str3, String str4) {
        this.a = str;
        this.b = str3;
        this.c = str4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3757dv1)) {
            return false;
        }
        C3757dv1 c3757dv1 = (C3757dv1) obj;
        return AbstractC2894ag3.b(this.a, c3757dv1.a) && "".equals("") && AbstractC2894ag3.b(this.b, c3757dv1.b) && AbstractC2894ag3.b(this.c, c3757dv1.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + AbstractC9355yo2.d(this.a.hashCode() * 961, this.b, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("OpsIdentity(licenseKey=");
        sb.append(this.a);
        sb.append(", email=, userName=");
        sb.append(this.b);
        sb.append(", phone=");
        return NK.h(sb, this.c, ")");
    }
}
