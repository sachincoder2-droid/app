package defpackage;

/* JADX INFO: renamed from: Kt0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1119Kt0 implements InterfaceC1846Rt0 {
    public final int a;

    public C1119Kt0(int i) {
        this.a = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1119Kt0) && this.a == ((C1119Kt0) obj).a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.a);
    }

    public final String toString() {
        return AbstractC3708dj.l(new StringBuilder("Locked(seconds="), this.a, ")");
    }
}
