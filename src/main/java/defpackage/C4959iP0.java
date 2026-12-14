package defpackage;

/* JADX INFO: renamed from: iP0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4959iP0 {
    public final long a;
    public final boolean b;

    public C4959iP0(long j, boolean z) {
        this.a = j;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4959iP0)) {
            return false;
        }
        C4959iP0 c4959iP0 = (C4959iP0) obj;
        return this.a == c4959iP0.a && this.b == c4959iP0.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (Long.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "Request(atMs=" + this.a + ", forced=" + this.b + ")";
    }
}
