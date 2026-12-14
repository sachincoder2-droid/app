package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class HJ extends Gh3 {
    public final String b;
    public final boolean c;

    public HJ(String str, boolean z) {
        this.b = str;
        this.c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HJ)) {
            return false;
        }
        HJ hj = (HJ) obj;
        return AbstractC2894ag3.b(this.b, hj.b) && this.c == hj.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + (this.b.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("One(slug=");
        sb.append(this.b);
        sb.append(", exact=");
        return PU1.e(sb, this.c, ")");
    }
}
