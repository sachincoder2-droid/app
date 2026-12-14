package defpackage;

/* JADX INFO: renamed from: xo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9084xo extends AbstractC9352yo {
    public final C9620zo a;

    public C9084xo(C9620zo c9620zo) {
        this.a = c9620zo;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C9084xo) && AbstractC2894ag3.b(this.a, ((C9084xo) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Ok(summary=" + this.a + ")";
    }
}
