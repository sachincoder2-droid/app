package defpackage;

/* JADX INFO: renamed from: qd2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7162qd2 implements InterfaceC9305yd2 {
    public final int a;

    public C7162qd2(int i) {
        this.a = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C7162qd2) && this.a == ((C7162qd2) obj).a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.a);
    }

    public final String toString() {
        return AbstractC3708dj.l(new StringBuilder("Locked(seconds="), this.a, ")");
    }
}
