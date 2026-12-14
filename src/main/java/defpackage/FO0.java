package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class FO0 {
    public final String a;
    public final IO0 b;
    public final String c;
    public final String d;
    public final boolean e;

    public FO0(String str, IO0 io0, String str2, String str3, boolean z) {
        this.a = str;
        this.b = io0;
        this.c = str2;
        this.d = str3;
        this.e = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FO0)) {
            return false;
        }
        FO0 fo0 = (FO0) obj;
        return AbstractC2894ag3.b(this.a, fo0.a) && this.b == fo0.b && AbstractC2894ag3.b(this.c, fo0.c) && AbstractC2894ag3.b(this.d, fo0.d) && this.e == fo0.e;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.e) + AbstractC9355yo2.d(AbstractC9355yo2.d((this.b.hashCode() + (this.a.hashCode() * 31)) * 31, this.c, 31), this.d, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Begin(token=");
        sb.append(this.a);
        sb.append(", place=");
        sb.append(this.b);
        sb.append(", workdir=");
        sb.append(this.c);
        sb.append(", command=");
        sb.append(this.d);
        sb.append(", cut=");
        return PU1.e(sb, this.e, ")");
    }
}
