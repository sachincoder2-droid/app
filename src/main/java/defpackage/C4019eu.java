package defpackage;

/* JADX INFO: renamed from: eu, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4019eu extends AbstractC6101mf3 {
    public final C5625ku a;
    public final EnumC3751du b;

    public C4019eu(C5625ku c5625ku, EnumC3751du enumC3751du) {
        this.a = c5625ku;
        this.b = enumC3751du;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4019eu)) {
            return false;
        }
        C4019eu c4019eu = (C4019eu) obj;
        return AbstractC2894ag3.b(this.a, c4019eu.a) && this.b == c4019eu.b;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Applied(profile=" + this.a + ", field=" + this.b + ")";
    }
}
