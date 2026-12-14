package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class ZF extends AbstractC4237fh3 {
    public final int a;

    public ZF(int i) {
        this.a = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ZF) && this.a == ((ZF) obj).a;
    }

    public final int hashCode() {
        return AbstractC0094Ax.C(this.a);
    }

    public final String toString() {
        return "Refused(why=" + AbstractC1329Mu.q(this.a) + ")";
    }
}
