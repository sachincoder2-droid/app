package defpackage;

/* JADX INFO: renamed from: q00, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6991q00 implements InterfaceC7917tS1 {
    public final InterfaceC0139Bi0 O;
    public InterfaceC7258r00 P;

    public C6991q00(InterfaceC0139Bi0 interfaceC0139Bi0) {
        this.O = interfaceC0139Bi0;
    }

    @Override // defpackage.InterfaceC7917tS1
    public final void b() {
        this.P = (InterfaceC7258r00) this.O.k(A03.a);
    }

    @Override // defpackage.InterfaceC7917tS1
    public final void c() {
    }

    @Override // defpackage.InterfaceC7917tS1
    public final void d() {
        InterfaceC7258r00 interfaceC7258r00 = this.P;
        if (interfaceC7258r00 != null) {
            interfaceC7258r00.a();
        }
        this.P = null;
    }
}
