package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class ZI1 implements InterfaceC3062bJ1 {
    public final InterfaceC2043Tq1 a;

    public ZI1(InterfaceC2043Tq1 interfaceC2043Tq1) {
        this.a = interfaceC2043Tq1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ZI1) && AbstractC2894ag3.b(this.a, ((ZI1) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Failed(fault=" + this.a + ")";
    }
}
