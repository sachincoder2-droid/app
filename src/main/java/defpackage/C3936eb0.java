package defpackage;

/* JADX INFO: renamed from: eb0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3936eb0 implements InterfaceC5008ib0 {
    public final long a;
    public final long b;

    public C3936eb0(long j, long j2) {
        this.a = j;
        this.b = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3936eb0)) {
            return false;
        }
        C3936eb0 c3936eb0 = (C3936eb0) obj;
        return this.a == c3936eb0.a && this.b == c3936eb0.b;
    }

    public final int hashCode() {
        return Long.hashCode(this.b) + (Long.hashCode(this.a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Downloading(done=");
        sb.append(this.a);
        sb.append(", total=");
        return AbstractC3708dj.i(this.b, ")", sb);
    }
}
