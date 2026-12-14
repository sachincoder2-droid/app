package defpackage;

/* JADX INFO: renamed from: yl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9340yl {
    public final int a;
    public final Throwable b;

    public C9340yl(int i, Throwable th) {
        this.a = i;
        this.b = th;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C9340yl)) {
            return false;
        }
        C9340yl c9340yl = (C9340yl) obj;
        if (this.a == c9340yl.a) {
            Throwable th = c9340yl.b;
            Throwable th2 = this.b;
            if (th2 == null) {
                if (th == null) {
                    return true;
                }
            } else if (th2.equals(th)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i = (this.a ^ 1000003) * 1000003;
        Throwable th = this.b;
        return i ^ (th == null ? 0 : th.hashCode());
    }

    public final String toString() {
        return "StateError{code=" + this.a + ", cause=" + this.b + "}";
    }
}
