package defpackage;

/* JADX INFO: renamed from: hu2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4826hu2 extends Y73 {
    public final long a;

    public C4826hu2(long j) {
        this.a = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C4826hu2) && this.a == ((C4826hu2) obj).a;
    }

    public final int hashCode() {
        return Long.hashCode(this.a);
    }

    public final String toString() {
        return AbstractC3708dj.i(this.a, ")", new StringBuilder("GroupUp(nowMs="));
    }
}
