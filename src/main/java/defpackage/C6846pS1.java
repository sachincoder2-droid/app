package defpackage;

/* JADX INFO: renamed from: pS1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6846pS1 {
    public final String a;
    public final String b;
    public final String c;

    public C6846pS1(String str, String str2, String str3) {
        this.a = str;
        this.b = str2;
        this.c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6846pS1)) {
            return false;
        }
        C6846pS1 c6846pS1 = (C6846pS1) obj;
        return AbstractC2894ag3.b(this.a, c6846pS1.a) && AbstractC2894ag3.b(this.b, c6846pS1.b) && AbstractC2894ag3.b(this.c, c6846pS1.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + AbstractC9355yo2.d(this.a.hashCode() * 31, this.b, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Told(leftDay=");
        sb.append(this.a);
        sb.append(", upsellDay=");
        sb.append(this.b);
        sb.append(", limitDay=");
        return NK.h(sb, this.c, ")");
    }
}
