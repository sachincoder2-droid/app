package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class R92 extends Y92 {
    public final AbstractC0493Es2 a;

    public R92(AbstractC0493Es2 abstractC0493Es2) {
        this.a = abstractC0493Es2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof R92) && AbstractC2894ag3.b(this.a, ((R92) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "CannotTap(why=" + this.a + ")";
    }
}
