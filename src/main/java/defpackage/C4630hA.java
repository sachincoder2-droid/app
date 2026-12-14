package defpackage;

/* JADX INFO: renamed from: hA, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4630hA {
    public GY a;
    public EnumC8144uI0 b;
    public InterfaceC3024bA c;
    public long d;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4630hA)) {
            return false;
        }
        C4630hA c4630hA = (C4630hA) obj;
        return AbstractC2894ag3.b(this.a, c4630hA.a) && this.b == c4630hA.b && AbstractC2894ag3.b(this.c, c4630hA.c) && C2088Ub2.a(this.d, c4630hA.d);
    }

    public final int hashCode() {
        return Long.hashCode(this.d) + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "DrawParams(density=" + this.a + ", layoutDirection=" + this.b + ", canvas=" + this.c + ", size=" + ((Object) C2088Ub2.f(this.d)) + ')';
    }
}
