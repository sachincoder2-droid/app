package defpackage;

/* JADX INFO: renamed from: lr1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5883lr1 implements InterfaceC6955pr1 {
    public final InterfaceC2043Tq1 a;

    public C5883lr1(InterfaceC2043Tq1 interfaceC2043Tq1) {
        this.a = interfaceC2043Tq1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C5883lr1) && AbstractC2894ag3.b(this.a, ((C5883lr1) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Cannot(fault=" + this.a + ")";
    }
}
