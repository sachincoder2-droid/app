package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class RK {
    public final String a;
    public final String b;
    public final boolean c;

    public RK(String str, String str2, boolean z) {
        this.a = str;
        this.b = str2;
        this.c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RK)) {
            return false;
        }
        RK rk = (RK) obj;
        return AbstractC2894ag3.b(this.a, rk.a) && AbstractC2894ag3.b(this.b, rk.b) && this.c == rk.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + AbstractC9355yo2.d(this.a.hashCode() * 31, this.b, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Finding(code=");
        sb.append(this.a);
        sb.append(", detail=");
        sb.append(this.b);
        sb.append(", certain=");
        return PU1.e(sb, this.c, ")");
    }
}
