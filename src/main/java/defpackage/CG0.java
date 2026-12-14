package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class CG0 {
    public final Object a;
    public InterfaceC5939m40 b;
    public int c;

    public CG0(Float f, InterfaceC5939m40 interfaceC5939m40) {
        this.a = f;
        this.b = interfaceC5939m40;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CG0)) {
            return false;
        }
        CG0 cg0 = (CG0) obj;
        return AbstractC2894ag3.b(cg0.a, this.a) && AbstractC2894ag3.b(cg0.b, this.b) && cg0.c == this.c;
    }

    public final int hashCode() {
        Object obj = this.a;
        return this.b.hashCode() + AbstractC0707Gu0.q(this.c, (obj != null ? obj.hashCode() : 0) * 31, 31);
    }
}
