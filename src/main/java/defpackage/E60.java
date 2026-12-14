package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class E60 extends D63 {
    public final long k;

    public E60(long j) {
        this.k = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof E60) && this.k == ((E60) obj).k;
    }

    public final int hashCode() {
        return Long.hashCode(this.k);
    }

    public final String toString() {
        return AbstractC3708dj.i(this.k, ")", new StringBuilder("Noise(speechMs="));
    }
}
