package defpackage;

/* JADX INFO: renamed from: iZ1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5000iZ1 extends AbstractC6915ph3 {
    public final long a;

    public C5000iZ1(long j) {
        this.a = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C5000iZ1) && this.a == ((C5000iZ1) obj).a;
    }

    public final int hashCode() {
        return Long.hashCode(this.a);
    }

    public final String toString() {
        return AbstractC3708dj.i(this.a, ")", new StringBuilder("At(epochMs="));
    }
}
