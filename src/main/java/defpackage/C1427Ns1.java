package defpackage;

/* JADX INFO: renamed from: Ns1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1427Ns1 implements InterfaceC1635Ps1 {
    public final long a;

    public C1427Ns1(long j) {
        this.a = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1427Ns1) && this.a == ((C1427Ns1) obj).a;
    }

    public final int hashCode() {
        return Long.hashCode(this.a);
    }

    public final String toString() {
        return AbstractC3708dj.i(this.a, ")", new StringBuilder("Ready(bytes="));
    }
}
