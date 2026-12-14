package defpackage;

/* JADX INFO: renamed from: tl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8000tl {
    public final int a;
    public final long b;

    public C8000tl(int i, long j) {
        this.a = i;
        this.b = j;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C8000tl)) {
            return false;
        }
        C8000tl c8000tl = (C8000tl) obj;
        return this.a == c8000tl.a && this.b == c8000tl.b;
    }

    public final int hashCode() {
        int i = (this.a ^ 1000003) * 1000003;
        long j = this.b;
        return i ^ ((int) ((j >>> 32) ^ j));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PacketInfo{sizeInBytes=");
        sb.append(this.a);
        sb.append(", timestampNs=");
        return AbstractC3708dj.i(this.b, "}", sb);
    }
}
