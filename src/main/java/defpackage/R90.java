package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class R90 implements T90 {
    public final int a;

    public R90(int i) {
        this.a = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof R90) && this.a == ((R90) obj).a;
    }

    public final int hashCode() {
        return AbstractC0094Ax.C(this.a);
    }

    public final String toString() {
        return "Hint(problem=" + NK.n(this.a) + ")";
    }
}
