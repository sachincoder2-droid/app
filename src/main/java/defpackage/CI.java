package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class CI {
    public final String a;
    public final String b;
    public final String c;

    public CI(String str, String str2, String str3) {
        this.a = str;
        this.b = str2;
        this.c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CI)) {
            return false;
        }
        CI ci = (CI) obj;
        return AbstractC2894ag3.b(this.a, ci.a) && AbstractC2894ag3.b(this.b, ci.b) && AbstractC2894ag3.b(this.c, ci.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + AbstractC9355yo2.d(this.a.hashCode() * 31, this.b, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Puzzle(id=");
        sb.append(this.a);
        sb.append(", fen=");
        sb.append(this.b);
        sb.append(", solution=");
        return NK.h(sb, this.c, ")");
    }
}
