package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class ZB extends AbstractC2764aC {
    public final int a;

    public ZB(int i) {
        this.a = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ZB) && this.a == ((ZB) obj).a;
    }

    public final int hashCode() {
        return AbstractC0094Ax.C(this.a);
    }

    public final String toString() {
        return "Refused(why=" + AbstractC1329Mu.t(this.a) + ")";
    }
}
