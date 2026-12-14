package defpackage;

/* JADX INFO: renamed from: un, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8276un implements InterfaceC9080xn {
    public final int a;

    public C8276un(int i) {
        this.a = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C8276un) && this.a == ((C8276un) obj).a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.a);
    }

    public final String toString() {
        return AbstractC3708dj.l(new StringBuilder("Done(installed="), this.a, ")");
    }
}
