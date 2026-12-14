package defpackage;

/* JADX INFO: renamed from: bc2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3141bc2 {
    public final String a;
    public final String b;
    public final String c;

    public C3141bc2(String str, String str2, String str3) {
        this.a = str;
        this.b = str2;
        this.c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3141bc2)) {
            return false;
        }
        C3141bc2 c3141bc2 = (C3141bc2) obj;
        return AbstractC2894ag3.b(this.a, c3141bc2.a) && AbstractC2894ag3.b(this.b, c3141bc2.b) && AbstractC2894ag3.b(this.c, c3141bc2.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + AbstractC9355yo2.d(this.a.hashCode() * 31, this.b, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Have(name=");
        sb.append(this.a);
        sb.append(", source=");
        sb.append(this.b);
        sb.append(", updated=");
        return NK.h(sb, this.c, ")");
    }
}
