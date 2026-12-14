package defpackage;

/* JADX INFO: renamed from: Lp0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1207Lp0 extends Wb3 {
    public final long a;

    public C1207Lp0(long j) {
        this.a = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1207Lp0) && this.a == ((C1207Lp0) obj).a;
    }

    public final int hashCode() {
        return Long.hashCode(this.a);
    }

    public final String toString() {
        return AbstractC3708dj.i(this.a, ")", new StringBuilder("Retry(afterMs="));
    }
}
