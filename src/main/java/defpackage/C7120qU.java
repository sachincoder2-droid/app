package defpackage;

/* JADX INFO: renamed from: qU, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7120qU extends AbstractC2902ai1 implements InterfaceC5941m42 {
    public boolean b0;
    public final boolean c0;
    public InterfaceC0139Bi0 d0;

    public C7120qU(boolean z, boolean z2, InterfaceC0139Bi0 interfaceC0139Bi0) {
        this.b0 = z;
        this.c0 = z2;
        this.d0 = interfaceC0139Bi0;
    }

    @Override // defpackage.InterfaceC5941m42
    public final void P(C5137j42 c5137j42) {
        this.d0.k(c5137j42);
    }

    @Override // defpackage.InterfaceC5941m42
    public final boolean n0() {
        return this.c0;
    }

    @Override // defpackage.InterfaceC5941m42
    public final boolean q0() {
        return this.b0;
    }
}
