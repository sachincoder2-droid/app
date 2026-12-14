package defpackage;

/* JADX INFO: renamed from: Tc2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1988Tc2 implements InterfaceC2300Wc2 {
    public final int a;

    public C1988Tc2(int i) {
        this.a = i;
    }

    @Override // defpackage.InterfaceC2300Wc2
    public final String a() {
        return PU0.j(this);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1988Tc2) && this.a == ((C1988Tc2) obj).a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.a);
    }

    public final String toString() {
        return AbstractC3708dj.l(new StringBuilder("Number(value="), this.a, ")");
    }
}
