package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class JX0 {
    public final String a;
    public final ZB0 b;

    public JX0(String str, ZB0 zb0) {
        this.a = str;
        this.b = zb0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof JX0)) {
            return false;
        }
        JX0 jx0 = (JX0) obj;
        return AbstractC2894ag3.b(this.a, jx0.a) && AbstractC2894ag3.b(this.b, jx0.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "MatchGroup(value=" + this.a + ", range=" + this.b + ')';
    }
}
