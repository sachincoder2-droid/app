package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class ND1 implements SD1 {
    public final long a;

    public ND1(long j) {
        this.a = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ND1) && this.a == ((ND1) obj).a;
    }

    public final int hashCode() {
        return Long.hashCode(this.a);
    }

    public final String toString() {
        return AbstractC3708dj.i(this.a, ")", new StringBuilder("LockedOut(remainingMs="));
    }
}
