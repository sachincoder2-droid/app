package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class A5 {
    public final String a;
    public final String b;
    public final String c;

    public A5(String str, String str2, String str3) {
        this.a = str;
        this.b = str2;
        this.c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof A5)) {
            return false;
        }
        A5 a5 = (A5) obj;
        return AbstractC2894ag3.b(this.a, a5.a) && AbstractC2894ag3.b(this.b, a5.b) && AbstractC2894ag3.b(this.c, a5.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + AbstractC9355yo2.d(this.a.hashCode() * 31, this.b, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Block(path=");
        sb.append(this.a);
        sb.append(", search=");
        sb.append(this.b);
        sb.append(", replace=");
        return NK.h(sb, this.c, ")");
    }
}
