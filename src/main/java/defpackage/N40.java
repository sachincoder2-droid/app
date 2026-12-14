package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class N40 {
    public final String a;
    public final boolean b;
    public final String c;
    public final String d;

    public N40(String str, String str2, String str3, boolean z) {
        this.a = str;
        this.b = z;
        this.c = str2;
        this.d = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof N40)) {
            return false;
        }
        N40 n40 = (N40) obj;
        return AbstractC2894ag3.b(this.a, n40.a) && this.b == n40.b && AbstractC2894ag3.b(this.c, n40.c) && AbstractC2894ag3.b(this.d, n40.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + AbstractC9355yo2.d(AbstractC7055qD2.i(this.a.hashCode() * 31, 31, this.b), this.c, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Note(text=");
        sb.append(this.a);
        sb.append(", devanagari=");
        sb.append(this.b);
        sb.append(", from=");
        sb.append(this.c);
        sb.append(", reel=");
        return NK.h(sb, this.d, ")");
    }
}
