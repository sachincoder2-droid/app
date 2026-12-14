package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class L60 implements M60 {
    public final InterfaceC2043Tq1 a;

    public L60(InterfaceC2043Tq1 interfaceC2043Tq1) {
        this.a = interfaceC2043Tq1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof L60) && AbstractC2894ag3.b(this.a, ((L60) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Fault(fault=" + this.a + ")";
    }
}
