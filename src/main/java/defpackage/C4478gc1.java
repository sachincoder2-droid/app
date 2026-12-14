package defpackage;

/* JADX INFO: renamed from: gc1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4478gc1 implements InterfaceC6084mc1 {
    public final C6352nc1 a;
    public final boolean b;

    public C4478gc1(C6352nc1 c6352nc1, boolean z) {
        this.a = c6352nc1;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4478gc1)) {
            return false;
        }
        C4478gc1 c4478gc1 = (C4478gc1) obj;
        return AbstractC2894ag3.b(this.a, c4478gc1.a) && this.b == c4478gc1.b;
    }

    public final int hashCode() {
        C6352nc1 c6352nc1 = this.a;
        return Boolean.hashCode(this.b) + ((c6352nc1 == null ? 0 : c6352nc1.hashCode()) * 31);
    }

    public final String toString() {
        return "PlanNeeded(plan=" + this.a + ", expired=" + this.b + ")";
    }
}
