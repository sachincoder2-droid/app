package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class HO0 {
    public final IO0 a;
    public final String b;
    public final String c;

    public HO0(IO0 io0, String str, String str2) {
        this.a = io0;
        this.b = str;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HO0)) {
            return false;
        }
        HO0 ho0 = (HO0) obj;
        return this.a == ho0.a && AbstractC2894ag3.b(this.b, ho0.b) && AbstractC2894ag3.b(this.c, ho0.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + AbstractC9355yo2.d(this.a.hashCode() * 31, this.b, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Meta(place=");
        sb.append(this.a);
        sb.append(", workdir=");
        sb.append(this.b);
        sb.append(", command=");
        return NK.h(sb, this.c, ")");
    }
}
