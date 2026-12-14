package defpackage;

/* JADX INFO: renamed from: ws1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8834ws1 implements InterfaceC9102xs1 {
    public final long a;

    public C8834ws1(long j) {
        this.a = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C8834ws1) && this.a == ((C8834ws1) obj).a;
    }

    public final int hashCode() {
        return Long.hashCode(this.a);
    }

    public final String toString() {
        return AbstractC3708dj.i(this.a, ")", new StringBuilder("Verified(bytes="));
    }
}
