package defpackage;

/* JADX INFO: renamed from: Vx1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2279Vx1 implements UU2 {
    public final InterfaceC1967Sx1 a;

    public C2279Vx1(InterfaceC1967Sx1 interfaceC1967Sx1) {
        this.a = interfaceC1967Sx1;
    }

    @Override // defpackage.UU2
    public final int a(GY gy) {
        return gy.V(this.a.c());
    }

    @Override // defpackage.UU2
    public final int b(GY gy) {
        return gy.V(this.a.d());
    }

    @Override // defpackage.UU2
    public final int c(GY gy, EnumC8144uI0 enumC8144uI0) {
        return gy.V(this.a.b(enumC8144uI0));
    }

    @Override // defpackage.UU2
    public final int d(GY gy, EnumC8144uI0 enumC8144uI0) {
        return gy.V(this.a.a(enumC8144uI0));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2279Vx1) {
            return AbstractC2894ag3.b(((C2279Vx1) obj).a, this.a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        EnumC8144uI0 enumC8144uI0 = EnumC8144uI0.O;
        InterfaceC1967Sx1 interfaceC1967Sx1 = this.a;
        return "PaddingValues(" + ((Object) K10.b(interfaceC1967Sx1.a(enumC8144uI0))) + ", " + ((Object) K10.b(interfaceC1967Sx1.d())) + ", " + ((Object) K10.b(interfaceC1967Sx1.b(enumC8144uI0))) + ", " + ((Object) K10.b(interfaceC1967Sx1.c())) + ')';
    }
}
