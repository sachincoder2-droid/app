package defpackage;

/* JADX INFO: renamed from: hr0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4812hr0 implements InterfaceC5614kr0 {
    public final int a;

    public C4812hr0(int i) {
        this.a = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C4812hr0) && this.a == ((C4812hr0) obj).a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.a);
    }

    public final String toString() {
        return AbstractC3708dj.l(new StringBuilder("Locked(seconds="), this.a, ")");
    }
}
