package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class TL0 extends WL0 {
    public final long a;

    public TL0(long j) {
        this.a = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof TL0) && this.a == ((TL0) obj).a;
    }

    public final int hashCode() {
        return Long.hashCode(this.a);
    }

    public final String toString() {
        return AbstractC3708dj.i(this.a, ")", new StringBuilder("Unlimited(recheckDelayMs="));
    }
}
