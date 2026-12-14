package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class L50 implements InterfaceC1766Qz0 {
    public final boolean O;

    public L50(boolean z) {
        this.O = z;
    }

    @Override // defpackage.InterfaceC1766Qz0
    public final boolean c() {
        return this.O;
    }

    @Override // defpackage.InterfaceC1766Qz0
    public final C0680Gn1 e() {
        return null;
    }

    public final String toString() {
        return AbstractC6079mb1.g(new StringBuilder("Empty{"), this.O ? "Active" : "New", '}');
    }
}
