package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class ZP0 implements InterfaceC5765lQ0 {
    public final C1058Ke a;

    public ZP0(C1058Ke c1058Ke) {
        this.a = c1058Ke;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ZP0) && AbstractC2894ag3.b(this.a, ((ZP0) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Behind(archive=" + this.a + ")";
    }
}
