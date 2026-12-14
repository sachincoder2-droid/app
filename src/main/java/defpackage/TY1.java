package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class TY1 extends AbstractC5575kh3 {
    public final long a;

    public TY1(long j) {
        this.a = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof TY1) && this.a == ((TY1) obj).a;
    }

    public final int hashCode() {
        return Long.hashCode(this.a);
    }

    public final String toString() {
        return AbstractC3708dj.i(this.a, ")", new StringBuilder("OursUnmatched(triggerAt="));
    }
}
