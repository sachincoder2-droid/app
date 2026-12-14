package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class XE1 extends Sb3 {
    public final EnumC6297nP0 c;
    public final Bb3 d;
    public final String e;

    public XE1(EnumC6297nP0 enumC6297nP0, Bb3 bb3, String str) {
        this.c = enumC6297nP0;
        this.d = bb3;
        this.e = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof XE1)) {
            return false;
        }
        XE1 xe1 = (XE1) obj;
        return this.c == xe1.c && AbstractC2894ag3.b(this.d, xe1.d) && AbstractC2894ag3.b(this.e, xe1.e);
    }

    public final int hashCode() {
        int iHashCode = this.c.hashCode() * 31;
        Bb3 bb3 = this.d;
        return this.e.hashCode() + ((iHashCode + (bb3 == null ? 0 : bb3.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Stop(fault=");
        sb.append(this.c);
        sb.append(", outcome=");
        sb.append(this.d);
        sb.append(", word=");
        return NK.h(sb, this.e, ")");
    }
}
