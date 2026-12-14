package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class II extends AbstractC9058xh3 {
    public final int b;

    public II(int i) {
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof II) && this.b == ((II) obj).b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b);
    }

    public final String toString() {
        return AbstractC3708dj.l(new StringBuilder("TapSquare(square="), this.b, ")");
    }
}
