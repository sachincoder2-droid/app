package defpackage;

/* JADX INFO: renamed from: Ks1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1116Ks1 implements InterfaceC1635Ps1 {
    public final long a;
    public final long b;

    public C1116Ks1(long j, long j2) {
        this.a = j;
        this.b = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1116Ks1)) {
            return false;
        }
        C1116Ks1 c1116Ks1 = (C1116Ks1) obj;
        return this.a == c1116Ks1.a && this.b == c1116Ks1.b;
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
