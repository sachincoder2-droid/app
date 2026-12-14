package defpackage;

import java.io.Closeable;

/* JADX INFO: loaded from: classes.dex */
public final class SX1 implements InterfaceC5485kN0, Closeable {
    public final String O;
    public final RX1 P;
    public boolean Q;

    public SX1(String str, RX1 rx1) {
        this.O = str;
        this.P = rx1;
    }

    public final void c(U70 u70, C6825pN0 c6825pN0) {
        if (!(!this.Q)) {
            throw new IllegalStateException("Already attached to lifecycleOwner".toString());
        }
        this.Q = true;
        c6825pN0.a(this);
        u70.e(this.O, this.P.e);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }

    @Override // defpackage.InterfaceC5485kN0
    public final void w(InterfaceC6289nN0 interfaceC6289nN0, EnumC3077bN0 enumC3077bN0) {
        if (enumC3077bN0 == EnumC3077bN0.ON_DESTROY) {
            this.Q = false;
            interfaceC6289nN0.f().f(this);
        }
    }
}
