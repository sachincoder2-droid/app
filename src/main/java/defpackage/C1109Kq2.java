package defpackage;

/* JADX INFO: renamed from: Kq2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1109Kq2 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;

    public C1109Kq2(String str, String str2, String str3, String str4) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1109Kq2)) {
            return false;
        }
        C1109Kq2 c1109Kq2 = (C1109Kq2) obj;
        return AbstractC2894ag3.b(this.a, c1109Kq2.a) && AbstractC2894ag3.b(this.b, c1109Kq2.b) && AbstractC2894ag3.b(this.c, c1109Kq2.c) && AbstractC2894ag3.b(this.d, c1109Kq2.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + AbstractC9355yo2.d(AbstractC9355yo2.d(this.a.hashCode() * 31, this.b, 31), this.c, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SymbolHit(symbol=");
        sb.append(this.a);
        sb.append(", name=");
        sb.append(this.b);
        sb.append(", exchange=");
        sb.append(this.c);
        sb.append(", type=");
        return NK.h(sb, this.d, ")");
    }
}
