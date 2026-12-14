package defpackage;

/* JADX INFO: renamed from: eT, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3902eT extends Ji3 {
    public final AbstractC9331yi3 c;

    public C3902eT(AbstractC9331yi3 abstractC9331yi3) {
        this.c = abstractC9331yi3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C3902eT) && AbstractC2894ag3.b(this.c, ((C3902eT) obj).c);
    }

    public final int hashCode() {
        return this.c.hashCode();
    }

    public final String toString() {
        return "Problem(pick=" + this.c + ")";
    }
}
