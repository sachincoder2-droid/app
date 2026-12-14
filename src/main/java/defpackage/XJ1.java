package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class XJ1 {
    public final String a;
    public final Long b;

    public XJ1(String str, Long l) {
        this.a = str;
        this.b = l;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof XJ1)) {
            return false;
        }
        XJ1 xj1 = (XJ1) obj;
        return AbstractC2894ag3.b(this.a, xj1.a) && AbstractC2894ag3.b(this.b, xj1.b);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        Long l = this.b;
        return iHashCode + (l == null ? 0 : l.hashCode());
    }

    public final String toString() {
        return "Preference(key=" + this.a + ", value=" + this.b + ')';
    }
}
