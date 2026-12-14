package defpackage;

/* JADX INFO: renamed from: Px2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1656Px2 extends AbstractC2176Ux2 {
    public final long a;
    public final long b;

    public C1656Px2(long j, long j2) {
        this.a = j;
        this.b = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1656Px2)) {
            return false;
        }
        C1656Px2 c1656Px2 = (C1656Px2) obj;
        return this.a == c1656Px2.a && this.b == c1656Px2.b;
    }

    public final int hashCode() {
        return Long.hashCode(this.b) + (Long.hashCode(this.a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Downloading(bytes=");
        sb.append(this.a);
        sb.append(", total=");
        return AbstractC3708dj.i(this.b, ")", sb);
    }
}
