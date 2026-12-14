package defpackage;

/* JADX INFO: renamed from: mN, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C6020mN {
    public final Object a;
    public final InterfaceC0139Bi0 b;

    public C6020mN(Object obj, InterfaceC0139Bi0 interfaceC0139Bi0) {
        this.a = obj;
        this.b = interfaceC0139Bi0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6020mN)) {
            return false;
        }
        C6020mN c6020mN = (C6020mN) obj;
        return AbstractC2894ag3.b(this.a, c6020mN.a) && AbstractC2894ag3.b(this.b, c6020mN.b);
    }

    public final int hashCode() {
        Object obj = this.a;
        return this.b.hashCode() + ((obj == null ? 0 : obj.hashCode()) * 31);
    }

    public final String toString() {
        return "CompletedWithCancellation(result=" + this.a + ", onCancellation=" + this.b + ')';
    }
}
