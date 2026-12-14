package defpackage;

/* JADX INFO: renamed from: uD, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8123uD {
    public final X8 a;
    public final InterfaceC0139Bi0 b;
    public final InterfaceC1262Md0 c;
    public final boolean d;

    public C8123uD(X8 x8, InterfaceC0139Bi0 interfaceC0139Bi0, InterfaceC1262Md0 interfaceC1262Md0, boolean z) {
        this.a = x8;
        this.b = interfaceC0139Bi0;
        this.c = interfaceC1262Md0;
        this.d = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8123uD)) {
            return false;
        }
        C8123uD c8123uD = (C8123uD) obj;
        return AbstractC2894ag3.b(this.a, c8123uD.a) && AbstractC2894ag3.b(this.b, c8123uD.b) && AbstractC2894ag3.b(this.c, c8123uD.c) && this.d == c8123uD.d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.d) + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "ChangeSize(alignment=" + this.a + ", size=" + this.b + ", animationSpec=" + this.c + ", clip=" + this.d + ')';
    }
}
