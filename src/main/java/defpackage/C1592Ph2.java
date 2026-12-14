package defpackage;

/* JADX INFO: renamed from: Ph2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1592Ph2 {
    public final String a;
    public final String b;
    public final String c;

    public C1592Ph2(String str, String str2, String str3) {
        this.a = str;
        this.b = str2;
        this.c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1592Ph2)) {
            return false;
        }
        C1592Ph2 c1592Ph2 = (C1592Ph2) obj;
        return AbstractC2894ag3.b(this.a, c1592Ph2.a) && AbstractC2894ag3.b(this.b, c1592Ph2.b) && AbstractC2894ag3.b(this.c, c1592Ph2.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + AbstractC9355yo2.d(this.a.hashCode() * 31, this.b, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Fact(text=");
        sb.append(this.a);
        sb.append(", type=");
        sb.append(this.b);
        sb.append(", category=");
        return NK.h(sb, this.c, ")");
    }
}
