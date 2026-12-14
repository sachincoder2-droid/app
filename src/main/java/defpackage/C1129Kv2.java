package defpackage;

/* JADX INFO: renamed from: Kv2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1129Kv2 extends AbstractC1336Mv2 {
    public final int a;
    public final long b;

    public C1129Kv2(int i, long j) {
        this.a = i;
        this.b = j;
    }

    public final long a() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1129Kv2)) {
            return false;
        }
        C1129Kv2 c1129Kv2 = (C1129Kv2) obj;
        return this.a == c1129Kv2.a && this.b == c1129Kv2.b;
    }

    public final int hashCode() {
        return Long.hashCode(this.b) + (Integer.hashCode(this.a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Done(count=");
        sb.append(this.a);
        sb.append(", bytes=");
        return AbstractC3708dj.i(this.b, ")", sb);
    }
}
