package defpackage;

/* JADX INFO: renamed from: br1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3207br1 implements InterfaceC4009er1 {
    public final InterfaceC2043Tq1 a;

    public C3207br1(InterfaceC2043Tq1 interfaceC2043Tq1) {
        this.a = interfaceC2043Tq1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C3207br1) && AbstractC2894ag3.b(this.a, ((C3207br1) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Could(not=" + this.a + ")";
    }
}
