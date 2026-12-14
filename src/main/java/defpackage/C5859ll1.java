package defpackage;

/* JADX INFO: renamed from: ll1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5859ll1 extends A63 {
    public final long b;

    public C5859ll1(long j) {
        this.b = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C5859ll1) && this.b == ((C5859ll1) obj).b;
    }

    public final int hashCode() {
        return Long.hashCode(this.b);
    }

    public final String toString() {
        return AbstractC3708dj.i(this.b, ")", new StringBuilder("Burst(from="));
    }
}
