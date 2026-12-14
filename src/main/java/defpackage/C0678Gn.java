package defpackage;

/* JADX INFO: renamed from: Gn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0678Gn implements InterfaceC1453Nz {
    public final C0574Fn[] O;

    public C0678Gn(C0574Fn[] c0574FnArr) {
        this.O = c0574FnArr;
    }

    public final void a() {
        for (C0574Fn c0574Fn : this.O) {
            InterfaceC8062u00 interfaceC8062u00 = c0574Fn.T;
            if (interfaceC8062u00 == null) {
                interfaceC8062u00 = null;
            }
            interfaceC8062u00.a();
        }
    }

    @Override // defpackage.InterfaceC1453Nz
    public final void b(Throwable th) {
        a();
    }

    public final String toString() {
        return "DisposeHandlersOnCancel[" + this.O + ']';
    }
}
