package defpackage;

/* JADX INFO: renamed from: iS1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4972iS1 extends AbstractC5506kS1 {
    public final String a;
    public final String b;
    public final String c;

    public C4972iS1(String str, String str2, String str3) {
        this.a = str;
        this.b = str2;
        this.c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4972iS1)) {
            return false;
        }
        C4972iS1 c4972iS1 = (C4972iS1) obj;
        return AbstractC2894ag3.b(this.a, c4972iS1.a) && AbstractC2894ag3.b(this.b, c4972iS1.b) && AbstractC2894ag3.b(this.c, c4972iS1.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + AbstractC9355yo2.d(this.a.hashCode() * 31, this.b, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TierRequired(tier=");
        sb.append(this.a);
        sb.append(", need=");
        sb.append(this.b);
        sb.append(", moreUrl=");
        return NK.h(sb, this.c, ")");
    }
}
