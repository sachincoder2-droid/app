package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class YT extends ZT {
    public final long a;

    public YT(long j) {
        this.a = j;
        if (!R73.g(j)) {
            throw new IllegalStateException("ContextMenuState.Status should never be open with an unspecified offset. Use ContextMenuState.Status.Closed instead.".toString());
        }
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof YT)) {
            return false;
        }
        return C1935Sp1.c(this.a, ((YT) obj).a);
    }

    public final int hashCode() {
        return Long.hashCode(this.a);
    }

    public final String toString() {
        return "Open(offset=" + ((Object) C1935Sp1.k(this.a)) + ')';
    }
}
