package defpackage;

/* JADX INFO: renamed from: Lm2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1197Lm2 implements InterfaceC1300Mm2 {
    public final long a;

    public C1197Lm2(long j) {
        this.a = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1197Lm2) && this.a == ((C1197Lm2) obj).a;
    }

    public final int hashCode() {
        return Long.hashCode(this.a);
    }

    public final String toString() {
        return AbstractC3708dj.i(this.a, ")", new StringBuilder("Unreadable(atMs="));
    }
}
