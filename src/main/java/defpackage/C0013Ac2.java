package defpackage;

/* JADX INFO: renamed from: Ac2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0013Ac2 {
    public final InterfaceC0139Bi0 a;
    public final InterfaceC1262Md0 b;

    public C0013Ac2(InterfaceC0139Bi0 interfaceC0139Bi0, InterfaceC1262Md0 interfaceC1262Md0) {
        this.a = interfaceC0139Bi0;
        this.b = interfaceC1262Md0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0013Ac2)) {
            return false;
        }
        C0013Ac2 c0013Ac2 = (C0013Ac2) obj;
        return AbstractC2894ag3.b(this.a, c0013Ac2.a) && AbstractC2894ag3.b(this.b, c0013Ac2.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Slide(slideOffset=" + this.a + ", animationSpec=" + this.b + ')';
    }
}
