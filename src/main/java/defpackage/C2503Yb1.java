package defpackage;

/* JADX INFO: renamed from: Yb1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2503Yb1 implements InterfaceC6084mc1 {
    public final String a;
    public final String b;
    public final String c;

    public C2503Yb1(String str, String str2, String str3) {
        this.a = str;
        this.b = str2;
        this.c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2503Yb1)) {
            return false;
        }
        C2503Yb1 c2503Yb1 = (C2503Yb1) obj;
        return AbstractC2894ag3.b(this.a, c2503Yb1.a) && AbstractC2894ag3.b(this.b, c2503Yb1.b) && AbstractC2894ag3.b(this.c, c2503Yb1.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + AbstractC9355yo2.d(this.a.hashCode() * 31, this.b, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BadName(name=");
        sb.append(this.a);
        sb.append(", why=");
        sb.append(this.b);
        sb.append(", detail=");
        return NK.h(sb, this.c, ")");
    }
}
