package defpackage;

/* JADX INFO: renamed from: rs, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7492rs extends AbstractC4495gf3 {
    public final AbstractC8136uG0 a;

    public C7492rs(AbstractC8136uG0 abstractC8136uG0) {
        this.a = abstractC8136uG0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C7492rs) && AbstractC2894ag3.b(this.a, ((C7492rs) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Locked(why=" + this.a + ")";
    }
}
