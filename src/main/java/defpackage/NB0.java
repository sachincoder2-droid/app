package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class NB0 extends OB0 {
    public final MB0 a;
    public final boolean b;

    public NB0(MB0 mb0, boolean z) {
        this.a = mb0;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NB0)) {
            return false;
        }
        NB0 nb0 = (NB0) obj;
        return this.a == nb0.a && this.b == nb0.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("YourTap(why=");
        sb.append(this.a);
        sb.append(", shown=");
        return PU1.e(sb, this.b, ")");
    }
}
