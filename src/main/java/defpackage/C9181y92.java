package defpackage;

/* JADX INFO: renamed from: y92, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9181y92 {
    public final float a;

    public C9181y92(float f) {
        this.a = f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C9181y92) && Float.compare(this.a, ((C9181y92) obj).a) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.a);
    }

    public final String toString() {
        return "Raise(volume=" + this.a + ")";
    }
}
