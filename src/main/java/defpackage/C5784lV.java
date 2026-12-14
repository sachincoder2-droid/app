package defpackage;

/* JADX INFO: renamed from: lV, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5784lV {
    public final boolean a;
    public final long b;

    public C5784lV(long j, boolean z) {
        this.a = z;
        this.b = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5784lV)) {
            return false;
        }
        C5784lV c5784lV = (C5784lV) obj;
        return this.a == c5784lV.a && this.b == c5784lV.b;
    }

    public final int hashCode() {
        return Long.hashCode(this.b) + (Boolean.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "Exit(native=" + this.a + ", atMs=" + this.b + ")";
    }
}
