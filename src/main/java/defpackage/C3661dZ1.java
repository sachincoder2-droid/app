package defpackage;

/* JADX INFO: renamed from: dZ1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3661dZ1 extends AbstractC6647oh3 {
    public final long a;

    public C3661dZ1(long j) {
        this.a = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C3661dZ1) && this.a == ((C3661dZ1) obj).a;
    }

    public final int hashCode() {
        return Long.hashCode(this.a);
    }

    public final String toString() {
        return AbstractC3708dj.i(this.a, ")", new StringBuilder("Every(minutes="));
    }
}
