package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class VM implements InterfaceC3170bi1 {
    public final InterfaceC3170bi1 b;
    public final InterfaceC3170bi1 c;

    public VM(InterfaceC3170bi1 interfaceC3170bi1, InterfaceC3170bi1 interfaceC3170bi2) {
        this.b = interfaceC3170bi1;
        this.c = interfaceC3170bi2;
    }

    @Override // defpackage.InterfaceC3170bi1
    public final Object a(Object obj, InterfaceC0555Fi0 interfaceC0555Fi0) {
        return this.c.a(this.b.a(obj, interfaceC0555Fi0), interfaceC0555Fi0);
    }

    @Override // defpackage.InterfaceC3170bi1
    public final boolean d(InterfaceC0139Bi0 interfaceC0139Bi0) {
        return this.b.d(interfaceC0139Bi0) && this.c.d(interfaceC0139Bi0);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof VM) {
            VM vm = (VM) obj;
            if (AbstractC2894ag3.b(this.b, vm.b) && AbstractC2894ag3.b(this.c, vm.c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (this.c.hashCode() * 31) + this.b.hashCode();
    }

    public final String toString() {
        return AbstractC6079mb1.g(new StringBuilder("["), (String) a("", C1777Rc.b0), ']');
    }
}
