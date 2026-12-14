package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class DS0 extends ES0 {
    public final int a;

    public DS0(int i) {
        this.a = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof DS0) && this.a == ((DS0) obj).a;
    }

    public final int hashCode() {
        return AbstractC0094Ax.C(this.a);
    }

    public final String toString() {
        return "Refused(why=" + AbstractC7896tN0.r(this.a) + ")";
    }
}
