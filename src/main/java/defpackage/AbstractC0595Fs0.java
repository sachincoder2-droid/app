package defpackage;

import java.io.IOException;

/* JADX INFO: renamed from: Fs0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC0595Fs0 implements InterfaceC6656oj2 {
    public final C6376nh0 O;
    public boolean P;
    public final /* synthetic */ C5561kf Q;

    public AbstractC0595Fs0(C5561kf c5561kf) {
        this.Q = c5561kf;
        this.O = new C6376nh0(((InterfaceC2469Xt) c5561kf.d).f());
    }

    @Override // defpackage.InterfaceC6656oj2
    public long X(C0702Gt c0702Gt, long j) throws IOException {
        C5561kf c5561kf = this.Q;
        try {
            return ((InterfaceC2469Xt) c5561kf.d).X(c0702Gt, j);
        } catch (IOException e) {
            ((C5490kO1) c5561kf.c).k();
            c();
            throw e;
        }
    }

    public final void c() {
        C5561kf c5561kf = this.Q;
        int i = c5561kf.a;
        if (i == 6) {
            return;
        }
        if (i != 5) {
            throw new IllegalStateException("state: " + c5561kf.a);
        }
        C6376nh0 c6376nh0 = this.O;
        PB2 pb2 = c6376nh0.e;
        c6376nh0.e = PB2.d;
        pb2.a();
        pb2.b();
        c5561kf.a = 6;
    }

    @Override // defpackage.InterfaceC6656oj2
    public final PB2 f() {
        return this.O;
    }
}
