package defpackage;

import java.util.concurrent.CancellationException;

/* JADX INFO: renamed from: oI0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6537oI0 implements InterfaceC7917tS1 {
    public final InterfaceC0555Fi0 O;
    public final C3639dU P;
    public C2020Tk2 Q;

    public C6537oI0(PU pu, InterfaceC0555Fi0 interfaceC0555Fi0) {
        this.O = interfaceC0555Fi0;
        this.P = AbstractC8746wY2.d(pu);
    }

    @Override // defpackage.InterfaceC7917tS1
    public final void b() {
        C2020Tk2 c2020Tk2 = this.Q;
        if (c2020Tk2 != null) {
            CancellationException cancellationException = new CancellationException("Old job was still running!");
            cancellationException.initCause(null);
            c2020Tk2.g(cancellationException);
        }
        this.Q = AbstractC5030if3.f(this.P, null, 0, this.O, 3);
    }

    @Override // defpackage.InterfaceC7917tS1
    public final void c() {
        C2020Tk2 c2020Tk2 = this.Q;
        if (c2020Tk2 != null) {
            c2020Tk2.E(new XL0());
        }
        this.Q = null;
    }

    @Override // defpackage.InterfaceC7917tS1
    public final void d() {
        C2020Tk2 c2020Tk2 = this.Q;
        if (c2020Tk2 != null) {
            c2020Tk2.E(new XL0());
        }
        this.Q = null;
    }
}
