package defpackage;

/* JADX INFO: renamed from: rC0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C7316rC0 implements InterfaceC7584sC0 {
    public final InterfaceC0139Bi0 O;

    public C7316rC0(InterfaceC0139Bi0 interfaceC0139Bi0) {
        this.O = interfaceC0139Bi0;
    }

    @Override // defpackage.InterfaceC7584sC0
    public final void b(Throwable th) {
        this.O.k(th);
    }

    public final String toString() {
        return "InternalCompletionHandler.UserSupplied[" + this.O.getClass().getSimpleName() + '@' + WW.f(this) + ']';
    }
}
