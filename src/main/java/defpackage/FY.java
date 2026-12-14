package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class FY {
    public int a;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof FY) && this.a == ((FY) obj).a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.a);
    }

    public final String toString() {
        return AbstractC3708dj.k(new StringBuilder("DeltaCounter(count="), this.a, ')');
    }
}
