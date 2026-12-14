package defpackage;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class YR implements InterfaceC0168Bp1 {
    public static final YR P = new YR(null);
    public final C0831Hz0 O;

    public YR(C8272um c8272um) {
        this.O = Z03.f(c8272um);
    }

    @Override // defpackage.InterfaceC0168Bp1
    public final InterfaceFutureC7364rO0 a() {
        return this.O;
    }

    @Override // defpackage.InterfaceC0168Bp1
    public final void b(Executor executor, InterfaceC0064Ap1 interfaceC0064Ap1) {
        this.O.a(new M7(20, this, interfaceC0064Ap1), executor);
    }

    @Override // defpackage.InterfaceC0168Bp1
    public final void g(InterfaceC0064Ap1 interfaceC0064Ap1) {
    }
}
