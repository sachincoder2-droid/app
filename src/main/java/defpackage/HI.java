package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class HI extends AbstractC9058xh3 {
    public final int b;

    public HI(int i) {
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof HI) && this.b == ((HI) obj).b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b);
    }

    public final String toString() {
        return AbstractC3708dj.l(new StringBuilder("Rescue(from="), this.b, ")");
    }
}
