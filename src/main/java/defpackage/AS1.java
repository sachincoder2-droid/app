package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class AS1 extends AbstractC7713sg3 {
    public final long a;

    public AS1(long j) {
        this.a = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof AS1) && this.a == ((AS1) obj).a;
    }

    public final int hashCode() {
        return Long.hashCode(this.a);
    }

    public final String toString() {
        return AbstractC3708dj.i(this.a, ")", new StringBuilder("Every(minutes="));
    }
}
