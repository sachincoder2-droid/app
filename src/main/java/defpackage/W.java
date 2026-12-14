package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class W implements Runnable {
    public final Z O;
    public final InterfaceFutureC7364rO0 P;

    public W(Z z, InterfaceFutureC7364rO0 interfaceFutureC7364rO0) {
        this.O = z;
        this.P = interfaceFutureC7364rO0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.O.O != this) {
            return;
        }
        if (Z.T.c(this.O, this, Z.f(this.P))) {
            Z.c(this.O);
        }
    }
}
