package defpackage;

/* JADX INFO: renamed from: dI0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3592dI0 extends Lg3 {
    public final long b;

    public C3592dI0(long j) {
        this.b = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C3592dI0) && this.b == ((C3592dI0) obj).b;
    }

    public final int hashCode() {
        return Long.hashCode(this.b);
    }

    public final String toString() {
        return AbstractC3708dj.i(this.b, ")", new StringBuilder("Wait(ms="));
    }
}
