package defpackage;

/* JADX INFO: renamed from: ps, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6957ps extends AbstractC4227ff3 {
    public final AbstractC8136uG0 a;

    public C6957ps(AbstractC8136uG0 abstractC8136uG0) {
        this.a = abstractC8136uG0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C6957ps) && AbstractC2894ag3.b(this.a, ((C6957ps) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Shut(why=" + this.a + ")";
    }
}
