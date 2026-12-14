package defpackage;

/* JADX INFO: renamed from: Cx1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0304Cx1 implements InterfaceC0408Dx1 {
    public final long a;

    public C0304Cx1(long j) {
        this.a = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0304Cx1) && this.a == ((C0304Cx1) obj).a;
    }

    public final int hashCode() {
        return Long.hashCode(this.a);
    }

    public final String toString() {
        return AbstractC3708dj.i(this.a, ")", new StringBuilder("Ok(plainSize="));
    }
}
