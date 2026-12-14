package defpackage;

/* JADX INFO: renamed from: Xm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2441Xm {
    public final int a;

    public C2441Xm(int i) {
        this.a = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C2441Xm) && this.a == ((C2441Xm) obj).a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.a);
    }

    public final String toString() {
        return AbstractC3708dj.l(new StringBuilder("Updated(count="), this.a, ")");
    }
}
