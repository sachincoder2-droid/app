package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class FQ implements RJ2 {
    public final InterfaceC0139Bi0 a = C9616zn.X;

    @Override // defpackage.RJ2
    public final Object a(AB1 ab1) {
        return this.a.k(ab1);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof FQ) && AbstractC2894ag3.b(this.a, ((FQ) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "ComputedValueHolder(compute=" + this.a + ')';
    }
}
