package defpackage;

/* JADX INFO: renamed from: st0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7765st0 implements InterfaceC9373yt0 {
    public final int a;

    public C7765st0(int i) {
        this.a = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C7765st0) && this.a == ((C7765st0) obj).a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.a);
    }

    public final String toString() {
        return AbstractC3708dj.l(new StringBuilder("Locked(seconds="), this.a, ")");
    }
}
