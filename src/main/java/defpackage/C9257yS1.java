package defpackage;

/* JADX INFO: renamed from: yS1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9257yS1 extends AbstractC6642og3 {
    public final long a;

    public C9257yS1(long j) {
        this.a = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C9257yS1) && this.a == ((C9257yS1) obj).a;
    }

    public final int hashCode() {
        return Long.hashCode(this.a);
    }

    public final String toString() {
        return AbstractC3708dj.i(this.a, ")", new StringBuilder("At(dueAt="));
    }
}
