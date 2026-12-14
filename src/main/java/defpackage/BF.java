package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class BF extends AbstractC3969eh3 {
    public final int a;

    public BF(int i) {
        this.a = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof BF) && this.a == ((BF) obj).a;
    }

    public final int hashCode() {
        return AbstractC0094Ax.C(this.a);
    }

    public final String toString() {
        return "Rules(why=" + AbstractC1329Mu.q(this.a) + ")";
    }
}
