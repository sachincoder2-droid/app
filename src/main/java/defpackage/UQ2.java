package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class UQ2 {
    public final boolean a;
    public final boolean b;
    public final String c;
    public final boolean d;
    public final boolean e;

    public UQ2(boolean z, boolean z2, String str, boolean z3, boolean z4) {
        this.a = z;
        this.b = z2;
        this.c = str;
        this.d = z3;
        this.e = z4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UQ2)) {
            return false;
        }
        UQ2 uq2 = (UQ2) obj;
        return this.a == uq2.a && this.b == uq2.b && AbstractC2894ag3.b(this.c, uq2.c) && this.d == uq2.d && this.e == uq2.e;
    }

    public final int hashCode() {
        int i = AbstractC7055qD2.i(Boolean.hashCode(this.a) * 31, 31, this.b);
        String str = this.c;
        return Boolean.hashCode(this.e) + AbstractC7055qD2.i((i + (str == null ? 0 : str.hashCode())) * 31, 31, this.d);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("View(remove=");
        sb.append(this.a);
        sb.append(", busy=");
        sb.append(this.b);
        sb.append(", line=");
        sb.append(this.c);
        sb.append(", problem=");
        sb.append(this.d);
        sb.append(", picker=");
        return PU1.e(sb, this.e, ")");
    }
}
