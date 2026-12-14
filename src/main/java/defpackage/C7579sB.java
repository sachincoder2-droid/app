package defpackage;

/* JADX INFO: renamed from: sB, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7579sB {
    public final AbstractC9321yg3 a;
    public final YB b;

    public C7579sB(AbstractC9321yg3 abstractC9321yg3, YB yb) {
        this.a = abstractC9321yg3;
        this.b = yb;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7579sB)) {
            return false;
        }
        C7579sB c7579sB = (C7579sB) obj;
        return AbstractC2894ag3.b(this.a, c7579sB.a) && AbstractC2894ag3.b(this.b, c7579sB.b);
    }

    public final int hashCode() {
        AbstractC9321yg3 abstractC9321yg3 = this.a;
        int iHashCode = (abstractC9321yg3 == null ? 0 : abstractC9321yg3.hashCode()) * 31;
        YB yb = this.b;
        return iHashCode + (yb != null ? yb.hashCode() : 0);
    }

    public final String toString() {
        return "ShotResult(failure=" + this.a + ", prepared=" + this.b + ")";
    }
}
