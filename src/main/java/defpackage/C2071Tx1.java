package defpackage;

/* JADX INFO: renamed from: Tx1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2071Tx1 implements InterfaceC3437ci1, InterfaceC4240fi1 {
    public final C9126xy1 b = T03.h(new C3951ee0(), H53.Y);
    public final InterfaceC1967Sx1 c;

    public C2071Tx1(InterfaceC1967Sx1 interfaceC1967Sx1) {
        this.c = interfaceC1967Sx1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2071Tx1) {
            return AbstractC2894ag3.b(((C2071Tx1) obj).c, this.c);
        }
        return false;
    }

    @Override // defpackage.InterfaceC3437ci1
    public final void f(InterfaceC4508gi1 interfaceC4508gi1) {
        this.b.setValue(new W2(new C2279Vx1(this.c), (UU2) interfaceC4508gi1.f(AbstractC8198uV2.a)));
    }

    @Override // defpackage.InterfaceC4240fi1
    public final HM1 getKey() {
        return AbstractC8198uV2.a;
    }

    @Override // defpackage.InterfaceC4240fi1
    public final Object getValue() {
        return (UU2) this.b.getValue();
    }

    public final int hashCode() {
        return this.c.hashCode();
    }
}
