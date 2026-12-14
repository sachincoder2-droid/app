package defpackage;

/* JADX INFO: renamed from: tQ1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7909tQ1 {
    public final String a;
    public final String b;
    public final double c;
    public final String d;

    public C7909tQ1(String str, String str2, double d, String str3) {
        this.a = str;
        this.b = str2;
        this.c = d;
        this.d = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7909tQ1)) {
            return false;
        }
        C7909tQ1 c7909tQ1 = (C7909tQ1) obj;
        return AbstractC2894ag3.b(this.a, c7909tQ1.a) && AbstractC2894ag3.b(this.b, c7909tQ1.b) && Double.compare(this.c, c7909tQ1.c) == 0 && AbstractC2894ag3.b(this.d, c7909tQ1.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + AbstractC7055qD2.h(this.c, AbstractC9355yo2.d(this.a.hashCode() * 31, this.b, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ReferralEntry(refereeEmail=");
        sb.append(this.a);
        sb.append(", plan=");
        sb.append(this.b);
        sb.append(", amount=");
        sb.append(this.c);
        sb.append(", status=");
        return NK.h(sb, this.d, ")");
    }
}
