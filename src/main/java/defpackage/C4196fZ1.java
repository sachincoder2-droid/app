package defpackage;

/* JADX INFO: renamed from: fZ1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4196fZ1 extends AbstractC6647oh3 {
    public final long a;

    public C4196fZ1(long j) {
        this.a = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C4196fZ1) && this.a == ((C4196fZ1) obj).a;
    }

    public final int hashCode() {
        return Long.hashCode(this.a);
    }

    public final String toString() {
        return AbstractC3708dj.i(this.a, ")", new StringBuilder("TooShort(minutes="));
    }
}
