package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class PB0 {
    public final boolean a;
    public final String b;
    public final String c;

    public PB0(String str, String str2, boolean z) {
        this.a = z;
        this.b = str;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PB0)) {
            return false;
        }
        PB0 pb0 = (PB0) obj;
        return this.a == pb0.a && AbstractC2894ag3.b(this.b, pb0.b) && AbstractC2894ag3.b(this.c, pb0.c);
    }

    public final int hashCode() {
        int iD = AbstractC9355yo2.d(Boolean.hashCode(this.a) * 31, this.b, 31);
        String str = this.c;
        return iD + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Line(ok=");
        sb.append(this.a);
        sb.append(", text=");
        sb.append(this.b);
        sb.append(", reason=");
        return NK.h(sb, this.c, ")");
    }
}
