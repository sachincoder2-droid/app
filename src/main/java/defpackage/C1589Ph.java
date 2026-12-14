package defpackage;

/* JADX INFO: renamed from: Ph, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1589Ph extends AbstractC1901Sh {
    public final C0854If a;
    public final EnumC1693Qh b;

    public C1589Ph(C0854If c0854If, EnumC1693Qh enumC1693Qh) {
        this.a = c0854If;
        this.b = enumC1693Qh;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1589Ph)) {
            return false;
        }
        C1589Ph c1589Ph = (C1589Ph) obj;
        return AbstractC2894ag3.b(this.a, c1589Ph.a) && this.b == c1589Ph.b;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Hit(entry=" + this.a + ", how=" + this.b + ")";
    }
}
