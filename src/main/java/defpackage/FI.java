package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class FI extends AbstractC9058xh3 {
    public final int b;

    public FI(int i) {
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof FI) && this.b == ((FI) obj).b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b);
    }

    public final String toString() {
        return AbstractC3708dj.l(new StringBuilder("MovePiece(from="), this.b, ")");
    }
}
