package defpackage;

/* JADX INFO: renamed from: nu2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6432nu2 extends Y73 {
    public final long a;

    public C6432nu2(long j) {
        this.a = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C6432nu2) && this.a == ((C6432nu2) obj).a;
    }

    public final int hashCode() {
        return Long.hashCode(this.a);
    }

    public final String toString() {
        return AbstractC3708dj.i(this.a, ")", new StringBuilder("Tick(nowMs="));
    }
}
