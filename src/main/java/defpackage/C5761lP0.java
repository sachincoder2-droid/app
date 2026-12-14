package defpackage;

/* JADX INFO: renamed from: lP0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5761lP0 extends Sh3 {
    public final boolean a;

    public C5761lP0(boolean z) {
        this.a = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C5761lP0) && this.a == ((C5761lP0) obj).a;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.a);
    }

    public final String toString() {
        return "UserStopped(forced=" + this.a + ")";
    }
}
