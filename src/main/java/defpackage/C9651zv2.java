package defpackage;

/* JADX INFO: renamed from: zv2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9651zv2 extends AbstractC0297Cv2 {
    public final long a;

    public C9651zv2(long j) {
        this.a = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C9651zv2) && this.a == ((C9651zv2) obj).a;
    }

    public final int hashCode() {
        return Long.hashCode(this.a);
    }

    public final String toString() {
        return AbstractC3708dj.i(this.a, ")", new StringBuilder("NoSpace(needBytes="));
    }
}
