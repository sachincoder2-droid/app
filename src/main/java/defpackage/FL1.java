package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class FL1 extends AbstractC2889af3 {
    public final BL1 a;
    public final boolean b;

    public FL1(BL1 bl1, boolean z) {
        this.a = bl1;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FL1)) {
            return false;
        }
        FL1 fl1 = (FL1) obj;
        return AbstractC2894ag3.b(this.a, fl1.a) && this.b == fl1.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.a.a.hashCode() * 31);
    }

    public final String toString() {
        return "Set(card=" + this.a + ", changed=" + this.b + ")";
    }
}
