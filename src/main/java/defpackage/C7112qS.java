package defpackage;

/* JADX INFO: renamed from: qS, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7112qS implements InterfaceC3437ci1 {
    public final InterfaceC0139Bi0 b;
    public UU2 c;

    public C7112qS(InterfaceC0139Bi0 interfaceC0139Bi0) {
        this.b = interfaceC0139Bi0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C7112qS) && ((C7112qS) obj).b == this.b;
    }

    @Override // defpackage.InterfaceC3437ci1
    public final void f(InterfaceC4508gi1 interfaceC4508gi1) {
        UU2 uu2 = (UU2) interfaceC4508gi1.f(AbstractC8198uV2.a);
        if (AbstractC2894ag3.b(uu2, this.c)) {
            return;
        }
        this.c = uu2;
        this.b.k(uu2);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }
}
