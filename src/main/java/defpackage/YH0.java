package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class YH0 extends Kg3 {
    public final long a;

    public YH0(long j) {
        this.a = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof YH0) && this.a == ((YH0) obj).a;
    }

    public final int hashCode() {
        return Long.hashCode(this.a);
    }

    public final String toString() {
        return AbstractC3708dj.i(this.a, ")", new StringBuilder("Wait(ms="));
    }
}
