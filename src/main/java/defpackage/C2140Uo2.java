package defpackage;

/* JADX INFO: renamed from: Uo2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2140Uo2 {
    public final String a;
    public final String b;
    public final long c;
    public final String d;
    public final String e;

    public C2140Uo2(String str, String str2, String str3, String str4, long j) {
        this.a = str;
        this.b = str2;
        this.c = j;
        this.d = str3;
        this.e = str4;
    }

    public final String a() {
        String str = this.e;
        return AbstractC8011tn2.u(str, "hold:", false) ? str.substring(5) : "";
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2140Uo2)) {
            return false;
        }
        C2140Uo2 c2140Uo2 = (C2140Uo2) obj;
        return AbstractC2894ag3.b(this.a, c2140Uo2.a) && AbstractC2894ag3.b(this.b, c2140Uo2.b) && this.c == c2140Uo2.c && AbstractC2894ag3.b(this.d, c2140Uo2.d) && AbstractC2894ag3.b(this.e, c2140Uo2.e);
    }

    public final int hashCode() {
        return this.e.hashCode() + AbstractC9355yo2.d(PU1.b(this.c, AbstractC9355yo2.d(this.a.hashCode() * 31, this.b, 31), 31), this.d, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Person(chat=");
        sb.append(this.a);
        sb.append(", note=");
        sb.append(this.b);
        sb.append(", at=");
        sb.append(this.c);
        sb.append(", kind=");
        sb.append(this.d);
        sb.append(", outcome=");
        return NK.h(sb, this.e, ")");
    }
}
