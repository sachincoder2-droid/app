package defpackage;

/* JADX INFO: renamed from: bB0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3029bB0 implements InterfaceC9484zI0, InterfaceC3437ci1, InterfaceC4240fi1 {
    public final UU2 b;
    public final C9126xy1 c;
    public final C9126xy1 d;

    public C3029bB0(UU2 uu2) {
        this.b = uu2;
        H53 h53 = H53.Y;
        this.c = T03.h(uu2, h53);
        this.d = T03.h(uu2, h53);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C3029bB0) {
            return AbstractC2894ag3.b(((C3029bB0) obj).b, this.b);
        }
        return false;
    }

    @Override // defpackage.InterfaceC3437ci1
    public final void f(InterfaceC4508gi1 interfaceC4508gi1) {
        UU2 uu2 = (UU2) interfaceC4508gi1.f(AbstractC8198uV2.a);
        UU2 uu3 = this.b;
        this.c.setValue(new C3282c80(uu3, uu2));
        this.d.setValue(new TG2(uu2, uu3));
    }

    @Override // defpackage.InterfaceC4240fi1
    public final HM1 getKey() {
        return AbstractC8198uV2.a;
    }

    @Override // defpackage.InterfaceC4240fi1
    public final Object getValue() {
        return (UU2) this.d.getValue();
    }

    @Override // defpackage.InterfaceC9484zI0
    public final InterfaceC2877ad1 h(InterfaceC3145bd1 interfaceC3145bd1, InterfaceC2299Wc1 interfaceC2299Wc1, long j) {
        C9126xy1 c9126xy1 = this.c;
        int iD = ((UU2) c9126xy1.getValue()).d(interfaceC3145bd1, interfaceC3145bd1.getLayoutDirection());
        int iB = ((UU2) c9126xy1.getValue()).b(interfaceC3145bd1);
        int iC = ((UU2) c9126xy1.getValue()).c(interfaceC3145bd1, interfaceC3145bd1.getLayoutDirection()) + iD;
        int iA = ((UU2) c9126xy1.getValue()).a(interfaceC3145bd1) + iB;
        AbstractC4380gE1 abstractC4380gE1B = interfaceC2299Wc1.b(AbstractC5848li3.o(j, -iC, -iA));
        return interfaceC3145bd1.q(AbstractC5848li3.h(abstractC4380gE1B.O + iC, j), AbstractC5848li3.g(abstractC4380gE1B.P + iA, j), R50.O, new C2761aB0(abstractC4380gE1B, iD, iB, 0));
    }

    public final int hashCode() {
        return this.b.hashCode();
    }
}
