package defpackage;

/* JADX INFO: renamed from: Gs0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0699Gs0 implements InterfaceC1564Pa2 {
    public final C6376nh0 O;
    public boolean P;
    public final /* synthetic */ C5561kf Q;

    public C0699Gs0(C5561kf c5561kf) {
        this.Q = c5561kf;
        this.O = new C6376nh0(((InterfaceC2365Wt) c5561kf.e).f());
    }

    @Override // defpackage.InterfaceC1564Pa2, java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        if (this.P) {
            return;
        }
        this.P = true;
        ((InterfaceC2365Wt) this.Q.e).j0("0\r\n\r\n");
        C5561kf c5561kf = this.Q;
        C6376nh0 c6376nh0 = this.O;
        c5561kf.getClass();
        PB2 pb2 = c6376nh0.e;
        c6376nh0.e = PB2.d;
        pb2.a();
        pb2.b();
        this.Q.a = 3;
    }

    @Override // defpackage.InterfaceC1564Pa2
    public final PB2 f() {
        return this.O;
    }

    @Override // defpackage.InterfaceC1564Pa2, java.io.Flushable
    public final synchronized void flush() {
        if (this.P) {
            return;
        }
        ((InterfaceC2365Wt) this.Q.e).flush();
    }

    @Override // defpackage.InterfaceC1564Pa2
    public final void j(C0702Gt c0702Gt, long j) {
        if (!(!this.P)) {
            throw new IllegalStateException("closed".toString());
        }
        if (j == 0) {
            return;
        }
        C5561kf c5561kf = this.Q;
        ((InterfaceC2365Wt) c5561kf.e).n(j);
        InterfaceC2365Wt interfaceC2365Wt = (InterfaceC2365Wt) c5561kf.e;
        interfaceC2365Wt.j0("\r\n");
        interfaceC2365Wt.j(c0702Gt, j);
        interfaceC2365Wt.j0("\r\n");
    }
}
