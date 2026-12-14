package defpackage;

/* JADX INFO: renamed from: tD1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7857tD1 {
    public final String a;
    public final String b;
    public final String c;
    public final boolean d;

    public C7857tD1(String str, String str2, String str3, boolean z) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7857tD1)) {
            return false;
        }
        C7857tD1 c7857tD1 = (C7857tD1) obj;
        return AbstractC2894ag3.b(this.a, c7857tD1.a) && AbstractC2894ag3.b(this.b, c7857tD1.b) && AbstractC2894ag3.b(this.c, c7857tD1.c) && this.d == c7857tD1.d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.d) + AbstractC9355yo2.d(AbstractC9355yo2.d(this.a.hashCode() * 31, this.b, 31), this.c, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Who(id=");
        sb.append(this.a);
        sb.append(", name=");
        sb.append(this.b);
        sb.append(", contact=");
        sb.append(this.c);
        sb.append(", owner=");
        return PU1.e(sb, this.d, ")");
    }
}
