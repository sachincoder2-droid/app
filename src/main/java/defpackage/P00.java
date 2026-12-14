package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class P00 extends AbstractC7534s13 {
    public final M00 d;

    public P00(M00 m00) {
        this.d = m00;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof P00) && AbstractC2894ag3.b(this.d, ((P00) obj).d);
    }

    public final int hashCode() {
        return this.d.hashCode();
    }

    public final String toString() {
        return "One(doc=" + this.d + ")";
    }
}
