package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class RN1 {
    public final Long a;
    public final boolean b;
    public final boolean c;

    public /* synthetic */ RN1(Long l, boolean z, int i) {
        this(l, (i & 2) != 0 ? false : z, false);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RN1)) {
            return false;
        }
        RN1 rn1 = (RN1) obj;
        return AbstractC2894ag3.b(this.a, rn1.a) && this.b == rn1.b && this.c == rn1.c;
    }

    public final int hashCode() {
        Long l = this.a;
        return Boolean.hashCode(this.c) + AbstractC7055qD2.i((l == null ? 0 : l.hashCode()) * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Hint(waitMs=");
        sb.append(this.a);
        sb.append(", daily=");
        sb.append(this.b);
        sb.append(", neverOnThisTier=");
        return PU1.e(sb, this.c, ")");
    }

    public RN1(Long l, boolean z, boolean z2) {
        this.a = l;
        this.b = z;
        this.c = z2;
    }
}
