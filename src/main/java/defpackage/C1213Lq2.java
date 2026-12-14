package defpackage;

/* JADX INFO: renamed from: Lq2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1213Lq2 {
    public final double a;
    public final double b;
    public final boolean c;
    public final String d;

    public C1213Lq2(double d, double d2, boolean z, String str) {
        this.a = d;
        this.b = d2;
        this.c = z;
        this.d = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1213Lq2)) {
            return false;
        }
        C1213Lq2 c1213Lq2 = (C1213Lq2) obj;
        return Double.compare(this.a, c1213Lq2.a) == 0 && Double.compare(this.b, c1213Lq2.b) == 0 && this.c == c1213Lq2.c && AbstractC2894ag3.b(this.d, c1213Lq2.d);
    }

    public final int hashCode() {
        int i = AbstractC7055qD2.i(AbstractC7055qD2.h(this.b, Double.hashCode(this.a) * 31, 31), 31, this.c);
        String str = this.d;
        return i + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Known(updatedAt=");
        sb.append(this.a);
        sb.append(", createdAt=");
        sb.append(this.b);
        sb.append(", deleted=");
        sb.append(this.c);
        sb.append(", fingerprint=");
        return NK.h(sb, this.d, ")");
    }
}
