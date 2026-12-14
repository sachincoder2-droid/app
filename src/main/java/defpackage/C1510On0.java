package defpackage;

/* JADX INFO: renamed from: On0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1510On0 extends AbstractC1718Qn0 {
    public final long a;
    public final boolean b;

    public C1510On0(long j, boolean z) {
        this.a = j;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1510On0)) {
            return false;
        }
        C1510On0 c1510On0 = (C1510On0) obj;
        return this.a == c1510On0.a && this.b == c1510On0.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (Long.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "Installed(bytes=" + this.a + ", bundled=" + this.b + ")";
    }
}
