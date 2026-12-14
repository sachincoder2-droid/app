package defpackage;

/* JADX INFO: renamed from: cM, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3339cM implements InterfaceC3874eM {
    public final long a;

    public C3339cM(long j) {
        this.a = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C3339cM) && this.a == ((C3339cM) obj).a;
    }

    public final int hashCode() {
        return Long.hashCode(this.a);
    }

    public final String toString() {
        return AbstractC3708dj.i(this.a, ")", new StringBuilder("TooBig(chars="));
    }
}
