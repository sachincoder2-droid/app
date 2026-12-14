package defpackage;

/* JADX INFO: renamed from: Uh1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2111Uh1 {
    public final C2007Th1 a;
    public final C1903Sh1 b;

    public C2111Uh1(C2007Th1 c2007Th1, C1903Sh1 c1903Sh1) {
        this.a = c2007Th1;
        this.b = c1903Sh1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2111Uh1)) {
            return false;
        }
        C2111Uh1 c2111Uh1 = (C2111Uh1) obj;
        return AbstractC2894ag3.b(this.a, c2111Uh1.a) && AbstractC2894ag3.b(this.b, c2111Uh1.b);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        C1903Sh1 c1903Sh1 = this.b;
        return iHashCode + (c1903Sh1 == null ? 0 : c1903Sh1.hashCode());
    }

    public final String toString() {
        return "Step(state=" + this.a + ", blamed=" + this.b + ")";
    }
}
