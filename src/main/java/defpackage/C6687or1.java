package defpackage;

/* JADX INFO: renamed from: or1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6687or1 implements InterfaceC6955pr1 {
    public final int a;

    public C6687or1(int i) {
        this.a = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C6687or1) && this.a == ((C6687or1) obj).a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.a);
    }

    public final String toString() {
        return AbstractC3708dj.l(new StringBuilder("Unsayable(latinWords="), this.a, ")");
    }
}
