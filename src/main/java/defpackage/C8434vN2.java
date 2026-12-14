package defpackage;

/* JADX INFO: renamed from: vN2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8434vN2 {
    public final String a;
    public final String b;
    public final String c;

    public C8434vN2(String str, String str2, String str3) {
        this.a = str;
        this.b = str2;
        this.c = str3;
    }

    public final String a() {
        return this.a + "+" + this.c;
    }

    public final boolean b() {
        return AbstractC2894ag3.b(this.a, "boss") || AbstractC2894ag3.b(this.c, "boss");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8434vN2)) {
            return false;
        }
        C8434vN2 c8434vN2 = (C8434vN2) obj;
        return AbstractC2894ag3.b(this.a, c8434vN2.a) && AbstractC2894ag3.b(this.b, c8434vN2.b) && AbstractC2894ag3.b(this.c, c8434vN2.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + AbstractC9355yo2.d(this.a.hashCode() * 31, this.b, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Tie(bestRole=");
        sb.append(this.a);
        sb.append(", otherName=");
        sb.append(this.b);
        sb.append(", otherRole=");
        return NK.h(sb, this.c, ")");
    }
}
